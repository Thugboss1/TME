// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered.powersink;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import appeng.api.config.PowerUnits;
import java.text.MessageFormat;
import appeng.core.localization.GuiText;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.items.IAEItemPowerStorage;
import appeng.items.AEBaseItem;

public abstract class AEBasePoweredItem extends AEBaseItem implements IAEItemPowerStorage
{
    private static final String CURRENT_POWER_NBT_KEY = "internalCurrentPower";
    private static final String MAX_POWER_NBT_KEY = "internalMaxPower";
    private final double powerCapacity;
    
    public AEBasePoweredItem(final double powerCapacity) {
        this.func_77625_d(1);
        this.func_77656_e(32);
        this.field_77787_bX = false;
        this.func_77664_n();
        this.powerCapacity = powerCapacity;
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        final NBTTagCompound tag = stack.func_77978_p();
        double internalCurrentPower = 0.0;
        final double internalMaxPower = this.getAEMaxPower(stack);
        if (tag != null) {
            internalCurrentPower = tag.func_74769_h("internalCurrentPower");
        }
        final double percent = internalCurrentPower / internalMaxPower;
        lines.add(GuiText.StoredEnergy.getLocal() + ':' + MessageFormat.format(" {0,number,#} ", internalCurrentPower) + Platform.gui_localize(PowerUnits.AE.unlocalizedName) + " - " + MessageFormat.format(" {0,number,#.##%} ", percent));
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        super.getCheckedSubItems(creativeTab, itemStacks);
        final ItemStack charged = new ItemStack((Item)this, 1);
        final NBTTagCompound tag = Platform.openNbtData(charged);
        tag.func_74780_a("internalCurrentPower", this.getAEMaxPower(charged));
        tag.func_74780_a("internalMaxPower", this.getAEMaxPower(charged));
        itemStacks.add((Object)charged);
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public double getDurabilityForDisplay(final ItemStack is) {
        return 1.0 - this.getAECurrentPower(is) / this.getAEMaxPower(is);
    }
    
    public boolean isDamaged(final ItemStack stack) {
        return true;
    }
    
    public void setDamage(final ItemStack stack, final int damage) {
    }
    
    @Override
    public double injectAEPower(final ItemStack is, final double amount, final Actionable mode) {
        final double maxStorage = this.getAEMaxPower(is);
        final double currentStorage = this.getAECurrentPower(is);
        final double required = maxStorage - currentStorage;
        final double overflow = amount - required;
        if (mode == Actionable.MODULATE) {
            final NBTTagCompound data = Platform.openNbtData(is);
            final double toAdd = Math.min(amount, required);
            data.func_74780_a("internalCurrentPower", currentStorage + toAdd);
        }
        return Math.max(0.0, overflow);
    }
    
    @Override
    public double extractAEPower(final ItemStack is, final double amount, final Actionable mode) {
        final double currentStorage = this.getAECurrentPower(is);
        final double fulfillable = Math.min(amount, currentStorage);
        if (mode == Actionable.MODULATE) {
            final NBTTagCompound data = Platform.openNbtData(is);
            data.func_74780_a("internalCurrentPower", currentStorage - fulfillable);
        }
        return fulfillable;
    }
    
    @Override
    public double getAEMaxPower(final ItemStack is) {
        return this.powerCapacity;
    }
    
    @Override
    public double getAECurrentPower(final ItemStack is) {
        final NBTTagCompound data = Platform.openNbtData(is);
        return data.func_74769_h("internalCurrentPower");
    }
    
    @Override
    public AccessRestriction getPowerFlow(final ItemStack is) {
        return AccessRestriction.WRITE;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new PoweredItemCapabilities(stack, this);
    }
}
