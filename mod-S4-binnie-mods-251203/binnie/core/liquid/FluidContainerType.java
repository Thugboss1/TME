// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.Fluid;
import binnie.core.Mods;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import javax.annotation.Nullable;

public enum FluidContainerType
{
    CAPSULE, 
    REFRACTORY, 
    CAN, 
    GLASS, 
    CYLINDER;
    
    @Nullable
    private ItemFluidContainer item;
    
    public static FluidContainerType[] getBinnieContainers() {
        return new FluidContainerType[] { FluidContainerType.GLASS, FluidContainerType.CYLINDER };
    }
    
    public int getMaxStackSize() {
        return 16;
    }
    
    public String getName() {
        return this.name().toLowerCase();
    }
    
    public String getDisplayName() {
        return I18N.localise("binniecore.item.container." + this.name().toLowerCase());
    }
    
    public void setItem(final ItemFluidContainer item) {
        this.item = item;
    }
    
    public ItemStack get(final int amount) {
        if (this.item == null) {
            throw new IllegalArgumentException("Null container item: " + this);
        }
        return new ItemStack((Item)this.item, amount);
    }
    
    public ItemStack getEmpty() {
        switch (this) {
            case CAN: {
                return Mods.Forestry.stack("can");
            }
            case CAPSULE: {
                return Mods.Forestry.stack("capsule");
            }
            case CYLINDER:
            case GLASS: {
                if (this.item != null) {
                    return new ItemStack((Item)this.item);
                }
                throw new IllegalArgumentException("Null container item: " + this);
            }
            case REFRACTORY: {
                return Mods.Forestry.stack("refractory");
            }
            default: {
                throw new IllegalArgumentException("Unknown container: " + this);
            }
        }
    }
    
    public ItemStack getFilled(final Fluid fluid) {
        ItemStack stack = this.getEmpty();
        stack = stack.func_77946_l();
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(stack);
        if (fluidHandler != null) {
            final int fill = fluidHandler.fill(new FluidStack(fluid, Integer.MAX_VALUE), true);
            if (fill > 0) {
                return stack;
            }
        }
        throw new IllegalStateException("Could not fill fluid handler for container: " + this);
    }
}
