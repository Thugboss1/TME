// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardText extends ItemCardBase
{
    public ItemCardText() {
        super(18, "card_text");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        return CardState.OK;
    }
    
    @Override
    public List<PanelString> getStringData(final int displaySettings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = new LinkedList<PanelString>();
        boolean started = false;
        for (int i = 9; i >= 0; --i) {
            final String text = reader.getString("line_" + i);
            if (!text.equals("") || started) {
                started = true;
                result.add(0, new PanelString(text.replace("@", "§").replace("§§", "@")));
            }
        }
        final String title = reader.getTitle();
        if (title != null && !title.isEmpty()) {
            final PanelString titleString = new PanelString();
            titleString.textCenter = title.replace("@", "§").replace("§§", "@");
            result.add(0, titleString);
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        return null;
    }
    
    @Override
    public boolean isRemoteCard(final ItemStack stack) {
        return false;
    }
}
