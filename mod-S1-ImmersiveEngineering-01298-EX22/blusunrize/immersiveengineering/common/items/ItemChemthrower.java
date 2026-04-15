// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.IEItemFluidHandler;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntityChemthrowerShot;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.tool.ITool;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;

public class ItemChemthrower extends ItemUpgradeableTool implements IEItemInterfaces.IAdvancedFluidItem, IOBJModelCallback<ItemStack>, ITool
{
    public ItemChemthrower() {
        super("chemthrower", 1, "CHEMTHROWER", new String[0]);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final int cap = this.getCapacity(stack, 2000);
        if (!this.getUpgrades(stack).func_74767_n("multitank")) {
            list.add(this.formatFluidStack(this.getFluid(stack), cap));
        }
        else {
            for (int i = 0; i < 3; ++i) {
                list.add(((i > 0) ? "  " : "") + this.formatFluidStack(ItemNBTHelper.getFluidStack(stack, "Fluid" + ((i > 0) ? Integer.valueOf(i) : "")), cap));
            }
        }
    }
    
    private String formatFluidStack(final FluidStack fs, final int capacity) {
        if (fs != null) {
            final TextFormatting rarity = (fs.getFluid().getRarity() == EnumRarity.COMMON) ? TextFormatting.GRAY : fs.getFluid().getRarity().field_77937_e;
            return rarity + fs.getLocalizedName() + TextFormatting.GRAY + ": " + fs.amount + "/" + capacity + "mB";
        }
        return I18n.func_135052_a("desc.immersiveengineering.flavour.drill.empty", new Object[0]);
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumAction func_77661_b(final ItemStack p_77661_1_) {
        return EnumAction.NONE;
    }
    
    @Override
    public void removeFromWorkbench(final EntityPlayer player, final ItemStack stack) {
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (!world.field_72995_K) {
                ItemNBTHelper.setBoolean(stack, "ignite", !ItemNBTHelper.getBoolean(stack, "ignite"));
            }
        }
        else {
            player.func_184598_c(hand);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        final FluidStack fs = this.getFluid(stack);
        if (fs != null && fs.getFluid() != null) {
            final int duration = this.func_77626_a(stack) - count;
            final int consumed = Config.IEConfig.Tools.chemthrower_consumption;
            if (consumed * duration <= fs.amount) {
                final Vec3d v = player.func_70040_Z();
                final int split = 8;
                final boolean isGas = fs.getFluid().isGaseous() || ChemthrowerHandler.isGas(fs.getFluid());
                float scatter = isGas ? 0.15f : 0.05f;
                float range = isGas ? 0.5f : 1.0f;
                if (this.getUpgrades(stack).func_74767_n("focus")) {
                    range += 0.25f;
                    scatter -= 0.025f;
                }
                final boolean ignite = ChemthrowerHandler.isFlammable(fs.getFluid()) && ItemNBTHelper.getBoolean(stack, "ignite");
                for (int i = 0; i < split; ++i) {
                    final Vec3d vecDir = v.func_72441_c(player.func_70681_au().nextGaussian() * scatter, player.func_70681_au().nextGaussian() * scatter, player.func_70681_au().nextGaussian() * scatter);
                    final EntityChemthrowerShot chem = new EntityChemthrowerShot(player.field_70170_p, player, vecDir.field_72450_a * 0.25, vecDir.field_72448_b * 0.25, vecDir.field_72449_c * 0.25, fs);
                    chem.field_70159_w = player.field_70159_w + vecDir.field_72450_a * range;
                    chem.field_70181_x = player.field_70181_x + vecDir.field_72448_b * range;
                    chem.field_70179_y = player.field_70179_y + vecDir.field_72449_c * range;
                    if (!player.field_70122_E) {
                        player.field_70159_w -= vecDir.field_72450_a * 0.0025 * range;
                        player.field_70181_x -= vecDir.field_72448_b * 0.0025 * range;
                        player.field_70179_y -= vecDir.field_72449_c * 0.0025 * range;
                    }
                    if (ignite) {
                        chem.func_70015_d(10);
                    }
                    if (!player.field_70170_p.field_72995_K) {
                        player.field_70170_p.func_72838_d((Entity)chem);
                    }
                }
                if (count % 4 == 0) {
                    if (ignite) {
                        player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, IESounds.sprayFire, SoundCategory.PLAYERS, 0.5f, 1.5f);
                    }
                    else {
                        player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, IESounds.spray, SoundCategory.PLAYERS, 0.5f, 0.75f);
                    }
                }
            }
            else {
                player.func_184597_cx();
            }
        }
        else {
            player.func_184597_cx();
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase player, final int timeLeft) {
        final FluidStack fs = this.getFluid(stack);
        if (fs != null) {
            final int duration = this.func_77626_a(stack) - timeLeft;
            final FluidStack fluidStack = fs;
            fluidStack.amount -= Config.IEConfig.Tools.chemthrower_consumption * duration;
            if (fs.amount <= 0) {
                ItemNBTHelper.remove(stack, "Fluid");
            }
            else {
                ItemNBTHelper.setFluidStack(stack, "Fluid", fs);
            }
        }
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public void switchTank(final ItemStack stack, final boolean forward) {
        if (this.getUpgrades(stack).func_74767_n("multitank")) {
            final NBTTagCompound fluidTag = ItemNBTHelper.getTagCompound(stack, "Fluid");
            final NBTTagCompound fluidTag2 = ItemNBTHelper.getTagCompound(stack, "Fluid1");
            final NBTTagCompound fluidTag3 = ItemNBTHelper.getTagCompound(stack, "Fluid2");
            if (forward) {
                ItemNBTHelper.setTagCompound(stack, "Fluid", fluidTag3);
                ItemNBTHelper.setTagCompound(stack, "Fluid1", fluidTag);
                ItemNBTHelper.setTagCompound(stack, "Fluid2", fluidTag2);
            }
            else {
                ItemNBTHelper.setTagCompound(stack, "Fluid", fluidTag2);
                ItemNBTHelper.setTagCompound(stack, "Fluid1", fluidTag3);
                ItemNBTHelper.setTagCompound(stack, "Fluid2", fluidTag);
            }
        }
    }
    
    @Override
    public void finishUpgradeRecalculation(final ItemStack stack) {
        final FluidStack fs = this.getFluid(stack);
        if (fs != null && fs.amount > this.getCapacity(stack, 2000)) {
            fs.amount = this.getCapacity(stack, 2000);
            ItemNBTHelper.setFluidStack(stack, "Fluid", fs);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderGroup(final ItemStack stack, final String group) {
        if ("base".equals(group) || "grip".equals(group) || "cage".equals(group) || "tanks".equals(group)) {
            return true;
        }
        final NBTTagCompound upgrades = this.getUpgrades(stack);
        return ("large_tank".equals(group) && upgrades.func_74762_e("capacity") > 0) || ("multi_tank".equals(group) && upgrades.func_74767_n("multitank")) || "tank".equals(group);
    }
    
    @Override
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        if (slotChanged) {
            return true;
        }
        if (oldStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null) && newStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapperOld = (CapabilityShader.ShaderWrapper)oldStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            final CapabilityShader.ShaderWrapper wrapperNew = (CapabilityShader.ShaderWrapper)newStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (!ItemStack.func_77989_b(wrapperOld.getShaderItem(), wrapperNew.getShaderItem())) {
                return true;
            }
        }
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }
    
    @Override
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new IEItemStackHandler(stack) {
                IEItemFluidHandler fluids = new IEItemFluidHandler(stack, 2000);
                CapabilityShader.ShaderWrapper_Item shaders = new CapabilityShader.ShaderWrapper_Item("immersiveengineering:chemthrower", stack);
                
                @Override
                public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                    return capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY || capability == CapabilityShader.SHADER_CAPABILITY || super.hasCapability(capability, facing);
                }
                
                @Override
                public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
                    if (capability == CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY) {
                        return (T)this.fluids;
                    }
                    if (capability == CapabilityShader.SHADER_CAPABILITY) {
                        return (T)this.shaders;
                    }
                    return super.getCapability(capability, facing);
                }
            };
        }
        return null;
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 4;
    }
    
    @Override
    public int getCapacity(final ItemStack stack, final int baseCapacity) {
        return baseCapacity + this.getUpgrades(stack).func_74762_e("capacity");
    }
    
    @Override
    public boolean canModify(final ItemStack stack) {
        return true;
    }
    
    @Override
    public Slot[] getWorkbenchSlots(final Container container, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        return new Slot[] { (Slot)new IESlot.Upgrades(container, inv, 0, 80, 32, "CHEMTHROWER", stack, true), (Slot)new IESlot.Upgrades(container, inv, 1, 100, 32, "CHEMTHROWER", stack, true) };
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return true;
    }
}
