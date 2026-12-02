package com.longpointystick.content;

import com.magistuarmory.api.item.ModItemsProvider;
import com.magistuarmory.item.MedievalWeaponItem;
import com.magistuarmory.item.ModItemTier;
import com.magistuarmory.item.WeaponType;
import net.minecraft.world.item.Item;
import dev.architectury.registry.registries.RegistrySupplier;

public final class LpsItems extends ModItemsProvider {
    public static final LpsItems INSTANCE = new LpsItems();

    private static WeaponType type(float damage, float speed, float reach, float weight, int twoHanded) {
        return WeaponType.of(damage, speed, reach, 0.0f, weight, 0, true, twoHanded, 0.0f, false, false, false);
    }

    public static final RegistrySupplier<MedievalWeaponItem> PIKE = INSTANCE.addMedievalWeaponItem(
            "pike", new Item.Properties(), ModItemTier.STEEL, type(3.0f, 1.17f, 3.0f, 3.0f, 2));
    public static final RegistrySupplier<MedievalWeaponItem> SPONTOON = INSTANCE.addMedievalWeaponItem(
            "spontoon", new Item.Properties(), ModItemTier.STEEL, type(3.2f, 1.17f, 2.75f, 3.0f, 2));
    public static final RegistrySupplier<MedievalWeaponItem> SPEAR = INSTANCE.addMedievalWeaponItem(
            "spear", new Item.Properties(), ModItemTier.STEEL, type(2.8f, 1.25f, 2.0f, 2.0f, 1));

    private LpsItems() { super("longpointystick"); }

}
