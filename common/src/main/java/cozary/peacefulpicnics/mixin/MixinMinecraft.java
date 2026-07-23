package cozary.peacefulpicnics.mixin;

import cozary.peacefulpicnics.PeacefulPicnics;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
    
    @Inject(at = @At("TAIL"), method = "<init>")
    private void init(CallbackInfo info) {
        
        PeacefulPicnics.LOG.info("This line is printed by an example mod common mixin!");
        PeacefulPicnics.LOG.info("MC Version: {}", Minecraft.getInstance().getVersionType());
    }
}