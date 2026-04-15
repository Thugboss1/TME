// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import com.zuxelus.energycontrol.api.PanelSetting;
import com.zuxelus.energycontrol.utils.StringUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardInventory extends ItemCardBase
{
    public ItemCardInventory() {
        super(15, "card_inventory");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final TileEntity te = world.func_175625_s(target);
        final NBTTagCompound tag = CrossModLoader.getInventoryData(te);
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
        if (isServer) {
            if ((settings & 0x2) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelTotalItems", reader.getInt("items"), showLabels));
            }
            if ((settings & 0x4) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelSlotsUsed", String.format("%s/%s", reader.getInt("used"), reader.getInt("size")), showLabels));
            }
        }
        else {
            if ((settings & 0x1) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelName", I18n.func_135052_a(reader.getString("name"), new Object[0]), showLabels));
            }
            if ((settings & 0x2) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelTotalItems", reader.getInt("items"), showLabels));
            }
            if ((settings & 0x4) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelSlotsUsed", String.format("%s/%s", reader.getInt("used"), reader.getInt("size")), showLabels));
            }
            if ((settings & 0x8) > 0) {
                result.add(new PanelString("msg.ec.InfoPanelSidedInventory", reader.getBoolean("sided").toString(), showLabels));
            }
            if ((settings & 0x10) > 0) {
                for (int i = 0; i < 6; ++i) {
                    if (reader.hasField("slot" + Integer.toString(i))) {
                        final ItemStack stack = new ItemStack(reader.getTag("slot" + Integer.toString(i)));
                        result.add(new PanelString(String.format("msg.ec.InfoPanelSlot%d", i + 1), StringUtils.getItemName(stack) + " x" + Integer.toString(stack.func_190916_E()), showLabels));
                    }
                }
            }
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(2);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelName", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelTotalItems", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelSlotsUsed", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelOther", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelItems", new Object[0]), 16));
        return result;
    }
}
