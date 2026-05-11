# Hypermotion Tracker

Aplicación multiplataforma desarrollada desde cero utilizando Kotlin Multiplatform y Compose Multiplatform, centrada en ofrecer información, clasificación, estadísticas e historial de equipos de LaLiga Hypermotion.

---

## 🚀 Objetivo del proyecto

El objetivo principal de este proyecto es explorar el desarrollo multiplataforma moderno compartiendo lógica de negocio, estado y UI entre distintas plataformas mediante Kotlin Multiplatform.

Además del desarrollo técnico de la aplicación, el proyecto también busca simular un entorno real de trabajo software aplicando:

- Arquitectura limpia y escalable
- Gestión de tareas mediante GitHub Issues y Projects
- Control de versiones con Git y GitHub
- Flujo de trabajo basado en tickets
- Integración de herramientas de IA como Claude para asistencia al desarrollo
- Buenas prácticas de desarrollo y documentación

---

## 📱 Funcionalidades previstas

- Clasificación actual de LaLiga Hypermotion
- Consulta de equipos y estadísticas
- Historial de temporadas
- Evolución de posiciones por jornada
- Información detallada de partidos
- Persistencia local y caché
- Soporte multiplataforma

---

## 🛠️ Stack tecnológico

- Kotlin Multiplatform
- Compose Multiplatform
- Ktor Client
- Kotlinx Serialization
- Coroutines & Flow
- SQLDelight (próximamente)
- Git & GitHub

---

## 🧱 Arquitectura

El proyecto seguirá una arquitectura limpia orientada a mantener una clara separación de responsabilidades:

```text
commonMain/
 ├── data/
 ├── domain/
 ├── presentation/
```

La mayor parte de la lógica y la interfaz compartida residirá en `commonMain`, aprovechando las capacidades multiplataforma de Kotlin.

---

## 🎯 Plataformas objetivo

- Android
- iOS
- Desktop

---

## 📌 Estado del proyecto

Proyecto en fase inicial de configuración y definición de arquitectura.

---

## 📋 Roadmap inicial

- [x] Configuración Kotlin Multiplatform
- [x] Configuración Compose Multiplatform
- [x] Estructura inicial de carpetas
- [ ] Primera pantalla de clasificación
- [ ] Integración con API de fútbol
- [ ] Navegación multiplataforma
- [ ] Persistencia local
- [ ] Historial de equipos

---

## 🤝 Objetivo personal

Este proyecto también forma parte de mi aprendizaje y portfolio personal, explorando tecnologías modernas del ecosistema Kotlin y prácticas reales de desarrollo de software multiplataforma.