// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.block;

import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.block.BlockBloodTank;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.tile.TileBloodTank;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockBloodTank extends ItemBlock
{
    public ItemBlockBloodTank(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int meta) {
        return meta;
    }
    
    public String func_77653_i(final ItemStack stack) {
        final FluidStack fluidStack = FluidStack.loadFluidStackFromNBT(stack.func_77978_p());
        if (fluidStack != null) {
            return super.func_77653_i(stack) + " " + TextHelper.localizeEffect("tooltip.bloodmagic.tier", stack.func_77952_i() + 1) + " (" + fluidStack.getLocalizedName() + ")";
        }
        return super.func_77653_i(stack) + " " + TextHelper.localizeEffect("tooltip.bloodmagic.tier", stack.func_77952_i() + 1);
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.tier", stack.func_77952_i() + 1));
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.fluid.capacity", this.getCapacity(stack)));
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Fluid")) {
            final FluidStack fluidStack = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("Fluid"));
            if (fluidStack != null) {
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.fluid.type", fluidStack.getLocalizedName()));
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.fluid.amount", fluidStack.amount, this.getCapacity(stack)));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        for (int i = 0; i < TileBloodTank.CAPACITIES.length; ++i) {
            list.add((Object)new ItemStack((Item)this, 1, i));
        }
    }
    
    public int getCapacity(final ItemStack container) {
        final int meta = MathHelper.func_76125_a(container.func_77952_i(), 0, TileBloodTank.CAPACITIES.length - 1);
        return (!container.func_190926_b() && Block.func_149634_a(container.func_77973_b()) instanceof BlockBloodTank) ? (TileBloodTank.CAPACITIES[meta] * 1000) : 0;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemStack(stack, this.getCapacity(stack));
    }
}
