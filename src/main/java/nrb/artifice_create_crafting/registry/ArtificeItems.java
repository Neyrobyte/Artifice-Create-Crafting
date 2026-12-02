package nrb.artifice_create_crafting.registry;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.item.IncompleteItem;

public final class ArtificeItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ArtificeCreateCrafting.MODID);

    public static final DeferredItem<IncompleteItem> INCOMPLETE_SIMPLE_MECHANICAL_COMPONENTS = ITEMS.register(
            "incomplete_simple_mechanical_components",
            () -> new IncompleteItem(new Item.Properties())
    );
    public static final DeferredItem<IncompleteItem> INCOMPLETE_MECHANICAL_COMPONENTS = ITEMS.register(
            "incomplete_mechanical_components",
            () -> new IncompleteItem(new Item.Properties())
    );
    public static final DeferredItem<IncompleteItem> INCOMPLETE_CLOCKWORK_COMPONENTS = ITEMS.register(
            "incomplete_clockwork_components",
            () -> new IncompleteItem(new Item.Properties())
    );
    public static final DeferredItem<IncompleteItem> INCOMPLETE_BLACKPOWDER_REVOLVER = ITEMS.register(
            "incomplete_blackpowder_revolver",
            () -> new IncompleteItem(new Item.Properties())
    );
    public static final DeferredItem<Item> TEST_ITEM = ITEMS.registerSimpleItem("test_item");


    ArtificeItems() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
