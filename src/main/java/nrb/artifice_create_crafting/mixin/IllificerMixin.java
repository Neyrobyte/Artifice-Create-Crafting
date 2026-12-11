package nrb.artifice_create_crafting.mixin;

import io.redspace.irons_artifice.entity.Illificer;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Collection;

@Mixin(Illificer.class)
public abstract class IllificerMixin {
    @Redirect(
            method = "dropLoadoutModifier(Lnet/neoforged/neoforge/event/entity/living/LivingDropsEvent;)V",
            at = @At(value = "INVOKE", target = "Ljava/util/Collection;add(Ljava/lang/Object;)Z"),
            require = 1
    )
    private static boolean modifyModifierDrop(Collection<ItemEntity> drops, Object entity) {
        ItemEntity itemEntity = (ItemEntity) entity;
        ItemStack stack = itemEntity.getItem();

        if (stack.getItem() == IronsArtificeItems.SINGULARITY_CHARGE_MODIFIER.asItem()
                || stack.getItem() == IronsArtificeItems.SEEKING_POWDER.asItem()) {
            if (itemEntity.level().getRandom().nextInt(100) < 35) {
                return drops.add(itemEntity);
            }
        } else {
            if (itemEntity.level().getRandom().nextInt(100) < 80) {
                return drops.add(itemEntity);
            }
        }
        return false;
    }
}
