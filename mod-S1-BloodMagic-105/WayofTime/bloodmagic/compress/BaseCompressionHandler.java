// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compress;

import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class BaseCompressionHandler extends CompressionHandler
{
    private final ItemStack required;
    private final ItemStack result;
    private final int leftover;
    
    public BaseCompressionHandler(final ItemStack input, final ItemStack output, final int remainder) {
        this.required = input;
        this.result = output;
        this.leftover = remainder;
    }
    
    public ItemStack getResultStack() {
        return this.result.func_77946_l();
    }
    
    public ItemStack getRequiredStack() {
        return this.required.func_77946_l();
    }
    
    @Override
    public ItemStack compressInventory(final ItemStack[] inv, final World world) {
        final int remaining = this.getRemainingNeeded(inv);
        if (remaining <= 0) {
            this.drainInventory(inv);
            return this.getResultStack();
        }
        return ItemStack.field_190927_a;
    }
    
    public int getRemainingNeeded(final ItemStack[] inv) {
        final int needed = this.required.func_190916_E();
        final int kept = this.getLeftover();
        return this.iterateThroughInventory(this.required, kept, inv, needed, true);
    }
    
    public int drainInventory(final ItemStack[] inv) {
        final int needed = this.required.func_190916_E();
        final int kept = this.getLeftover();
        return this.iterateThroughInventory(this.required, kept, inv, needed, true);
    }
    
    public int getLeftover() {
        return this.leftover;
    }
}
