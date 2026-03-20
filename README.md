# ASCII Map Demo (Android, Jetpack Compose)

Офлайн-демо ASCII-карты с пошаговым движком, коллизиями, переключением темы и многоцветным рендером внутри карты.

## Что есть в приложении

- Карта 20x12 в моноширинном стиле
- Управление игроком кнопками **Up / Left / Right / Down**
- Коллизии (стены `#` непроходимы)
- Переключение тем: **Amber / Dark**
- Дефолтная тема при старте: **Amber**
- Safe-area UX сохранён (`systemBarsPadding`, `navigationBarsPadding`, прежние отступы и размеры контролов)

## Архитектура движка (v1.0.2)

Структура разделена на слои и файлы:

- `model/`
  - `MapTile.kt` — явные типы тайлов (`Wall`, `Sand`, `Brush`, `Ridge`, `Water`, `Path`, `Marker`, `Poi`) + passable/color role
  - `WorldMap.kt` — карта, проверка границ, доступ к тайлам
- `state/`
  - `GameState.kt` — состояние мира и игрока (`playerPosition`, `tick`)
- `control/`
  - `GameEngine.kt` — централизованная обработка инпута, очереди интентов, update loop, перемещение и коллизии
- `renderer/`
  - `AsciiMapRenderer.kt` — построение многоцветного `AnnotatedString` по состоянию движка
- `theme/`
  - `MapTheme.kt` — темы и палитры, включая цветовые роли тайлов/игрока
- `ui/`
  - `AsciiMapScreen.kt` — сборка экрана и связывание UI с движком
  - `DirectionControls.kt` — блок кнопок управления

`MainActivity` теперь только точка входа и не содержит игровой логики.

## Цветовая легенда (внутри карты)

- Песочный (`Sand`) — `.`
- Мягко-зелёный (`Growth`) — `:` и `~`
- Мягко-серый (`Stone`) — `#`, `=`, `/`
- Мягко-красный (`Hazard`) — `*`, `%`
- Игрок `@` — мягкий фиолетовый (`Player`)

Цвета заданы отдельно для Amber и Dark палитр, при этом Amber остаётся дефолтной.

## Сборка

### Debug APK

```bash
./gradlew assembleDebug
```

APK:
`app/build/outputs/apk/debug/app-debug.apk`
