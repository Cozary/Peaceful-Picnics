package cozary.peacefulpicnics;

import cozary.peacefulpicnics.init.ModTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(PeacefulPicnics.MOD_ID)
public class PeacefulPicnicsNeoForge {

    public PeacefulPicnicsNeoForge(IEventBus eventBus) {
        PeacefulPicnics.LOG.info("Initializing Peaceful Picnics on NeoForge!");
        PeacefulPicnics.init();
        ModTabs.init(eventBus);
    }
}