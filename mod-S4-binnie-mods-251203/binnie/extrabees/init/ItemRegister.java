// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.init;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Items;
import binnie.extrabees.items.ItemBeeDictionary;
import binnie.extrabees.items.types.IEBItemMiscProvider;
import binnie.extrabees.items.ItemMiscProduct;
import binnie.extrabees.items.types.ExtraBeeItems;
import forestry.api.core.Tabs;
import net.minecraft.item.ItemBlock;
import binnie.extrabees.items.ItemBeeHive;
import binnie.extrabees.items.types.EnumHoneyComb;
import binnie.extrabees.items.ItemPropolis;
import binnie.extrabees.items.ItemHoneyComb;
import binnie.extrabees.items.ItemHoneyDrop;
import net.minecraft.item.Item;
import binnie.extrabees.ExtraBees;
import binnie.extrabees.modules.ModuleCore;
import binnie.extrabees.items.ItemHoneyCrystal;

public final class ItemRegister
{
    public static void preInitItems() {
        ModuleCore.honeyCrystal = new ItemHoneyCrystal();
        ExtraBees.proxy.registerItem(ModuleCore.honeyCrystal);
        ModuleCore.honeyDrop = new ItemHoneyDrop();
        ExtraBees.proxy.registerItem(ModuleCore.honeyDrop);
        ModuleCore.comb = new ItemHoneyComb();
        ExtraBees.proxy.registerItem(ModuleCore.comb);
        ModuleCore.propolis = new ItemPropolis();
        ExtraBees.proxy.registerItem(ModuleCore.propolis);
        for (final EnumHoneyComb comb : EnumHoneyComb.values()) {
            if (comb.isActive()) {
                ExtraBees.proxy.registerModel(ModuleCore.comb, comb.ordinal());
            }
        }
        final ItemBeeHive itemBeeHive = new ItemBeeHive(ModuleCore.hive);
        final ItemBlock ectoplasm = new ItemBlock(ModuleCore.ectoplasm);
        ectoplasm.setRegistryName(ModuleCore.ectoplasm.getRegistryName());
        final ItemMiscProduct itemMisc = ModuleCore.itemMisc = new ItemMiscProduct(Tabs.tabApiculture, ExtraBeeItems.values());
        ModuleCore.dictionaryBees = new ItemBeeDictionary();
        ExtraBees.proxy.registerItem((Item)ectoplasm);
        ExtraBees.proxy.registerModel((Item)ectoplasm, 0);
        ExtraBees.proxy.registerItem((Item)itemBeeHive);
        ExtraBees.proxy.registerItem(itemMisc);
        ExtraBees.proxy.registerItem(ModuleCore.dictionaryBees);
        OreDictionary.registerOre("ingotIron", Items.field_151042_j);
        OreDictionary.registerOre("ingotGold", Items.field_151043_k);
        OreDictionary.registerOre("gemDiamond", Items.field_151045_i);
        OreDictionary.registerOre("dyeRed", ExtraBeeItems.RED_DYE.get(1));
        OreDictionary.registerOre("dyeYellow", ExtraBeeItems.YELLOW_DYE.get(1));
        OreDictionary.registerOre("dyeBlue", ExtraBeeItems.BLUE_DYE.get(1));
        OreDictionary.registerOre("dyeGreen", ExtraBeeItems.GREEN_DYE.get(1));
        OreDictionary.registerOre("dyeBlack", ExtraBeeItems.BLACK_DYE.get(1));
        OreDictionary.registerOre("dyeWhite", ExtraBeeItems.WHITE_DYE.get(1));
        OreDictionary.registerOre("dyeBrown", ExtraBeeItems.BROWN_DYE.get(1));
        OreDictionary.registerOre("binnie_database", ModuleCore.dictionaryBees);
    }
}
