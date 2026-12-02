package nrb.artifice_create_crafting.datagen.recipes;

import java.util.concurrent.CompletableFuture;

import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MechanicalCraftingRecipeGen;

import com.simibubi.create.foundation.data.recipe.CommonMetal;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.crafting.Ingredient;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;

@SuppressWarnings("unused")
public final class MechanicalCraftingRecipesDataGen extends MechanicalCraftingRecipeGen {
    public MechanicalCraftingRecipesDataGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArtificeCreateCrafting.MODID);
    }

    GeneratedRecipe BLUNDERBUSS = create(IronsArtificeItems.BLUNDERBUSS::get).returns(1)
            .recipe(b -> b
                    .key('I', Ingredient.of(CommonMetal.IRON.plates))
                    .key('M', IronsArtificeItems.MECHANICAL_COMPONENTS)
                    .key('S', AllItems.STURDY_SHEET)
                    .key('L', Ingredient.of(ItemTags.LOGS))
                    .key('A', AllItems.ANDESITE_ALLOY)
                    .patternLine("  MIII")
                    .patternLine("LLLSA ")
                    .patternLine("L     ")
                    .disallowMirrored()
            );

    GeneratedRecipe BLACKPOWDER_REVOLVER = create(IronsArtificeItems.BLACKPOWDER_REVOLVER::get).returns(1)
            .recipe(b -> b
                    .key('B', Ingredient.of(AllItems.BRASS_INGOT))
                    .key('M', IronsArtificeItems.MECHANICAL_COMPONENTS)
                    .key('S', AllItems.STURDY_SHEET)
                    .key('L', Ingredient.of(ItemTags.LOGS))
                    .key('A', AllItems.ANDESITE_ALLOY)
                    .key('P', AllItems.PRECISION_MECHANISM)
                    .patternLine("PMSSS")
                    .patternLine("LAB  ")
                    .patternLine("L    ")
                    .disallowMirrored()
            );

    GeneratedRecipe SIX_SHOOTER = create(IronsArtificeItems.SIX_SHOOTER::get).returns(1)
            .recipe(b -> b
                    .key('B', Ingredient.of(AllItems.ZINC_INGOT))
                    .key('M', IronsArtificeItems.MECHANICAL_COMPONENTS)
                    .key('S', AllItems.STURDY_SHEET)
                    .key('L', Ingredient.of(ItemTags.LOGS))
                    .key('A', AllItems.ANDESITE_ALLOY)
                    .key('P', AllItems.PRECISION_MECHANISM)
                    .patternLine("PMSSS")
                    .patternLine("LAB  ")
                    .patternLine("L    ")
                    .disallowMirrored()
            );
}
