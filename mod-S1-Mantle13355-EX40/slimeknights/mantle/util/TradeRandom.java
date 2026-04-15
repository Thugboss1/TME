// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.ItemStack;

public class TradeRandom extends TradeGeneric
{
    private ItemStack[] inputs;
    private ItemStack[] outputs;
    
    public TradeRandom(final ItemStack[] inputs, final EntityVillager.PriceInfo inputPrice, final ItemStack[] outputs, final EntityVillager.PriceInfo outputPrice) {
        super(ItemStack.field_190927_a, inputPrice, ItemStack.field_190927_a, outputPrice);
        this.inputs = inputs;
        this.outputs = outputs;
    }
    
    public TradeRandom(final ItemStack[] inputs, final EntityVillager.PriceInfo inputPrice, final EntityVillager.PriceInfo outputPrice) {
        this(inputs, inputPrice, null, outputPrice);
    }
    
    public TradeRandom(final EntityVillager.PriceInfo inputPrice, final ItemStack[] outputs, final EntityVillager.PriceInfo outputPrice) {
        this(null, inputPrice, outputs, outputPrice);
    }
    
    @Nonnull
    @Override
    protected ItemStack getOutput(final Random random) {
        if (this.outputs == null) {
            return super.getOutput(random);
        }
        final int i = random.nextInt(this.outputs.length);
        return this.outputs[i].func_77946_l();
    }
    
    @Nonnull
    @Override
    protected ItemStack getInput(final Random random) {
        if (this.inputs == null) {
            return super.getInput(random);
        }
        final int i = random.nextInt(this.inputs.length);
        return this.inputs[i].func_77946_l();
    }
}
