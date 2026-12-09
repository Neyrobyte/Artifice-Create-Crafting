package nrb.artifice_create_crafting.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.registry.ArtificeItems;

import java.util.Arrays;

import static nrb.artifice_create_crafting.ArtificeCreateClient.defaultGuns;
import static nrb.artifice_create_crafting.ArtificeCreateClient.incompleteGuns;

public class ItemModelDataGen extends net.neoforged.neoforge.client.model.generators.ItemModelProvider {

    public ItemModelDataGen(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ArtificeCreateCrafting.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (var item : ArtificeItems.ITEMS.getEntries()) {
            ResourceLocation id = item.getId();
            if (Arrays.asList(incompleteGuns).contains(id.getPath())
                    || Arrays.asList(defaultGuns).contains(id.getPath())) {
                continue;
            }
            generateTemplatedItem(id, id.withPrefix("item/"));
        }
//        basicItem(ArtificeCreateCraftingItems.TEST_ITEM.get());
//        singleTexture(
//                ArtificeCreateCraftingItems.TEST_ITEM.getRegisteredName(),
//                mcLoc("item/generated"), "layer0", modLoc("item/test_item")
//        );
//        withExistingParent(
//                ArtificeCreateCraftingItems.TEST_ITEM.getId().toString(),
//                mcLoc("item/generated")).texture("layer0", "item/test_item"
//        );
    }

    public void generateTemplatedItem(ResourceLocation item, ResourceLocation layer0Texture) {
        getBuilder(item.toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", layer0Texture);
    }
}
