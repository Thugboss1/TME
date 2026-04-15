// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.IMerchant;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.passive.EntityVillager;

public class VillagerTradeLists
{
    public static class GiveItemForItemAndEmerald implements EntityVillager.ITradeList
    {
        public final ItemStack buyingItemStack;
        public final ItemStack sellingItemstack;
        @Nullable
        public final EntityVillager.PriceInfo buyingPriceInfo;
        @Nullable
        public final EntityVillager.PriceInfo emeraldPriceInfo;
        @Nullable
        public final EntityVillager.PriceInfo sellingPriceInfo;
        
        public GiveItemForItemAndEmerald(final ItemStack buyingItemStack, @Nullable final EntityVillager.PriceInfo buyingPriceInfo, @Nullable final EntityVillager.PriceInfo emeraldPriceInfo, final ItemStack sellingItemstack, @Nullable final EntityVillager.PriceInfo sellingPriceInfo) {
            this.buyingItemStack = buyingItemStack;
            this.buyingPriceInfo = buyingPriceInfo;
            this.emeraldPriceInfo = emeraldPriceInfo;
            this.sellingItemstack = sellingItemstack;
            this.sellingPriceInfo = sellingPriceInfo;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            int buyAmount = 1;
            if (this.buyingPriceInfo != null) {
                buyAmount = this.buyingPriceInfo.func_179412_a(random);
            }
            int emeraldAmount = 1;
            if (this.emeraldPriceInfo != null) {
                emeraldAmount = this.emeraldPriceInfo.func_179412_a(random);
            }
            int sellAmount = 1;
            if (this.sellingPriceInfo != null) {
                sellAmount = this.sellingPriceInfo.func_179412_a(random);
            }
            final ItemStack buyItemStack = this.buyingItemStack.func_77946_l();
            buyItemStack.func_190920_e(buyAmount);
            final ItemStack sellItemStack = this.sellingItemstack.func_77946_l();
            sellItemStack.func_190920_e(sellAmount);
            recipeList.add((Object)new MerchantRecipe(buyItemStack, new ItemStack(Items.field_151166_bC, emeraldAmount, 0), sellItemStack));
        }
    }
    
    public static class GiveEmeraldForItems implements EntityVillager.ITradeList
    {
        public final ItemStack buyingItem;
        @Nullable
        public final EntityVillager.PriceInfo price;
        
        public GiveEmeraldForItems(final ItemStack itemIn, @Nullable final EntityVillager.PriceInfo priceIn) {
            this.buyingItem = itemIn;
            this.price = priceIn;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            int buyAmount = 1;
            if (this.price != null) {
                buyAmount = this.price.func_179412_a(random);
            }
            final ItemStack itemToBuy = this.buyingItem.func_77946_l();
            itemToBuy.func_190920_e(buyAmount);
            recipeList.add((Object)new MerchantRecipe(itemToBuy, Items.field_151166_bC));
        }
    }
    
    public static class GiveItemForEmeralds implements EntityVillager.ITradeList
    {
        public final ItemStack itemToSell;
        @Nullable
        public final EntityVillager.PriceInfo emeraldPriceInfo;
        @Nullable
        public final EntityVillager.PriceInfo sellInfo;
        
        public GiveItemForEmeralds(@Nullable final EntityVillager.PriceInfo emeraldPriceInfo, final ItemStack itemToSell, @Nullable final EntityVillager.PriceInfo sellInfo) {
            this.emeraldPriceInfo = emeraldPriceInfo;
            this.itemToSell = itemToSell;
            this.sellInfo = sellInfo;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            int i = 1;
            if (this.sellInfo != null) {
                i = this.sellInfo.func_179412_a(random);
            }
            int j = 1;
            if (this.emeraldPriceInfo != null) {
                j = this.emeraldPriceInfo.func_179412_a(random);
            }
            final ItemStack sellStack = this.itemToSell.func_77946_l();
            sellStack.func_190920_e(i);
            final ItemStack emeralds = new ItemStack(Items.field_151166_bC, j);
            recipeList.add((Object)new MerchantRecipe(emeralds, sellStack));
        }
    }
    
    public static class GiveItemForLogsAndEmeralds implements EntityVillager.ITradeList
    {
        public final ItemStack itemToSell;
        public final EntityVillager.PriceInfo itemInfo;
        public final EntityVillager.PriceInfo logsInfo;
        public final EntityVillager.PriceInfo emeraldsInfo;
        
        public GiveItemForLogsAndEmeralds(final ItemStack itemToSell, final EntityVillager.PriceInfo itemInfo, final EntityVillager.PriceInfo logsInfo, final EntityVillager.PriceInfo emeraldsInfo) {
            this.itemToSell = itemToSell;
            this.itemInfo = itemInfo;
            this.logsInfo = logsInfo;
            this.emeraldsInfo = emeraldsInfo;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            final int itemAmount = this.itemInfo.func_179412_a(random);
            final int emeraldsAmount = this.emeraldsInfo.func_179412_a(random);
            final int logsAmount = this.logsInfo.func_179412_a(random);
            final ItemStack itemToSell = this.itemToSell.func_77946_l();
            itemToSell.func_190920_e(itemAmount);
            int logMeta = random.nextInt(6);
            Block log;
            if (logMeta < 4) {
                log = Blocks.field_150364_r;
            }
            else {
                log = Blocks.field_150363_s;
                logMeta -= 4;
            }
            final ItemStack randomLog = new ItemStack(log, logsAmount, logMeta);
            recipeList.add((Object)new MerchantRecipe(randomLog, new ItemStack(Items.field_151166_bC, emeraldsAmount), itemToSell));
        }
    }
    
    public static class GiveItemForTwoItems implements EntityVillager.ITradeList
    {
        public final ItemStack buyingItemStack;
        @Nullable
        public final EntityVillager.PriceInfo buyingPriceInfo;
        public final ItemStack buyingItemStackTwo;
        @Nullable
        public final EntityVillager.PriceInfo buyingPriceItemTwoInfo;
        public final ItemStack sellingItemstack;
        @Nullable
        public final EntityVillager.PriceInfo sellingPriceInfo;
        
        public GiveItemForTwoItems(final ItemStack buyingItemStack, @Nullable final EntityVillager.PriceInfo buyingPriceInfo, final ItemStack buyingItemStackTwo, @Nullable final EntityVillager.PriceInfo buyingPriceItemTwoInfo, final ItemStack sellingItemstack, @Nullable final EntityVillager.PriceInfo sellingPriceInfo) {
            this.buyingItemStack = buyingItemStack;
            this.buyingPriceInfo = buyingPriceInfo;
            this.buyingItemStackTwo = buyingItemStackTwo;
            this.buyingPriceItemTwoInfo = buyingPriceItemTwoInfo;
            this.sellingItemstack = sellingItemstack;
            this.sellingPriceInfo = sellingPriceInfo;
        }
        
        public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
            int buyAmount = 1;
            if (this.buyingPriceInfo != null) {
                buyAmount = this.buyingPriceInfo.func_179412_a(random);
            }
            int buyTwoAmount = 1;
            if (this.buyingPriceItemTwoInfo != null) {
                buyTwoAmount = this.buyingPriceItemTwoInfo.func_179412_a(random);
            }
            int sellAmount = 1;
            if (this.sellingPriceInfo != null) {
                sellAmount = this.sellingPriceInfo.func_179412_a(random);
            }
            final ItemStack buyItemStack = this.buyingItemStack.func_77946_l();
            buyItemStack.func_190920_e(buyAmount);
            final ItemStack buyItemStackTwo = this.buyingItemStackTwo.func_77946_l();
            buyItemStackTwo.func_190920_e(buyTwoAmount);
            final ItemStack sellItemStack = this.sellingItemstack.func_77946_l();
            sellItemStack.func_190920_e(sellAmount);
            recipeList.add((Object)new MerchantRecipe(buyItemStack, buyItemStackTwo, sellItemStack));
        }
    }
}
