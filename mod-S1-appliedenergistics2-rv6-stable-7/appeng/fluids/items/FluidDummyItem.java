// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.items;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.ItemStack;
import appeng.items.AEBaseItem;

public class FluidDummyItem extends AEBaseItem
{
    public String func_77653_i(final ItemStack stack) {
        FluidStack fluidStack = this.getFluidStack(stack);
        if (fluidStack == null) {
            fluidStack = new FluidStack(FluidRegistry.WATER, 1000);
        }
        return fluidStack.getLocalizedName();
    }
    
    public FluidStack getFluidStack(final ItemStack is) {
        if (is.func_77942_o()) {
            final NBTTagCompound tag = is.func_77978_p();
            return FluidStack.loadFluidStackFromNBT(tag);
        }
        return null;
    }
    
    public void setFluidStack(final ItemStack is, final FluidStack fs) {
        if (fs == null) {
            is.func_77982_d((NBTTagCompound)null);
        }
        else {
            final NBTTagCompound tag = new NBTTagCompound();
            fs.writeToNBT(tag);
            is.func_77982_d(tag);
        }
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
    }
}
