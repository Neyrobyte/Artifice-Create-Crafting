package nrb.artifice_create_crafting.item;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;

import java.util.function.Consumer;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import nrb.artifice_create_crafting.geo.GeoModel;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

public class IncompleteGunItem extends SequencedAssemblyItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String defaultGun;
    private final String incompleteGun;

    public IncompleteGunItem(Properties properties, String defaultGun, String incompleteGun) {
        super(properties);
        this.defaultGun = defaultGun;
        this.incompleteGun = incompleteGun;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(
                new GeoRenderProvider() {
                    private IncompleteGunRenderer renderer;

                    @Override
                    public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                        if (renderer == null) {
                            renderer = new IncompleteGunRenderer(
                                    incompleteGun,
                                    defaultGun
                            );
                        }
                        return renderer;
                    }
                }
        );
    }


    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public static class IncompleteGunRenderer extends GeoItemRenderer<IncompleteGunItem> {
        public IncompleteGunRenderer(String gunItem, String incompleteGuns) {
            super(
                    new GeoModel<IncompleteGunItem>(gunItem, incompleteGuns)
            );
        }
    }
}
