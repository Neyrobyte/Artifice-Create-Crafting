package nrb.artifice_create_crafting.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.registry.ArtificeItems;

import java.util.Arrays;

public class ItemModelDataGen extends net.neoforged.neoforge.client.model.generators.ItemModelProvider {

    public ItemModelDataGen(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ArtificeCreateCrafting.MODID, existingFileHelper);
    }

    private static final String[] excludeItems = {
            ArtificeItems.INCOMPLETE_SIX_SHOOTER.getId().getPath(),
            ArtificeItems.INCOMPLETE_ARQUEBUS.getId().getPath(),
            ArtificeItems.INCOMPLETE_CLOCKWORK_RIFLE.getId().getPath()
    };

    @Override
    protected void registerModels() {
        for (var item : ArtificeItems.ITEMS.getEntries()) {
            ResourceLocation id = item.getId();
            if (Arrays.asList(excludeItems).contains(id.getPath())) {
                getBuilder(id.toString())
                        .parent(new ModelFile.UncheckedModelFile("builtin/entity"));
            } else {
                generateTemplatedItem(id, id.withPrefix("item/"));
            }
        }
    }

    public void generateTemplatedItem(ResourceLocation item, ResourceLocation layer0Texture) {
        getBuilder(item.toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", layer0Texture);
    }
}
