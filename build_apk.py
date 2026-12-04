#!/usr/bin/env python3
"""
Generador de APK mínimo válido para módulo LSPosed/Xposed en Termux (aarch64).
No depende de aapt2 (binario x86_64). Crea:
  - AndroidManifest.xml en formato AXML binario
  - resources.arsc mínimo
  - Empaqueta con classes.dex en un APK
  - Lo firma con jarsigner del JDK
"""

import struct
import os
import zipfile
import shutil
import subprocess

PROJECT = "/data/data/com.termux/files/home/waenhancer-free"
BUILD = os.path.join(PROJECT, "build")
DEX_PATH = os.path.join(BUILD, "classes.dex")
KEYSTORE = os.path.join(BUILD, "release.ks")

OUT_UNSIGNED = os.path.join(BUILD, "WaEnhancerFree-unsigned.apk")
OUT_SIGNED = os.path.join(PROJECT, "WaEnhancerFree.apk")
OUT_DOCUMENTS = "/storage/emulated/0/Documents/WaEnhancerFree/WaEnhancerFree.apk"

# --------------------------------------------------------------- helpers

def u16(v):
    return struct.pack("<H", v & 0xFFFF)

def u32(v):
    return struct.pack("<I", v & 0xFFFFFFFF)

def chunk_header(chunk_type, content_size):
    return u16(chunk_type) + u16(0x0008) + u32(0x0008 + content_size)

def utf8_string(s):
    b = s.encode("utf-8")
    n = len(b)  # para ASCII, caracteres == bytes
    if n <= 0x7F:
        return bytes([n]) + b
    # String largo: 2 bytes de longitud (formato Android AXML)
    return bytes([0x80 | (n >> 8), n & 0xFF]) + b

# --------------------------------------------------------------- string pool

DESC = ("WaEnhancer Free - Modulo LSPosed gratuito y ligero para WhatsApp. "
        "Anti-borrado, medios de vista unica, control de recibos, ocultar Meta AI y "
        "personalizacion de UI. Sin funciones de pago: todo gratis, sin limites.")

STRINGS = [
    "http://schemas.android.com/apk/res.android",   # 0
    "manifest",                                       # 1
    "package",                                        # 2
    "application",                                    # 3
    "allowBackup",                                    # 4
    "false",                                          # 5
    "label",                                          # 6
    "meta-data",                                      # 7
    "name",                                           # 8
    "value",                                          # 9
    "activity",                                       # 10
    "exported",                                       # 11
    "intent-filter",                                  # 12
    "action",                                         # 13
    "category",                                       # 14
    "com.waenhancerfree",                             # 15
    "WaEnhancer Free",                                # 16
    "true",                                           # 17
    "xposedmodule",                                   # 18
    "xposedminversion",                               # 19
    "80",                                             # 20
    "xposeddescription",                              # 21
    DESC,                                             # 22
    ".settings.SettingsActivity",                     # 23
    "android.intent.action.MAIN",                     # 24
    "android.intent.category.LAUNCHER",               # 25
]

STR_IDX = {s: i for i, s in enumerate(STRINGS)}

string_pool_data = b""
string_offsets = []
offset = 0
for s in STRINGS:
    string_offsets.append(offset)
    encoded = utf8_string(s)
    string_pool_data += encoded
    offset += len(encoded)

sp_content = (
    u32(len(STRINGS)) +
    u32(0) +                                           # styleCount
    u32(0x00000100) +                                  # flags: UTF-8
    u32(0x001C) +                                      # stringsStart
    u32(0) +                                           # stylesStart
    b"".join(u32(o) for o in string_offsets) +
    string_pool_data
)
sp_chunk = chunk_header(0x0001, len(sp_content)) + sp_content

# --------------------------------------------------------------- XML chunks

def xml_ns_start(prefix_idx, uri_idx):
    content = u32(prefix_idx) + u32(uri_idx)
    return chunk_header(0x0100, len(content)) + content

def xml_ns_end(prefix_idx, uri_idx):
    content = u32(prefix_idx) + u32(uri_idx)
    return chunk_header(0x0101, len(content)) + content

def xml_element_start(ns_uri_idx, ns_name_idx, attributes):
    attr_count = len(attributes)
    attr_start = 0x001C
    attr_size = 0x0014
    content = (
        u32(ns_uri_idx) +
        u32(ns_name_idx) +
        u32(0) +
        u32(attr_count) +
        u32(attr_start) +
        u32(attr_size) +
        u32(attr_count) +
        u32(0xFFFFFFFF) +
        u32(0xFFFFFFFF) +
        u32(0xFFFFFFFF)
    )
    for a_ns_uri, a_ns_name, a_name, a_val_str, a_val_type, a_data in attributes:
        content += (
            u32(a_ns_uri) +
            u32(a_ns_name) +
            u32(a_name) +
            u32(a_val_str) +
            u32(a_val_type) +
            u32(a_data)
        )
    return chunk_header(0x0103, len(content)) + content

def xml_element_end(ns_uri_idx, ns_name_idx):
    content = u32(ns_uri_idx) + u32(ns_name_idx)
    return chunk_header(0x0104, len(content)) + content

def xml_resource_map():
    return chunk_header(0x0102, 0)

ANDROID_NS = STR_IDX["http://schemas.android.com/apk/res.android"]
NO_IDX = 0xFFFFFFFF

def android_attr(name_str, value_str_idx, value_type=0x00000003, value_data=0):
    return (NO_IDX, NO_IDX, STR_IDX[name_str], value_str_idx, value_type, value_data)

def android_attr_bool(name_str, value_bool):
    return (NO_IDX, NO_IDX, STR_IDX[name_str], NO_IDX, 0x00000012, 1 if value_bool else 0)

# --------------------------------------------------------------- construir AXML

xml = sp_chunk
xml += xml_ns_start(NO_IDX, ANDROID_NS)

# <manifest>
xml += xml_element_start(NO_IDX, STR_IDX["manifest"], [
    android_attr("package", STR_IDX["com.waenhancerfree"]),
])

# <application>
xml += xml_element_start(NO_IDX, STR_IDX["application"], [
    android_attr_bool("allowBackup", False),
    android_attr("label", STR_IDX["WaEnhancer Free"]),
])

# <meta-data xposedmodule>
xml += xml_element_start(NO_IDX, STR_IDX["meta-data"], [
    android_attr("name", STR_IDX["xposedmodule"]),
    android_attr("value", STR_IDX["true"]),
])
xml += xml_element_end(NO_IDX, STR_IDX["meta-data"])

# <meta-data xposedminversion>
xml += xml_element_start(NO_IDX, STR_IDX["meta-data"], [
    android_attr("name", STR_IDX["xposedminversion"]),
    android_attr("value", STR_IDX["80"]),
])
xml += xml_element_end(NO_IDX, STR_IDX["meta-data"])

# <meta-data xposeddescription>
xml += xml_element_start(NO_IDX, STR_IDX["meta-data"], [
    android_attr("name", STR_IDX["xposeddescription"]),
    android_attr("value", STR_IDX[DESC]),
])
xml += xml_element_end(NO_IDX, STR_IDX["meta-data"])

# <activity>
xml += xml_element_start(NO_IDX, STR_IDX["activity"], [
    android_attr("name", STR_IDX[".settings.SettingsActivity"]),
    android_attr_bool("exported", True),
])

# <intent-filter>
xml += xml_element_start(NO_IDX, STR_IDX["intent-filter"], [])
xml += xml_element_start(NO_IDX, STR_IDX["action"], [
    android_attr("name", STR_IDX["android.intent.action.MAIN"]),
])
xml += xml_element_end(NO_IDX, STR_IDX["action"])
xml += xml_element_start(NO_IDX, STR_IDX["category"], [
    android_attr("name", STR_IDX["android.intent.category.LAUNCHER"]),
])
xml += xml_element_end(NO_IDX, STR_IDX["category"])
xml += xml_element_end(NO_IDX, STR_IDX["intent-filter"])

xml += xml_element_end(NO_IDX, STR_IDX["activity"])
xml += xml_element_end(NO_IDX, STR_IDX["application"])
xml += xml_element_end(NO_IDX, STR_IDX["manifest"])

xml += xml_ns_end(NO_IDX, ANDROID_NS)
xml += xml_resource_map()

print(f"AXML generado: {len(xml)} bytes")

# --------------------------------------------------------------- resources.arsc mínimo

arsc_content = u32(1) + u32(0) + u32(0)  # packageCount=1, typeCount=0, specCount=0
arsc = chunk_header(0x0002, len(arsc_content)) + arsc_content

pkg_name = "com.waenhancerfree"
pkg_name_utf16 = pkg_name.encode("utf-16-le")
pkg_name_padded = pkg_name_utf16 + b"\x00" * (256 - len(pkg_name_utf16))

pkg_content = (
    u32(0x7F) +
    pkg_name_padded +
    u32(0) +   # typeCount
    u32(0x00DC) +   # typeStart
    u32(0) +   # specCount
    u32(0) +   # specStart
    u32(0) +   # keyCount
    u32(0)     # keyStart
)

pkg_chunk = (
    u16(0x0201) +
    u16(0x00DC) +
    u32(0x00DC + len(pkg_content)) +
    pkg_content
)
arsc += pkg_chunk

print(f"resources.arsc generado: {len(arsc)} bytes")

# --------------------------------------------------------------- escribir archivos

os.makedirs(BUILD, exist_ok=True)

with open(os.path.join(BUILD, "AndroidManifest.xml"), "wb") as f:
    f.write(xml)

with open(os.path.join(BUILD, "resources.arsc"), "wb") as f:
    f.write(arsc)

print("Archivos intermedios escritos en", BUILD)

# --------------------------------------------------------------- empaquetar APK

if os.path.exists(OUT_UNSIGNED):
    os.remove(OUT_UNSIGNED)

with zipfile.ZipFile(OUT_UNSIGNED, "w", zipfile.ZIP_DEFLATED) as z:
    z.write(os.path.join(BUILD, "AndroidManifest.xml"), "AndroidManifest.xml")
    z.write(os.path.join(BUILD, "resources.arsc"), "resources.arsc")
    z.write(DEX_PATH, "classes.dex")

print(f"APK sin firmar: {OUT_UNSIGNED} ({os.path.getsize(OUT_UNSIGNED)} bytes)")

# --------------------------------------------------------------- firmar

if not os.path.exists(KEYSTORE):
    subprocess.run([
        "keytool", "-genkeypair", "-v",
        "-keystore", KEYSTORE,
        "-alias", "waenhancerfree",
        "-keyalg", "RSA", "-keysize", "2048", "-validity", "10000",
        "-dname", "CN=WaEnhancer Free, OU=FreeModule, O=WaEnhancerFree, L=Android, S=Android, C=XX",
        "-storepass", "waenhancer123", "-keypass", "waenhancer123",
    ], check=True, capture_output=True)

subprocess.run([
    "jarsigner",
    "-keystore", KEYSTORE,
    "-storepass", "waenhancer123",
    "-keypass", "waenhancer123",
    OUT_UNSIGNED,
    "waenhancerfree",
], check=True, capture_output=True)

shutil.copy(OUT_UNSIGNED, OUT_SIGNED)
os.makedirs(os.path.dirname(OUT_DOCUMENTS), exist_ok=True)
shutil.copy(OUT_SIGNED, OUT_DOCUMENTS)

print(f"APK firmado: {OUT_SIGNED}")
print(f"Copiado a:   {OUT_DOCUMENTS}")
print(f"Tamaño:      {os.path.getsize(OUT_DOCUMENTS)} bytes")
print("\n¡Listo! Instala el APK desde Documents/WaEnhancerFree/")
