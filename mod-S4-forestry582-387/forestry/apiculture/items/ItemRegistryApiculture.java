// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import forestry.api.core.Tabs;
import forestry.api.apiculture.EnumBeeType;
import forestry.core.items.ItemScoop;
import forestry.core.items.ItemForestry;
import forestry.core.items.ItemOverlay;
import forestry.core.items.ItemRegistry;

public class ItemRegistryApiculture extends ItemRegistry
{
    public final ItemBeeGE beeQueenGE;
    public final ItemBeeGE beeDroneGE;
    public final ItemBeeGE beePrincessGE;
    public final ItemBeeGE beeLarvaeGE;
    public final ItemHabitatLocator habitatLocator;
    public final ItemImprinter imprinter;
    public final ItemMinecartBeehouse minecartBeehouse;
    public final ItemHiveFrame frameUntreated;
    public final ItemHiveFrame frameImpregnated;
    public final ItemHiveFrame frameProven;
    public final ItemOverlay honeyDrop;
    public final ItemPollenCluster pollenCluster;
    public final ItemPropolis propolis;
    public final ItemForestry honeydew;
    public final ItemForestry royalJelly;
    public final ItemForestry waxCast;
    public final ItemHoneyComb beeComb;
    public final ItemArmorApiarist apiaristHat;
    public final ItemArmorApiarist apiaristChest;
    public final ItemArmorApiarist apiaristLegs;
    public final ItemArmorApiarist apiaristBoots;
    public final ItemScoop scoop;
    public final ItemSmoker smoker;
    
    public ItemRegistryApiculture() {
        this.beeQueenGE = ItemRegistry.registerItem(new ItemBeeGE(EnumBeeType.QUEEN), "bee_queen_ge");
        this.beeDroneGE = ItemRegistry.registerItem(new ItemBeeGE(EnumBeeType.DRONE), "bee_drone_ge");
        this.beePrincessGE = ItemRegistry.registerItem(new ItemBeeGE(EnumBeeType.PRINCESS), "bee_princess_ge");
        this.beeLarvaeGE = ItemRegistry.registerItem(new ItemBeeGE(EnumBeeType.LARVAE), "bee_larvae_ge");
        this.habitatLocator = ItemRegistry.registerItem(new ItemHabitatLocator(), "habitat_locator");
        this.imprinter = ItemRegistry.registerItem(new ItemImprinter(), "imprinter");
        this.minecartBeehouse = ItemRegistry.registerItem(new ItemMinecartBeehouse(), "cart.beehouse");
        this.frameUntreated = ItemRegistry.registerItem(new ItemHiveFrame(80, 0.9f), "frame_untreated");
        this.frameImpregnated = ItemRegistry.registerItem(new ItemHiveFrame(240, 0.4f), "frame_impregnated");
        this.frameProven = ItemRegistry.registerItem(new ItemHiveFrame(720, 0.3f), "frame_proven");
        OreDictionary.registerOre("dropHoney", (Item)(this.honeyDrop = ItemRegistry.registerItem(new ItemOverlay(Tabs.tabApiculture, EnumHoneyDrop.VALUES), "honey_drop")));
        OreDictionary.registerOre("itemPollen", (Item)(this.pollenCluster = ItemRegistry.registerItem(new ItemPollenCluster(), "pollen")));
        this.propolis = ItemRegistry.registerItem(new ItemPropolis(), "propolis");
        OreDictionary.registerOre("dropHoneydew", (Item)(this.honeydew = ItemRegistry.registerItem(new ItemForestry(Tabs.tabApiculture), "honeydew")));
        OreDictionary.registerOre("dropRoyalJelly", (Item)(this.royalJelly = ItemRegistry.registerItem(new ItemForestry(Tabs.tabApiculture), "royal_jelly")));
        this.waxCast = ItemRegistry.registerItem(new ItemWaxCast(), "wax_cast");
        this.beeComb = ItemRegistry.registerItem(new ItemHoneyComb(), "bee_combs");
        OreDictionary.registerOre("beeComb", this.beeComb.getWildcard());
        this.apiaristHat = ItemRegistry.registerItem(new ItemArmorApiarist(EntityEquipmentSlot.HEAD), "apiarist_helmet");
        this.apiaristChest = ItemRegistry.registerItem(new ItemArmorApiarist(EntityEquipmentSlot.CHEST), "apiarist_chest");
        this.apiaristLegs = ItemRegistry.registerItem(new ItemArmorApiarist(EntityEquipmentSlot.LEGS), "apiarist_legs");
        this.apiaristBoots = ItemRegistry.registerItem(new ItemArmorApiarist(EntityEquipmentSlot.FEET), "apiarist_boots");
        (this.scoop = ItemRegistry.registerItem(new ItemScoop(), "scoop")).setHarvestLevel("scoop", 3);
        this.smoker = ItemRegistry.registerItem(new ItemSmoker(), "smoker");
        OreDictionary.registerOre("blockWool", new ItemStack(Blocks.field_150325_L, 1, 32767));
    }
}
