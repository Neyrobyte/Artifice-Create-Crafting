package nrb.artifice_create_crafting.mixin;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import nrb.artifice_create_crafting.compat.jei.AssemblyHaunting;
import org.spongepowered.asm.mixin.Mixin;

import com.simibubi.create.content.kinetics.fan.processing.HauntingRecipe;
import com.simibubi.create.content.processing.sequenced.IAssemblyRecipe;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import com.simibubi.create.AllBlocks;

@Mixin(HauntingRecipe.class)
public abstract class HauntingRecipeMixin implements IAssemblyRecipe {

    @Override
    public Component getDescriptionForAssembly() {
        return Component.translatable(
                "recipe.artifice_create_crafting.assembly.haunting"
        );
    }

    @Override
    public void addRequiredMachines(Set<ItemLike> list) {
        list.add(AllBlocks.ENCASED_FAN.get());
    }

    @Override
    public void addAssemblyIngredients(List<Ingredient> list) {
        HauntingRecipe recipe = (HauntingRecipe) (Object) this;
        list.addAll(recipe.getIngredients());
    }

    @Override
    public Supplier<Supplier<SequencedAssemblySubCategory>> getJEISubCategory() {
        return () -> AssemblyHaunting::new;
    }
}
