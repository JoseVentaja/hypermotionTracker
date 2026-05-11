# Análisis de APIs para LALIGA HYPERMOTION

Fecha de revisión: 2026-05-11.

## Objetivo

La primera necesidad del proyecto es mostrar la clasificación de LALIGA HYPERMOTION en la home. A medio plazo también se quiere consultar equipos, estadísticas, historial de temporadas, evolución por jornada, partidos y persistencia local. La API elegida debe ofrecer datos estructurados, documentación clara, uso gratuito viable en desarrollo y una ruta razonable hacia producción.

## Datos mínimos para la home

Para la clasificación inicial necesitamos:

- Posición, nombre del equipo y escudo si está disponible.
- Puntos, partidos jugados, victorias, empates, derrotas.
- Goles a favor, goles en contra y diferencia de goles.
- Temporada, jornada actual y fecha de última actualización.
- Zonas visuales: ascenso directo, playoff de ascenso y descenso.

## Comparativa de opciones

| API | Plan gratuito | Cobertura LALIGA HYPERMOTION | Encaje para clasificación | Riesgos |
| --- | --- | --- | --- | --- |
| [API-FOOTBALL / API-SPORTS](https://www.api-football.com/pricing) | 100 requests/día; todos los endpoints; temporadas recientes limitadas | Alta probabilidad: API-SPORTS indica más de 1.200 ligas y todos los endpoints en plan gratuito | Muy buen encaje: standings, fixtures, teams, events, statistics | Cuota diaria corta; requiere clave; validar ID exacto de liga en el dashboard |
| [football-data.org](https://www.football-data.org/coverage) | Gratis para competiciones concretas; 10 calls/min con usuario registrado | Segunda División aparece como `SD`, pero en la documentación actual figura como `TIER_TWO`, no Free | Técnicamente muy buena API, pero no gratuita para esta liga | No encaja si el requisito es gratuito para Hypermotion |
| [TheSportsDB](https://www.thesportsdb.com/documentation) | API v1 gratis con clave pública `123`; 30 requests/min | Puede servir para equipos, imágenes y calendario si la liga está cargada | Útil como fuente auxiliar de logos o metadatos | La documentación gratuita no deja claro un endpoint robusto de clasificación v1; v2 es premium |
| [Sportmonks](https://www.sportmonks.com/football-api/free-plan/) | Free forever, pero solo Danish Superliga y Scottish Premiership | No incluida en el plan gratuito | Producto fuerte para producción de pago | Descartada para este objetivo gratuito |
| [Web oficial de LALIGA](https://www.laliga.com/laliga-hypermotion/clasificacion) | Web pública, no API pública documentada | Cobertura oficial completa | Buena fuente de validación manual | Scraping frágil y posible conflicto legal/términos; no recomendable como integración principal |

## Recomendación

La opción recomendada para empezar es **API-FOOTBALL / API-SPORTS**. Es la única opción revisada que combina plan gratuito, endpoints de clasificación, equipos, partidos y estadísticas, y cobertura amplia de competiciones. Para desarrollo, 100 requests/día es suficiente si se usa caché local y no se consulta la API en cada recomposición de UI.

`football-data.org` queda como alternativa de pago si se prioriza una API más sencilla y estable. TheSportsDB puede valorarse como fuente secundaria para escudos o imágenes, pero no debería ser la fuente de verdad para la clasificación.

## Endpoints a validar en la prueba técnica

Con API-FOOTBALL, el primer spike debe confirmar el identificador exacto de LALIGA HYPERMOTION:

```http
GET https://v3.football.api-sports.io/leagues?country=Spain&search=Segunda
Header: x-apisports-key: API_KEY
```

Una vez localizado el `league.id`, consultar clasificación:

```http
GET https://v3.football.api-sports.io/standings?league={leagueId}&season=2025
Header: x-apisports-key: API_KEY
```

Consultas previstas después:

```http
GET /teams?league={leagueId}&season=2025
GET /fixtures?league={leagueId}&season=2025
GET /fixtures?league={leagueId}&season=2025&round={round}
```

## Modelo de dominio sugerido

Crear un modelo compartido en `composeApp/src/commonMain` para desacoplar la app del proveedor:

```kotlin
data class StandingRow(
    val position: Int,
    val teamId: String,
    val teamName: String,
    val teamLogoUrl: String?,
    val played: Int,
    val won: Int,
    val drawn: Int,
    val lost: Int,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val goalDifference: Int,
    val points: Int,
)
```

La capa `data` debe mapear la respuesta remota a este modelo. La UI solo debería consumir un estado como `Loading`, `Content`, `Error` y `StaleContent`.

## Estrategia de integración

1. Guardar la clave en configuración local, nunca en Git.
2. Añadir Ktor Client y Kotlinx Serialization al módulo compartido.
3. Implementar `StandingsRemoteDataSource` con API-FOOTBALL.
4. Cachear la última clasificación para reducir consumo de cuota.
5. Mostrar datos cacheados si la API falla.
6. Contrastar manualmente los primeros resultados con la clasificación oficial de LALIGA.

## Decisiones abiertas

- Confirmar si la temporada se envía como año de inicio (`2025` para 2025/26).
- Confirmar el `leagueId` real en API-FOOTBALL antes de codificarlo.
- Decidir si la primera versión solo mostrará clasificación total o también local/visitante.
- Revisar condiciones de uso antes de publicar la app o usarla en portfolio público.
