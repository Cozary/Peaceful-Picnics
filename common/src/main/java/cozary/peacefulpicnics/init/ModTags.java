package cozary.peacefulpicnics.init;

import cozary.peacefulpicnics.PeacefulPicnics;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> PICNIC_BASKET_ALLOWED = TagKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(PeacefulPicnics.MOD_ID, "picnic_basket_allowed")
        );
    }
}
