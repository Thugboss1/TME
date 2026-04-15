// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.item;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import mekanism.api.gas.Gas;
import mekanism.common.MekanismFluids;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.api.gas.GasStack;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import mekanism.api.gas.IGasItem;
import mekanism.common.item.ItemMekanism;

public class ItemHohlraum extends ItemMekanism implements IGasItem
{
    public static final int MAX_GAS = 10;
    public static final int TRANSFER_RATE = 1;
    
    public ItemHohlraum() {
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        final GasStack gasStack = this.getGas(itemstack);
        if (gasStack == null) {
            list.add(LangUtils.localize("tooltip.noGas") + ".");
            list.add(EnumColor.DARK_RED + LangUtils.localize("tooltip.insufficientFuel"));
        }
        else {
            list.add(LangUtils.localize("tooltip.stored") + " " + gasStack.getGas().getLocalizedName() + ": " + gasStack.amount);
            if (gasStack.amount == this.getMaxGas(itemstack)) {
                list.add(EnumColor.DARK_GREEN + LangUtils.localize("tooltip.readyForReaction") + "!");
            }
            else {
                list.add(EnumColor.DARK_RED + LangUtils.localize("tooltip.insufficientFuel"));
            }
        }
    }
    
    public int getMaxGas(final ItemStack itemstack) {
        return 10;
    }
    
    public int getRate(final ItemStack itemstack) {
        return 1;
    }
    
    public int addGas(final ItemStack itemstack, final GasStack stack) {
        if (this.getGas(itemstack) != null && this.getGas(itemstack).getGas() != stack.getGas()) {
            return 0;
        }
        if (stack.getGas() != MekanismFluids.FusionFuel) {
            return 0;
        }
        final int toUse = Math.min(this.getMaxGas(itemstack) - this.getStored(itemstack), Math.min(this.getRate(itemstack), stack.amount));
        this.setGas(itemstack, new GasStack(stack.getGas(), this.getStored(itemstack) + toUse));
        return toUse;
    }
    
    public GasStack removeGas(final ItemStack itemstack, final int amount) {
        return null;
    }
    
    public int getStored(final ItemStack itemstack) {
        return (this.getGas(itemstack) != null) ? this.getGas(itemstack).amount : 0;
    }
    
    public boolean canReceiveGas(final ItemStack itemstack, final Gas type) {
        return type == MekanismFluids.FusionFuel;
    }
    
    public boolean canProvideGas(final ItemStack itemstack, final Gas type) {
        return false;
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - ((this.getGas(stack) != null) ? this.getGas(stack).amount : 0.0) / this.getMaxGas(stack);
    }
    
    public int getRGBDurabilityForDisplay(@Nonnull final ItemStack stack) {
        return MathHelper.func_181758_c(Math.max(0.0f, (float)(1.0 - this.getDurabilityForDisplay(stack))) / 3.0f, 1.0f, 1.0f);
    }
    
    public GasStack getGas(final ItemStack itemstack) {
        return GasStack.readFromNBT(ItemDataUtils.getCompound(itemstack, "stored"));
    }
    
    public void setGas(final ItemStack itemstack, final GasStack stack) {
        if (stack == null || stack.amount == 0) {
            ItemDataUtils.removeData(itemstack, "stored");
        }
        else {
            final int amount = Math.max(0, Math.min(stack.amount, this.getMaxGas(itemstack)));
            final GasStack gasStack = new GasStack(stack.getGas(), amount);
            ItemDataUtils.setCompound(itemstack, "stored", gasStack.write(new NBTTagCompound()));
        }
    }
    
    public ItemStack getEmptyItem() {
        final ItemStack stack = new ItemStack((Item)this);
        this.setGas(stack, null);
        return stack;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        final ItemStack empty = new ItemStack((Item)this);
        this.setGas(empty, null);
        list.add((Object)empty);
        final ItemStack filled = new ItemStack((Item)this);
        this.setGas(filled, new GasStack(MekanismFluids.FusionFuel, ((IGasItem)filled.func_77973_b()).getMaxGas(filled)));
        list.add((Object)filled);
    }
}
