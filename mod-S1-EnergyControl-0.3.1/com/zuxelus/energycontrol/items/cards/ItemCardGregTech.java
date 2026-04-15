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
import java.text.DecimalFormat;

public class ItemCardGregTech extends ItemCardBase
{
    private static DecimalFormat df;
    
    public ItemCardGregTech() {
        super(25, "card_gregtech");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("gregtech").getCardData(world, target);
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
        if (reader.hasField("stored")) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getLong("stored"), "HE", showLabels));
        }
        if (reader.hasField("capacity")) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getLong("capacity"), "HE", showLabels));
        }
        if (reader.hasField("consumption")) {
            result.add(new PanelString("msg.ec.InfoPanelConsumption", reader.getDouble("consumption"), "mB/s", showLabels));
        }
        if (reader.hasField("output")) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("output"), "HE/t", showLabels));
        }
        if (reader.hasField("outputmb")) {
            result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("outputmb"), "mB/s", showLabels));
        }
        if (reader.hasField("heat")) {
            result.add(new PanelString("msg.ec.InfoPanelHeat", reader.getLong("heat"), "°C", showLabels));
        }
        if (reader.hasField("burnTime")) {
            result.add(new PanelString("msg.ec.InfoPanelBurnTime", reader.getDouble("burnTime"), "s", showLabels));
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
        if (reader.hasField("active")) {
            this.addOnOff(result, isServer, reader.getBoolean("active"));
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(2);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelStatus", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 2));
        return result;
    }
    
    static {
        ItemCardGregTech.df = new DecimalFormat("0.0");
    }
}
