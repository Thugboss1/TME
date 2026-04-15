// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import java.util.ArrayList;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;
import java.text.DecimalFormat;

public class ItemCardHBM extends ItemCardBase
{
    private static DecimalFormat df;
    
    public ItemCardHBM() {
        super(32, "card_hbm");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("hbm").getCardData(world, target);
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
        if (reader.hasField("energy")) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getLong("energy"), "HE", showLabels));
        }
        if (reader.hasField("capacity")) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getLong("capacity"), "HE", showLabels));
        }
        if (reader.hasField("consumption")) {
            result.add(new PanelString("msg.ec.InfoPanelConsumption", reader.getDouble("consumption"), "mB/t", showLabels));
        }
        if (reader.hasField("output")) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), "HE/t", showLabels));
        }
        if (reader.hasField("outputmb")) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputmb"), "mB/t", showLabels));
        }
        if (reader.hasField("diff")) {
            result.add(new PanelString("msg.ec.InfoPanelDifference", reader.getLong("diff"), "HE/t", showLabels));
        }
        if (reader.hasField("temp")) {
            result.add(new PanelString("msg.ec.InfoPanelTemperature", reader.getInt("temp"), "K", showLabels));
        }
        if (reader.hasField("speed")) {
            result.add(new PanelString("msg.ec.InfoPanelRotorSpeed", reader.getInt("speed"), showLabels));
        }
        if (reader.hasField("core")) {
            result.add(new PanelString("msg.ec.InfoPanelCoreHeat", reader.getLong("core"), "°C", showLabels));
        }
        if (reader.hasField("hull")) {
            result.add(new PanelString("msg.ec.InfoPanelHullHeat", reader.getLong("hull"), "°C", showLabels));
        }
        if (reader.hasField("level")) {
            result.add(new PanelString("msg.ec.InfoPanelOperatingLevel", reader.getString("level"), showLabels));
        }
        if (reader.hasField("heat")) {
            result.add(new PanelString("msg.ec.InfoPanelHeat", reader.getLong("heat"), showLabels));
        }
        if (reader.hasField("heatD")) {
            result.add(new PanelString("msg.ec.InfoPanelHeat", reader.getDouble("heatD"), "°C", showLabels));
        }
        if (reader.hasField("fuel")) {
            result.add(new PanelString("msg.ec.InfoPanelFuel", reader.getInt("fuel"), showLabels));
        }
        if (reader.hasField("fuelText")) {
            result.add(new PanelString("msg.ec.InfoPanelFuel", reader.getString("fuelText"), showLabels));
        }
        if (reader.hasField("depleted")) {
            result.add(new PanelString("msg.ec.InfoPanelDepleted", reader.getString("depleted"), showLabels));
        }
        if (reader.hasField("fluxFast")) {
            result.add(new PanelString("msg.ec.InfoPanelFluxFast", reader.getDouble("fluxFast"), showLabels));
        }
        if (reader.hasField("fluxSlow")) {
            result.add(new PanelString("msg.ec.InfoPanelFluxSlow", reader.getDouble("fluxSlow"), showLabels));
        }
        if (reader.hasField("depletion")) {
            result.add(new PanelString("rbmk.rod.depletion", reader.getDouble("depletion"), "%", showLabels));
        }
        if (reader.hasField("xenon")) {
            result.add(new PanelString("rbmk.rod.xenon", reader.getDouble("xenon"), "%", showLabels));
        }
        if (reader.hasField("skin")) {
            result.add(new PanelString("trait.rbmk.skinTemp", reader.getDouble("skin"), "°C", showLabels));
        }
        if (reader.hasField("c_heat")) {
            result.add(new PanelString("trait.rbmk.coreTemp", reader.getDouble("c_heat"), "°C", showLabels));
        }
        if (reader.hasField("melt")) {
            result.add(new PanelString("trait.rbmk.melt", reader.getDouble("melt"), "°C", showLabels));
        }
        if (reader.hasField("tank")) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank"), showLabels));
        }
        if (reader.hasField("tank2")) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank2"), showLabels));
        }
        if (reader.hasField("tank3")) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank3"), showLabels));
        }
        if (reader.hasField("tank4")) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank4"), showLabels));
        }
        if (reader.hasField("tank5")) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank5"), showLabels));
        }
        if (reader.hasField("chunkRad")) {
            if (showLabels) {
                result.add(new PanelString(I18n.func_74837_a("geiger.chunkRad", new Object[0]) + " " + reader.getString("chunkRad")));
            }
            else {
                result.add(new PanelString(reader.getString("chunkRad")));
            }
        }
        if (reader.hasField("active")) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(2);
        result.add(new PanelSetting(net.minecraft.client.resources.I18n.func_135052_a("msg.ec.cbInfoPanelStatus", new Object[0]), 1));
        result.add(new PanelSetting(net.minecraft.client.resources.I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 2));
        return result;
    }
    
    static {
        ItemCardHBM.df = new DecimalFormat("0.0");
    }
}
