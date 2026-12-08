package justfatlard.copper_spigot.gametest;

import justfatlard.copper_spigot.Main;
import justfatlard.pandorical.gametest.CreativePlacing;
import justfatlard.pandorical.gametest.Smoke;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

/**
 * The copper spigot sits in Functional Blocks straight after the cauldron, not at the end of the
 * tab.
 */
public final class CreativeTabPlacing implements FabricClientGameTest {
	private static final String MOD_ID = "copper-spigot-justfatlard";

	@Override
	public void runTest(ClientGameTestContext context) {
		Smoke.run(context, MOD_ID, session -> {
			CreativePlacing.check(session, MOD_ID)
				.after(CreativeModeTabs.FUNCTIONAL_BLOCKS, Items.CAULDRON, Main.COPPER_SPIGOT_ITEM)
				.verify();
		});
		System.out.println("[copper-spigot test] PASSED CreativeTabPlacing");
	}
}
