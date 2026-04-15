// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.items;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.tileentity.TileEntity;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import flaxbeard.immersivepetroleum.api.crafting.LubricantHandler;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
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
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemOilCan extends ItemIPBase
{
    public ItemOilCan(final String name) {
        super(name, 1, new String[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final FluidStack fs = FluidUtil.getFluidContained(stack);
        if (fs != null) {
            final TextFormatting rarity = (fs.getFluid().getRarity() == EnumRarity.COMMON) ? TextFormatting.GRAY : fs.getFluid().getRarity().field_77937_e;
            tooltip.add(rarity + fs.getLocalizedName() + TextFormatting.GRAY + ": " + fs.amount + "/" + 8000 + "mB");
        }
        else {
            tooltip.add(I18n.func_135052_a("desc.immersiveengineering.flavour.drill.empty", new Object[0]));
        }
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase target, final EnumHand hand) {
        if (target instanceof EntityIronGolem) {
            final EntityIronGolem golem = (EntityIronGolem)target;
            final FluidHandlerItemStack handler = (FluidHandlerItemStack)FluidUtil.getFluidHandler(stack);
            if (handler.getFluid() != null && LubricantHandler.isValidLube(handler.getFluid().getFluid())) {
                final int amountNeeded = LubricantHandler.getLubeAmount(handler.getFluid().getFluid()) * 5 * 20;
                if (handler.getFluid().amount >= amountNeeded) {
                    player.func_184185_a(SoundEvents.field_187624_K, 1.0f, 1.0f);
                    golem.func_70606_j(Math.max(golem.func_110143_aJ() + 2.0f, golem.func_110138_aP()));
                    golem.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 1200, 1));
                    golem.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 1200, 1));
                    if (!player.func_184812_l_()) {
                        handler.drain(amountNeeded, true);
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        this.func_111207_a(stack, null, target, EnumHand.MAIN_HAND);
        return true;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        EnumActionResult ret = EnumActionResult.PASS;
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity != null && tileEntity.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
            if (FluidUtil.interactWithFluidHandler(player, hand, (IFluidHandler)tileEntity.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null))) {
                ret = EnumActionResult.SUCCESS;
            }
            else {
                ret = EnumActionResult.FAIL;
            }
        }
        else {
            final FluidHandlerItemStack handler = (FluidHandlerItemStack)FluidUtil.getFluidHandler(stack);
            if (handler.getFluid() != null && LubricantHandler.isValidLube(handler.getFluid().getFluid())) {
                final int amountNeeded = LubricantHandler.getLubeAmount(handler.getFluid().getFluid()) * 5 * 20;
                if (handler.getFluid().amount >= amountNeeded && LubricatedHandler.lubricateTile(world.func_175625_s(pos), 600)) {
                    player.func_184185_a(SoundEvents.field_187624_K, 1.0f, 1.0f);
                    if (!player.func_184812_l_()) {
                        handler.drain(amountNeeded, true);
                    }
                }
            }
        }
        return ret;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return ItemNBTHelper.hasKey(stack, "jerrycanDrain") || FluidUtil.getFluidContained(stack) != null;
    }
    
    public ItemStack getContainerItem(final ItemStack stack) {
        if (ItemNBTHelper.hasKey(stack, "jerrycanDrain")) {
            final ItemStack ret = stack.func_77946_l();
            final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(ret);
            handler.drain(ItemNBTHelper.getInt(ret, "jerrycanDrain"), true);
            ItemNBTHelper.remove(ret, "jerrycanDrain");
            return ret;
        }
        if (FluidUtil.getFluidContained(stack) != null) {
            final ItemStack ret = stack.func_77946_l();
            final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler(ret);
            handler.drain(1000, true);
            return ret;
        }
        return stack;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidHandlerItemStack(stack, 8000) {
            public boolean canFillFluidType(final FluidStack fluid) {
                return fluid != null && LubricantHandler.isValidLube(fluid.getFluid());
            }
        };
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
}
