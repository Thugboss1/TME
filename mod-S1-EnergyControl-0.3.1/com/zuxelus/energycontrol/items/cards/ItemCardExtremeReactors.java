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
import java.text.DecimalFormat;

public class ItemCardExtremeReactors extends ItemCardBase
{
    private static final DecimalFormat df;
    
    public ItemCardExtremeReactors() {
        super(24, "card_big_reactors");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("bigreactors").getCardData(world, target);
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
        if (reader.hasField("fuelHeat") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCoreHeat", reader.getInt("fuelHeat"), showLabels));
        }
        if (reader.hasField("heat") && (settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCasingHeat", reader.getInt("heat"), showLabels));
        }
        if (reader.hasField("cooling") && (settings & 0x40) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPassiveCooling", reader.getBoolean("cooling").toString(), showLabels));
        }
        if (reader.hasField("energy") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getDouble("energy"), "RF", showLabels));
        }
        if (reader.hasField("capacity") && (settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getDouble("capacity"), "RF", showLabels));
        }
        if (reader.hasField("output") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), "RF/t", showLabels));
        }
        if (reader.hasField("outputmb") && (settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputmb"), "mB/t", showLabels));
        }
        if (reader.hasField("fuel") && (settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFuel", reader.getInt("fuel"), "mB", showLabels));
        }
        if (reader.hasField("waste") && (settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelWastemb", reader.getInt("waste"), showLabels));
        }
        if ((settings & 0x40) > 0) {
            if (reader.hasField("fuelCapacity")) {
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("fuelCapacity"), "mB", showLabels));
            }
            if (reader.hasField("consumption")) {
                result.add(new PanelString("msg.ec.InfoPanelBurnupRatemb", reader.getDouble("consumption"), showLabels));
            }
            if (reader.hasField("rods")) {
                result.add(new PanelString("msg.ec.InfoPanelFuelRods", reader.getDouble("rods"), showLabels));
            }
            if (reader.hasField("speed")) {
                result.add(new PanelString("msg.ec.InfoPanelRotorSpeed", reader.getDouble("speed"), showLabels));
            }
            if (reader.hasField("speedMax")) {
                result.add(new PanelString("msg.ec.InfoPanelMaxSpeed", reader.getDouble("speedMax"), showLabels));
            }
            if (reader.hasField("efficiency")) {
                result.add(new PanelString("msg.ec.InfoPanelRotorEfficiency", reader.getDouble("efficiency"), showLabels));
            }
            if (reader.hasField("blades")) {
                result.add(new PanelString("msg.ec.InfoPanelBlades", reader.getInt("blades"), showLabels));
            }
            if (reader.hasField("mass")) {
                result.add(new PanelString("msg.ec.InfoPanelRotorMass", reader.getInt("mass"), showLabels));
            }
            if (reader.hasField("size")) {
                result.add(new PanelString("msg.ec.InfoPanelSize", reader.getString("size"), showLabels));
            }
        }
        if (reader.hasField("active") && (settings & 0x20) > 0) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(6);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelHeat", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOutput", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbFuel", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelTank", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOnOff", new Object[0]), 32));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOther", new Object[0]), 64));
        return result;
    }
    
    static {
        df = new DecimalFormat("0.0");
    }
}
