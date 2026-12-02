package nrb.artifice_create_crafting.geo;

import net.minecraft.resources.ResourceLocation;
import nrb.artifice_create_crafting.item.IncompleteItem;
import software.bernie.geckolib.model.GeoModel;

public class IncompleteRevolverModel extends GeoModel<IncompleteItem> {
    @Override
    public ResourceLocation getModelResource(IncompleteItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(
                "artifice_create_crafting",
                "geo/item/incomplete_blackpowder_revolver.geo.json"
        );
    }

    @Override
    public ResourceLocation getTextureResource(IncompleteItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(
                "artifice_create_crafting",
                "textures/item/incomplete_blackpowder_revolver.png"
        );
    }

    @Override
    public ResourceLocation getAnimationResource(IncompleteItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(
                "artifice_create_crafting",
                "animations/item/incomplete_blackpowder_revolver.animation.json"
        );
    }
}
