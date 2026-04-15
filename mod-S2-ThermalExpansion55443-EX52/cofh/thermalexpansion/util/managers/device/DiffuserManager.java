// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.device;

import gnu.trove.iterator.TObjectIntIterator;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class DiffuserManager
{
    private static TObjectIntHashMap<ComparableItemStack> reagentAmpMap;
    private static TObjectIntHashMap<ComparableItemStack> reagentDurMap;
    
    public static boolean isValidReagent(final ItemStack stack) {
        return DiffuserManager.reagentAmpMap.containsKey((Object)new ComparableItemStack(stack));
    }
    
    public static int getReagentAmplifier(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return DiffuserManager.reagentAmpMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static int getReagentDuration(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return DiffuserManager.reagentDurMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static void initialize() {
        addReagent(new ItemStack(Items.field_151137_ax), 0, 1);
        addReagent(new ItemStack(Items.field_151114_aO), 1, 0);
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempAmpMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(DiffuserManager.reagentAmpMap.size());
        final TObjectIntHashMap<ComparableItemStack> tempDurMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(DiffuserManager.reagentDurMap.size());
        TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)DiffuserManager.reagentAmpMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempAmpMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        it = (TObjectIntIterator<ComparableItemStack>)DiffuserManager.reagentDurMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempDurMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        DiffuserManager.reagentAmpMap.clear();
        DiffuserManager.reagentDurMap.clear();
        DiffuserManager.reagentAmpMap = tempAmpMap;
        DiffuserManager.reagentDurMap = tempDurMap;
    }
    
    private static void addReagent(final ItemStack reagent, final int amp, final int dur) {
        DiffuserManager.reagentAmpMap.put((Object)new ComparableItemStack(reagent), amp);
        DiffuserManager.reagentDurMap.put((Object)new ComparableItemStack(reagent), dur);
    }
    
    private static void removeReagent(final ItemStack reagent) {
        DiffuserManager.reagentAmpMap.remove((Object)new ComparableItemStack(reagent));
        DiffuserManager.reagentDurMap.remove((Object)new ComparableItemStack(reagent));
    }
    
    static {
        DiffuserManager.reagentAmpMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
        DiffuserManager.reagentDurMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
    }
}
