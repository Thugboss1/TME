// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.handlers;

import com.focamacho.vampiresneedumbrellas.items.ItemRod;
import com.focamacho.vampiresneedumbrellas.items.ItemCreativeUmbrellaBauble;
import com.focamacho.vampiresneedumbrellas.utils.Utils;
import com.focamacho.vampiresneedumbrellas.items.ItemUmbrellaBauble;
import com.focamacho.vampiresneedumbrellas.config.ConfigUmbrella;
import com.focamacho.vampiresneedumbrellas.items.ItemFakeUmbrella;
import net.minecraft.item.Item;

public class BaublesHandler
{
    public static Item umbrellaIron;
    public static Item umbrellaGold;
    public static Item umbrellaDiamond;
    public static Item umbrellaIronRod;
    public static Item umbrellaGoldRod;
    public static Item umbrellaDiamondRod;
    public static Item creativeUmbrella;
    
    public static void initBaublesItems() {
        ModObjects.umbrellaIron = new ItemFakeUmbrella("fake_iron_umbrella", 0);
        BaublesHandler.umbrellaIron = new ItemUmbrellaBauble("iron_umbrella", ConfigUmbrella.ironUmbrellaDurability, 0);
        BaublesHandler.umbrellaGold = new ItemUmbrellaBauble("gold_umbrella", ConfigUmbrella.goldUmbrellaDurability, 0);
        BaublesHandler.umbrellaDiamond = new ItemUmbrellaBauble("diamond_umbrella", ConfigUmbrella.diamondUmbrellaDurability, 0);
        for (int i = 1; i < 16; ++i) {
            new ItemUmbrellaBauble(Utils.getColorNameFromNumber(i) + "_iron_umbrella", ConfigUmbrella.ironUmbrellaDurability, i);
            new ItemUmbrellaBauble(Utils.getColorNameFromNumber(i) + "_gold_umbrella", ConfigUmbrella.goldUmbrellaDurability, i);
            new ItemUmbrellaBauble(Utils.getColorNameFromNumber(i) + "_diamond_umbrella", ConfigUmbrella.diamondUmbrellaDurability, i);
        }
        if (ConfigUmbrella.creativeUmbrella) {
            BaublesHandler.creativeUmbrella = new ItemCreativeUmbrellaBauble();
        }
        BaublesHandler.umbrellaIronRod = new ItemRod("iron_umbrella_rod");
        BaublesHandler.umbrellaGoldRod = new ItemRod("gold_umbrella_rod");
        BaublesHandler.umbrellaDiamondRod = new ItemRod("diamond_umbrella_rod");
    }
    
    static {
        BaublesHandler.umbrellaIron = null;
        BaublesHandler.umbrellaGold = null;
        BaublesHandler.umbrellaDiamond = null;
        BaublesHandler.umbrellaIronRod = null;
        BaublesHandler.umbrellaGoldRod = null;
        BaublesHandler.umbrellaDiamondRod = null;
        BaublesHandler.creativeUmbrella = null;
    }
}
