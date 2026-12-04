# WaEnhancer Free — Módulo LSPosed para WhatsApp

Versión gratuita, ligera y **sin funciones de pago**. Todas las características están desbloqueadas.

## ¿Qué es?

Es un módulo **LSPosed** (no repaca WhatsApp) que se ejecuta sobre el cliente oficial de WhatsApp desde Google Play. No requiere sustituir la aplicación por un MOD cerrado.

## Funciones incluidas (basadas en los releases oficiales de WaEnhancerX)

### 🛡️ Privacidad
| Función | Descripción |
|---|---|
| Anti-borrado de mensajes | Evita que los mensajes desaparezcan cuando el remitente los borra para todos. |
| Anti-borrado de estados | Protege los estados de WhatsApp para que no se borren automáticamente tras 24h. |
| Control de recibos | Oculta ticks azules (leído) y recibos de entrega. |
| Ghost Mode | Oculta tu estado "en línea" y "último visto" a los contactos. |
| Congelar último visto | Mantiene el último visto en una fecha fija. |
| Conservar al borrar para mí | Guarda una copia local antes de borrar un mensaje solo para ti. |
| Ocultar recibos de reproducido | Oculta los recibos de notas de voz y medios de vista única. |

### 👁️ Medios de vista única
| Función | Descripción |
|---|---|
| Vista única ilimitada | Ver y reabrir medios de "vista única" tantas veces como quieras. |
| Descargar vista única | Agrega botón para descargar fotos y videos de vista única. |

### 🔵 Ticks azules
| Función | Descripción |
|---|---|
| Enviar tick azul a mensajes seleccionados | Libera los ticks azules de mensajes cuyos recibos estaban retenidos. |
| Tick azul al responder a un estado | Marca un estado como visto cuando le respondes. |

### 🎨 Interfaz y personalización
| Función | Descripción |
|---|---|
| Colores de burbujas personalizados | Colores separados para mensajes enviados y recibidos. |
| Quitar "Ver más" | Muestra mensajes largos en su totalidad sin truncarlos. |
| Timestamps personalizados | Personaliza el formato de las marcas de tiempo. |
| Puntos de presencia en línea | Muestra puntos de estado en línea en la lista de chats. |
| Quitar fecha y nombre al copiar | Elimina la fecha y remitente del mensaje copiado al portapapeles. |

### 🤖 Meta AI
| Función | Descripción |
|---|---|
| Ocultar Meta AI | Elimina iconos y botones de Meta AI (buscar, voz, generación de imágenes). |

### 📞 Llamadas
| Función | Descripción |
|---|---|
| Bloqueo de llamadas por contacto | Bloquea llamadas entrantes de contactos específicos. |

### 📱 Sistema
| Función | Descripción |
|---|---|
| Desactivar sensor de proximidad | Evita que la pantalla se apague al escuchar notas de voz. |

## Requisitos

- Android con **root** y **LSPosed** instalado y activo.
- WhatsApp (`com.whatsapp`) o WhatsApp Business (`com.whatsapp.w4b`) desde Google Play.
- Permitir instalación de orígenes desconocidos.

## Instalación

1. Transfiere el APK desde `Documents/WaEnhancerFree/WaEnhancerFree.apk` a tu dispositivo Android.
2. Instala el APK.
3. Abre el gestor de módulos **LSPosed**.
4. Activa el módulo **WaEnhancer Free**.
5. En el alcance del módulo, marca **WhatsApp** y/o **WhatsApp Business**.
6. Reinicia los procesos (o el dispositivo).
7. Abre WhatsApp y las funciones estarán activas.

## Arquitectura (ligera)

- Lenguaje: Java 8 (sin Kotlin, sin Hilt, sin Compose, sin dependencias de terceros).
- **Sin módulo de licencia**: todo es gratis, no hay funciones de pago bloqueadas.
- Tamaño del APK: ~8 KB.
- `minSdk`: 24 (Android 7.0+).
- No reempaqueta WhatsApp: funciona con hooks Xposed sobre el cliente oficial.

## Aviso legal

Este proyecto es educativo y de investigación. No está afiliado con Meta/WhatsApp. Modificar el runtime del cliente puede violar los Términos de Servicio de WhatsApp. Úsalo bajo tu propia responsabilidad.

## Licencia

Apache License 2.0.
