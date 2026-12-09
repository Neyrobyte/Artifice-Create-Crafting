package nrb.artifice_create_crafting;

import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import nrb.artifice_create_crafting.registry.ArtificeItems;

@Mod(value = ArtificeCreateCrafting.MODID, dist = Dist.CLIENT)
//@EventBusSubscriber(modid = ArtificeCreateCrafting.MODID, value = Dist.CLIENT)
public class ArtificeCreateClient {



//    public static final String[] incompleteGuns = {
//            ArtificeItems.INCOMPLETE_SIX_SHOOTER.getId().getPath(),
//            ArtificeItems.INCOMPLETE_ARQUEBUS.getId().getPath(),
//            ArtificeItems.INCOMPLETE_CLOCKWORK_RIFLE.getId().getPath()
//    };
//    public static final String[] defaultGuns = {
//            IronsArtificeItems.SIX_SHOOTER.getId().getPath(),
//            IronsArtificeItems.ARQUEBUS.getId().getPath(),
//            IronsArtificeItems.CLOCKWORK_RIFLE.getId().getPath()
//    };



    // java.lang.IllegalArgumentException
//    @SubscribeEvent
//    public static void registerRenderers() {
//        for (GunItem gun : guns()) {
//            ResourceLocation modelId = BuiltInRegistries.ITEM.getKey(gun);
//            // =======
//            gun.geoRenderProvider.setValue(new GeoRenderProvider() {
//                private final Supplier<GeoItemRenderer<GunItem>> renderer =
//                        Suppliers.memoize(() -> new GunInHandRenderer(new GunGeoModel(modelId)));
//
//                @Override
//                public @Nullable BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
//                    return this.renderer.get();
//                }
//            });
//            // =======
//        }
//    }

    // Duplicate client extensions registration for irons_artifice:flintlock
//    @SubscribeEvent
//    static void registerClientExtensions(RegisterClientExtensionsEvent event) {
//        for (GunItem gun : guns()) {
//            event.registerItem(IronsArtificeClient.gunExtension(gun), gun);
//        }
//    }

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
}
