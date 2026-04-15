// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.villagers;

import net.minecraft.village.MerchantRecipe;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import java.util.Iterator;
import java.util.List;
import gnu.trove.procedure.TObjectIntProcedure;
import java.util.LinkedList;
import net.minecraft.potion.PotionUtils;
import net.minecraftforge.common.brewing.AbstractBrewingRecipe;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraft.potion.PotionHelper;
import com.google.common.collect.HashMultimap;
import net.minecraft.init.PotionTypes;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraft.potion.PotionType;
import net.minecraft.item.Item;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.compatibility.VillagerTradeCompat;

public class EmeraldForPotions implements VillagerTradeCompat
{
    private static final TObjectIntHashMap<Item> potionItemCost;
    private static final Item[] potionItems;
    static TObjectIntHashMap<PotionType> potionLevels;
    static int size;
    final boolean buyingPotions;
    
    public EmeraldForPotions(final boolean buyingPotions) {
        this.buyingPotions = buyingPotions;
    }
    
    public static TObjectIntHashMap<PotionType> getCraftLevels() {
        final List<IBrewingRecipe> recipes = BrewingRecipeRegistry.getRecipes();
        TObjectIntHashMap<PotionType> potionLevels = EmeraldForPotions.potionLevels;
        if (potionLevels != null && EmeraldForPotions.size == recipes.size()) {
            return potionLevels;
        }
        potionLevels = (TObjectIntHashMap<PotionType>)new TObjectIntHashMap();
        potionLevels.put((Object)PotionTypes.field_185229_a, 0);
        potionLevels.put((Object)PotionTypes.field_185230_b, 0);
        final HashMultimap<PotionType, PotionType> potionChildren = (HashMultimap<PotionType, PotionType>)HashMultimap.create();
        for (final PotionHelper.MixPredicate<PotionType> predicate : PotionHelper.field_185213_a) {
            potionChildren.put((Object)CompatHelper112.getPotionInput(predicate), (Object)CompatHelper112.getPotionOutput(predicate));
        }
        for (final IBrewingRecipe recipe : recipes) {
            if (recipe instanceof AbstractBrewingRecipe) {
                final AbstractBrewingRecipe brewingRecipe = (AbstractBrewingRecipe)recipe;
                if (!PotionHelper.field_185216_d.apply((Object)brewingRecipe.getInput())) {
                    continue;
                }
                final PotionType typeInput = PotionUtils.func_185191_c(brewingRecipe.getInput());
                if (!PotionHelper.field_185216_d.apply((Object)brewingRecipe.getOutput())) {
                    continue;
                }
                final PotionType typeOutput = PotionUtils.func_185191_c(brewingRecipe.getInput());
                potionChildren.put((Object)typeInput, (Object)typeOutput);
            }
        }
        final LinkedList<PotionType> toProcess = new LinkedList<PotionType>();
        toProcess.add(PotionTypes.field_185230_b);
        PotionType type;
        while ((type = toProcess.poll()) != null) {
            final int i = potionLevels.get((Object)type);
            for (final PotionType child : potionChildren.get((Object)type)) {
                if (potionLevels.containsKey((Object)child)) {
                    continue;
                }
                potionLevels.put((Object)child, i + 1);
                toProcess.add(child);
            }
        }
        potionLevels.retainEntries((TObjectIntProcedure)new TObjectIntProcedure<PotionType>() {
            public boolean execute(final PotionType a, final int b) {
                return b > 0;
            }
        });
        EmeraldForPotions.potionLevels = potionLevels;
        EmeraldForPotions.size = recipes.size();
        return potionLevels;
    }
    
    @Override
    public void addMerchantRecipeBase(final MerchantRecipeList recipeList, final Random random) {
        final TObjectIntHashMap<PotionType> craftLevels = getCraftLevels();
        final PotionType potionType = CollectionHelper.getRandomElement((Iterable<PotionType>)craftLevels.keySet(), random);
        final Item potionItem = EmeraldForPotions.potionItems[random.nextInt(EmeraldForPotions.potionItems.length)];
        final ItemStack result = PotionUtils.func_185188_a(new ItemStack(potionItem), potionType);
        final int level = craftLevels.get((Object)potionType);
        if (this.buyingPotions) {
            int i = level >> 1;
            if (i == 0) {
                return;
            }
            i = i + random.nextInt(i) + (EmeraldForPotions.potionItemCost.get((Object)potionItem) >> 1);
            if (i > 0) {
                recipeList.add((Object)new MerchantRecipe(result, new ItemStack(Items.field_151166_bC, i)));
            }
        }
        else {
            int i = 1 + level;
            i = i + random.nextInt(i) + EmeraldForPotions.potionItemCost.get((Object)potionItem);
            recipeList.add((Object)new MerchantRecipe(new ItemStack(Items.field_151166_bC, i), result));
        }
    }
    
    static {
        potionItems = new Item[] { (Item)Items.field_151068_bn, (Item)Items.field_151068_bn, (Item)Items.field_151068_bn, (Item)Items.field_151068_bn, (Item)Items.field_185155_bH, (Item)Items.field_185155_bH, (Item)Items.field_185156_bI };
        EmeraldForPotions.size = 0;
        (potionItemCost = new TObjectIntHashMap()).put((Object)Items.field_151068_bn, 0);
        EmeraldForPotions.potionItemCost.put((Object)Items.field_185155_bH, 2);
        EmeraldForPotions.potionItemCost.put((Object)Items.field_185156_bI, 8);
    }
}
