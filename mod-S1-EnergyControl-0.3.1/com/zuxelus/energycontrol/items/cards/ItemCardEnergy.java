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
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardEnergy extends ItemCardBase
{
    public ItemCardEnergy() {
        super(0, "card_energy");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final TileEntity te = world.func_175625_s(target);
        final NBTTagCompound tag = CrossModLoader.getEnergyData(te);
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
        final double energy = reader.getDouble("energy");
        final double storage = reader.getDouble("capacity");
        final String euType = reader.getString("euType");
        if ((settings & 0x1) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelEnergy", energy, euType, showLabels));
        }
        if ((settings & 0x4) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelCapacity", storage, euType, showLabels));
        }
        if ((settings & 0x2) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelFree", storage - energy, euType, showLabels));
        }
        if ((settings & 0x8) > 0) {
            result.add(new PanelString("msg.ec.InfoPanelPercentage", (storage == 0.0) ? 100.0 : (energy / storage * 100.0), showLabels));
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(4);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelFree", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelCapacity", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelPercentage", new Object[0]), 8));
        return result;
    }
}
