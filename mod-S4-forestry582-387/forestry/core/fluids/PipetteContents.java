// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

public class PipetteContents
{
    private final FluidStack contents;
    
    @Nullable
    public static PipetteContents create(final ItemStack itemStack) {
        final FluidStack contents = FluidUtil.getFluidContained(itemStack);
        if (contents == null) {
            return null;
        }
        return new PipetteContents(contents);
    }
    
    public PipetteContents(final FluidStack contents) {
        this.contents = contents;
    }
    
    public FluidStack getContents() {
        return this.contents;
    }
    
    public boolean isFull() {
        return this.contents.amount >= 1000;
    }
    
    public void addTooltip(final List<String> list) {
        String descr = this.contents.getFluid().getLocalizedName(this.contents);
        descr = descr + " (" + this.contents.amount + " mb)";
        list.add(descr);
    }
}
