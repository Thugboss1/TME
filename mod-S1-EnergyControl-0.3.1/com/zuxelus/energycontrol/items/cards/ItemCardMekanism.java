// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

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

public class ItemCardMekanism extends ItemCardBase
{
    public ItemCardMekanism() {
        super(28, "card_mekanism");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        NBTTagCompound tag = CrossModLoader.getCrossMod("mekanism").getCardData(world, target);
        if (tag == null) {
            tag = CrossModLoader.getCrossMod("mekanismgenerators").getCardData(world, target);
        }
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
        final String euType = reader.getString("euType");
        if (reader.hasField("status") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelStatus", reader.getString("status"), showLabels));
        }
        if (reader.hasField("burn_rate") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelBurnRate", reader.getDouble("burn_rate"), showLabels));
        }
        if (reader.hasField("heat_rate") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelHeatRate", reader.getDouble("heat_rate"), showLabels));
        }
        if (reader.hasField("rate_limit") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelRateLimit", reader.getDouble("rate_limit"), showLabels));
        }
        if (reader.hasField("boil_rate") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelBoilRate", reader.getDouble("boil_rate"), showLabels));
        }
        if (reader.hasField("input") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelInput", reader.getDouble("input"), euType + "/t", showLabels));
        }
        if (reader.hasField("output") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), euType + "/t", showLabels));
        }
        if (reader.hasField("outputmb") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputmb"), "mB/t", showLabels));
        }
        if (reader.hasField("usage") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelUsing", reader.getDouble("usage"), euType + "/t", showLabels));
        }
        if (reader.hasField("consumptionmB") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelConsumption", reader.getDouble("consumptionmB"), "mB/t", showLabels));
        }
        if (reader.hasField("energy") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getDouble("energy"), euType, showLabels));
        }
        if (reader.hasField("capacity") && (settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getDouble("capacity"), euType, showLabels));
        }
        if (reader.hasField("diff") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelDifference", reader.getDouble("diff"), euType + "/t", showLabels));
        }
        if (reader.hasField("flow_rate") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFlowRate", reader.getDouble("flow_rate"), showLabels));
        }
        if (reader.hasField("max_flow_rate") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMaxFlowRate", reader.getDouble("max_flow_rate"), showLabels));
        }
        if (reader.hasField("injection_rate") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelInjectionRate", reader.getDouble("injection_rate"), showLabels));
        }
        if (reader.hasField("temp") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTemperature", reader.getString("temp"), showLabels));
        }
        if (reader.hasField("plasma") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPlasma", reader.getString("plasma"), showLabels));
        }
        if (reader.hasField("height") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelHeight", reader.getInt("height"), showLabels));
        }
        if (reader.hasField("tank") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank"), showLabels));
        }
        if (reader.hasField("tank2") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank2"), showLabels));
        }
        if (reader.hasField("tank3") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank3"), showLabels));
        }
        if (reader.hasField("tank4") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank4"), showLabels));
        }
        if (reader.hasField("tank5") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank5"), showLabels));
        }
        if (reader.hasField("active")) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(4);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOutput", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelUsing", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelCapacity", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelTank", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelRate", new Object[0]), 32));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOther", new Object[0]), 64));
        return result;
    }
}
