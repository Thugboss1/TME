// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.handlers;

import java.util.ArrayList;
import com.focamacho.vampiresneedumbrellas.items.ItemRod;
import com.focamacho.vampiresneedumbrellas.items.ItemCreativeUmbrella;
import com.focamacho.vampiresneedumbrellas.items.ItemUmbrella;
import com.focamacho.vampiresneedumbrellas.config.ConfigUmbrella;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.focamacho.vampiresneedumbrellas.potions.VampirismPotion;
import com.focamacho.vampiresneedumbrellas.utils.Utils;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.potion.Potion;
import net.minecraft.item.Item;
import java.util.List;

public class ModObjects
{
    public static List<Item> itemsList;
    public static Item umbrellaIron;
    public static Item umbrellaGold;
    public static Item umbrellaDiamond;
    public static Potion sunscreen;
    public static Item umbrellaIronRod;
    public static Item umbrellaGoldRod;
    public static Item umbrellaDiamondRod;
    public static Item creativeUmbrella;
    
    public static void initPotion(final IForgeRegistry<Potion> registry) {
        if (Utils.isVampirismLoaded) {
            (ModObjects.sunscreen = new VampirismPotion("sunscreen", false, 16773376)).func_111184_a(VampirismHandler.sunDamage, "9dc9420c-3e5e-41c7-9ba4-ff70e9dc69fc", -0.5, 2);
            registry.register((IForgeRegistryEntry)ModObjects.sunscreen);
        }
    }
    
    public static void initItems(final IForgeRegistry<Item> registry) {
        ModObjects.umbrellaIron = new ItemUmbrella("iron_umbrella", ConfigUmbrella.ironUmbrellaDurability, 0);
        ModObjects.umbrellaGold = new ItemUmbrella("gold_umbrella", ConfigUmbrella.goldUmbrellaDurability, 0);
        ModObjects.umbrellaDiamond = new ItemUmbrella("diamond_umbrella", ConfigUmbrella.diamondUmbrellaDurability, 0);
        registry.register((IForgeRegistryEntry)ModObjects.umbrellaIron);
        registry.register((IForgeRegistryEntry)ModObjects.umbrellaGold);
        registry.register((IForgeRegistryEntry)ModObjects.umbrellaDiamond);
        for (int i = 1; i < 16; ++i) {
            final Item umbrellaIronCollored = new ItemUmbrella(Utils.getColorNameFromNumber(i) + "_iron_umbrella", ConfigUmbrella.ironUmbrellaDurability, i);
            final Item umbrellaGoldCollored = new ItemUmbrella(Utils.getColorNameFromNumber(i) + "_gold_umbrella", ConfigUmbrella.goldUmbrellaDurability, i);
            final Item umbrellaDiamondCollored = new ItemUmbrella(Utils.getColorNameFromNumber(i) + "_diamond_umbrella", ConfigUmbrella.diamondUmbrellaDurability, i);
            registry.register((IForgeRegistryEntry)umbrellaIronCollored);
            registry.register((IForgeRegistryEntry)umbrellaGoldCollored);
            registry.register((IForgeRegistryEntry)umbrellaDiamondCollored);
        }
        if (ConfigUmbrella.creativeUmbrella) {
            registry.register((IForgeRegistryEntry)(ModObjects.creativeUmbrella = new ItemCreativeUmbrella()));
        }
        registry.register((IForgeRegistryEntry)(ModObjects.umbrellaIronRod = new ItemRod("iron_umbrella_rod")));
        registry.register((IForgeRegistryEntry)(ModObjects.umbrellaGoldRod = new ItemRod("gold_umbrella_rod")));
        registry.register((IForgeRegistryEntry)(ModObjects.umbrellaDiamondRod = new ItemRod("diamond_umbrella_rod")));
    }
    
    static {
        ModObjects.itemsList = new ArrayList<Item>();
        ModObjects.umbrellaIron = null;
        ModObjects.umbrellaGold = null;
        ModObjects.umbrellaDiamond = null;
        ModObjects.sunscreen = null;
        ModObjects.umbrellaIronRod = null;
        ModObjects.umbrellaGoldRod = null;
        ModObjects.umbrellaDiamondRod = null;
        ModObjects.creativeUmbrella = null;
    }
}
