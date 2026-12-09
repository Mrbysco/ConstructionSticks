package mrbysco.constructionstick.client;

import mrbysco.constructionstick.ConstructionStick;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = ConstructionStick.MOD_ID, dist = Dist.CLIENT)
public class ConstructionStickClient {
	public ConstructionStickClient(IEventBus eventBus, ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		ClientHandler.ITEM_MODEL_PROPERTIES.register(eventBus);
	}
}
