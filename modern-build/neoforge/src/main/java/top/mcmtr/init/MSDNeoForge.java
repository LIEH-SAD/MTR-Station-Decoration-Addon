package top.mcmtr.init;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import top.mcmtr.mod.Init;

@Mod(Init.MOD_ID)
public final class MSDNeoForge {
    public MSDNeoForge(ModContainer container) {
        Init.init();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            MSDNeoForgeClient.init(container);
        }
    }
}
