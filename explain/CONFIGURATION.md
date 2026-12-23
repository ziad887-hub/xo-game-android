# Configuration

## Application Configuration (AndroidManifest.xml)

- **Package Name**: `com.aikoes.xogame`
- **Application Icon**: `@mipmap/ic_launcher`
- **Application Label**: `@string/app_name`
- **Supports RTL**: `true`
- **Theme**: `@style/Theme.XOGame`

## Theme Configuration (themes.xml)

- **Base Theme**: `@style/Theme.XOGame` (defined in `res/values/themes.xml`)
- **Parent**: Likely `Theme.MaterialComponents.DayNight.NoActionBar` or similar
- **Features**: 
  - `android:allowBackup="true"`
  - `android:supportsRtl="true"`
  - `android:theme` defines color scheme and styling

## Strings Configuration (values/strings.xml)

- **title_xo** - Game title displayed in app bar
- **status_x_turn** - Default status text for X's turn
- **mode_two_players** - "Two Players" mode option
- **mode_vs_computer** - "VS Computer" mode option
- **new_game** - "New Game" button text
- **mode_label** - Label for mode spinner
- **app_name** - Application name shown in launcher

## Colors Configuration (values/colors.xml)

- **x_color** - Color for X marks (likely blue or primary color)
- **o_color** - Color for O marks (likely red or secondary color)
- **draw_color** - Color for draw state (likely gray)
- **status_text** - Text color for status bar
- **button_accent** - Accent color for title text

## Drawable Resources (res/drawable/)

- **bg_screen** - Background for main screen
- **bg_board_card** - Background for board container and status bar
- **bg_cell** - Base background for board cells
- **bg_cell_win** - Winning cell highlight background
- **ic_launcher** - App launcher icon
- **ic_launcher_round** - Round version of launcher icon
- **ic_launcher_foreground** - Foreground version of launcher icon
- **ic_launcher_background** - Background version of launcher icon

## Layout Structure (activity_main.xml)

- **Root**: `LinearLayout` (vertical) with padding
- **Sections**:
  1. Title area (TextViews)
  2. Status area (TextView)
  3. Mode selection (Spinner + Button)
  4. Game board (GridLayout 3x3 with 9 Buttons)

## No Runtime Configuration

- No shared preferences, no saved game state
- Game state is ephemeral (lives only in memory during Activity)
- No persistent storage or database usage