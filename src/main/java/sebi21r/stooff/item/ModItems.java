package sebi21r.stooff.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import sebi21r.stooff.Stooff;

public class ModItems {

    public static final Item IRON_ROD = registerItem("iron_rod", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Stooff.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Stooff.LOGGER.info("Registering Mod Items for " + Stooff.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(IRON_ROD);
        });
    }
}
