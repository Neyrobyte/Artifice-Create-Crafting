package nrb.artifice_create_crafting.datagen.recipes;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;

import com.simibubi.create.foundation.data.recipe.CommonMetal;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;

@SuppressWarnings("unused")
public final class MixingRecipesDataGen extends MixingRecipeGen {
    public MixingRecipesDataGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArtificeCreateCrafting.MODID);
    }

    GeneratedRecipe BLACKPOWDER = create(
            IronsArtificeItems.BLACKPOWDER.getId().getPath(), b -> b
                    .require(Tags.Items.GUNPOWDERS)
                    .require(Items.CHARCOAL)
                    .output(IronsArtificeItems.BLACKPOWDER, 2)
    );

    GeneratedRecipe OVERCHARGED_POWDER = create(
            IronsArtificeItems.OVERCHARGED_POWDER.getId().getPath(), b -> {
                repeat(b, Items.REDSTONE_BLOCK, 2, b::require);
                repeat(b, IronsArtificeItems.BLACKPOWDER, 14, b::require);
                repeat(b, Items.BLAZE_POWDER, 8, b::require);
                repeat(b, AllItems.CINDER_FLOUR, 4, b::require);
                return b.output(IronsArtificeItems.OVERCHARGED_POWDER, 1);
            }
    );

    GeneratedRecipe ANTIGRAVITY_MODIFIER = create(
            IronsArtificeItems.ANTIGRAVITY_MODIFIER.getId().getPath(), b -> {
                repeat(b, IronsArtificeItems.BLACKPOWDER, 4, b::require);
                repeat(b, Items.ENDER_PEARL, 6, b::require);
                repeat(b, Items.PHANTOM_MEMBRANE, 4, b::require);
                return b.output(IronsArtificeItems.ANTIGRAVITY_MODIFIER, 1);
            }
    );

    GeneratedRecipe SEEKING_POWDER = create(
            IronsArtificeItems.SEEKING_POWDER.getId().getPath(), b -> {
                repeat(b, IronsArtificeItems.BLACKPOWDER, 4, b::require);
                repeat(b, Items.AMETHYST_CLUSTER, 6, b::require);
                repeat(b, Items.GHAST_TEAR, 4, b::require);
                return b.output(IronsArtificeItems.SEEKING_POWDER, 1);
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
}
