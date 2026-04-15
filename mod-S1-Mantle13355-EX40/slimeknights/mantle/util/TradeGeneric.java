// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.IMerchant;
import javax.annotation.Nonnull;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.passive.EntityVillager;

public class TradeGeneric implements EntityVillager.ITradeList
{
    private ItemStack input;
    private ItemStack input2;
    private ItemStack output;
    private EntityVillager.PriceInfo inputPrice;
    private EntityVillager.PriceInfo input2Price;
    private EntityVillager.PriceInfo outputPrice;
    
    public TradeGeneric(final ItemStack input, final EntityVillager.PriceInfo inputPrice, final ItemStack input2, final EntityVillager.PriceInfo input2Price, final ItemStack output, final EntityVillager.PriceInfo outputPrice) {
        this.input = input;
        this.inputPrice = inputPrice;
        this.input2 = input2;
        this.input2Price = input2Price;
        this.output = output;
        this.outputPrice = outputPrice;
    }
    
    public TradeGeneric(final ItemStack input, final EntityVillager.PriceInfo inputPrice, final ItemStack output, final EntityVillager.PriceInfo outputPrice) {
        this(input, inputPrice, ItemStack.field_190927_a, null, output, outputPrice);
    }
    
    public TradeGeneric(final ItemStack input, final EntityVillager.PriceInfo inputPrice, final EntityVillager.PriceInfo outputPrice) {
        this(input, inputPrice, ItemStack.field_190927_a, null, ItemStack.field_190927_a, outputPrice);
    }
    
    public TradeGeneric(final EntityVillager.PriceInfo inputPrice, final ItemStack output, final EntityVillager.PriceInfo outputPrice) {
        this(ItemStack.field_190927_a, inputPrice, ItemStack.field_190927_a, null, output, outputPrice);
    }
    
    @Nonnull
    protected ItemStack getInput(final Random random) {
        if (this.input.func_190926_b()) {
            return new ItemStack(Items.field_151166_bC);
        }
        return this.input.func_77946_l();
    }
    
    protected ItemStack getInput2(final Random random) {
        if (this.input2.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return this.input2.func_77946_l();
    }
    
    @Nonnull
    protected ItemStack getOutput(final Random random) {
        if (this.output.func_190926_b()) {
            return new ItemStack(Items.field_151166_bC);
        }
        return this.output.func_77946_l();
    }
    
    public void func_190888_a(final IMerchant merchant, final MerchantRecipeList recipeList, final Random random) {
        final ItemStack input = this.getInput(random);
        final ItemStack output = this.getOutput(random);
        int size = 1;
        if (this.inputPrice != null) {
            size = this.inputPrice.func_179412_a(random);
        }
        input.func_190920_e(size);
        size = 1;
        if (this.outputPrice != null) {
            size = this.outputPrice.func_179412_a(random);
        }
        output.func_190920_e(size);
        final ItemStack input2 = this.getInput2(random);
        if (!input2.func_190926_b()) {
            size = 1;
            if (this.input2Price != null) {
                size = this.input2Price.func_179412_a(random);
            }
            input2.func_190920_e(size);
        }
        recipeList.add((Object)new MerchantRecipe(input, input2, output));
    }
}
