# CS2 GSI Event Engine

CS2 GSI Event Engine is an event-driven framework for processing and extending data from the Counter-Strike 2 Game State
Integration (GSI) protocol.

## What is GSI?

**Game State Integration (GSI)** is a Valve feature that exposes real-time game state (health, weapons, round phase,
etc.) via HTTP POST, allowing external applications to safely integrate without memory reading or anti-cheat issues.

For more details,
see [Valve Developer Wiki](https://developer.valvesoftware.com/wiki/Counter-Strike:_Global_Offensive_Game_State_Integration).

## GSI Configuration

To enable Game State Integration (GSI) in CS2, you need to create a configuration file.

### Configuration File Location

Navigate to your Steam installation directory and locate the `cfg` folder:

```
<Steam>/steamapps/common/Counter-Strike Global Offensive/game/csgo/cfg/
```

Place the configuration file directly in the `cfg` folder. The file name must follow the
`gamestate_integration_<your-service-name>.cfg` convention.

For this project, the recommended file name is `gamestate_integration_cs2-gsi-eventengine.cfg`.

For example, if Steam is installed at `D:\Steam`, the final path would be:

```
D:\Steam\steamapps\common\Counter-Strike Global Offensive\game\csgo\cfg\gamestate_integration_cs2-gsi-eventengine.cfg
```

### Configuration File Structure

```
"cs2-gsi-eventengine"
{
  "uri" "http://127.0.0.1:3000"    // HTTP endpoint to receive GSI data
  "timeout" "1.0"                  // Connection timeout in seconds
  "buffer"  "0.0"                  // Buffer time for data transmission
  "throttle" "0.0"                 // Minimum interval between updates
  "heartbeat" "30.0"               // Heartbeat interval in seconds
  "auth"
  {
    "token" "Auth"                 // Authentication token
  }
  "output"
  {
    "precision_time" "3"           // Decimal precision for time values
    "precision_position" "1"       // Decimal precision for position values
    "precision_vector" "3"         // Decimal precision for vector values
  }
  "data"
  {
    "map_round_wins" "1"           // History of round wins
    "map" "1"                      // Mode, map, phase, team scores
    "player_id" "1"                // SteamID
    "player_match_stats" "1"       // Scoreboard info
    "player_state" "1"             // Armor, flashed, equip_value, health, etc.
    "player_weapons" "1"           // List of player weapons and weapon state
    "provider" "1"                 // Info about the game providing info
    "round" "1"                    // Round phase and the winning team

    // Observer/Spectator data (requires spectating or observing)
    "allgrenades" "1"              // Grenade info: effecttime, lifetime, owner, position, type, velocity
    "allplayers_id" "1"            // SteamID of each player
    "allplayers_match_stats" "1"   // Scoreboard info for each player
    "allplayers_position" "1"      // Position for each player
    "allplayers_state" "1"         // Player state for each player
    "allplayers_weapons" "1"       // Weapons for each player
    "bomb" "1"                     // Bomb location, carrier, dropped status
    "phase_countdowns" "1"         // Time remaining, current phase
    "player_position" "1"          // Forward direction, position for spectated player
  }
}
```

> Adjust the configuration as needed, but it is recommended to keep the `data` section unchanged to ensure all features
> work correctly.

### Authentication Token

The engine validates the `auth.token` carried in each GSI request against its own configured token. Set the expected
token via the `gsi.token` property, which defaults to the `GSI_TOKEN` environment variable (falling back to `Auth`):

Linux/macOS:

```bash
export GSI_TOKEN=your-secret-token
```

Windows:

```cmd
set GSI_TOKEN=your-secret-token
```

The token in the GSI configuration file (`"auth" { "token" "..." }`) must match. Requests with a missing or mismatched
token are rejected with HTTP 401. If the configured token is blank, no token check is performed and all requests are
accepted.

### Message Language

The locale for log and error messages is fixed by the `spring.web.locale` property, which reads the `GSI_LOCALE`
environment variable and falls back to `en` when the variable is unset.

`GSI_LOCALE` accepts both `_` and `-` separators; `en_US` and `en-US` normalize to the same locale. Bundle file names
on disk must use the underscore form, e.g. `messages_en_US.properties`. Lookup follows the standard `ResourceBundle`
fallback order, from the most specific locale down to the default English `messages.properties`. See the
`src/main/resources/i18n/` folder for the languages currently provided.

Linux/macOS:

```bash
export GSI_LOCALE=en
```

Windows:

```cmd
set GSI_LOCALE=en
```

### Startup Steps

1. Start CS2
2. Start the CS2 GSI Event Engine application
3. The game will automatically begin sending GSI data to the configured endpoint

## Requirements

- **Java**: 25 or later
- **Gradle**: 9.4.x or later (Gradle Wrapper included)

## Building from Source

### Clone

```bash
git clone https://github.com/lzh2587379717/cs2-gsi-eventengine.git
cd cs2-gsi-eventengine
```

### Build

Linux/macOS:

```bash
./gradlew clean build
```

Windows:

```cmd
gradlew.bat clean build
```

### Run

Linux/macOS:

```bash
./gradlew bootRun
```

Windows:

```cmd
gradlew.bat bootRun
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
