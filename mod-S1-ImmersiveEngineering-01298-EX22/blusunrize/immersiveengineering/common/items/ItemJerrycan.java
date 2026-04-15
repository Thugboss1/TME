// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemJerrycan extends ItemIEBase
{
    public ItemJerrycan() {
        super("jerrycan", 1, new String[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final FluidStack fs = FluidUtil.getFluidContained(stack);
        if (fs != null) {
            final TextFormatting rarity = (fs.getFluid().getRarity() == EnumRarity.COMMON) ? TextFormatting.GRAY : fs.getFluid().getRarity().field_77937_e;
            list.add(rarity + fs.getLocalizedName() + TextFormatting.GRAY + ": " + fs.amount + "/" + 10000 + "mB");
        }
        else {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drill.empty", new Object[0]));
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity == null || !tileEntity.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
            FluidStack fs = FluidUtil.getFluidContained(stack);
            if (Utils.placeFluidBlock(world, pos.func_177972_a(side), fs)) {
                if (fs.amount <= 0) {
                    fs = null;
                }
                ItemNBTHelper.setFluidStack(stack, "Fluid", fs);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return ItemNBTHelper.hasKey(stack, "jerrycanDrain") || FluidUtil.getFluidContained(stack) != null;
    }
    
    public ItemStack getContainerItem(final ItemStack stack) {
        ItemStack compare = stack;
        if (stack.func_190926_b()) {
            stack.func_190917_f(1);
            compare = stack.func_77946_l();
            stack.func_190918_g(1);
        }
        if (ItemNBTHelper.hasKey(compare, "jerrycanDrain")) {
            final ItemStack ret = compare.func_77946_l();
            final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(ret);
            handler.drain(ItemNBTHelper.getInt(ret, "jerrycanDrain"), true);
            ItemNBTHelper.remove(ret, "jerrycanDrain");
            return ret;
        }
        if (FluidUtil.getFluidContained(compare) != null) {
            final ItemStack ret = compare.func_77946_l();
            final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(ret);
            handler.drain(1000, true);
            return ret;
        }
        return stack;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new FluidHandlerItemStack(stack, 10000);
        }
        return null;
    }
}
