# Known Limitations

## UI Testing

- **No instrumentation tests**: No UI tests exist for `MainActivity`. Model unit tests verify game logic, but UI behavior (button clicks, win highlighting) was verified by manual inspection only.
- **No Robolectric tests**: Tests run on plain JVM without Android framework mocking.

## Computer Player AI

- **Random play**: `ComputerPlayer.chooseMove()` picks a random empty cell. No minimax, no blocking, no optimal play. Easy to beat; computer cannot force a win or optimal defense.

## Save/Restore State

- **No persistent state**: Game state is purely in-memory. Device rotation or process death resets the game. No SharedPreferences or database persistence implemented.

## No Network

- **Offline only**: No online multiplayer, no leaderboards, no cloud sync. All gameplay is local.

## Single Device Only

- **No hotseat multiplayer**: The Two Players mode is pass-and-play on one device. No pass-device-between-players flow.

## Large Screens / Tablets

- **Fixed 3x3 grid**: No responsive layout for larger screens. Board always occupies available space within constraints.

## State Saving

- **No saved games**: Cannot resume a previous game. Always starts fresh from `New Game`.

## Unit Test Coverage

- **No UI test integration**: Model tests verified via JUnit 4, but no Android instrumentation tests for the Activity lifecycle.

## No Customization

- **Fixed colors**: UI colors defined in `res/values/colors.xml`. No user-customizable themes.
- **Fixed fonts**: Uses Android default system fonts. No custom font support.

## Security

- **No input sanitization beyond bounds**: Board coordinates validated at model level. No additional UI sanitization beyond game logic checks.

## Architecture

- **No dependency injection**: `MainActivity` directly instantiates `HumanPlayer`, `ComputerPlayer`, and `Game`. No DI framework used.
- **No observer pattern**: UI polls model via `refreshBoard()`/`updateStatus()` rather than model notifying UI of changes.