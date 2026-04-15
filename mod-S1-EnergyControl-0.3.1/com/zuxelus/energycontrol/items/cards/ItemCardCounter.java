// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardCounter extends ItemCardBase
{
    public ItemCardCounter() {
        super(1, "card_counter");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final TileEntity tileEntity = world.func_175625_s(target);
        if (tileEntity == null) {
            return CardState.NO_TARGET;
        }
        if (tileEntity instanceof TileEntityEnergyCounter) {
            final TileEntityEnergyCounter counter = (TileEntityEnergyCounter)tileEntity;
            reader.setDouble("energy", counter.counter);
            return CardState.OK;
        }
        if (tileEntity instanceof TileEntityAverageCounter) {
            final TileEntityAverageCounter avgCounter = (TileEntityAverageCounter)tileEntity;
            reader.setDouble("average", avgCounter.getClientAverage());
            reader.setInt("period", (int)avgCounter.period);
            return CardState.OK;
        }
        return CardState.NO_TARGET;
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        if (reader.hasField("average")) {
            if ((settings & 0x1) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getDouble("average"), "EU/t", showLabels));
            }
            if ((settings & 0x2) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelPeriod", reader.getInt("period"), showLabels));
            }
            return result;
        }
        if ((settings & 0x1) > 0) {
            final double energy = reader.getDouble("energy");
            result.add(new PanelString("msg.ec.InfoPanelEnergy", energy, "EU", showLabels));
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        return null;
    }
}
