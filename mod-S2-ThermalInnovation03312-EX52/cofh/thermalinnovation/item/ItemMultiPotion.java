// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import cofh.core.util.capabilities.FluidContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTBase;
import cofh.thermalfoundation.init.TFFluids;
import cofh.core.init.CoreEnchantments;
import cofh.thermalfoundation.fluid.FluidPotion;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.potion.Potion;
import java.util.Iterator;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextFormatting;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.potion.PotionUtils;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import cofh.api.item.IMultiModeItem;
import cofh.api.fluid.IFluidContainerItem;
import cofh.core.item.IEnchantableItem;
import cofh.api.item.IColorableItem;
import cofh.core.item.ItemMulti;

public abstract class ItemMultiPotion extends ItemMulti implements IColorableItem, IEnchantableItem, IFluidContainerItem, IMultiModeItem
{
    public static final int TINT_INDEX_FLUID = 1;
    public static final int TINT_INDEX_0 = 2;
    public static final int TINT_INDEX_1 = 3;
    
    public ItemMultiPotion(final String modName) {
        super(modName);
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y) && super.canApplyAtEnchantingTable(stack, enchantment);
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || !ItemHelper.areItemStacksEqualIgnoreTags(oldStack, newStack, new String[] { "Fluid" }));
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return this.colorMultiplier(stack, 1);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return MathHelper.clamp(1.0 - this.getFluidAmount(stack) / (double)this.getCapacity(stack), 0.0, 1.0);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return !isCreative(stack) && this.getFluidAmount(stack) > 0;
    }
    
    protected abstract int getMaxFluidAmount(final ItemStack p0);
    
    public int getFluidAmount(final ItemStack stack) {
        final FluidStack fluid = this.getFluid(stack);
        return (fluid == null) ? 0 : fluid.amount;
    }
    
    public int getScaledFluidStored(final ItemStack stack, final int scale) {
        return MathHelper.round((double)(this.getFluidAmount(stack) * (long)scale / this.getCapacity(stack)));
    }
    
    @SideOnly(Side.CLIENT)
    protected static void addPotionTooltip(final NBTTagCompound potionTag, final List<String> lores) {
        final List<PotionEffect> list = PotionUtils.func_185185_a(potionTag);
        if (list.isEmpty()) {
            final String s = StringHelper.localize("effect.none").trim();
            lores.add(TextFormatting.GRAY + s);
        }
        else {
            for (final PotionEffect potioneffect : list) {
                String s2 = StringHelper.localize(potioneffect.func_76453_d()).trim();
                final Potion potion = potioneffect.func_188419_a();
                if (potioneffect.func_76458_c() > 0) {
                    s2 = s2 + " " + StringHelper.localize("potion.potency." + potioneffect.func_76458_c()).trim();
                }
                if (potion.func_76398_f()) {
                    lores.add(TextFormatting.RED + s2);
                }
                else {
                    lores.add(TextFormatting.BLUE + s2);
                }
            }
        }
    }
    
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        final FluidStack fluid = this.getFluid(stack);
        if (fluid != null && tintIndex == 1) {
            return FluidPotion.getPotionColor(fluid);
        }
        return 16777215;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return !isCreative(stack) && enchantment == CoreEnchantments.holding;
    }
    
    public FluidStack getFluid(final ItemStack container) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        if (!container.func_77978_p().func_74764_b("Fluid")) {
            return null;
        }
        return FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
    }
    
    public int getCapacity(final ItemStack stack) {
        return this.getMaxFluidAmount(stack);
    }
    
    public int fill(final ItemStack container, final FluidStack resource, final boolean doFill) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        if (resource == null || resource.amount <= 0 || !TFFluids.isPotion(resource)) {
            return 0;
        }
        final int capacity = this.getCapacity(container);
        if (isCreative(container)) {
            if (doFill) {
                final NBTTagCompound fluidTag = resource.writeToNBT(new NBTTagCompound());
                fluidTag.func_74768_a("Amount", capacity - 1000);
                container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
            }
            return resource.amount;
        }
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
            if (stack2 == null || !stack2.isFluidEqual(resource)) {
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
            container.func_77982_d(new NBTTagCompound());
        }
        if (!container.func_77978_p().func_74764_b("Fluid") || maxDrain == 0) {
            return null;
        }
        final FluidStack stack = FluidStack.loadFluidStackFromNBT(container.func_77978_p().func_74775_l("Fluid"));
        if (stack == null) {
            return null;
        }
        final boolean creative = isCreative(container);
        final int drained = creative ? maxDrain : Math.min(stack.amount, maxDrain);
        if (doDrain && !creative) {
            if (maxDrain >= stack.amount) {
                container.func_77978_p().func_82580_o("Fluid");
                return stack;
            }
            final NBTTagCompound fluidTag = container.func_77978_p().func_74775_l("Fluid");
            fluidTag.func_74768_a("Amount", fluidTag.func_74762_e("Amount") - drained);
            container.func_77978_p().func_74782_a("Fluid", (NBTBase)fluidTag);
        }
        stack.amount = drained;
        return stack;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidContainerItemWrapper(stack, (IFluidContainerItem)this);
    }
}
