package nrb.artifice_create_crafting.datagen.recipes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.CompactingRecipeGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

@SuppressWarnings("unused")
public final class CompactingRecipesDataGen extends CompactingRecipeGen {
    public CompactingRecipesDataGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArtificeCreateCrafting.MODID);
    }

    GeneratedRecipe SIMPLE_MECHANICAL_COMPONENT = create(
            IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS.getId().getPath(), b -> {
                repeat(b, CommonMetal.COPPER.plates, 8, b::require);
                repeat(b, AllBlocks.COGWHEEL, 4, b::require);
                repeat(b, AllBlocks.LARGE_COGWHEEL, 2, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 3, b::require);
                return b.output(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 1);
            }
    );

    GeneratedRecipe FLINTLOCK = create(
            IronsArtificeItems.FLINTLOCK_PISTOL.getId().getPath(), b -> {
                repeat(b, Items.FLINT, 1, b::require);
                repeat(b, ItemTags.LOGS, 1, b::require);
                repeat(b, AllBlocks.COGWHEEL, 1, b::require);
                repeat(b, CommonMetal.IRON.plates, 5, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 4, b::require);
                return b.output(IronsArtificeItems.FLINTLOCK_PISTOL, 1);
            }
    );

    GeneratedRecipe MUSKET = create(
            IronsArtificeItems.MUSKET.getId().getPath(), b -> {
                repeat(b, IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 3, b::require);
                repeat(b, Tags.Items.STRINGS, 1, b::require);
                repeat(b, ItemTags.LOGS, 3, b::require);
                repeat(b, CommonMetal.IRON.plates, 12, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 6, b::require);
                return b.output(IronsArtificeItems.MUSKET, 1);
            }
    );

    GeneratedRecipe BLUNDERBUSS = create(
            IronsArtificeItems.BLUNDERBUSS.getId().getPath(), b -> {
                repeat(b, IronsArtificeItems.MECHANICAL_COMPONENTS, 4, b::require);
                repeat(b, Items.FLINT, 2, b::require);
                repeat(b, ItemTags.LOGS, 5, b::require);
                repeat(b, CommonMetal.IRON.plates, 16, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 8, b::require);
                return b.output(IronsArtificeItems.BLUNDERBUSS, 1);
            }
    );

    /**
     * Применяет {@code requireFn} к {@code entry} ровно {@code times} раз и возвращает {@code builder}.
     *
     * <p>{@code requireFn} передаётся снаружи (обычно ссылка на метод, например {@code b::require}),
     * метод не зависит от конкретного строителя и его метода. Возврат {@code builder}
     * позволяет использовать вызов в цепочке.
     *
     * @param builder   строитель рецепта
     * @param entry     добавляемый элемент
     * @param times     сколько раз повторить добавление
     * @param requireFn действие над элементом (например, {@code b::require})
     * @return тот же {@code builder} для чейнинга
     */
    private static <B, T> B repeat(B builder, T entry, int times, Consumer<T> requireFn) {
        for (int i = 0; i < times; i++) {
            requireFn.accept(entry);
        }
        return builder;
    }

// Using default Create API
//    GeneratedRecipe TEMPLATE = create(
//            "templ", b -> b
//                    .require(CommonMetal.COPPER.plates)
//                    .require(CommonMetal.COPPER.plates)
//                    .require(AllBlocks.COGWHEEL)
//                    .require(AllItems.ANDESITE_ALLOY)
//                    .output(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 1));
}
