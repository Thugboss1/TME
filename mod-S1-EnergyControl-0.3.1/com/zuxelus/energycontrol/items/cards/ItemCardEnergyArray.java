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
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.api.CardState;
import net.minecraft.util.math.BlockPos;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraft.world.World;

public class ItemCardEnergyArray extends ItemCardBase
{
    private static final int STATUS_NOT_FOUND = Integer.MIN_VALUE;
    private static final int STATUS_OUT_OF_RANGE = -2147483647;
    
    public ItemCardEnergyArray() {
        super(10, "card_energy_array");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final int cardCount = reader.getCardCount();
        if (cardCount == 0) {
            return CardState.INVALID_CARD;
        }
        double totalEnergy = 0.0;
        boolean foundAny = false;
        boolean outOfRange = false;
        for (int i = 0; i < cardCount; ++i) {
            final BlockPos target = this.getCoordinates(reader, i);
            final int dx = target.func_177958_n() - pos.func_177958_n();
            final int dy = target.func_177956_o() - pos.func_177956_o();
            final int dz = target.func_177952_p() - pos.func_177952_p();
            if (Math.abs(dx) <= range && Math.abs(dy) <= range && Math.abs(dz) <= range) {
                final TileEntity te = world.func_175625_s(target);
                if (te != null) {
                    final NBTTagCompound tag = CrossModLoader.getEnergyData(te);
                    if (tag != null) {
                        final double stored = tag.func_74769_h("storage");
                        final double capacity = tag.func_74769_h("maxStorage");
                        totalEnergy += stored;
                        reader.setInt(String.format("_%denergy", i), (int)stored);
                        reader.setInt(String.format("_%dmaxStorage", i), (int)capacity);
                        foundAny = true;
                    }
                    else {
                        reader.setInt(String.format("_%denergy", i), Integer.MIN_VALUE);
                    }
                }
                else {
                    reader.setInt(String.format("_%denergy", i), Integer.MIN_VALUE);
                }
            }
            else {
                reader.setInt(String.format("_%denergy", i), -2147483647);
                outOfRange = true;
            }
        }
        reader.setDouble("energy", totalEnergy);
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
        double totalEnergy = 0.0;
        double totalStorage = 0.0;
        final boolean showEach = (settings & 0x1) > 0;
        final boolean showSummary = (settings & 0x2) > 0;
        final boolean showEnergy = (settings & 0x4) > 0;
        final boolean showFree = (settings & 0x8) > 0;
        final boolean showStorage = (settings & 0x10) > 0;
        final boolean showPercentage = (settings & 0x20) > 0;
        for (int i = 0; i < reader.getCardCount(); ++i) {
            final int energy = reader.getInt(String.format("_%denergy", i));
            final int storage = reader.getInt(String.format("_%dmaxStorage", i));
            final boolean isOutOfRange = energy == -2147483647;
            final boolean isNotFound = energy == Integer.MIN_VALUE;
            if (showSummary && !isOutOfRange && !isNotFound) {
                totalEnergy += energy;
                totalStorage += storage;
            }
            if (showEach) {
                if (isOutOfRange) {
                    result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelOutOfRangeN", i + 1)));
                }
                else if (isNotFound) {
                    result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelNotFoundN", i + 1)));
                }
                else {
                    if (showEnergy) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelEnergyN", i + 1, StringUtils.getFormatted("", energy, false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", energy, false)));
                        }
                    }
                    if (showFree) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelFreeN", i + 1, StringUtils.getFormatted("", storage - energy, false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", storage - energy, false)));
                        }
                    }
                    if (showStorage) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelStorageN", i + 1, StringUtils.getFormatted("", storage, false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", storage, false)));
                        }
                    }
                    if (showPercentage) {
                        if (showLabels) {
                            result.add(new PanelString(StringUtils.getFormattedKey("msg.ec.InfoPanelPercentageN", i + 1, StringUtils.getFormatted("", (storage == 0) ? 100.0 : ((double)(int)(energy / (double)storage * 100.0)), false))));
                        }
                        else {
                            result.add(new PanelString(StringUtils.getFormatted("", (storage == 0) ? 100.0 : ((double)(int)(energy / (double)storage * 100.0)), false)));
                        }
                    }
                }
            }
        }
        if (showSummary) {
            if (showEnergy) {
                result.add(new PanelString("msg.ec.InfoPanelEnergy", totalEnergy, showLabels));
            }
            if (showFree) {
                result.add(new PanelString("msg.ec.InfoPanelFree", totalStorage - totalEnergy, showLabels));
            }
            if (showStorage) {
                result.add(new PanelString("msg.ec.InfoPanelCapacity", totalStorage, showLabels));
            }
            if (showPercentage) {
                result.add(new PanelString("msg.ec.InfoPanelPercentage", (totalStorage == 0.0) ? 100.0 : (totalEnergy / totalStorage * 100.0), showLabels));
            }
        }
        return result;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(6);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEachCard", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 4));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelFree", new Object[0]), 8));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelStorage", new Object[0]), 16));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelPercentage", new Object[0]), 32));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelTotal", new Object[0]), 2));
        return result;
    }
    
    @Override
    public boolean isRemoteCard(final ItemStack stack) {
        return false;
    }
}
