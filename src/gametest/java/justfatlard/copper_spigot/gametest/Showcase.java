package justfatlard.copper_spigot.gametest;

import justfatlard.copper_spigot.CopperSpigotBlock;
import justfatlard.copper_spigot.Main;
import justfatlard.pandorical.api.PandoricalApi;
import justfatlard.pandorical.gametest.Pictures;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerConnection;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.phys.Vec3;

/**
 * The picture for the readme and the mod page: two copper taps on a stone wall, one jutting out of
 * it and one hung under a ledge, each over the cauldron it has just filled - water from the one,
 * lava from the other.
 */
public final class Showcase implements FabricClientGameTest {
	private static final long SEED = 20261218L;

	@Override
	public void runTest(ClientGameTestContext context) {
		// Only a picture comes of this, so without -Ppictures its world is not built at all.
		if (!Pictures.wanted()) return;
		try (TestSingleplayerContext world = Pictures.world(context, SEED)) {
			TestServerContext server = world.getServer();
			TestServerConnection connection = world.getConnection();
			connection.waitForChunksRender();
			// The tap is drawn by Pandorical's client, so it has to have said hello first.
			server.waitFor(s -> PandoricalApi.isAvailable(connection.getServerPlayer()));
			Pictures.stage(context, server, Pictures.MORNING);

			BlockPos at = server.computeOnServer(s -> {
				BlockPos spawn = connection.getServerPlayer().blockPosition();
				return Pictures.dryGround(s.overworld(), spawn.getX(), spawn.getZ(), 24);
			});
			if (at == null) throw new AssertionError("no dry ground near spawn");
			server.runOnServer(s -> {
				ServerLevel level = s.overworld();
				Pictures.clearAround(level, at, 10, 8);
				for (BlockPos pos : BlockPos.betweenClosed(at.offset(-6, -1, -8), at.offset(6, -1, 0))) {
					level.setBlock(pos, Blocks.STONE_BRICKS.defaultBlockState(), 3);
					for (int up = 1; up <= 6; up++) level.setBlock(pos.above(up), Blocks.AIR.defaultBlockState(), 3);
				}
				// The wall, three thick, with the water and the lava shut inside it.
				for (BlockPos pos : BlockPos.betweenClosed(at.offset(-6, -1, 1), at.offset(6, 5, 3))) {
					level.setBlock(pos, Blocks.STONE_BRICKS.defaultBlockState(), 3);
				}
				// Out of the wall: drawn from the water behind the brick it is fixed to.
				BlockPos wall = at.offset(-1, 1, 0);
				level.setBlock(wall.south(2), Blocks.WATER.defaultBlockState(), 3);
				level.setBlock(wall, Main.COPPER_SPIGOT_BLOCK.defaultBlockState()
					.setValue(CopperSpigotBlock.FACING, Direction.NORTH)
					.setValue(CopperSpigotBlock.HANGING, false), 3);
				level.setBlock(wall.below(), Blocks.WATER_CAULDRON.defaultBlockState()
					.setValue(LayeredCauldronBlock.LEVEL, LayeredCauldronBlock.MAX_FILL_LEVEL), 3);
				// Under a ledge: drawn from the lava sealed in above the brick it hangs from.
				BlockPos hung = at.offset(2, 1, 0);
				level.setBlock(hung.above(), Blocks.STONE_BRICKS.defaultBlockState(), 3);
				level.setBlock(hung.above(2), Blocks.LAVA.defaultBlockState(), 3);
				for (Direction side : new Direction[] {Direction.EAST, Direction.WEST, Direction.NORTH}) {
					level.setBlock(hung.above(2).relative(side), Blocks.STONE_BRICKS.defaultBlockState(), 3);
				}
				level.setBlock(hung.above(3), Blocks.STONE_BRICK_SLAB.defaultBlockState(), 3);
				level.setBlock(hung, Main.COPPER_SPIGOT_BLOCK.defaultBlockState()
					.setValue(CopperSpigotBlock.FACING, Direction.NORTH)
					.setValue(CopperSpigotBlock.HANGING, true), 3);
				level.setBlock(hung.below(), Blocks.LAVA_CAULDRON.defaultBlockState(), 3);
			});
			Pictures.look(server, Vec3.atBottomCenterOf(at).add(0.5, 0.9, -3.6), Vec3.atBottomCenterOf(at).add(0.5, 0.8, 0.3));
			Pictures.shoot(context, connection, "spigots");
		}
	}
}
