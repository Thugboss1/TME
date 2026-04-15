// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import cofh.core.util.capabilities.FluidContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.api.tileentity.IRedstoneControl;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.core.item.IEnchantableItem;
import cofh.api.fluid.IFluidContainerItem;
import cofh.thermalexpansion.block.ItemBlockTEBase;

public class ItemBlockTank extends ItemBlockTEBase implements IFluidContainerItem, IEnchantableItem
{
    public ItemBlockTank(final BlockCore block) {
        super(block);
        this.func_77625_d(1);
    }
    
    public boolean isLocked(final ItemStack stack) {
        return stack.func_77978_p().func_74767_n("Lock");
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        RedstoneControlHelper.setControl(stack, IRedstoneControl.ControlMode.DISABLED);
        stack.func_77978_p().func_74774_a("Level", (byte)level);
        return stack;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return "tile.thermalexpansion.storage.tank.name";
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        SecurityHelper.addOwnerInformation(stack, (List)tooltip);
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        SecurityHelper.addAccessInformation(stack, (List)tooltip);
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.storage.tank"));
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null) {
            final String color = fluid.getFluid().getRarity().field_77937_e.toString();
            tooltip.add(StringHelper.localize("info.cofh.fluid") + ": " + color + fluid.getFluid().getLocalizedName(fluid) + "§7");
            if (this.isCreative(stack)) {
                tooltip.add(StringHelper.localize("info.cofh.infiniteSource"));
            }
            else {
                tooltip.add(StringHelper.localize("info.cofh.level") + ": " + StringHelper.formatNumber((long)fluid.amount) + " / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB");
            }
            if (this.isLocked(stack)) {
                tooltip.add("§e" + StringHelper.localize("info.cofh.locked"));
            }
            else {
                tooltip.add("§e" + StringHelper.localize("info.cofh.unlocked"));
            }
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.fluid") + ": " + StringHelper.localize("info.cofh.empty"));
            if (this.isCreative(stack)) {
                tooltip.add(StringHelper.localize("info.cofh.infiniteSource"));
            }
            else {
                tooltip.add(StringHelper.localize("info.cofh.level") + ": 0 / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB");
            }
        }
        RedstoneControlHelper.addRSControlInformation(stack, (List)tooltip);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public FluidStack getFluid(final ItemStack container) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container);
        }
        if (!container.func_77978_p().func_74764_b("Fluid")) {
            return null;
        }
        return FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
    }
    
    public int getCapacity(final ItemStack container) {
        return TileTank.getMaxCapacity(this.getLevel(container), EnchantmentHelper.func_77506_a(CoreEnchantments.holding, container));
    }
    
    public int fill(final ItemStack container, final FluidStack resource, final boolean doFill) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container);
        }
        if (resource == null || resource.amount <= 0 || this.isCreative(container)) {
            return 0;
        }
        final int capacity = this.getCapacity(container);
        if (!doFill) {
            if (!container.func_77978_p().func_74764_b("Fluid")) {
                return Math.min(capacity, resource.amount);
            }
            final FluidStack stack = FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
            if (stack == null) {
                return Math.min(capacity, resource.amount);
            }
            if (!stack.isFluidEqual(resource)) {
                return 0;
            }
            return Math.min(capacity - stack.amount, resource.amount);
        }
        else if (!container.func_77978_p().func_74764_b("Fluid")) {
            final NBTTagCompound fluidTag = resource.writeToNBT(new NBTTagCompound());
            if (capacity < resource.amount) {
                fluidTag.func_74768_a("Amount", capacity);
                container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
                return capacity;
            }
            fluidTag.func_74768_a("Amount", resource.amount);
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
            return resource.amount;
        }
        else {
            final NBTTagCompound fluidTag = container.func_77978_p().func_74775_l("Fluid");
            final FluidStack stack2 = FluidStack.loadFluidStackFromNBT(fluidTag);
            if (!stack2.isFluidEqual(resource)) {
                return 0;
            }
            int filled = capacity - stack2.amount;
            if (resource.amount < filled) {
                final FluidStack fluidStack = stack2;
                fluidStack.amount += resource.amount;
                filled = resource.amount;
            }
            else {
                stack2.amount = capacity;
            }
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)stack2.writeToNBT(fluidTag));
            return filled;
        }
    }
    
    public FluidStack drain(final ItemStack container, final int maxDrain, final boolean doDrain) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container);
        }
        if (!container.func_77978_p().func_74764_b("Fluid") || maxDrain == 0) {
            return null;
        }
        final FluidStack stack = FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
        if (stack == null || stack.amount <= 0) {
            return null;
        }
        final int drained = Math.min(stack.amount, maxDrain);
        if (doDrain && !this.isCreative(container)) {
            if (drained >= stack.amount) {
                if (this.isLocked(container)) {
                    final NBTTagCompound fluidTag = container.func_77978_p().func_74775_l("Fluid");
                    fluidTag.func_74768_a("Amount", 0);
                    container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
                }
                else {
                    container.func_77978_p().func_82580_o("Fluid");
                }
                return stack;
            }
            final NBTTagCompound fluidTag = container.func_77978_p().func_74775_l("Fluid");
            fluidTag.func_74768_a("Amount", fluidTag.func_74762_e("Amount") - drained);
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
        }
        stack.amount = drained;
        return stack;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidContainerItemWrapper(stack, (IFluidContainerItem)this);
    }
}
