// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.init;

import java.util.HashSet;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.verdantartifice.thaumicwonders.common.items.consumables.ItemLetheWater;
import com.verdantartifice.thaumicwonders.common.items.consumables.ItemPanacea;
import com.verdantartifice.thaumicwonders.common.items.plants.ItemVishroomSpore;
import com.verdantartifice.thaumicwonders.common.items.plants.ItemCinderpearlSeed;
import com.verdantartifice.thaumicwonders.common.items.plants.ItemShimmerleafSeed;
import com.verdantartifice.thaumicwonders.common.items.consumables.ItemPrimalArrow;
import com.verdantartifice.thaumicwonders.common.items.tools.ItemBoneBow;
import com.verdantartifice.thaumicwonders.common.items.baubles.ItemCleansingCharm;
import com.verdantartifice.thaumicwonders.common.items.armor.ItemNightVisionGoggles;
import com.verdantartifice.thaumicwonders.common.items.misc.ItemStructureDiviner;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.verdantartifice.thaumicwonders.common.items.armor.ItemVoidFortressArmor;
import com.verdantartifice.thaumicwonders.common.items.catalysts.ItemAlienistStone;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;
import com.verdantartifice.thaumicwonders.common.items.catalysts.ItemTransmuterStone;
import com.verdantartifice.thaumicwonders.common.items.catalysts.ItemAlchemistStone;
import com.verdantartifice.thaumicwonders.common.items.misc.ItemTimewinder;
import com.verdantartifice.thaumicwonders.common.items.entities.ItemFlyingCarpet;
import com.verdantartifice.thaumicwonders.common.items.tools.ItemPrimalDestroyer;
import com.verdantartifice.thaumicwonders.common.items.misc.ItemDisjunctionCloth;
import net.minecraftforge.registries.IForgeRegistry;
import com.verdantartifice.thaumicwonders.common.items.base.IVariantItem;
import net.minecraft.item.Item;
import java.util.Set;

public class InitItems
{
    public static final Set<Item> ITEMS;
    public static final Set<IVariantItem> ITEM_VARIANT_HOLDERS;
    
    public static void initItems(final IForgeRegistry<Item> forgeRegistry) {
        registerItem(forgeRegistry, new ItemDisjunctionCloth());
        registerItem(forgeRegistry, (Item)new ItemPrimalDestroyer());
        registerItem(forgeRegistry, new ItemFlyingCarpet());
        registerItem(forgeRegistry, (Item)new ItemTimewinder());
        registerItem(forgeRegistry, new ItemAlchemistStone());
        registerItem(forgeRegistry, new ItemTransmuterStone());
        registerItem(forgeRegistry, new ItemTW("eldritch_cluster", new String[] { "iron", "gold", "copper", "tin", "silver", "lead", "cinnabar", "quartz", "void" }));
        registerItem(forgeRegistry, new ItemAlienistStone());
        registerItem(forgeRegistry, (Item)new ItemVoidFortressArmor("void_fortress_helm", ItemVoidFortressArmor.MATERIAL, 4, EntityEquipmentSlot.HEAD));
        registerItem(forgeRegistry, (Item)new ItemVoidFortressArmor("void_fortress_chest", ItemVoidFortressArmor.MATERIAL, 4, EntityEquipmentSlot.CHEST));
        registerItem(forgeRegistry, (Item)new ItemVoidFortressArmor("void_fortress_legs", ItemVoidFortressArmor.MATERIAL, 4, EntityEquipmentSlot.LEGS));
        registerItem(forgeRegistry, new ItemStructureDiviner());
        registerItem(forgeRegistry, (Item)new ItemNightVisionGoggles());
        registerItem(forgeRegistry, new ItemCleansingCharm());
        registerItem(forgeRegistry, (Item)new ItemBoneBow());
        registerItem(forgeRegistry, (Item)new ItemPrimalArrow());
        registerItem(forgeRegistry, new ItemTW("primordial_grain"));
        registerItem(forgeRegistry, (Item)new ItemShimmerleafSeed());
        registerItem(forgeRegistry, (Item)new ItemCinderpearlSeed());
        registerItem(forgeRegistry, (Item)new ItemVishroomSpore());
        registerItem(forgeRegistry, (Item)new ItemPanacea());
        registerItem(forgeRegistry, new ItemLetheWater());
    }
    
    private static void registerItem(final IForgeRegistry<Item> forgeRegistry, final Item item) {
        forgeRegistry.register((IForgeRegistryEntry)item);
        if (item.func_77614_k() && item instanceof IVariantItem) {
            InitItems.ITEM_VARIANT_HOLDERS.add((IVariantItem)item);
        }
        else {
            InitItems.ITEMS.add(item);
        }
    }
    
    static {
        ITEMS = new HashSet<Item>();
        ITEM_VARIANT_HOLDERS = new HashSet<IVariantItem>();
    }
}
