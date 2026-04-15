// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.device;

import gnu.trove.iterator.TObjectIntIterator;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class XpCollectorManager
{
    private static TObjectIntHashMap<ComparableItemStack> catalystMap;
    private static TObjectIntHashMap<ComparableItemStack> catalystFactorMap;
    
    public static int getCatalystXp(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return XpCollectorManager.catalystMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static int getCatalystFactor(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return XpCollectorManager.catalystFactorMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static void initialize() {
        addCatalyst(new ItemStack(Blocks.field_150425_aM), 50, 50);
        addCatalyst(new ItemStack(Items.field_151100_aR, 1, 4), 100, 100);
        addCatalyst(ItemMaterial.dustMana, 200, 150);
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempCatalystMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(XpCollectorManager.catalystMap.size());
        final TObjectIntHashMap<ComparableItemStack> tempCatalystFactorMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(XpCollectorManager.catalystFactorMap.size());
        TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)XpCollectorManager.catalystMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempCatalystMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        it = (TObjectIntIterator<ComparableItemStack>)XpCollectorManager.catalystFactorMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempCatalystFactorMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        XpCollectorManager.catalystMap.clear();
        XpCollectorManager.catalystFactorMap.clear();
        XpCollectorManager.catalystMap = tempCatalystMap;
        XpCollectorManager.catalystFactorMap = tempCatalystFactorMap;
    }
    
    private static void addCatalyst(final ItemStack catalyst, final int xp, final int factor) {
        XpCollectorManager.catalystMap.put((Object)new ComparableItemStack(catalyst), xp);
        XpCollectorManager.catalystFactorMap.put((Object)new ComparableItemStack(catalyst), factor);
    }
    
    private static void removeCatalyst(final ItemStack catalyst) {
        XpCollectorManager.catalystMap.remove((Object)new ComparableItemStack(catalyst));
        XpCollectorManager.catalystFactorMap.remove((Object)new ComparableItemStack(catalyst));
    }
    
    static {
        XpCollectorManager.catalystMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        XpCollectorManager.catalystFactorMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
    }
}
