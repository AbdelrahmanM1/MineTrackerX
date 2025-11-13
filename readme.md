# MineTrackerX 🎯

A comprehensive Minecraft plugin that tracks and displays player mining statistics.

> ⚠️ **Note:** This plugin has not been tested yet. Please test thoroughly in a development environment before using on a production server.

## 📋 Features

- ✅ **Automatic Block Tracking** - Tracks all blocks broken by players in survival mode
- ✅ **Persistent Storage** - Data saved to YAML file, persists across server restarts
- ✅ **Player Statistics** - View detailed mining statistics with block counts
- ✅ **Top 10 Display** - Shows the most frequently mined blocks
- ✅ **Permission System** - Fine-grained permission control for all commands
- ✅ **Admin Commands** - Reset individual or all player statistics
- ✅ **Auto-Save** - Automatically saves data on plugin disable
- ✅ **Offline Support** - View and manage stats of offline players
- ✅ **Tab Completion** - Smart command completion for better UX

## 🚀 Installation

1. Download `MineTrackerX.jar` from releases
2. Place the JAR file in your server's `plugins/` folder
3. Restart or reload your server
4. The plugin will create a `MineTrackerX/` folder with `playerdata.yml`

## 📦 Requirements

- **Minecraft Version:** 1.19+ (API version 1.19)
- **Server Software:** Spigot, Paper, or any Spigot-based server
- **Java Version:** Java 17 or higher

## 🎮 Commands

| Command | Permission | Description |
|---------|-----------|-------------|
| `/minetracker` | - | Display help menu |
| `/minetracker stats` | `minetracker.stats` | View your mining statistics |
| `/minetracker view <player>` | `minetracker.view` | View another player's statistics |
| `/minetracker reset` | `minetracker.reset` | Reset your statistics |
| `/minetracker reset <player>` | `minetracker.reset.others` | Reset a specific player's stats |
| `/minetracker reset all` | `minetracker.reset.all` | Reset all players' statistics |
| `/minetracker save` | `minetracker.save` | Manually save data to file |
| `/minetracker help` | - | Display help menu |

**Aliases:** `/mt`, `/tracker`

## 🔐 Permissions

| Permission | Default | Description |
|-----------|---------|-------------|
| `minetracker.*` | op | Access to all MineTrackerX commands |
| `minetracker.stats` | true | View own mining statistics |
| `minetracker.view` | op | View other players' statistics |
| `minetracker.reset` | true | Reset own statistics |
| `minetracker.reset.others` | op | Reset other players' statistics |
| `minetracker.reset.all` | op | Reset all statistics |
| `minetracker.save` | op | Manually save plugin data |

## 📊 How It Works

1. **Block Break Detection** - Listens to `BlockBreakEvent` in survival mode only
2. **Data Storage** - Stores player UUID, name, total blocks, and individual block counts
3. **Statistics Display** - Shows top 10 most mined blocks with formatted numbers
4. **Persistence** - All data saved to `plugins/MineTrackerX/playerdata.yml`

## 📁 File Structure

```
MineTrackerX/
├── src/main/java/dev/abdelrahman/mineTrackerX/
│   ├── MineTrackerX.java (Main plugin class)
│   ├── commands/
│   │   ├── MineTrackerCommand.java
│   │   └── sidecommands/
│   │       ├── StatsCommand.java
│   │       ├── ViewCommand.java
│   │       └── ResetCommand.java
│   ├── data/
│   │   ├── PlayerStats.java
│   │   └── StorageManager.java
│   ├── events/
│   │   └── BlockBreakListener.java
│   └── utils/
│       └── Utils.java
└── src/main/resources/
    └── plugin.yml
```

## 💾 Data Storage Format

Data is stored in `plugins/MineTrackerX/playerdata.yml`:

```yaml
players:
  550e8400-e29b-41d4-a716-446655440000:
    uuid: "550e8400-e29b-41d4-a716-446655440000"
    name: "PlayerName"
    total: 1500
    blocks:
      STONE: 500
      DIRT: 300
      DIAMOND_ORE: 45
      COAL_ORE: 655
```

## 🛠️ Building from Source

### Prerequisites
- Java JDK 17 or higher
- Maven 3.6+

### Build Steps

```bash
# Clone the repository
git clone https://github.com/yourusername/MineTrackerX.git
cd MineTrackerX

# Build with Maven
mvn clean package

# JAR file will be in target/MineTrackerX-1.0.0.jar
```

## 🎨 Example Usage

### View Your Stats
```
/minetracker stats
```
Output:
```
========== Mining Statistics ==========
Player: Steve
Total Blocks Broken: 1,500

Top 10 Blocks Mined:
1. Stone - 500
2. Dirt - 300
3. Coal Ore - 200
4. Iron Ore - 150
...
======================================
```

### View Another Player's Stats
```
/minetracker view Notch
```

### Reset Your Stats
```
/minetracker reset
```

### Admin: Reset All Stats
```
/minetracker reset all
```

## ⚙️ Configuration

Currently, the plugin works out of the box without configuration. Future versions may include:
- Auto-save intervals
- Configurable game modes for tracking
- Custom messages
- MySQL support

## 🐛 Known Issues / Testing Status

⚠️ **This plugin has NOT been tested yet!**

Please test the following before production use:
- [ ] Block tracking accuracy
- [ ] Data persistence across restarts
- [ ] Permission system functionality
- [ ] Command execution in various scenarios
- [ ] Offline player data handling
- [ ] Performance with large player counts
- [ ] Compatibility with other plugins

## 🤝 Contributing

Contributions are welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Test your changes thoroughly
4. Submit a pull request

## 📝 To-Do List

- [ ] Test plugin functionality
- [ ] Add configuration file support
- [ ] Implement auto-save intervals
- [ ] Add MySQL/database support
- [ ] Create leaderboard feature
- [ ] Add PlaceholderAPI support
- [ ] Create GUI for statistics
- [ ] Add statistics export feature
- [ ] Implement data migration tools

## 📄 License

This plugin is created by **3bdoabk**. All rights reserved.

## 👤 Author

**3bdoabk**
- Plugin Developer
- Contact: [Your contact info]

## 🙏 Acknowledgments

- Spigot/Bukkit API
- Minecraft plugin development community

---

**Version:** 1.0.0  
**API Version:** 1.19+  
**Last Updated:** 2024

⚠️ **Remember:** Test this plugin in a development environment before deploying to production!