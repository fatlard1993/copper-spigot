# Copper Spigot

<a href="https://fatlard1993.github.io/ender-index/mod/github/fatlard1993/copper-spigot"><img src="https://fatlard1993.github.io/ender-index/badge.svg" alt="Get it on ender index"></a>

A copper tap, fixed to a wall or hung under a ceiling, pours whatever water or lava is behind it: endless water, lava that runs out.

![Two copper taps on a stone brick wall, one hung under a jutting ledge over a cauldron of lava and one jutting out of the wall over a cauldron of water](screenshots/spigots.jpg)

## What it pours

Think of pointed dripstone, made deliberate. A spigot draws from whatever is on the **far side of the block it is fixed to**: the block above the ceiling it hangs from, or the block behind the wall it juts out of. That can be:

- a water source, or any waterlogged block (which is water)
- a lava source
- a full water cauldron, or a lava cauldron

If the block it is fixed to holds fluid itself, such as a waterlogged copper grate, the spigot draws from that block instead, whichever face it is on.

Flowing water and flowing lava are not sources.

What it draws lands **directly beneath the spout**:

- An empty cauldron is filled to the brim, with water or with lava; a part-filled water cauldron is topped up. A full cauldron, or one holding something else, is left alone.
- Anywhere a bucket could pour, a source block goes down, by a bucket's rules: a waterloggable block is waterlogged, and water poured in the Nether boils away with a hiss.
- Anywhere else nothing comes out, and the tap gives a dry click to say it turned.

## Where it goes

- **Hanging** from the underside of a block, a short pipe straight down.
- **On a wall**, a pipe out of the wall with the spout turned down.

Never on a floor: a spigot pointing up pours nothing. Take away the block it is fixed to and it comes off with it, and drops.

## Water is free, lava is not

Water is never used up, as dripstone never uses it up and two buckets already make it endless. **Lava is**: the source block, or the lava cauldron, is emptied by every pour. A spigot moves lava; it never makes it.

## Turning it

- **Right-click** it with an empty hand, or with anything that is not a block or a bucket. A held block is placed and a full bucket is emptied as normal.
- **Right-click it with an empty bucket** to fill the bucket straight from the tap. Your arm holds the bucket out under the spout while it runs, and nothing lands below. Lava drawn this way is used up just as a pour's is.
- **Redstone**: it pours once each time a signal arrives. Holding the signal does nothing more; the next pour waits for the next pulse, the way a dispenser does.

Every turn takes a moment: the handle turns open, the fluid runs from the spout, and the handle turns shut. What was drawn lands, or fills the bucket, as the stream ends. A click or a pulse that arrives while the handle is still turning does nothing.

## Crafting

Three copper ingots in a hook, which makes one:

```
C C
  C
```

## Block Tip

With [block-tip](https://github.com/fatlard1993/block-tip) on the server, looking at a spigot says what it would draw and what would happen below: *Water: fills the cauldron*, *Lava: pours below*, *Water: blocked below*, or *Nothing to draw*. Holding an empty bucket, it says *Water: fills your bucket*. The source sits behind a wall or above a ceiling where you cannot see it, so this is the way to tell whether a dry click is the spigot's back or its front. block-tip is optional; without it the spigot works the same.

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
