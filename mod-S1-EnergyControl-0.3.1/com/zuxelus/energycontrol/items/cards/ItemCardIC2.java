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

public class ItemCardIC2 extends ItemCardBase
{
    public ItemCardIC2() {
        super(4, "card_ic2");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("ic2").getCardData(world, target);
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
        if (reader.hasField("heat") && (settings & 0x1) > 0) {
            this.addHeat(result, "msg.ec.InfoPanelTemp", reader.getInt("heat"), reader.getInt("maxHeat"), showLabels);
        }
        if (reader.hasField("maxHeat") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMaxHeat", reader.getInt("maxHeat"), showLabels));
        }
        if (reader.hasField("maxHeat") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMelting", reader.getInt("maxHeat") * 85 / 100, showLabels));
        }
        if (reader.hasField("heatD") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTemp", reader.getDouble("heatD"), "°C", showLabels));
        }
        if (reader.hasField("heatChange") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelHeatChange", reader.getInt("heatChange"), showLabels));
        }
        if (reader.hasField("energy") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getLong("energy"), "EU", showLabels));
        }
        if (reader.hasField("energyHU") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getLong("energyHU"), "HU", showLabels));
        }
        if (reader.hasField("energyKU") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getLong("energyKU"), "KU", showLabels));
        }
        if (reader.hasField("capacity") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getLong("capacity"), "EU", showLabels));
        }
        if (reader.hasField("capacityHU") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getLong("capacityHU"), "HU", showLabels));
        }
        if (reader.hasField("capacityKU") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getLong("capacityKU"), "KU", showLabels));
        }
        if (reader.hasField("diff") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelDifference", reader.getDouble("diff"), "EU/t", showLabels));
        }
        if (reader.hasField("consumption") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConsumption", reader.getDouble("consumption"), "mB/t", showLabels));
        }
        if (reader.hasField("consumptionEU") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConsumption", reader.getDouble("consumptionEU"), "EU/t", showLabels));
        }
        if (reader.hasField("output") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), "EU/t", showLabels));
        }
        if (reader.hasField("outputHU") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputHU"), "HU/t", showLabels));
        }
        if (reader.hasField("outputKU") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputKU"), "KU/t", showLabels));
        }
        if (reader.hasField("outputmb") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputmb"), "mB/t", showLabels));
        }
        if (reader.hasField("multiplier") && (settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMultiplier", reader.getDouble("multiplier"), showLabels));
        }
        if (reader.hasField("tank") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank"), showLabels));
        }
        if (reader.hasField("tank2") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank2"), showLabels));
        }
        if (reader.hasField("fuel") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFuel", reader.getInt("fuel"), showLabels));
        }
        if (reader.hasField("pellets") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPellets", reader.getInt("pellets"), showLabels));
        }
        if (reader.hasField("motors") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMotors", reader.getInt("motors"), showLabels));
        }
        if (reader.hasField("coils") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCoils", reader.getInt("coils"), showLabels));
        }
        if (reader.hasField("conductors") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConductors", reader.getInt("conductors"), showLabels));
        }
        if (reader.hasField("wind") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelWindStrength", reader.getDouble("wind"), showLabels));
        }
        if (reader.hasField("obstructedBlocks") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelObstructedBlocks", reader.getInt("obstructedBlocks"), showLabels));
        }
        if (reader.hasField("waterFlow") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelWaterFlow", reader.getDouble("waterFlow"), showLabels));
        }
        if (reader.hasField("height") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelHeight", reader.getInt("height"), showLabels));
        }
        if (reader.hasField("health") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelRotorHealth", reader.getDouble("health"), showLabels));
        }
        if (reader.hasField("progress") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelProgress", reader.getDouble("progress"), showLabels));
        }
        if (reader.hasField("pressure") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPressure", reader.getInt("pressure"), "bar", showLabels));
        }
        if (reader.hasField("calcification") && (settings & 0x40) > 0) {
            result.add(new PanelString("ic2.SteamGenerator.gui.calcification", reader.getDouble("calcification"), "%", showLabels));
        }
        if (reader.hasField("timeLeft") && (settings & 0x40) > 0) {
            final int timeLeft = reader.getInt("timeLeft");
            final int hours = timeLeft / 3600;
            final int minutes = timeLeft % 3600 / 60;
            final int seconds = timeLeft % 60;
            result.add(new PanelString("msg.ec.InfoPanelTimeRemaining", String.format("%d:%02d:%02d", hours, minutes, seconds), showLabels));
        }
        if (reader.hasField("active") && (settings & 0x20) > 0) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(7);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelHeat", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOutput", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelMultiplier", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelTank", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOnOff", new Object[0]), 32));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOther", new Object[0]), 64));
        return result;
    }
}
