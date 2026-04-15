// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.villagers;

import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.village.MerchantRecipe;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.village.MerchantRecipeList;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.compatibility.VillagerTradeCompat;

public class GenericTrade implements VillagerTradeCompat
{
    public static final ItemStack EMERALDS;
    public final ItemStack toBuy;
    public final ItemStack toBuySecond;
    public final ItemStack toSell;
    final int toBuyL;
    final int toBuyU;
    final int toBuySecondL;
    final int toBuySecondU;
    final int toSellL;
    final int toSellU;
    public int numToolUses;
    public int maxTrades;
    private boolean rewardsExp;
    
    public GenericTrade(final ItemStack toBuy, final ItemStack toSell) {
        this(toBuy, StackHelper.getStacksize(toBuy), StackHelper.getStacksize(toBuy), toSell);
    }
    
    public GenericTrade(final ItemStack toBuy, final int toBuyNo, final ItemStack toSell) {
        this(toBuy, toBuyNo, toBuyNo, toSell);
    }
    
    public GenericTrade(final ItemStack toBuy, final int toBuyL, final int toBuyU, final ItemStack toSell) {
        this(toBuy, toBuyL, toBuyU, toSell, StackHelper.getStacksize(toSell), StackHelper.getStacksize(toSell));
    }
    
    public GenericTrade(final ItemStack toBuy, final ItemStack toSell, final int toSellNo) {
        this(toBuy, toSell, toSellNo, toSellNo);
    }
    
    public GenericTrade(final ItemStack toBuy, final ItemStack toSell, final int toSellL, final int toSellU) {
        this(toBuy, StackHelper.getStacksize(toBuy), StackHelper.getStacksize(toBuy), toSell, toSellL, toSellU);
    }
    
    public GenericTrade(final ItemStack toBuy, final int toBuyNo, final ItemStack toSell, final int toSellNo) {
        this(toBuy, toBuyNo, toBuyNo, toSell, toSellNo, toSellNo);
    }
    
    public GenericTrade(final ItemStack toBuy, final int toBuyL, final int toBuyU, final ItemStack toSell, final int toSellL, final int toSellU) {
        this(toBuy, toBuyL, toBuyU, null, 0, 0, toSell, toSellL, toSellU);
    }
    
    public GenericTrade(final ItemStack toBuy, final int toBuyL, final int toBuyU, final ItemStack toBuySecond, final int toBuySecondL, final int toBuySecondU, final ItemStack toSell, final int toSellL, final int toSellU) {
        this.numToolUses = 0;
        this.maxTrades = 7;
        this.toBuy = toBuy;
        this.toBuyL = toBuyL;
        this.toBuyU = toBuyU;
        this.toBuySecond = toBuySecond;
        this.toBuySecondL = toBuySecondL;
        this.toBuySecondU = toBuySecondU;
        this.toSell = toSell;
        this.toSellL = toSellL;
        this.toSellU = toSellU;
    }
    
    public GenericTrade setMaxTrades(final int maxTrades) {
        this.maxTrades = maxTrades;
        return this;
    }
    
    @Override
    public void addMerchantRecipeBase(@Nonnull final MerchantRecipeList recipeList, @Nonnull final Random random) {
        final ItemStack buy = this.generate(this.toBuy, this.toBuyL, this.toBuyU, random);
        final ItemStack buySecond = this.generate(this.toBuySecond, this.toBuySecondL, this.toBuySecondU, random);
        final ItemStack sell = this.generate(this.toSell, this.toSellL, this.toSellU, random);
        final MerchantRecipe recipe = this.createRecipe(buy, buySecond, sell, this.numToolUses, this.maxTrades);
        recipeList.add((Object)recipe);
    }
    
    protected MerchantRecipe createRecipe(final ItemStack buy, final ItemStack buySecond, final ItemStack sell, final int numToolUses, final int maxTrades) {
        final MerchantRecipe merchantRecipe = new MerchantRecipe(buy, buySecond, sell, numToolUses, maxTrades);
        if (!this.rewardsExp) {
            final NBTTagCompound tags = merchantRecipe.func_77395_g();
            tags.func_74757_a("rewardExp", false);
            merchantRecipe.func_77390_a(tags);
        }
        return merchantRecipe;
    }
    
    protected ItemStack generate(final ItemStack stack, final int lower, final int upper, final Random rand) {
        if (StackHelper.isNull(stack)) {
            return StackHelper.empty();
        }
        int n;
        if (lower == upper) {
            n = lower;
        }
        else {
            n = lower + rand.nextInt(upper - lower);
        }
        final ItemStack copy = stack.func_77946_l();
        StackHelper.setStackSize(copy, n);
        return copy;
    }
    
    static {
        EMERALDS = new ItemStack(Items.field_151166_bC);
    }
}
