package top.mcmtr.init;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;
import top.mcmtr.mod.InitClient;
import top.mcmtr.mod.screen.ConfigScreen;

final class MSDForgeClient {
    private MSDForgeClient() {
    }

    static void init() {
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new ConfigScreen() {
                    @Override
                    public void onClose2() {
                        super.onClose2();
                        Minecraft.getInstance().setScreen(parent);
                    }
                }));
        InitClient.init();
    }
}
