// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import com.zuxelus.energycontrol.api.PanelSetting;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardAppEng extends ItemCardBase
{
    public ItemCardAppEng() {
        super(22, "card_app_eng");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("appliedenergistics2").getCardData(world, target);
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
        switch (reader.getInt("type")) {
            case 1: {
                result.add(new PanelString("msg.ec.InfoPanelTotalNodes", reader.getInt("nodes"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelStorageCells", reader.getInt("cells"), showLabels));
                if (isServer) {
                    result.add(new PanelString(String.format("%d of %d Bytes Used", reader.getInt("bytesUsed"), reader.getInt("bytesTotal"))));
                    result.add(new PanelString(String.format("%d of %d Types", reader.getInt("typesUsed"), reader.getInt("typesTotal"))));
                }
                else {
                    result.add(new PanelString(I18n.func_135052_a("msg.ec.InfoPanelBytesUsed", new Object[] { reader.getInt("bytesUsed"), reader.getInt("bytesTotal") })));
                    result.add(new PanelString(I18n.func_135052_a("msg.ec.InfoPanelTypes", new Object[] { reader.getInt("typesUsed"), reader.getInt("typesTotal") })));
                }
                result.add(new PanelString("msg.ec.InfoPanelTotalItems", reader.getInt("items"), showLabels));
                break;
            }
            case 2: {
                result.add(new PanelString("msg.ec.InfoPanelName", reader.getString("name"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelSize", reader.getInt("size"), showLabels));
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
