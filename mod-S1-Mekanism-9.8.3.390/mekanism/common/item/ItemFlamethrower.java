// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import mekanism.api.gas.Gas;
import mekanism.common.MekanismFluids;
import mekanism.common.config.MekanismConfig;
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

public class ItemFlamethrower extends ItemMekanism implements IGasItem
{
    public int TRANSFER_RATE;
    
    public ItemFlamethrower() {
        this.TRANSFER_RATE = 16;
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        final GasStack gasStack = this.getGas(itemstack);
        if (gasStack == null) {
            list.add(LangUtils.localize("tooltip.noGas") + ".");
        }
        else {
            list.add(LangUtils.localize("tooltip.stored") + " " + gasStack.getGas().getLocalizedName() + ": " + gasStack.amount);
        }
        list.add(EnumColor.GREY + LangUtils.localize("tooltip.mode") + ": " + EnumColor.GREY + this.getMode(itemstack).getName());
    }
    
    public void useGas(final ItemStack stack) {
        final GasStack gas = this.getGas(stack);
        if (gas != null) {
            this.setGas(stack, new GasStack(gas.getGas(), gas.amount - 1));
        }
    }
    
    @Override
    public int getMaxGas(final ItemStack itemstack) {
        return MekanismConfig.current().general.maxFlamethrowerGas.val();
    }
    
    @Override
    public int getRate(final ItemStack itemstack) {
        return this.TRANSFER_RATE;
    }
    
    @Override
    public int addGas(final ItemStack itemstack, final GasStack stack) {
        if (this.getGas(itemstack) != null && this.getGas(itemstack).getGas() != stack.getGas()) {
            return 0;
        }
        if (stack.getGas() != MekanismFluids.Hydrogen) {
            return 0;
        }
        final int toUse = Math.min(this.getMaxGas(itemstack) - this.getStored(itemstack), Math.min(this.getRate(itemstack), stack.amount));
        this.setGas(itemstack, new GasStack(stack.getGas(), this.getStored(itemstack) + toUse));
        return toUse;
    }
    
    @Override
    public GasStack removeGas(final ItemStack itemstack, final int amount) {
        return null;
    }
    
    public int getStored(final ItemStack itemstack) {
        return (this.getGas(itemstack) != null) ? this.getGas(itemstack).amount : 0;
    }
    
    @Override
    public boolean canReceiveGas(final ItemStack itemstack, final Gas type) {
        return type == MekanismFluids.Hydrogen;
    }
    
    @Override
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
    
    @Override
    public GasStack getGas(final ItemStack itemstack) {
        return GasStack.readFromNBT(ItemDataUtils.getCompound(itemstack, "stored"));
    }
    
    @Override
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
        final ItemStack empty = new ItemStack((Item)this);
        this.setGas(empty, null);
        return empty;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        final ItemStack empty = new ItemStack((Item)this);
        this.setGas(empty, null);
        list.add((Object)empty);
        final ItemStack filled = new ItemStack((Item)this);
        this.setGas(filled, new GasStack(MekanismFluids.Hydrogen, ((IGasItem)filled.func_77973_b()).getMaxGas(filled)));
        list.add((Object)filled);
    }
    
    public void incrementMode(final ItemStack stack) {
        this.setMode(stack, this.getMode(stack).increment());
    }
    
    public FlamethrowerMode getMode(final ItemStack stack) {
        return FlamethrowerMode.values()[ItemDataUtils.getInt(stack, "mode")];
    }
    
    public void setMode(final ItemStack stack, final FlamethrowerMode mode) {
        ItemDataUtils.setInt(stack, "mode", mode.ordinal());
    }
    
    public enum FlamethrowerMode
    {
        COMBAT("tooltip.flamethrower.combat", EnumColor.YELLOW), 
        HEAT("tooltip.flamethrower.heat", EnumColor.ORANGE), 
        INFERNO("tooltip.flamethrower.inferno", EnumColor.DARK_RED);
        
        private String unlocalized;
        private EnumColor color;
        
        private FlamethrowerMode(final String s, final EnumColor c) {
            this.unlocalized = s;
            this.color = c;
        }
        
        public FlamethrowerMode increment() {
            return (this.ordinal() < values().length - 1) ? values()[this.ordinal() + 1] : values()[0];
        }
        
        public String getName() {
            return this.color + LangUtils.localize(this.unlocalized);
        }
        
        public TextComponentTranslation getTextComponent() {
            final TextComponentTranslation component = new TextComponentTranslation(this.unlocalized, new Object[0]);
            component.func_150256_b().func_150238_a(this.color.textFormatting);
            return component;
        }
    }
}
