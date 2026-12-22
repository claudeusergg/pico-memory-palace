# Memory Palace

A spatial flashcard trainer for PICO headsets. Cards are placed on a ring at eye level around the learner, so each fact has a physical location to return to (the "method of loci"). Review timing uses the SM-2 spaced-repetition algorithm.

## Status

- Core logic is complete and tested: SM-2 scheduling (`Sm2.kt`), due-date scheduling (`Scheduler.kt`), ring placement (`PalaceLayout.kt`), and deck save/load text format (`DeckStore.kt`).
- Not yet built: the Android / PICO XR shell that renders the cards and reads the controller.

## Layout

- `src/main/kotlin/palace/Sm2.kt`: `Card` model and SM-2 `review(card, quality)`.
- `src/main/kotlin/palace/PalaceLayout.kt`: even placement of N cards on a ring, eye height 1.6 m, -z forward.
- `src/main/kotlin/palace/Scheduler.kt`: sets next due day and lists due cards, most overdue first.
- `src/main/kotlin/palace/DeckStore.kt`: escaped line-based encoding of a deck.
- `src/test/kotlin/palace/`: unit tests for each.

## Run the tests

Requires JDK 17 and Gradle 8.10.2 (or newer). The Gradle wrapper is not included in this repo yet; run `gradle wrapper --gradle-version 8.10.2` once to generate it.

    gradle test

Expected: 18 tests, 0 failures (PalaceLayoutTest 4, Sm2Test 6, SchedulerTest 5, DeckStoreTest 3).

## Next steps

1. Add an Android module (Kotlin + PICO OpenXR/Unity SDK) that calls `PalaceLayout.place` and draws each card at its position.
2. Wire `DeckStore` to device storage so card state survives restarts.
3. Test the rendering in the PICO emulator as the hackathon rules require.
