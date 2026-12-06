package top.mcmtr.init;

import net.minecraft.client.Minecraft;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import top.mcmtr.mod.InitClient;
import top.mcmtr.mod.screen.ConfigScreen;

final class MSDNeoForgeClient {
    private MSDNeoForgeClient() {
    }

    static void init(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> new ConfigScreen() {
            @Override
            public void onClose2() {
                super.onClose2();
                Minecraft.getInstance().setScreen(parent);
            }
        });
        InitClient.init();
    }
}
