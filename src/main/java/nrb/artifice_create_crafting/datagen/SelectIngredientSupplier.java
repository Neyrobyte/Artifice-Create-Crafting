package nrb.artifice_create_crafting.datagen;

import com.simibubi.create.AllItems;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.Item;
import net.neoforged.fml.ModList;

//It is planned!
public final class SelectIngredientSupplier {
    private static boolean TFMG_IS_INSTALLED;
    private static boolean CBC_IS_INSTALLED;

    /**
     * Класс-абстракция, методы возвращают компоненты в зависимости от установленных модов.
     * DataGen классам не нужно иметь дублирующиеся реализации. Просто вызов метода.
     */

    static {
        TFMG_IS_INSTALLED = ModList.get().isLoaded("tfmg");
        CBC_IS_INSTALLED = ModList.get().isLoaded("createbigcannons");
    }

    //
    //        if (ModList.get().isLoaded("tfmg")) {
    //            generator.addProvider(event.includeServer(), new TFMGRecipes(output, registries));
    //        }
    //
    //        if (ModList.get().isLoaded("createbigcannons")) {
    //            generator.addProvider(event.includeServer(), new CBCRecipes(output, registries)
    //            );
    //        }

    public static ItemEntry<Item> getIndustrialMechanism() { // or `ItemLike`
        if (TFMG_IS_INSTALLED) {
            return AllItems.PRECISION_MECHANISM;
        } else {
            return AllItems.PRECISION_MECHANISM;
        }
    }
}
