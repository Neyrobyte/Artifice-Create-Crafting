package nrb.artifice_create_crafting.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.fan.processing.AllFanProcessingTypes;
import com.simibubi.create.content.kinetics.fan.processing.HauntingRecipe;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipe;
import com.simibubi.create.foundation.recipe.RecipeApplier;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

@Mixin(AllFanProcessingTypes.HauntingType.class)
public abstract class HauntingTypeMixin {

    @Inject(method = "canProcess", at = @At("HEAD"), cancellable = true)
    private void checkSequencedAssembly(
            ItemStack stack,
            Level level,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (SequencedAssemblyRecipe.getRecipe(
                level,
                stack,
                AllRecipeTypes.HAUNTING.getType(),
                HauntingRecipe.class
        ).isPresent()) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "process", at = @At("HEAD"), cancellable = true)
    private void processSequencedAssembly(
            ItemStack stack,
            Level level,
            CallbackInfoReturnable<List<ItemStack>> cir
    ) {
        SequencedAssemblyRecipe.getRecipe(
                level,
                stack,
                AllRecipeTypes.HAUNTING.getType(),
                HauntingRecipe.class
        ).ifPresent(recipe ->
                cir.setReturnValue(
                        RecipeApplier.applyRecipeOn(level, stack, recipe.value(), true)
                )
        );
    }
}
