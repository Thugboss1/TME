// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.apiculture.EnumBeeType;
import forestry.apiculture.genetics.BeeDefinition;
import net.minecraft.village.MerchantRecipe;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.IMerchant;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.apiculture.items.ItemHoneyComb;
import net.minecraft.entity.passive.EntityVillager;

public class VillagerApiaristTrades
{
    public static class GiveRandomCombsForItems implements EntityVillager.ITradeList
    {
        public final ItemHoneyComb honeyComb;
        public final ItemStack itemToBuy;
        @Nullable
        public final EntityVillager.PriceInfo buyInfo;
        @Nullable
        public final EntityVillager.PriceInfo priceInfo;
        
        public GiveRandomCombsForItems(final ItemHoneyComb honeyComb, final ItemStack stack, @Nullable final EntityVillager.PriceInfo buyInfo, @Nullable final EntityVillager.PriceInfo priceInfo) {
            this.honeyComb = honeyComb;
            this.itemToBuy = stack;
            this.buyInfo = buyInfo;
            this.priceInfo = priceInfo;
        }
        
        public void func_190888_a(final IMerchant p_190888_1_, final MerchantRecipeList recipeList, final Random random) {
            int sellAmount = 1;
            if (this.priceInfo != null) {
                sellAmount = this.priceInfo.func_179412_a(random);
            }
            int buyAmount = 1;
            if (this.buyInfo != null) {
                buyAmount = this.buyInfo.func_179412_a(random);
            }
            final ItemStack itemToBuy = this.itemToBuy.func_77946_l();
            itemToBuy.func_190920_e(buyAmount);
            final ItemStack randomComb = this.honeyComb.getRandomComb(sellAmount, random, false);
            if (!randomComb.func_190926_b()) {
                recipeList.add((Object)new MerchantRecipe(itemToBuy, randomComb));
            }
        }
    }
    
    public static class GiveRandomHiveDroneForItems implements EntityVillager.ITradeList
    {
        public final ItemStack buyingItemStack;
        @Nullable
        public final EntityVillager.PriceInfo buyingPriceInfo;
        public final ItemStack buyingItemStackTwo;
        @Nullable
        public final EntityVillager.PriceInfo buyingPriceItemTwoInfo;
        
        public GiveRandomHiveDroneForItems(final ItemStack buyingItemStack, @Nullable final EntityVillager.PriceInfo buyingPriceInfo, final ItemStack buyingItemStackTwo, @Nullable final EntityVillager.PriceInfo buyingPriceItemTwoInfo) {
            this.buyingItemStack = buyingItemStack;
            this.buyingPriceInfo = buyingPriceInfo;
            this.buyingItemStackTwo = buyingItemStackTwo;
            this.buyingPriceItemTwoInfo = buyingPriceItemTwoInfo;
        }
        
        public void func_190888_a(final IMerchant p_190888_1_, final MerchantRecipeList recipeList, final Random random) {
            int buyAmount = 1;
            if (this.buyingPriceInfo != null) {
                buyAmount = this.buyingPriceInfo.func_179412_a(random);
            }
            int buyTwoAmount = 1;
            if (this.buyingPriceItemTwoInfo != null) {
                buyTwoAmount = this.buyingPriceItemTwoInfo.func_179412_a(random);
            }
            final BeeDefinition[] forestryMundane = { BeeDefinition.FOREST, BeeDefinition.MEADOWS, BeeDefinition.MODEST, BeeDefinition.WINTRY, BeeDefinition.TROPICAL, BeeDefinition.MARSHY };
            final ItemStack randomHiveDrone = forestryMundane[random.nextInt(forestryMundane.length)].getMemberStack(EnumBeeType.DRONE);
            final ItemStack buyItemStack = this.buyingItemStack.func_77946_l();
            buyItemStack.func_190920_e(buyAmount);
            final ItemStack buyItemStackTwo = this.buyingItemStackTwo.func_77946_l();
            buyItemStackTwo.func_190920_e(buyTwoAmount);
            recipeList.add((Object)new MerchantRecipe(buyItemStack, buyItemStackTwo, randomHiveDrone));
        }
    }
}
