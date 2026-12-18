# Copper Spigot

<a href="https://fatlard1993.github.io/ender-index/mod/github/fatlard1993/copper-spigot"><img src="https://fatlard1993.github.io/ender-index/badge.svg" alt="Get it on ender index"></a>

A copper tap, fixed to a wall or hung under a ceiling, pours whatever water or lava is behind it: endless water, lava that runs out.

![Two copper taps on a stone brick wall, one hung under a jutting ledge over a cauldron of lava and one jutting out of the wall over a cauldron of water](screenshots/spigots.jpg)

## What it does

- **It draws from the far side of the block it is fixed to**: a water or lava source, any waterlogged block, or a full water cauldron or lava cauldron. What it draws lands directly beneath the spout, filling a cauldron or going down as a source block by a bucket's rules.
- **Water is free, lava is not.** Water is never used up; the lava source, or the lava cauldron, is emptied by every pour.
- **It hangs from the underside of a block, or juts out of a wall**, never on a floor.
- **Right-click it, or send it a redstone pulse**, and it turns once. Right-click it with an empty bucket to fill the bucket straight from the tap.

## Crafting

Three copper ingots in a hook, which makes one:

```
C C
  C
```

## Learn more

- [How a spigot works](docs/spigot.md): what a spigot draws from and where it lands, where it can go, why lava runs out, turning it by hand, by bucket and by redstone, and what [block-tip](https://github.com/fatlard1993/block-tip) says about one.

## For server owners

### Pandorical

Copper Spigot runs server-side, beside [Fabric API](https://modrinth.com/mod/fabric-api), and [Pandorical](https://github.com/fatlard1993/pandorical) is required there: the server will not load this mod without it. It ships the spigot's block, item, models and textures through Pandorical's content sync.

**The Pandorical mod must be installed client-side.** The spigot is a real registered block and item, new to the game, so a game without Pandorical cannot join a server running this mod.

### Endless lava

A server that would rather have endless lava turns off `lavaUsedUp` in `config/copper-spigot.json`, or flips **Pouring lava uses it up** under the mod's server settings in the Pandorical mod menu (ops only). Then lava is left behind the wall just as water is.

### Development

Installing, the map of the source and the art pipeline are in [DEVELOPMENT.md](DEVELOPMENT.md).

### License

MIT, see [LICENSE](LICENSE).
