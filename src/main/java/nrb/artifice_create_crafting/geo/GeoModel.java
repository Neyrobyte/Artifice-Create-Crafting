package nrb.artifice_create_crafting.geo;

import io.redspace.irons_artifice.IronsArtifice;
import net.minecraft.resources.ResourceLocation;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.item.IncompleteGunItem;
import software.bernie.geckolib.animatable.GeoAnimatable;

public class GeoModel<T extends GeoAnimatable> extends software.bernie.geckolib.model.GeoModel<IncompleteGunItem> {
    final ResourceLocation resource;
    final ResourceLocation defaultTextureResource;
    final ResourceLocation defaultAnimationResource;

    public GeoModel(String resource, String defaultResource) {
        this.resource = ResourceLocation.fromNamespaceAndPath(ArtificeCreateCrafting.MODID, "geo/item/" + resource + ".geo.json");
        this.defaultTextureResource = ResourceLocation.fromNamespaceAndPath(IronsArtifice.MODID, "textures/item/" + defaultResource + ".png");
        this.defaultAnimationResource = ResourceLocation.fromNamespaceAndPath(IronsArtifice.MODID, "animations/item/" + defaultResource + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(IncompleteGunItem incompleteGunItem) {
        return resource;
    }

    @Override
    public ResourceLocation getTextureResource(IncompleteGunItem incompleteGunItem) {
        return defaultTextureResource;
    }

    @Override
    public ResourceLocation getAnimationResource(IncompleteGunItem incompleteGunItem) {
        return defaultAnimationResource;

    }

}
