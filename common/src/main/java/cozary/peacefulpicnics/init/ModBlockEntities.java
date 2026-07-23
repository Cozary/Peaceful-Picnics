package cozary.peacefulpicnics.init;

import cozary.peacefulpicnics.PeacefulPicnics;
import cozary.peacefulpicnics.block.entity.PicnicBasketBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;

public class ModBlockEntities {

    public static final RegistrationProvider<BlockEntityType<?>> BLOCK_ENTITIES = RegistrationProvider.get(Registries.BLOCK_ENTITY_TYPE, PeacefulPicnics.MOD_ID);

    public static final RegistryObject<BlockEntityType<PicnicBasketBlockEntity>> PICNIC_BASKET = BLOCK_ENTITIES.register(
            "picnic_basket", () -> new BlockEntityType<>(PicnicBasketBlockEntity::new, Set.of(ModBlocks.PICNIC_BASKET.get()))
    );

    public static void loadClass() {
    }
}
