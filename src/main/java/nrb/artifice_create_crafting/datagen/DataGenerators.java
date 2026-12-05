package nrb.artifice_create_crafting.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import nrb.artifice_create_crafting.ArtificeCreateCrafting;
import nrb.artifice_create_crafting.datagen.recipes.*;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ArtificeCreateCrafting.MODID/*, value = Dist.CLIENT*/)
public final class DataGenerators {
    private DataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(), new ItemModelDataGen(output, existingFileHelper));

        generator.addProvider(event.includeServer(), new SequencedAssemblyRecipesDataGen(output, registries));
        generator.addProvider(event.includeServer(), new CompactingRecipesDataGen(output, registries));
        generator.addProvider(event.includeServer(), new MechanicalCraftingRecipesDataGen(output, registries));
        generator.addProvider(event.includeServer(), new MixingRecipesDataGen(output, registries));

        generator.addProvider(event.includeServer(), new CraftingRecipesDataGen(output, registries));
//        generator.addProvider(event.includeServer(), new RecipeRemovalProvider(output, registries));

        //        FLINTLOCK     ->      Compacting
        //        MUSKET     ->      Compacting
        //        BLUNDERBUSS     ->      Compacting + MechanicalCrafting
        //        BLACKPOWDER_REVOLVER     ->      MechanicalCrafting
        //        SIX_SHOOTER     ->      MechanicalCrafting + SequencedAssembly
        //        ARQUEBUS     ->      SequencedAssembly
        //        CLOCKWORK_RIFLE     ->      SequencedAssembly
    }
}
