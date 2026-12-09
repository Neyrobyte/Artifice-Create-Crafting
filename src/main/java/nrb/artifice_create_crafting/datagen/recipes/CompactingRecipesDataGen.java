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
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;

import static nrb.artifice_create_crafting.datagen.recipes.Utils.repeat;
import static nrb.artifice_create_crafting.datagen.recipes.Utils.getItemName;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("unused")
public final class CompactingRecipesDataGen extends CompactingRecipeGen {
    public CompactingRecipesDataGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArtificeCreateCrafting.MODID);
    }

    GeneratedRecipe SIMPLE_MECHANICAL_COMPONENT = create(
            getItemName(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS), b -> {
                repeat(b, CommonMetal.COPPER.plates, 8, b::require);
                repeat(b, AllBlocks.COGWHEEL, 4, b::require);
                repeat(b, AllBlocks.LARGE_COGWHEEL, 2, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 3, b::require);
                return b.output(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 1);
            }
    );

    GeneratedRecipe FLINTLOCK = create(
            getItemName(IronsArtificeItems.FLINTLOCK_PISTOL), b -> {
                repeat(b, Items.FLINT, 1, b::require);
                repeat(b, ItemTags.LOGS, 1, b::require);
                repeat(b, AllBlocks.COGWHEEL, 1, b::require);
                repeat(b, CommonMetal.IRON.plates, 5, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 4, b::require);
                return b.output(IronsArtificeItems.FLINTLOCK_PISTOL, 1);
            }
    );

    GeneratedRecipe MUSKET = create(
            getItemName(IronsArtificeItems.MUSKET), b -> {
                repeat(b, IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 3, b::require);
                repeat(b, Ingredient.of(Tags.Items.STRINGS), 1, b::require);
                repeat(b, ItemTags.LOGS, 3, b::require);
                repeat(b, CommonMetal.IRON.plates, 12, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 6, b::require);
                return b.output(IronsArtificeItems.MUSKET, 1);
            }
    );

    GeneratedRecipe BLUNDERBUSS = create(
            getItemName(IronsArtificeItems.BLUNDERBUSS), b -> {
                repeat(b, IronsArtificeItems.MECHANICAL_COMPONENTS, 3, b::require);
                repeat(b, Items.FLINT, 2, b::require);
                repeat(b, ItemTags.LOGS, 5, b::require);
                repeat(b, CommonMetal.IRON.plates, 16, b::require);
                repeat(b, AllItems.ANDESITE_ALLOY, 8, b::require);
                return b.output(IronsArtificeItems.BLUNDERBUSS, 1);
            }
    );

    GeneratedRecipe INCENDIARY_TIP_MODIFIER = create(
            getItemName(IronsArtificeItems.INCENDIARY_TIP_MODIFIER), b -> {
                repeat(b, Items.BLAZE_POWDER, 5, b::require);
                repeat(b, AllItems.STURDY_SHEET, 3, b::require);
                repeat(b, Tags.Items.INGOTS_IRON, 5, b::require);
                return b.output(IronsArtificeItems.INCENDIARY_TIP_MODIFIER, 1);
            }
    );

    GeneratedRecipe CHAIN_LIGHTNING = create(
            getItemName(IronsArtificeItems.CHAIN_LIGHTNING), b -> {
                repeat(b, Items.LIGHTNING_ROD, 3, b::require);
                repeat(b, CommonMetal.COPPER.plates, 6, b::require);
                repeat(b, Items.REDSTONE, 5, b::require);
                return b.output(IronsArtificeItems.CHAIN_LIGHTNING, 1);
            }
    );

    GeneratedRecipe FROZEN_JACKET = create(
            getItemName(IronsArtificeItems.FROZEN_JACKET), b -> {
                repeat(b, Items.BLUE_ICE, 5, b::require);
                repeat(b, CommonMetal.IRON.plates, 6, b::require);
                repeat(b, CommonMetal.IRON.nuggets, 12, b::require);
                return b.output(IronsArtificeItems.FROZEN_JACKET, 1);
            }
    );

    GeneratedRecipe SPIRAL_TIP_MODIFIER = create(
            getItemName(IronsArtificeItems.SPIRAL_TIP_MODIFIER), b -> {
                repeat(b, Items.NAUTILUS_SHELL, 2, b::require);
                repeat(b, CommonMetal.ZINC.ingots, 6, b::require);
                repeat(b, Items.PRISMARINE_SHARD, 3, b::require);
                return b.output(IronsArtificeItems.SPIRAL_TIP_MODIFIER, 1);
            }
    );

    GeneratedRecipe BLACKPOWDER_CHARGE = create(
            getItemName(IronsArtificeItems.BLACKPOWDER_CHARGE), b -> {
                repeat(b, IronsArtificeItems.BLACKPOWDER, 7, b::require);
                repeat(b, Tags.Items.LEATHERS, 5, b::require);
                repeat(b, Items.BLAZE_POWDER, 2, b::require);
                return b.output(IronsArtificeItems.BLACKPOWDER_CHARGE, 1);
            }
    );

    GeneratedRecipe CHAIN_SHOT = create(
            getItemName(IronsArtificeItems.CHAIN_SHOT), b -> {
                repeat(b, Items.CHAIN, 5, b::require);
                repeat(b, AllItems.STURDY_SHEET, 2, b::require);
                repeat(b, CommonMetal.IRON.ingots, 4, b::require);
                return b.output(IronsArtificeItems.CHAIN_SHOT, 1);
            }
    );

    GeneratedRecipe HOOK_SHOT_MODIFIER = create(
            getItemName(IronsArtificeItems.HOOK_SHOT_MODIFIER), b -> {
                repeat(b, Items.CHAIN, 18, b::require);
                repeat(b, AllItems.STURDY_SHEET, 6, b::require);
                repeat(b, CommonMetal.IRON.ingots, 3, b::require);
                return b.output(IronsArtificeItems.HOOK_SHOT_MODIFIER, 1);
            }
    );

    GeneratedRecipe ENCHANTED_BULLET_MODIFIER = create(
            getItemName(IronsArtificeItems.ENCHANTED_BULLET_MODIFIER), b -> {
                repeat(b, Items.LAPIS_LAZULI, 8, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
//                repeat(b, CommonMetal.IRON.plates, 2, b::require);
                repeat(b, AllItems.EXP_NUGGET, 3, b::require);
                return b.output(IronsArtificeItems.ENCHANTED_BULLET_MODIFIER, 1);
            }
    );

    GeneratedRecipe TRICK_BULLET_MODIFIER = create(
            getItemName(IronsArtificeItems.TRICK_BULLET_MODIFIER), b -> {
                repeat(b, CommonMetal.GOLD.ingots, 8, b::require);
//                repeat(b, CommonMetal.GOLD.plates, 4, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                repeat(b, Items.SLIME_BALL, 3, b::require);
                return b.output(IronsArtificeItems.TRICK_BULLET_MODIFIER, 1);
            }
    );

    GeneratedRecipe STEEL_CORE = create(
            getItemName(IronsArtificeItems.STEEL_CORE), b -> {
                repeat(b, CommonMetal.IRON.ingots, 8, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                repeat(b, CommonMetal.IRON.plates, 2, b::require);
                return b.output(IronsArtificeItems.STEEL_CORE, 1);
            }
    );

    GeneratedRecipe LEAD_CORE = create(
            getItemName(IronsArtificeItems.LEAD_CORE), b -> {
                repeat(b, CommonMetal.IRON.ingots, 8, b::require);
                repeat(b, AllItems.STURDY_SHEET, 2, b::require);
                repeat(b, IronsArtificeItems.BULLET, 1, b::require);
                return b.output(IronsArtificeItems.LEAD_CORE, 1);
            }
    );

    GeneratedRecipe BLOODLETTING_TIP_MODIFIER = create(
            getItemName(IronsArtificeItems.BLOODLETTING_TIP_MODIFIER), b -> {
                repeat(b, Items.GHAST_TEAR, 3, b::require);
                repeat(b, AllItems.ROSE_QUARTZ, 4, b::require);
                repeat(b, Items.DIAMOND, 3, b::require);
                return b.output(IronsArtificeItems.BLOODLETTING_TIP_MODIFIER, 1);
            }
    );

    GeneratedRecipe MECHANICAL_REPEATER = create(
            getItemName(IronsArtificeItems.MECHANICAL_REPEATER), b -> {
                repeat(b, CommonMetal.GOLD.plates, 6, b::require);
                repeat(b, IronsArtificeItems.CLOCKWORK_COMPONENTS, 1, b::require);
                repeat(b, Items.CHAIN, 2, b::require);
                return b.output(IronsArtificeItems.MECHANICAL_REPEATER, 1);
            }
    );

    GeneratedRecipe MECHANICAL_ACCELERATOR_MODIFIER = create(
            getItemName(IronsArtificeItems.MECHANICAL_ACCELERATOR_MODIFIER), b -> {
                repeat(b, CommonMetal.COPPER.plates, 6, b::require);
                repeat(b, IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 1, b::require);
                repeat(b, Items.CHAIN, 2, b::require);
                return b.output(IronsArtificeItems.MECHANICAL_ACCELERATOR_MODIFIER, 1);
            }
    );
}
