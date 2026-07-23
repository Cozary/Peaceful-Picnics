package cozary.peacefulpicnics;

import cozary.peacefulpicnics.init.ModTabs;
import net.fabricmc.api.ModInitializer;

public class PeacefulPicnicsFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        PeacefulPicnics.LOG.info("Initializing Peaceful Picnics on Fabric!");
        PeacefulPicnics.init();
        ModTabs.loadClass();
    }
}
