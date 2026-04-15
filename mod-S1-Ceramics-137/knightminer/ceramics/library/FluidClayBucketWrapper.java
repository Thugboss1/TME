// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library;

import net.minecraft.item.Item;
import javax.annotation.Nullable;
import knightminer.ceramics.Ceramics;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.wrappers.FluidBucketWrapper;

public class FluidClayBucketWrapper extends FluidBucketWrapper
{
    public FluidClayBucketWrapper(final ItemStack container) {
        super(container);
    }
    
    @Nullable
    public FluidStack getFluid() {
        return Ceramics.clayBucket.getFluid(this.container);
    }
    
    protected void setFluid(final FluidStack stack) {
        if (stack == null) {
            if (Ceramics.clayBucket.doesBreak(this.container)) {
                this.container = ItemStack.field_190927_a;
            }
            else {
                this.container = new ItemStack((Item)Ceramics.clayBucket);
            }
        }
        else {
            this.container = Ceramics.clayBucket.withFluid(stack.getFluid());
        }
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (this.container.func_190916_E() != 1 || resource == null || resource.amount < 1000 || Ceramics.clayBucket.hasFluid(this.container) || !this.canFillFluidType(resource)) {
            return 0;
        }
        if (doFill) {
            this.setFluid(resource);
        }
        return 1000;
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        return (Config.bucketHotFluids || !Ceramics.clayBucket.doesBreak(fluid)) && super.canFillFluidType(fluid);
    }
}
