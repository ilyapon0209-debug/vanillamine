# Scout Enchantment Plugin

A Paper 1.21.1 plugin that adds a custom "Scout" enchantment for tridents. When you throw a trident with this enchantment, it pulls you towards it as it flies through the air.

## Features

- **Custom Scout Enchantment**: Can be applied to tridents only
- **Pull Mechanic**: Pulls the player towards the thrown trident
- **Three Levels**: Scout I, II, and III with increasing pull strength
- **Conflicts with Riptide**: Cannot be combined with the Riptide enchantment
- **Permission System**: Control who can use the enchantment and command

## Building

```bash
mvn clean package
```

The compiled JAR will be in `target/scout-enchantment-1.0.0.jar`

## Installation

1. Build the plugin or download the JAR
2. Place it in your server's `plugins/` folder
3. Restart the server

## Usage

### Commands

- `/scout [level]` - Get a trident with Scout enchantment (default level 1)

### Permissions

- `scout.command` - Allows using the /scout command (default: op)
- `scout.use` - Allows using the Scout enchantment effect (default: true)

### Enchantment Details

- **Max Level**: 3
- **Applicable to**: Tridents only
- **Conflicts with**: Riptide
- **Rarity**: Rare

### Pull Strength by Level

- Scout I: 0.45 pull strength
- Scout II: 0.6 pull strength
- Scout III: 0.75 pull strength

## How It Works

When you throw a trident with the Scout enchantment:

1. The plugin detects the trident launch
2. It starts a task that runs every tick (0.05 seconds)
3. Each tick, it calculates the direction from the player to the trident
4. It applies velocity to pull the player towards the trident
5. The effect stops when the trident hits something or after 10 seconds

## Technical Details

- Built for Paper 1.21.1
- Java 21
- Uses reflection to register custom enchantments
- Implements Paper's Enchantment API
- Thread-safe trident tracking with UUID-based HashMap

## License

This plugin is open source and free to use.
