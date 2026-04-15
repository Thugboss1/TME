// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStackSimple;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ItemWaterBowl extends ItemMod
{
    public ItemWaterBowl() {
        super("waterBowl");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new Handler(stack);
    }
    
    private static class Handler extends FluidHandlerItemStackSimple.SwapEmpty
    {
        private Handler(final ItemStack stack) {
            super(stack, new ItemStack(Items.field_151054_z), 1000);
            this.setFluid(new FluidStack(FluidRegistry.WATER, 1000));
        }
        
        public boolean canFillFluidType(final FluidStack fluid) {
            return false;
        }
        
        public boolean canDrainFluidType(final FluidStack fluid) {
            return fluid.getFluid() == FluidRegistry.WATER;
        }
    }
}
