package nrb.artifice_create_crafting.registry;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.item.IncompleteGunItem;
import nrb.artifice_create_crafting.item.IncompleteItem;

public final class ArtificeItems {
    private static final String SIX_SHOOTER_GUN = "six_shooter";
    private static final String ARQUEBUS_GUN = "arquebus";
    private static final String CLOCKWORK_RIFLE_GUN = "clockwork_rifle";
    private static final String PREFIX = "incomplete_";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ArtificeCreateCrafting.MODID);

    // Mechanical components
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

    // ===========
    // Guns

    public static final DeferredItem<IncompleteGunItem> INCOMPLETE_SIX_SHOOTER = ITEMS.register(
            "incomplete_six_shooter",
            () -> new IncompleteGunItem(new Item.Properties(),
                    SIX_SHOOTER_GUN,
                    PREFIX + SIX_SHOOTER_GUN)
    );

    public static final DeferredItem<IncompleteGunItem> INCOMPLETE_ARQUEBUS = ITEMS.register(
            "incomplete_arquebus",
            () -> new IncompleteGunItem(new Item.Properties(),
                    ARQUEBUS_GUN,
                    PREFIX + ARQUEBUS_GUN)
    );

    public static final DeferredItem<IncompleteGunItem> INCOMPLETE_CLOCKWORK_RIFLE = ITEMS.register(
            "incomplete_clockwork_rifle",
            () -> new IncompleteGunItem(new Item.Properties(),
                    CLOCKWORK_RIFLE_GUN,
                    PREFIX + CLOCKWORK_RIFLE_GUN)
    );

//    public static final DeferredItem<IncompleteGunItem> INCOMPLETE_BLACKPOWDER_REVOLVER = ITEMS.register(
//            "incomplete_blackpowder_revolver",
//            () -> new IncompleteGunItem(new Item.Properties(),
//                    TTTTT,
//                    PREFIX + TTRT)
//    );

    // ===========
    // Modifiers
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_VENOM_CAPSULE = ITEMS.register(
//            "incomplete_venom_capsule_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_SCATTERSHOT = ITEMS.register(
//            "incomplete_scattershot_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_BREACHING_SHELL = ITEMS.register(
//            "incomplete_breaching_shell_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_WIND_CHAMBER = ITEMS.register(
//            "incomplete_wind_chamber_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_SINGULARITY_CHARGE_MODIFIER = ITEMS.register(
//            "incomplete_singularity_charge_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_HAIR_TRIGGER = ITEMS.register(
//            "incomplete_hair_trigger_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_GAS_VENT = ITEMS.register(
//            "incomplete_gas_vent_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_GUN_OIL = ITEMS.register(
//            "incomplete_gun_oil_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_BUFFER_SPRING = ITEMS.register(
//            "incomplete_buffer_spring_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );
//
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_SOULFIRE_COIN = ITEMS.register(
//            "incomplete_soulfire_coin_modifier",
//            () -> new IncompleteItem(new Item.Properties())
//    );

    // ===========
    // Bullet box
//    public static final DeferredItem<IncompleteItem> INCOMPLETE_BULLET_BOX = ITEMS.register(
//            "incomplete_bullet_box",
//            () -> new IncompleteItem(new Item.Properties())
//    );

//    public static final DeferredItem<Item> TEST_ITEM = ITEMS.registerSimpleItem("test_item");

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
