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
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardTime extends ItemCardBase
{
    public ItemCardTime() {
        super(19, "card_time");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        reader.setInt("time", (int)((world.func_72820_D() + 6000L) % 24000L));
        return CardState.OK;
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        final int time = reader.getInt("time");
        int hours = time / 1000;
        final int minutes = time % 1000 * 6 / 100;
        String suffix = "";
        if ((settings & 0x1) == 0x0) {
            suffix = ((hours < 12) ? "AM" : "PM");
            hours %= 12;
            if (hours == 0) {
                hours += 12;
            }
        }
        result.add(new PanelString("msg.ec.InfoPanelTime", String.format("%02d:%02d%s", hours, minutes, suffix), showLabels));
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(1);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cb24h", new Object[0]), 1));
        return result;
    }
    
    @Override
    public boolean isRemoteCard(final ItemStack stack) {
        return false;
    }
}
