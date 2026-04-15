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
import com.zuxelus.energycontrol.utils.StringUtils;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.List;
import com.zuxelus.energycontrol.utils.FluidInfo;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardLiquidArray extends ItemCardBase
{
    private static final long STATUS_NOT_FOUND = -2147483648L;
    private static final long STATUS_OUT_OF_RANGE = -2147483647L;
    
    public ItemCardLiquidArray() {
        super(11, "card_liquid_array");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final int cardCount = reader.getCardCount();
        if (cardCount == 0) {
            return CardState.INVALID_CARD;
        }
        final double totalAmount = 0.0;
        boolean foundAny = false;
        boolean outOfRange = false;
        for (int i = 0; i < cardCount; ++i) {
            final BlockPos target = this.getCoordinates(reader, i);
            final int dx = target.func_177958_n() - pos.func_177958_n();
            final int dy = target.func_177956_o() - pos.func_177956_o();
            final int dz = target.func_177952_p() - pos.func_177952_p();
            if (Math.abs(dx) <= range && Math.abs(dy) <= range && Math.abs(dz) <= range) {
                final FluidInfo storage = CrossModLoader.getTankAt(world, target);
                if (storage != null) {
                    storage.write(reader, i);
                    foundAny = true;
                }
                else {
                    reader.setLong(String.format("_%damount", i), -2147483648L);
                }
            }
            else {
                reader.setLong(String.format("_%damount", i), -2147483647L);
                outOfRange = true;
            }
        }
        reader.setDouble("energy", totalAmount);
        if (foundAny) {
            return CardState.OK;
        }
        if (outOfRange) {
            return CardState.OUT_OF_RANGE;
        }
        return CardState.NO_TARGET;
    }
    
    @Override
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        final List<PanelString> result = reader.getTitleList();
        if (isServer) {
            return result;
        }
        double totalAmount = 0.0;
        double totalCapacity = 0.0;
        final boolean showName = (settings & 0x1) > 0;
        final boolean showAmount = true;
        final boolean showFree = (settings & 0x2) > 0;
        final boolean showCapacity = (settings & 0x4) > 0;
        final boolean showPercentage = (settings & 0x8) > 0;
        final boolean showEach = (settings & 0x10) > 0;
        final boolean showSummary = (settings & 0x20) > 0;
        for (int i = 0; i < reader.getInt("cardCount"); ++i) {
            final long amount = reader.getLong(String.format("_%damount", i));
            final long capacity = reader.getLong(String.format("_%dcapacity", i));
            final boolean isOutOfRange = amount == -2147483647L;
            final boolean isNotFound = amount == -2147483648L;
            if (showSummary && !isOutOfRange && !isNotFound) {
                totalAmount += amount;
                totalCapacity += capacity;
            }
            if (showEach) {
                if (isOutOfRange) {
                    result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelOutOfRangeN", i + 1)));
                }
                else if (isNotFound) {
                    result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelNotFoundN", i + 1)));
                }
                else {
                    if (showName) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelLiquidNameN", i + 1, reader.getString(String.format("_%dname", i)))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", (double)amount, false)));
                        }
                    }
                    if (showAmount) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelLiquidN", i + 1, StringUtils.getFormatted("", (double)amount, false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", (double)amount, false)));
                        }
                    }
                    if (showFree) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelLiquidFreeN", i + 1, StringUtils.getFormatted("", (double)(capacity - amount), false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", (double)(capacity - amount), false)));
                        }
                    }
                    if (showCapacity) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelLiquidCapacityN", i + 1, StringUtils.getFormatted("", (double)capacity, false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", (double)capacity, false)));
                        }
                    }
                    if (showPercentage) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelLiquidPercentageN", i + 1, StringUtils.getFormatted("", (capacity == 0L) ? 100.0 : (amount / (double)capacity * 100.0), false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", (capacity == 0L) ? 100.0 : (amount / (double)capacity * 100.0), false)));
                        }
                    }
                }
            }
        }
        if (showSummary) {
            if (showAmount) {
                result.add(new PanelString("msg.ec.InfoPanelAmount", totalAmount, showLabels));
            }
            if (showFree) {
                result.add(new PanelString("msg.ec.InfoPanelFree", totalCapacity - totalAmount, showLabels));
            }
            if (showName) {
                result.add(new PanelString("msg.ec.InfoPanelCapacity", totalCapacity, showLabels));
            }
            if (showPercentage) {
                result.add(new PanelString("msg.ec.InfoPanelPercentage", (totalCapacity == 0.0) ? 100.0 : (totalAmount / totalCapacity * 100.0), showLabels));
            }
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(6);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidName", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidFree", new Object[0]), 2));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidCapacity", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelLiquidPercentage", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEachCard", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelTotal", new Object[0]), 32));
        return result;
    }
    
    @Override
    public boolean isRemoteCard(final ItemStack stack) {
        return false;
    }
}
