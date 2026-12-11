package nrb.artifice_create_crafting.datagen.recipes;

import com.simibubi.create.foundation.data.recipe.CommonMetal;
import io.redspace.irons_artifice.IronsArtifice;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.FalseCondition;
import net.neoforged.neoforge.registries.DeferredItem;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import org.jetbrains.annotations.NotNull;

import static nrb.artifice_create_crafting.datagen.recipes.Utils.getItemName;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class CraftingRecipesDataGen extends RecipeProvider {
    public CraftingRecipesDataGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    String[] defaultRecipes = {
            "antigravity_powder_modifier",
            "arquebus",
            "bayonet_attachment_modifier",
            "blackpowder",
            "blackpowder_charge_modifier",
            "blackpowder_from_charcoal",
            "blackpowder_from_gunpowder",
            "blackpowder_revolver",
            "bloodletting_tip_modifier",
            "blunderbuss",
            "breaching_shell_modifier",
            "buffer_spring_modifier",
            "bullet_box",
            "bullet_from_copper",
            "bullet_from_iron",
            "chain_shot_modifier",
            "clockwork_components",
            "clockwork_rifle",
            "enchanted_bullet_modifier",
            "flintlock",
            "frozen_jacket_modifier",
            "gas_vent_modifier",
            "gun_oil_modifier",
            "hair_trigger_modifier",
            "hook_shot_modifier",
            "incendiary_tip_modifier",
            "lead_core_modifier",
            "mechanical_accelerator_modifier",
            "mechanical_components",
            "mechanical_repeater_modifier",
            "musket",
            "overcharged_powder_modifier",
            "scattershot_modifier",
            "scope_attachment_modifier",
            "seeking_powder_modifier",
            "simple_mechanical_components",
            "singularity_charge_modifier",
            "six_shooter",
            "soulfire_coin_modifier",
            "spiral_tip_modifier",
            "steel_core_modifier",
            "suppressor_attachment_modifier",
            "trick_bullet_modifier",
//            "cowboy_hat",         // dont override this recipes
//            "tricorne",
            "venom_capsule_modifier",
            "voltaic_core_modifier",
            "wind_chamber_modifier"
    };
    ShapelessRecipe placeholder = new ShapelessRecipe(
            "",
            CraftingBookCategory.MISC,
            new ItemStack(Items.DIRT),
            NonNullList.of(Ingredient.of(Items.DIRT))
    );

    @Override
    protected void buildRecipes(@NotNull RecipeOutput output) {

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, IronsArtificeItems.BLACKPOWDER.get())
                .requires(Tags.Items.GUNPOWDERS)
                .requires(Items.CHARCOAL)
                .requires(Items.REDSTONE)
                .unlockedBy("has_gunpowder", has(Items.GUNPOWDER))
                .save(output, recipeId(IronsArtificeItems.BLACKPOWDER).withSuffix("_manual_only"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, IronsArtificeItems.BULLET.get(), 1)
                .pattern("S")
                .pattern("C")
                .define('S', CommonMetal.COPPER.plates)
                .define('C', IronsArtificeItems.BLACKPOWDER)
                .unlockedBy("has_precursor", has(IronsArtificeItems.BLACKPOWDER))
                .save(output, recipeId(IronsArtificeItems.BLACKPOWDER, "from_copper"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, IronsArtificeItems.BULLET.get(), 2)
                .pattern("S")
                .pattern("C")
                .define('S', Ingredient.fromValues(Stream.of(
                        new Ingredient.TagValue(CommonMetal.IRON.plates),
                        new Ingredient.TagValue(CommonMetal.ZINC.plates))))
                .define('C', IronsArtificeItems.BLACKPOWDER)
                .unlockedBy("has_precursor", has(IronsArtificeItems.BLACKPOWDER))
                .save(output, recipeId(IronsArtificeItems.BLACKPOWDER, "from_iron_or_zinc"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, IronsArtificeItems.BULLET.get(), 4)
                .pattern("S")
                .pattern("C")
                .define('S', CommonMetal.BRASS.plates)
                .define('C', IronsArtificeItems.BLACKPOWDER)
                .unlockedBy("has_precursor", has(IronsArtificeItems.BLACKPOWDER))
                .save(output, recipeId(IronsArtificeItems.BLACKPOWDER, "from_brass"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, IronsArtificeItems.SCOPE_ATTACHMENT_MODIFIER.get())
                .pattern("S")
                .pattern("C")
                .pattern("P")
                .define('S', Items.SPYGLASS)
                .define('C', IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS)
                .define('P', CommonMetal.COPPER.plates)
                .unlockedBy("has_precursor", has(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS))
                .save(output, recipeId(IronsArtificeItems.SCOPE_ATTACHMENT_MODIFIER));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, IronsArtificeItems.BAYONET_ATTACHMENT_MODIFIER.get())
                .pattern("S")
                .pattern("C")
                .pattern("P")
                .define('S', Items.IRON_SWORD)
                .define('C', IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS)
                .define('P', CommonMetal.COPPER.plates)
                .unlockedBy("has_precursor", has(IronsArtificeItems.SIMPLE_MECHANICAL_COMPONENTS))
                .save(output, recipeId(IronsArtificeItems.BAYONET_ATTACHMENT_MODIFIER));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, IronsArtificeItems.SUPRESSOR_ATTACHMENT_MODIFIER.get())
                .pattern("GGG")
                .pattern(" CP")
                .define('G', CommonMetal.GOLD.plates)
                .define('C', IronsArtificeItems.CLOCKWORK_COMPONENTS)
                .define('P', CommonMetal.COPPER.plates)
                .unlockedBy("has_precursor", has(IronsArtificeItems.CLOCKWORK_COMPONENTS))
                .save(output, recipeId(IronsArtificeItems.SUPRESSOR_ATTACHMENT_MODIFIER));

        // Delete all default recipes!
        // WARN: This a kludge. Placeholder recipe used to disable all default recipes (see placeholder field)
        for (String name : defaultRecipes) {
            output.withConditions(FalseCondition.INSTANCE).accept(
                    ResourceLocation.fromNamespaceAndPath(IronsArtifice.MODID, name),
                    placeholder,
                    null
            );
        }
    }

    private static ResourceLocation recipeId(DeferredItem<? extends Item> item) {
        return ResourceLocation.fromNamespaceAndPath(
                ArtificeCreateCrafting.MODID, getItemName(item)
        );
    }

    private static ResourceLocation recipeId(DeferredItem<? extends Item> item, String suffix) {
        return ResourceLocation.fromNamespaceAndPath(
                ArtificeCreateCrafting.MODID, getItemName(item) + "_" + suffix
        );
    }
}
