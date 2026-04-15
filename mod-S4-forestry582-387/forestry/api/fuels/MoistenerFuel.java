// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;

public class MoistenerFuel
{
    private final ItemStack item;
    private final ItemStack product;
    private final int moistenerValue;
    private final int stage;
    
    public MoistenerFuel(final ItemStack item, final ItemStack product, final int stage, final int moistenerValue) {
        Preconditions.checkNotNull((Object)item);
        Preconditions.checkNotNull((Object)product);
        Preconditions.checkArgument(!item.func_190926_b());
        Preconditions.checkArgument(!product.func_190926_b());
        this.item = item;
        this.product = product;
        this.stage = stage;
        this.moistenerValue = moistenerValue;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public ItemStack getProduct() {
        return this.product;
    }
    
    public int getMoistenerValue() {
        return this.moistenerValue;
    }
    
    public int getStage() {
        return this.stage;
    }
}
