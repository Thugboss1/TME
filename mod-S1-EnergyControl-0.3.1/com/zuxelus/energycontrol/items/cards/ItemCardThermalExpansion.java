// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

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

public class ItemCardThermalExpansion extends ItemCardBase
{
    public ItemCardThermalExpansion() {
        super(29, "card_thermal_expansion");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("thermalexpansion").getCardData(world, target);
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
        result.add(new PanelString("msg.ec.InfoPanelPowerUsage", reader.getInt("usage"), showLabels));
        result.add(new PanelString("msg.ec.InfoPanelPower", reader.getString("power"), showLabels));
        result.add(new PanelString("msg.ec.InfoPanelEnergy", String.format("%s / %s RF", reader.getInt("storage"), reader.getInt("maxStorage")), showLabels));
        result.add(new PanelString("msg.ec.InfoPanelRedstoneMode", reader.getString("rsmode"), showLabels));
        result.add(new PanelString("msg.ec.InfoPanelAugmentation", "", showLabels));
        final String[] augmentation = reader.getString("augmentation").split(",");
        for (int i = 0; i < augmentation.length; ++i) {
            result.add(new PanelString(" " + augmentation[i]));
        }
        this.addOnOff(result, isServer, reader.getBoolean("active"));
        switch (reader.getInt("type")) {
            case 2: {
                result.add(new PanelString(reader.getString("lock")));
                break;
            }
            case 3: {
                result.add(new PanelString(reader.getString("lock")));
                result.add(new PanelString("msg.ec.InfoPanelWater", reader.getString("water"), showLabels));
                break;
            }
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        return null;
    }
}
