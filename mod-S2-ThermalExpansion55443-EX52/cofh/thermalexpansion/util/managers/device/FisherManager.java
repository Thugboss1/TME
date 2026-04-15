// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.device;

import java.util.ArrayList;
import gnu.trove.iterator.TObjectIntIterator;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemBait;
import cofh.core.util.helpers.MathHelper;
import cofh.core.inventory.ComparableItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.item.ItemStack;
import java.util.List;

public class FisherManager
{
    private static List<ItemStack> fishList;
    private static List<Integer> weightList;
    private static int totalWeight;
    private static TObjectIntHashMap<ComparableItemStack> baitMap;
    
    public static boolean isValidBait(final ItemStack stack) {
        return !stack.func_190926_b() && FisherManager.baitMap.contains((Object)new ComparableItemStack(stack));
    }
    
    public static ItemStack getFish() {
        int roll = MathHelper.RANDOM.nextInt(FisherManager.totalWeight);
        for (int i = 0; i < FisherManager.weightList.size(); ++i) {
            roll -= FisherManager.weightList.get(i);
            if (roll < 0) {
                return FisherManager.fishList.get(i);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static int getBaitMultiplier(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        return FisherManager.baitMap.get((Object)new ComparableItemStack(stack));
    }
    
    public static void initialize() {
        addBait(ItemBait.baitBasic, 2);
        addBait(ItemBait.baitRich, 3);
        addBait(ItemBait.baitFlux, 4);
        addFish(new ItemStack(Items.field_151115_aP, 1, 0), 120);
        addFish(new ItemStack(Items.field_151115_aP, 1, 1), 50);
        addFish(new ItemStack(Items.field_151115_aP, 1, 2), 4);
        addFish(new ItemStack(Items.field_151115_aP, 1, 3), 26);
        loadMappings();
    }
    
    public static void loadMappings() {
    }
    
    public static boolean addFish(final ItemStack fish, final int weight) {
        if (fish.func_190926_b() || weight <= 0) {
            return false;
        }
        FisherManager.fishList.add(ItemHelper.cloneStack(fish, 1));
        FisherManager.weightList.add(weight);
        FisherManager.totalWeight += weight;
        return true;
    }
    
    public static void refresh() {
        final TObjectIntHashMap<ComparableItemStack> tempBaitMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap(FisherManager.baitMap.size());
        final TObjectIntIterator<ComparableItemStack> it = (TObjectIntIterator<ComparableItemStack>)FisherManager.baitMap.iterator();
        while (it.hasNext()) {
            it.advance();
            tempBaitMap.put((Object)new ComparableItemStack(((ComparableItemStack)it.key()).toItemStack()), it.value());
        }
        FisherManager.baitMap.clear();
        FisherManager.baitMap = tempBaitMap;
    }
    
    public static void addBait(final ItemStack bait, final int multiplier) {
        FisherManager.baitMap.put((Object)new ComparableItemStack(bait), multiplier);
    }
    
    static {
        FisherManager.fishList = new ArrayList<ItemStack>();
        FisherManager.weightList = new ArrayList<Integer>();
        FisherManager.baitMap = (TObjectIntHashMap<ComparableItemStack>)new TObjectIntHashMap();
    }
}
