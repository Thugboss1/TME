// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.Iterator;
import java.util.List;
import com.zuxelus.energycontrol.utils.FluidInfo;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardLiquidAdvanced extends ItemCardBase
{
    public ItemCardLiquidAdvanced() {
        super(3, "card_liquid_advanced");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final List<FluidInfo> tanks = CrossModLoader.getAllTanks(world, target);
        if (tanks == null || tanks.size() < 1) {
            return CardState.NO_TARGET;
        }
        int i = 0;
        for (final FluidInfo tank : tanks) {
            tank.write(reader, i);
            ++i;
        }
        reader.setInt("count", i);
        return CardState.OK;
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        for (int count = reader.getInt("count"), i = 0; i < count; ++i) {
            this.addTankData(result, settings, reader, isServer, showLabels, i);
        }
        return result;
    }
    
    private void addTankData(final List<PanelString> result, final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels, final int i) {
        if (!reader.hasField(String.format("_%dcapacity", i))) {
            return;
        }
        final int capacity = reader.getInt(String.format("_%dcapacity", i));
        final int amount = reader.getInt(String.format("_%damount", i));
        if ((settings & 0x1) > 0) {
            String name = reader.getString(String.format("_%dname", i));
            if (name.isEmpty()) {
                name = (isServer ? "N/A" : I18n.func_135052_a("msg.ec.None", new Object[0]));
            }
            result.add(new PanelString("msg.ec.InfoPanelName", name, showLabels));
        }
        if ((settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelAmount", amount, "mB", showLabels));
        }
        if ((settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFree", capacity - amount, "mB", showLabels));
        }
        if ((settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", capacity, "mB", showLabels));
        }
        if ((settings & 0x10) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPercentage", (capacity == 0) ? 100.0 : (amount * 100 / capacity), showLabels));
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(5);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidName", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidAmount", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidFree", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidCapacity", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidPercentage", new Object[0]), 16));
        return result;
    }
}
