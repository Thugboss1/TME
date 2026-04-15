// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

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

public class ItemCardEnderIO extends ItemCardBase
{
    public ItemCardEnderIO() {
        super(30, "card_ender_io");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("enderio").getCardData(world, target);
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
        if (reader.hasField("energy") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getDouble("energy"), "µI", showLabels));
        }
        if (reader.hasField("capacity") && (settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getDouble("capacity"), "µI", showLabels));
        }
        if (reader.hasField("leakage") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelLeakage", reader.getDouble("leakage"), "µI/t", showLabels));
        }
        if (reader.hasField("output") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), "µI/t", showLabels));
        }
        if (reader.hasField("maxInput") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMaxInput", reader.getDouble("maxInput"), "µI/t", showLabels));
        }
        if (reader.hasField("maxOutput") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelMaxOutput", reader.getDouble("maxOutput"), "µI/t", showLabels));
        }
        if (reader.hasField("diff") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelDifference", reader.getDouble("diff"), "µI/t", showLabels));
        }
        if (reader.hasField("usage") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelUsing", reader.getDouble("usage"), "µI/t", showLabels));
        }
        if (reader.hasField("efficiency") && (settings & 0x20) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEfficiency", reader.getDouble("efficiency"), "%", showLabels));
        }
        if (reader.hasField("tank") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank"), showLabels));
        }
        if (reader.hasField("usage1") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelUsing", reader.getDouble("usage1"), "t/mB", showLabels));
        }
        if (reader.hasField("tank2") && (settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelTank", reader.getString("tank2"), showLabels));
        }
        if (reader.hasField("usage2") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelUsing", reader.getDouble("usage2"), "t/mB", showLabels));
        }
        if (reader.hasField("active")) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(2);
        return result;
    }
}
