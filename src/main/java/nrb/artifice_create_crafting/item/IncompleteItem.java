package nrb.artifice_create_crafting.item;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;

import java.util.function.Consumer;

import io.redspace.irons_artifice.IronsArtifice;
import io.redspace.irons_artifice.registry.IronsArtificeItems;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.geo.GeoModel;
import nrb.artifice_create_crafting.registry.ArtificeItems;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

public class IncompleteItem extends SequencedAssemblyItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public IncompleteItem(Properties properties) {
        super(properties);
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private IncompleteGunRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null) {
                    this.renderer = new IncompleteGunRenderer();
                }
                return this.renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public static class IncompleteGunRenderer extends GeoItemRenderer<IncompleteItem> {
        public IncompleteGunRenderer() {
            super(new GeoModel<IncompleteItem>(
                    ArtificeCreateCrafting.MODID,
                    ArtificeItems.INCOMPLETE_BLACKPOWDER_REVOLVER.getId().getPath(),
                    IronsArtificeItems.BLACKPOWDER_REVOLVER.getId().getPath()
            ));
        }
    }
}
