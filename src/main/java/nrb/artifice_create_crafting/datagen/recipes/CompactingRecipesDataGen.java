package nrb.artifice_create_crafting.datagen.recipes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.CompactingRecipeGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;

import java.util.Arrays;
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
                repeat(b, Ingredient.of(Tags.Items.STRINGS), 1, b::require);
                repeat(b, ItemTags.LOGS, 3, b::require);
                repeat(b, CommonMetal.IRON.plates, 12, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 6, b::require);
                return b.output(IronsArtificeItems.MUSKET, 1);
            }
    );

    GeneratedRecipe BLUNDERBUSS = create(
            IronsArtificeItems.BLUNDERBUSS.getId().getPath(), b -> {
                repeat(b, IronsArtificeItems.MECHANICAL_COMPONENTS, 3, b::require);
                repeat(b, Items.FLINT, 2, b::require);
                repeat(b, ItemTags.LOGS, 5, b::require);
                repeat(b, CommonMetal.IRON.plates, 16, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 8, b::require);
                return b.output(IronsArtificeItems.BLUNDERBUSS, 1);
            }
    );

    GeneratedRecipe INCENDIARY_TIP_MODIFIER = create(
            IronsArtificeItems.INCENDIARY_TIP_MODIFIER.getId().getPath(), b -> {
                repeat(b, Items.BLAZE_POWDER, 5, b::require);
                repeat(b, AllItems.STURDY_SHEET, 3, b::require);
                repeat(b, Tags.Items.INGOTS_IRON, 5, b::require);
                return b.output(IronsArtificeItems.INCENDIARY_TIP_MODIFIER, 1);
            }
    );

    GeneratedRecipe CHAIN_LIGHTNING = create(
            IronsArtificeItems.CHAIN_LIGHTNING.getId().getPath(), b -> {
                repeat(b, Items.LIGHTNING_ROD, 3, b::require);
                repeat(b, CommonMetal.COPPER.plates, 6, b::require);
                repeat(b, Items.REDSTONE, 5, b::require);
                return b.output(IronsArtificeItems.CHAIN_LIGHTNING, 1);
            }
    );

    GeneratedRecipe FROZEN_JACKET = create(
            IronsArtificeItems.FROZEN_JACKET.getId().getPath(), b -> {
                repeat(b, Items.BLUE_ICE, 8, b::require);
                repeat(b, CommonMetal.IRON.plates, 6, b::require);
                repeat(b, CommonMetal.IRON.nuggets, 12, b::require);
                return b.output(IronsArtificeItems.FROZEN_JACKET, 1);
            }
    );

    GeneratedRecipe SPIRAL_TIP_MODIFIER = create(
            IronsArtificeItems.SPIRAL_TIP_MODIFIER.getId().getPath(), b -> {
                repeat(b, Items.NAUTILUS_SHELL, 4, b::require);
                repeat(b, CommonMetal.ZINC.ingots, 6, b::require);
                repeat(b, Items.PRISMARINE_SHARD, 3, b::require);
                return b.output(IronsArtificeItems.SPIRAL_TIP_MODIFIER, 1);
            }
    );

    GeneratedRecipe BLACKPOWDER_CHARGE = create(
            IronsArtificeItems.BLACKPOWDER_CHARGE.getId().getPath(), b -> {
                repeat(b, IronsArtificeItems.BLACKPOWDER, 7, b::require);
                repeat(b, Tags.Items.LEATHERS, 5, b::require);
                repeat(b, Tags.Items.STRINGS, 2, b::require);
                return b.output(IronsArtificeItems.BLACKPOWDER_CHARGE, 1);
            }
    );

    GeneratedRecipe CHAIN_SHOT = create(
            IronsArtificeItems.CHAIN_SHOT.getId().getPath(), b -> {
                repeat(b, Items.CHAIN, 5, b::require);
                repeat(b, AllItems.STURDY_SHEET, 6, b::require);
                repeat(b, CommonMetal.IRON.ingots, 4, b::require);
                return b.output(IronsArtificeItems.CHAIN_SHOT, 1);
            }
    );

    GeneratedRecipe HOOK_SHOT_MODIFIER = create(
            IronsArtificeItems.HOOK_SHOT_MODIFIER.getId().getPath(), b -> {
                repeat(b, Items.CHAIN, 18, b::require);
                repeat(b, AllItems.STURDY_SHEET, 2, b::require);
                repeat(b, CommonMetal.IRON.ingots, 3, b::require);
                return b.output(IronsArtificeItems.HOOK_SHOT_MODIFIER, 1);
            }
    );

    GeneratedRecipe ENCHANTED_BULLET_MODIFIER = create(
            IronsArtificeItems.ENCHANTED_BULLET_MODIFIER.getId().getPath(), b -> {
                repeat(b, Items.LAPIS_LAZULI, 6, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                repeat(b, CommonMetal.IRON.plates, 2, b::require);
                repeat(b, AllItems.EXP_NUGGET, 3, b::require);
                return b.output(IronsArtificeItems.ENCHANTED_BULLET_MODIFIER, 1);
            }
    );

    GeneratedRecipe TRICK_BULLET_MODIFIER = create(
            IronsArtificeItems.TRICK_BULLET_MODIFIER.getId().getPath(), b -> {
                repeat(b, CommonMetal.GOLD.ingots, 8, b::require);
                repeat(b, CommonMetal.GOLD.plates, 4, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                repeat(b, Items.SLIME_BALL, 3, b::require);
                return b.output(IronsArtificeItems.TRICK_BULLET_MODIFIER, 1);
            }
    );

    GeneratedRecipe STEEL_CORE = create(
            IronsArtificeItems.STEEL_CORE.getId().getPath(), b -> {
                repeat(b, CommonMetal.IRON.ingots, 8, b::require);
                repeat(b, CommonMetal.IRON.plates, 2, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                return b.output(IronsArtificeItems.STEEL_CORE, 1);
            }
    );

    GeneratedRecipe LEAD_CORE = create(
            IronsArtificeItems.LEAD_CORE.getId().getPath(), b -> {
                repeat(b, CommonMetal.IRON.ingots, 8, b::require);
                repeat(b, AllItems.STURDY_SHEET, 2, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                return b.output(IronsArtificeItems.LEAD_CORE, 1);
            }
    );

    GeneratedRecipe BLOODLETTING_TIP_MODIFIER = create(
            IronsArtificeItems.BLOODLETTING_TIP_MODIFIER.getId().getPath(), b -> {
                repeat(b, Items.GHAST_TEAR, 3, b::require);
                repeat(b, AllItems.ROSE_QUARTZ, 4, b::require);
                repeat(b, Items.DIAMOND, 3, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                return b.output(IronsArtificeItems.BLOODLETTING_TIP_MODIFIER, 1);
            }
    );

    GeneratedRecipe MECHANICAL_REPEATER = create(
            IronsArtificeItems.MECHANICAL_REPEATER.getId().getPath(), b -> {
                repeat(b, CommonMetal.GOLD.plates, 6, b::require);
                repeat(b, IronsArtificeItems.CLOCKWORK_COMPONENTS, 1, b::require);
                repeat(b, Items.CHAIN, 2, b::require);
                return b.output(IronsArtificeItems.MECHANICAL_REPEATER, 1);
            }
    );

    GeneratedRecipe MECHANICAL_ACCELERATOR_MODIFIER = create(
            IronsArtificeItems.MECHANICAL_ACCELERATOR_MODIFIER.getId().getPath(), b -> {
                repeat(b, CommonMetal.COPPER.plates, 6, b::require);
                repeat(b, IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 1, b::require);
                repeat(b, Items.CHAIN, 2, b::require);
                return b.output(IronsArtificeItems.MECHANICAL_ACCELERATOR_MODIFIER, 1);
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
