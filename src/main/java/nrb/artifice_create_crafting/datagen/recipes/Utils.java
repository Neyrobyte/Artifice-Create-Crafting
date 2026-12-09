package nrb.artifice_create_crafting.datagen.recipes;

import net.minecraft.references.Items;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import nrb.artifice_create_crafting.registry.ArtificeItems;

import java.util.function.Consumer;

public class Utils {

    /**
     * Applies {@code requireFn} to {@code entry} exactly {@code times} times and returns {@code builder}.
     *
     * <p>{@code requireFn} is passed in from outside (usually a method reference, e.g. {@code b::require}),
     * the method does not depend on a specific builder or its method. Returning {@code builder}
     * allows the call to be used in a chain.
     *
     * @param builder   the recipe builder
     * @param entry     the element to add
     * @param times     how many times to repeat the addition
     * @param requireFn the action to perform on the element (e.g. {@code b::require})
     * @return the same {@code builder} for chaining
     */
    public static <B, T> B repeat(B builder, T entry, int times, Consumer<T> requireFn) {
        for (int i = 0; i < times; i++) {
            requireFn.accept(entry);
        }
        return builder;
    }

    public static String getItemName(DeferredItem<? extends Item> item) {
        return item.getId().getPath();
    }
}
