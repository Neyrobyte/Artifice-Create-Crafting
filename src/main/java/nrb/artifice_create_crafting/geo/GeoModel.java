package nrb.artifice_create_crafting.geo;

import io.redspace.irons_artifice.IronsArtifice;
import net.minecraft.resources.ResourceLocation;
import nrb.artifice_create_crafting.item.IncompleteItem;
import software.bernie.geckolib.animatable.GeoAnimatable;

public class GeoModel<T extends GeoAnimatable> extends software.bernie.geckolib.model.GeoModel<IncompleteItem> {
    final ResourceLocation resource;
    final ResourceLocation dafaultTextureResource;
    final ResourceLocation dafaultAnimationResource;

    public GeoModel(String modid, String resource, String dafaultResource) {
        this.resource = ResourceLocation.fromNamespaceAndPath(modid, "geo/item/" + resource + ".geo.json");
        this.dafaultTextureResource = ResourceLocation.fromNamespaceAndPath(IronsArtifice.MODID, "textures/item/" + dafaultResource + ".png");
        this.dafaultAnimationResource = ResourceLocation.fromNamespaceAndPath(IronsArtifice.MODID, "animations/item/" + dafaultResource + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(IncompleteItem animatable) {
        return resource;
    }

    @Override
    public ResourceLocation getTextureResource(IncompleteItem animatable) {
        return dafaultTextureResource;
    }

    @Override
    public ResourceLocation getAnimationResource(IncompleteItem animatable) {
        return dafaultAnimationResource;

    }

}
