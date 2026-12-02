package nrb.artifice_create_crafting.item;

import nrb.artifice_create_crafting.geo.IncompleteRevolverModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class IncompleteRevolverRenderer extends GeoItemRenderer<IncompleteItem> {
    public IncompleteRevolverRenderer() {
        super(new IncompleteRevolverModel());
    }
}
