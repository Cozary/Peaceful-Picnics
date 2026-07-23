package cozary.peacefulpicnics.init;

import cozary.peacefulpicnics.PeacefulPicnics;
import cozary.peacefulpicnics.block.PicnicBasketBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    public static final RegistrationProvider<Block> BLOCKS = RegistrationProvider.get(Registries.BLOCK, PeacefulPicnics.MOD_ID);

    public static final RegistryObject<Block> PICNIC_BASKET = BLOCKS.register("picnic_basket", () -> new PicnicBasketBlock(
            BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(PeacefulPicnics.MOD_ID, "picnic_basket")))
                    .strength(0.8F)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
    ));

    public static void loadClass() {
    }
}
