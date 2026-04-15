// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import appeng.api.definitions.IBlockDefinition;
import appeng.core.Api;
import net.minecraft.item.Item;
import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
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
import net.minecraft.block.Block;
import appeng.api.implementations.items.IAEItemPowerStorage;

public class AEBaseItemBlockChargeable extends AEBaseItemBlock implements IAEItemPowerStorage
{
    public AEBaseItemBlockChargeable(final Block id) {
        super(id);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        final NBTTagCompound tag = stack.func_77978_p();
        double internalCurrentPower = 0.0;
        final double internalMaxPower = this.getMaxEnergyCapacity();
        if (internalMaxPower > 0.0) {
            if (tag != null) {
                internalCurrentPower = tag.func_74769_h("internalCurrentPower");
            }
            final double percent = internalCurrentPower / internalMaxPower;
            lines.add(GuiText.StoredEnergy.getLocal() + ':' + MessageFormat.format(" {0,number,#} ", internalCurrentPower) + Platform.gui_localize(PowerUnits.AE.unlocalizedName) + " - " + MessageFormat.format(" {0,number,#.##%} ", percent));
        }
    }
    
    @Override
    public double injectAEPower(final ItemStack is, final double amount, final Actionable mode) {
        final double internalCurrentPower = this.getInternal(is);
        final double internalMaxPower = this.getAEMaxPower(is);
        final double required = internalMaxPower - internalCurrentPower;
        final double overflow = Math.max(0.0, amount - required);
        if (mode == Actionable.MODULATE) {
            final double toAdd = Math.min(required, amount);
            final double newPowerStored = internalCurrentPower + toAdd;
            this.setInternal(is, newPowerStored);
        }
        return overflow;
    }
    
    @Override
    public double extractAEPower(final ItemStack is, final double amount, final Actionable mode) {
        final double internalCurrentPower = this.getInternal(is);
        final double fulfillable = Math.min(amount, internalCurrentPower);
        if (mode == Actionable.MODULATE) {
            final double newPowerStored = internalCurrentPower - fulfillable;
            this.setInternal(is, newPowerStored);
        }
        return fulfillable;
    }
    
    @Override
    public double getAEMaxPower(final ItemStack is) {
        return this.getMaxEnergyCapacity();
    }
    
    @Override
    public double getAECurrentPower(final ItemStack is) {
        return this.getInternal(is);
    }
    
    @Override
    public AccessRestriction getPowerFlow(final ItemStack is) {
        return AccessRestriction.WRITE;
    }
    
    private double getMaxEnergyCapacity() {
        final Block blockID = Block.func_149634_a((Item)this);
        final IBlockDefinition energyCell = Api.INSTANCE.definitions().blocks().energyCell();
        return energyCell.maybeBlock().map(block -> {
            if (blockID == block) {
                return 200000;
            }
            else {
                return 1600000;
            }
        }).orElse(0);
    }
    
    private double getInternal(final ItemStack is) {
        final NBTTagCompound nbt = Platform.openNbtData(is);
        return nbt.func_74769_h("internalCurrentPower");
    }
    
    private void setInternal(final ItemStack is, final double amt) {
        final NBTTagCompound nbt = Platform.openNbtData(is);
        nbt.func_74780_a("internalCurrentPower", amt);
    }
}
