// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardDraconicEvolution extends ItemCardBase
{
    public ItemCardDraconicEvolution() {
        super(21, "card_draconic_evolution");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("draconicevolution").getCardData(world, target);
        if (tag == null) {
            return CardState.NO_TARGET;
        }
        reader.reset();
        reader.copyFrom(tag);
        return CardState.OK;
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        if (reader.hasField("energy") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getLong("energy"), "RF", showLabels));
        }
        if (reader.hasField("capacity") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getLong("capacity"), "RF", showLabels));
        }
        if (reader.hasField("diff") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelDifference", reader.getLong("diff"), "RF/t", showLabels));
        }
        if (reader.hasField("tier") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTier", reader.getInt("tier"), showLabels));
        }
        if (reader.hasField("connections") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConnections", reader.getInt("connections"), showLabels));
        }
        if (reader.hasField("flowLow") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelSignalLow", reader.getInt("flowLow"), "RF/t", showLabels));
        }
        if (reader.hasField("flowHigh") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelSignalHigh", reader.getInt("flowHigh"), "RF/t", showLabels));
        }
        if (reader.hasField("flowLowMB") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelSignalLow", reader.getInt("flowLowMB"), "mB/t", showLabels));
        }
        if (reader.hasField("flowHighMB") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelSignalHigh", reader.getInt("flowHighMB"), "mB/t", showLabels));
        }
        if (reader.hasField("status") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelStatus", reader.getString("status"), showLabels));
        }
        if (reader.hasField("temp") && (settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCoreHeat", reader.getInt("temp"), "°C", showLabels));
        }
        if (reader.hasField("consumption") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConsumption", reader.getDouble("consumption"), "RF/t", showLabels));
        }
        if (reader.hasField("output") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), "RF/t", showLabels));
        }
        if (reader.hasField("shield") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFieldStrength", reader.getDouble("shield"), "%", showLabels));
        }
        if (reader.hasField("saturation") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelSaturation", reader.getDouble("saturation"), "%", showLabels));
        }
        if (reader.hasField("fuelMax") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFuel", reader.getDouble("fuelMax"), showLabels));
        }
        if (reader.hasField("fuel") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConvertedFuel", reader.getDouble("fuel"), showLabels));
        }
        if (reader.hasField("fuelRate") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConversionRate", reader.getDouble("fuelRate") * 1000000.0, "nb/t", showLabels));
        }
        if (reader.hasField("diam") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelDiameter", reader.getDouble("diam"), showLabels));
        }
        if (reader.hasField("active")) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(6);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelStatus", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOutput", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelHeat", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelFuel", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOther", new Object[0]), 64));
        return result;
    }
}
