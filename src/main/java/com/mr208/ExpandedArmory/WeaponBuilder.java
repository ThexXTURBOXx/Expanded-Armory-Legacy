package com.mr208.ExpandedArmory;

import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.Items.ExArmItemFlail;
import com.mr208.ExpandedArmory.Items.ExArmItemMelee;
import com.mr208.ExpandedArmory.Items.ExArmItemMusket;
import net.minecraft.item.Item;

import static com.mr208.ExpandedArmory.ExArmRef.MOD_ID;

public class WeaponBuilder {

    private final String modId;
    private final String itemName;
    private final Item.ToolMaterial material;
    private final String repairItem;

    private MeleeWeaponFactory meleeFactory = ExArmItemMelee::new;
    private FlailWeaponFactory flailFactory = ExArmItemFlail::new;
    private MusketWeaponFactory musketFactory = ExArmItemMusket::new;

    public WeaponBuilder(String itemName, Item.ToolMaterial material, String repairItem) {
        this(MOD_ID, itemName, material, repairItem);
    }

    public WeaponBuilder(String modId, String itemName, Item.ToolMaterial material, String repairItem) {
        this.modId = modId;
        this.itemName = itemName;
        this.material = material;
        this.repairItem = repairItem;
    }

    public WeaponBuilder withMelee(MeleeWeaponFactory factory) {
        this.meleeFactory = factory;
        return this;
    }

    public WeaponBuilder withFlail(FlailWeaponFactory factory) {
        this.flailFactory = factory;
        return this;
    }

    public WeaponBuilder withMusket(MusketWeaponFactory factory) {
        this.musketFactory = factory;
        return this;
    }

    public WeaponCollection register() {
        return RegisterItems.registerCustomWeapon(
                modId, itemName, material, repairItem, meleeFactory, flailFactory, musketFactory);
    }

    public WeaponCollection registerWithRecipes(Object stickItem, Object materialItem) {
        WeaponCollection collection = register();
        RegisterItems.createWeaponRecipes(collection, stickItem, materialItem);
        return collection;
    }

    @FunctionalInterface
    public interface MeleeWeaponFactory {
        Item create(String modId, String unlocalizedName, MeleeComponent component, String repairItem);
    }

    @FunctionalInterface
    public interface MusketWeaponFactory {
        Item create(String modId, String unlocalizedName, MeleeComponent component, Item knifeItem, String repairItem);
    }

    @FunctionalInterface
    public interface FlailWeaponFactory {
        Item create(String modId, String unlocalizedName, Item.ToolMaterial material, String repairItem);
    }

}
