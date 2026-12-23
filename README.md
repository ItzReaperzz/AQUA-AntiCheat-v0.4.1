# AquaGuard v0.4.1

Advanced AntiCheat plugin for **Paper / Leaf 1.21.11**, powered by PacketEvents.

AquaGuard focuses on packet-level detection, suspicious combat behaviour, automated actions and performance-conscious monitoring.

## What's new in v0.4.1

### Detection Improvements
- Improved packet processing and event tracking.
- Improved attack packet tracking for AutoClicker checks.
- Improved FastBreak timing detection.
- Added server tick-stream anomaly monitoring.
- Improved detection timing using server ticks.
- Improved event sequence tracking to prevent dropped events.

### Performance Improvements
- Removed unnecessary block and effect sampling.
- Introduced bounded asynchronous flag logging.
- Added batched log writing.
- Added log rotation.
- Improved handling of packet-processing errors.
- Reduced unnecessary background processing.

### Lag Handling
- Checks are no longer blindly disabled because of high ping.
- Lag-suspect findings are identified separately.
- High-ping findings are prevented from generating normal staff alerts.

### Testing
- 105 pure detection logic tests passed.
- Improved test coverage for detection timing and event tracking.

## Available Checks

AquaGuard includes the following checks:

| Check | Purpose |
|---|---|
| FastBow | Suspicious bow usage speed |
| FastProjectile | Abnormal projectile usage |
| MaceSwap | Suspicious Mace swapping |
| LungeSwap | Suspicious Lunge swapping |
| NoSwing | Missing swing behaviour |
| NoSwingThrow | Suspicious projectile throwing |
| AutoClickerMetronome | Repetitive clicking patterns |
| AutoClickerSustained | Sustained abnormal attack rate |
| ChestStealer | Suspicious inventory stealing |
| ActionInGui | Suspicious GUI actions |
| FastPlace | Abnormal block placement |
| FastBreak | Abnormal block breaking |
| InvalidPackets | Invalid packet behaviour |
| PacketFlood | Excessive packet activity |

**Note:** MaceSwap is experimental. Dedicated reliable AutoMace detection is not yet implemented.

## Requirements

- Java 21
- Paper / Leaf 1.21.11
- PacketEvents 2.11.1+

## Build on Windows

No separate Gradle installation is required.

Open Command Prompt inside the project folder and execute:

```bash
gradlew.bat clean build
```

The first build downloads the required Gradle distribution and dependencies.

To refresh dependencies:

```bash
gradlew.bat build --refresh-dependencies
```

### Output

```text
build/libs/AquaGuard-0.4.1.jar
```

Tests run automatically during the build.

## Installation

1. Make sure PacketEvents is installed.
2. Place `AquaGuard-0.4.1.jar` inside your server's `plugins` folder.
3. Start the server.
4. Check the generated AquaGuard configuration.
5. Configure detection modes according to your requirements.

## Logging

AquaGuard records detection findings in:

```text
plugins/AquaGuard/flags.log
```

The logger uses asynchronous processing and bounded queue capacity to reduce performance impact.

## Detection Modes

- **Shadow:** Records findings without normal staff alerts.
- **Alert:** Sends staff alerts for detected violations.

Start with Shadow mode and review findings before enabling Alert mode.

## Bundled Dependencies

- `libs/packetevents-spigot-2.11.1.jar`
- Paper API and JUnit dependencies are downloaded by Gradle.

## Project Status

**Version:** 0.4.1  
**Minecraft:** 1.21.11  
**Java:** 21  
**Platform:** Paper / Leaf  
**Status:** Development
