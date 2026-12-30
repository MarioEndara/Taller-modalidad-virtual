# Taller 01: Android nativo y realidad aumentada

## Estudiante
[Mario Endara]

## Versiones utilizadas
- Android Studio: [tu versión]
- JDK: jbr-17
- Gradle: [versión]
- Android Gradle Plugin: [versión]
- compileSdk / targetSdk: 37
- minSdk: 24
- ARCore: [versión del SDK de hello_ar_kotlin]

## Estructura del repositorio
- `app/` — Primera aplicación nativa (Kotlin + Jetpack Compose)
- `hello_ar_kotlin/` — Ejemplo Hello AR personalizado
- `apk/` — APK de depuración de ambas aplicaciones
- `capturas/` — Capturas del entorno y de las aplicaciones funcionando

## Instrucciones de ejecución

### Primera app
1. Abrir `D:\Mario` en Android Studio
2. Sincronizar Gradle
3. Ejecutar en dispositivo o emulador
4. APK en `apk/primera-app-debug.apk`

### Hello AR
1. Abrir `hello_ar_kotlin/` en Android Studio
2. Sincronizar Gradle
3. Ejecutar en dispositivo físico compatible con ARCore
4. Conceder permiso de cámara, mover el teléfono sobre una superficie plana, tocar para colocar el objeto
5. APK en `apk/hello-ar-debug.apk`

## Dificultades encontradas
[Ej: actualización de API, configuración de JDK, anidación de carpetas al copiar Hello AR al repo, rechazo de push por commits remotos, etc.]

## Preguntas de reflexión

1. **¿Qué diferencias encontró entre el desarrollo nativo y Flutter e Ionic?**
El desarrollo nativo (Kotlin + Android Studio) tiene acceso directo a las API del sistema y al SDK de hardware, mejor rendimiento y compatibilidad, pero requiere mantener código específico de cada plataforma. Flutter compila a código nativo con su propio motor de renderizado, rendimiento cercano al nativo y un solo código para varias plataformas. Ionic se basa en WebView, menor rendimiento, pero menor costo de desarrollo.

2. **¿Qué función cumplen Gradle y Android SDK?**
Gradle es el sistema de compilación: gestiona dependencias, compila código, empaqueta APK y ejecuta tareas. Android SDK proporciona las herramientas necesarias: Platform (API del sistema), Build-Tools (compilación), Platform-Tools (adb), Emulator.

3. **¿Qué sensores utiliza una aplicación de realidad aumentada?**
Cámara (captura del entorno real), giroscopio (rotación), acelerómetro (aceleración y orientación), magnetómetro (dirección). ARCore combina cámara y sensores de movimiento para el seguimiento.

4. **¿Qué función cumple ARCore?**
SDK de realidad aumentada de Google. Rastrea la posición y orientación del teléfono en el espacio real, detecta superficies planas, estima la iluminación y permite anclar objetos 3D en el mundo real.

5. **¿Qué aplicación empresarial podría desarrollar utilizando realidad aumentada?**
Visualización de productos en comercio electrónico (colocar muebles virtuales en la casa del usuario), guía de mantenimiento industrial (superponer pasos o etiquetas en equipos reales), exhibición educativa (modelos 3D de experimentos).

## Video demostrativo
[Enlace al video de máximo 2 minutos]
