
package com.arcaneawakening;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class FireItems {

    public static final Item FIRE_FRAGMENT = Registry.register(
        Registries.ITEM,
        new Identifier(ArcaneAwakening.MOD_ID, "fire_fragment"),
        new Item(new Item.Settings().maxCount(16))
    );

    private FireItems() {}

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
            .register(entries -> entries.add(FIRE_FRAGMENT));
    }
}
