package sebi21r.stooff;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sebi21r.stooff.item.ModItems;

public class Stooff implements ModInitializer {
	public static final String MOD_ID = "stooff";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
	}
}