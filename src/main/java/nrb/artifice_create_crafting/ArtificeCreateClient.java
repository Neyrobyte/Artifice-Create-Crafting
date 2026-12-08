package nrb.artifice_create_crafting;

import com.google.common.base.Suppliers;
import io.redspace.irons_artifice.IronsArtificeClient;
import io.redspace.irons_artifice.client.gun.GunGeoModel;
import io.redspace.irons_artifice.client.gun.GunInHandRenderer;
import io.redspace.irons_artifice.item.GunItem;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.renderer.GeoItemRenderer;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@Mod(value = ArtificeCreateCrafting.MODID, dist = Dist.CLIENT)
//@EventBusSubscriber(modid = ArtificeCreateCrafting.MODID, value = Dist.CLIENT)
public class ArtificeCreateClient {

    // java.lang.IllegalArgumentException
//    @SubscribeEvent
    public static void registerRenderers() {
        for (GunItem gun : guns()) {
            ResourceLocation modelId = BuiltInRegistries.ITEM.getKey(gun);
            // =======
            gun.geoRenderProvider.setValue(new GeoRenderProvider() {
                private final Supplier<GeoItemRenderer<GunItem>> renderer =
                        Suppliers.memoize(() -> new GunInHandRenderer(new GunGeoModel(modelId)));

                @Override
                public @Nullable BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                    return this.renderer.get();
                }
            });
            // =======
        }
    }

    // Duplicate client extensions registration for irons_artifice:flintlock
//    @SubscribeEvent
    static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        for (GunItem gun : guns()) {
            event.registerItem(IronsArtificeClient.gunExtension(gun), gun);
        }
    }

//    public static IClientItemExtensions gunExtension(GunItem gun) {
//        HumanoidModel.ArmPose pose = gun.getGun().armPoseKind() == ArmPoseKind.PISTOL
//                ? GunArmPoses.PISTOL.getValue()
//                : GunArmPoses.RIFLE.getValue();
//        return new IClientItemExtensions() {
//            @Override
//            public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
//                return pose;
//            }
//
//            @Override
//            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
//                return GeoRenderProvider.of(gun).getGeoItemRenderer();
//            }
//        };
//    }

    private static List<GunItem> guns() {
        List<GunItem> guns = new ArrayList<>();
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof GunItem gunItem) {
                guns.add(gunItem);
            }
        }
        return guns;
    }
}
