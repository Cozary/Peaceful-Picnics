package cozary.peacefulpicnics;

import cozary.peacefulpicnics.init.ModBlockEntities;
import cozary.peacefulpicnics.init.ModBlocks;
import cozary.peacefulpicnics.init.ModItems;
import cozary.peacefulpicnics.platform.Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PeacefulPicnics {

    public static final String MOD_ID = "peaceful_picnics";
    public static final String MOD_NAME = "Peaceful Picnics";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    public static void init() {
        LOG.info("Initializing {} on platform {}", MOD_NAME, Services.PLATFORM.getPlatformName());

        ModBlocks.loadClass();
        ModItems.loadClass();
        ModBlockEntities.loadClass();
    }
}
