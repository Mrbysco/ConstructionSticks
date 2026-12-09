package mrbysco.constructionstick.data;

import mrbysco.constructionstick.data.client.LanguageGenerator;
import mrbysco.constructionstick.data.client.ModelGenerator;
import mrbysco.constructionstick.data.server.AdvancementGenerator;
import mrbysco.constructionstick.data.server.BlockTagsGenerator;
import mrbysco.constructionstick.data.server.ItemTagsGenerator;
import mrbysco.constructionstick.data.server.RecipeGenerator;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class ModData {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(RecipeGenerator::new);
		event.advancement(AdvancementGenerator::new);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(BlockTagsGenerator::new);
		event.createProvider(ItemTagsGenerator::new);

		event.createProvider(LanguageGenerator::new);
		event.createProvider(ModelGenerator::new);
	}
}
