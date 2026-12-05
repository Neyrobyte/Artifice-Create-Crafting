package nrb.artifice_create_crafting.datagen.recipes;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.fluids.potion.PotionFluidHandler;
import com.simibubi.create.content.fluids.transfer.FillingRecipe;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.api.data.recipe.SequencedAssemblyRecipeGen;
import com.simibubi.create.content.kinetics.saw.CuttingRecipe;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipeBuilder;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;
import java.util.function.UnaryOperator;

import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.fluids.crafting.CompoundFluidIngredient;
import net.neoforged.neoforge.fluids.crafting.DataComponentFluidIngredient;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.registry.ArtificeItems;

@SuppressWarnings("unused")
public final class SequencedAssemblyRecipesDataGen extends SequencedAssemblyRecipeGen {
    public SequencedAssemblyRecipesDataGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ArtificeCreateCrafting.MODID);
    }

    GeneratedRecipe SIMPLE_MECHANICAL_COMPONENT = create(
            IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS.getId().getPath(),
            b -> b
                    .require(CommonMetal.COPPER.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_SIMPLE_MECHANICAL_COMPONENTS)
                    .addOutput(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS, 90)
                    .addOutput(AllItems.COPPER_NUGGET, 7)
                    .addOutput(AllBlocks.MECHANICAL_PUMP, 3)
                    .loops(2)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.COPPER.plates))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.COPPER.plates))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllBlocks.COGWHEEL))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.ANDESITE_ALLOY))
                    .addStep(PressingRecipe::new, rb -> rb)
    );

    GeneratedRecipe MECHANICAL_COMPONENT = create(
            IronsArtificeItems.MECHANICAL_COMPONENTS.getId().getPath(),
            b -> b
                    .require(CommonMetal.IRON.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_MECHANICAL_COMPONENTS)
                    .addOutput(IronsArtificeItems.MECHANICAL_COMPONENTS, 70)
                    .addOutput(Items.IRON_NUGGET, 20)
                    .addOutput(Blocks.IRON_BARS, 5)
                    .addOutput(Items.IRON_TRAPDOOR, 5)
                    .loops(2)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.IRON.plates))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.CHAIN))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.REDSTONE))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllBlocks.COGWHEEL))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS))
                    .addStep(PressingRecipe::new, rb -> rb)
    );

    GeneratedRecipe CLOCKWORK_COMPONENT = create(
            IronsArtificeItems.CLOCKWORK_COMPONENTS.getId().getPath(),
            b -> b
                    .require(CommonMetal.GOLD.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_CLOCKWORK_COMPONENTS)
                    .addOutput(IronsArtificeItems.CLOCKWORK_COMPONENTS, 50)
                    .addOutput(Items.GOLD_NUGGET, 25)
                    .addOutput(AllItems.GOLDEN_SHEET, 20)
                    .addOutput(AllBlocks.DESK_BELL, 5)
                    .loops(2)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.GOLD.plates))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.DIAMOND))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.REDSTONE))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllBlocks.LARGE_COGWHEEL))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.MECHANICAL_COMPONENTS))
                    .addStep(PressingRecipe::new, rb -> rb)
    );

    GeneratedRecipe SIX_SHOOTER = create(
            IronsArtificeItems.SIX_SHOOTER.getId().getPath(),
            b -> b
                    .require(AllItems.PRECISION_MECHANISM)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.SIX_SHOOTER, 90)
                    .addOutput(AllItems.ZINC_INGOT, 10)
                    .loops(3)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Ingredient.of(ItemTags.LOGS)))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.STURDY_SHEET))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.MECHANICAL_COMPONENTS))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.ANDESITE_ALLOY))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.ZINC_INGOT))
                    .addStep(CuttingRecipe::new, rb -> rb)
    );

    GeneratedRecipe ARQUEBUS = create(
            IronsArtificeItems.ARQUEBUS.getId().getPath(),
            b -> b
                    .require(AllItems.PRECISION_MECHANISM)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.ARQUEBUS, 80)
                    .addOutput(AllItems.IRON_SHEET, 15)
                    .addOutput(AllItems.ANDESITE_ALLOY, 5)
                    .loops(4)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Ingredient.of(ItemTags.LOGS)))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.NETHERITE_SCRAP))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.CLOCKWORK_COMPONENTS))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.ANDESITE_ALLOY))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.IRON.plates))
                    .addStep(CuttingRecipe::new, rb -> rb)
    );

    GeneratedRecipe CLOCKWORK_RIFLE = create(
            IronsArtificeItems.CLOCKWORK_RIFLE.getId().getPath(),
            b -> b
                    .require(AllItems.PRECISION_MECHANISM)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.CLOCKWORK_RIFLE, 70)
                    .addOutput(AllItems.GOLDEN_SHEET, 20)
                    .addOutput(Items.NETHERITE_SCRAP, 10)
                    .loops(5)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Ingredient.of(ItemTags.LOGS)))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.NETHERITE_SCRAP))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.CLOCKWORK_COMPONENTS))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.BRASS_INGOT))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.GOLD.plates))
                    .addStep(CuttingRecipe::new, rb -> rb)
    );

    GeneratedRecipe VENOM_CAPSULE = create(
            IronsArtificeItems.VENOM_CAPSULE.getId().getPath(),
            b -> b
                    .require(CommonMetal.BRASS.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.VENOM_CAPSULE, 100)
                    .loops(1)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.GLASS_BOTTLE))
//                    .addStep(DeployerApplicationRecipe::new, rb -> rb
//                            .require(CommonMetal.BRASS.nuggets))
                    .addStep(FillingRecipe::new, rb -> rb
                            .require(
                                    new SizedFluidIngredient(CompoundFluidIngredient.of(
                                            PotionFluidHandler.potionIngredient(Potions.POISON, 250).ingredient(),
                                            PotionFluidHandler.potionIngredient(Potions.LONG_POISON, 250).ingredient(),
                                            PotionFluidHandler.potionIngredient(Potions.STRONG_POISON, 250).ingredient()
                                    ), 1)))
    );

    GeneratedRecipe SCATTERSHOT = create(
            IronsArtificeItems.SCATTERSHOT.getId().getPath(),
            b -> b
                    .require(CommonMetal.GOLD.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.SCATTERSHOT, 100)
                    .loops(8)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.CARDBOARD))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.BULLET))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.IRON.nuggets))

    );

    GeneratedRecipe BREACHING_SHELLSCATTERSHOT = create(
            IronsArtificeItems.BREACHING_SHELL.getId().getPath(),
            b -> b
                    .require(CommonMetal.GOLD.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.BREACHING_SHELL, 100)
                    .loops(12)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.STURDY_SHEET))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.FLINT))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.POWDERED_OBSIDIAN))

    );

    GeneratedRecipe WIND_CHAMBER = create(
            IronsArtificeItems.WIND_CHAMBER.getId().getPath(),
            b -> b
                    .require(CommonMetal.COPPER.plates)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.WIND_CHAMBER, 100)
                    .loops(6)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.PAPER))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Items.WIND_CHARGE))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Tags.Items.STRINGS))

    );

// TODO: probably delete
/*
    GeneratedRecipe BLACKPOWDER_REVOLVER = create(
            "blackpowder_revolver_compacting",
            b -> b
                    .require(AllItems.PRECISION_MECHANISM)
                    .transitionTo(ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER)
                    .addOutput(IronsArtificeItems.BLACKPOWDER_REVOLVER, 80)
                    .addOutput(AllItems.IRON_SHEET, 10)
                    .addOutput(Blocks.IRON_BARS, 10)
                    .loops(3)
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(Ingredient.of(ItemTags.LOGS)))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.STURDY_SHEET))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(IronsArtificeItems.MECHANICAL_COMPONENTS))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(AllItems.ANDESITE_ALLOY))
                    .addStep(DeployerApplicationRecipe::new, rb -> rb
                            .require(CommonMetal.BRASS.plates))
                    .addStep(CuttingRecipe::new, rb -> rb)
    );
*/

//    TODO: TFMG compatibility
//    GeneratedRecipe MECHANICAL_COMPONENT_TFMG = createConditional(
//            "mechanical_component_tfmg",
//            b -> b
//            // Recipe with ingredients TFMG
//
//            ,
//            new ModLoadedCondition("tfmg")
//    );
//
//    GeneratedRecipe MECHANICAL_COMPONENT_VANILLA = createConditional(
//            "mechanical_component_vanilla",
//            b -> b
//            // Recipe with vanilla ingredients
//            ,
//            new NotCondition(new ModLoadedCondition("tfmg"))
//    );


    private GeneratedRecipe createConditional(
            String name,
            UnaryOperator<SequencedAssemblyRecipeBuilder> transform,
            ICondition... conditions
    ) {
        GeneratedRecipe recipe = output ->
                transform.apply(new SequencedAssemblyRecipeBuilder(asResource(name)))
                        .build(output.withConditions(conditions));

        return register(recipe);
    }
}
