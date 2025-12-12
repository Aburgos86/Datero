🌾 Sobre Datero

Datero es una aplicación diseñada para centralizar información clave del sector agroalimentario, conectar actores de la cadena y brindar herramientas útiles para mejorar la toma de decisiones.

La app permite registrarse como:

Productor Agropecuario / Acopiador

Industrial

Exportador

Cada categoría tiene flujos específicos y acceso a funcionalidades acordes a su actividad.

✨ Características principales

Registro por categoría con validación vía email

Gestión de perfil y datos productivos / industriales / comerciales

Selección de cultivos o insumos según la categoría

Integración con Firebase Authentication y Firestore

Arquitectura moderna con Jetpack Compose

🛠️ Tecnologías utilizadas
Android (nativo)

Kotlin

Jetpack Compose

Navigation Compose

Firebase Authentication

Cloud Firestore

Material 3

MVVM (Model-View-ViewModel)

Backend y Servicios

Firebase Auth → registro e inicio de sesión

Cloud Firestore → almacenamiento de perfiles

🧩 Estructura de categorías
🟢 Productor Agropecuario / Acopiador

Datos solicitados en el registro:

CUIT

Email

Contraseña

Nombre de contacto

Teléfono

Datos adicionales del perfil:

Hectáreas cultivadas

Cereales sembrados (Soja, Trigo, Maíz, Otros)
(selección múltiple)

🔵 Industrial

Datos solicitados en el registro:

CUIT

Email

Contraseña

Nombre de contacto

Teléfono

Datos adicionales del perfil:

Toneladas mensuales procesadas

Tipo de cereal o subproducto (Soja, Maíz, Trigo, Subproductos)


datero/
 ├── app/
 │   ├── src/
 │   │   ├── main/
 │   │   │   ├── java/com/datero/
 │   │   │   │   ├── ui/
 │   │   │   │   ├── auth/
 │   │   │   │   ├── model/
 │   │   │   │   ├── navigation/
 │   │   │   │   └── screens/
 │   │   │   ├── resources/
 │   │   │   └── AndroidManifest.xml
 │   ├── build.gradle
 ├── build.gradle
 ├── settings.gradle
 └── README.md
