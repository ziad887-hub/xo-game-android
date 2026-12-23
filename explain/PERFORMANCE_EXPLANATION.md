# Performance Explanation

## Performance Characteristics

### Model Layer (Pure Java)

- **Board operations**: O(1) for placeMark, getMark, isCellEmpty
- **Win detection**: O(1) — checks 8 fixed triples (3 rows + 3 cols + 2 diagonals)
- **Full board check**: O(1) — 9 cell iteration (fixed 3x3)
- **Computer move selection**: O(9) = O(1) — iterates up to 9 cells to find empties
- **Memory**: 3x3 Mark array (9 enum references) — negligible

### UI Layer (Android)

- **Board rendering**: Iterates 9 cells → O(1)
- **Button updates**: 9 Button.setText(), setEnabled(), setTextColor(), setBackgroundResource() — all O(1)
- **Layout**: GridLayout with 9 fixed children — no dynamic inflation

### Time Complexity Summary

| Operation | Complexity | Notes |
|-----------|------------|-------|
| makeMove | O(1) | Fixed board size |
| placeMark | O(1) | Array access |
| getWinningLine | O(1) | 8 fixed checks |
| isFull | O(1) | 9 fixed checks |
| chooseMove | O(1) | Max 9 iterations |
| refreshBoard | O(1) | 9 UI updates |
| startNewGame | O(1) | Object creation + refresh |

### Memory Usage

- **Model**: ~1KB (Game + Board + Players + arrays)
- **UI**: ~10-20KB (9 Buttons, TextViews, Spinner, layouts)
- **Total**: Well under 100KB RAM for the entire app

### Performance Bottlenecks

- **None** — The game is trivially small (3x3 fixed board)
- All operations complete in microseconds
- No database, network, or heavy computation
- No background threads needed (computer move is instant on modern devices)

### Optimization Notes

- Board size is compile-time constant (`Board.SIZE = 3`)
- Win detection uses fixed 8-triple check (no loops over variable size)
- Computer player uses simple random selection (no minimax/alpha-beta)
- UI updates are direct, no complex animations or transitions

### k6 Performance Testing

Not applicable — this is an offline single-player/local-multiplayer game with no server component. k6 is for API load testing.

### Startup Time

- Cold start: ~50-200ms (standard Android app startup)
- No heavy initialization (no database, network, or complex setup)
- Model creation is instant

### Frame Rate

- Not applicable — static UI with button clicks
- No game loop, no animations beyond button press feedback

## Performance Status

All operations are O(1) with negligible constant factors. The app runs instantly on any Android 8.0+ device.

## No Performance Issues

- No N+1 queries (no database)
- No memory leaks (no long-lived references, no listeners retained beyond Activity lifecycle)
- No excessive allocations (objects created once per game)