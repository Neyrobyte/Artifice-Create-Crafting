package nrb.artifice_create_crafting;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import nrb.artifice_create_crafting.registry.ArtificeItems;
import org.slf4j.Logger;

@Mod(ArtificeCreateCrafting.MODID)
public class ArtificeCreateCrafting {
    public static final String MODID = "artifice_create_crafting";
    private static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ArtificeCreateCrafting(IEventBus modEventBus, ModContainer modContainer) {

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        ArtificeItems.register(modEventBus);
    }
}
