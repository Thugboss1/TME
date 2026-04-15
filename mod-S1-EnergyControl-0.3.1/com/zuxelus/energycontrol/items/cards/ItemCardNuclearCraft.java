// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import java.util.ArrayList;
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
import java.text.DecimalFormat;

public class ItemCardNuclearCraft extends ItemCardBase
{
    private static DecimalFormat df;
    
    public ItemCardNuclearCraft() {
        super(26, "card_nuclearcraft");
    }
    
    @Override
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        final BlockPos target = reader.getTarget();
        if (target == null) {
            return CardState.NO_TARGET;
        }
        final NBTTagCompound tag = CrossModLoader.getCrossMod("nuclearcraft").getCardData(world, target);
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
        if (!reader.hasField("type")) {
            return result;
        }
        final int type = reader.getInt("type");
        switch (type) {
            case 1: {
                result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getInt("energy"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("capacity"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getInt("output"), "RF/t", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelRadiation", reader.getDouble("radiation"), showLabels));
                break;
            }
            case 2: {
                result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getInt("energy"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("capacity"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelProcessPowerRF", reader.getInt("power"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelSpeedMultiplierRF", reader.getDouble("speedM"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelPowerMultiplierRF", reader.getDouble("powerM"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelProcessTime", reader.getInt("time"), showLabels));
                break;
            }
            case 3: {
                result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getInt("energy"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("capacity"), "RF", showLabels));
                break;
            }
            case 4: {
                result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getInt("energy"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("capacity"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelOutput", reader.getInt("output"), "RF/t", showLabels));
                break;
            }
            case 5: {
                result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getInt("energy"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("capacity"), "RF", showLabels));
                break;
            }
            case 6: {
                this.addHeat(result, "msg.ec.InfoPanelTemp", (int)Math.round(reader.getDouble("heat")), reader.getInt("maxHeat"), showLabels);
                result.add(new PanelString("msg.ec.InfoPanelHeatChange", reader.getDouble("heatChange"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelSize", reader.getString("size"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelFuel", reader.getString("fuel"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelProcessPowerRF", reader.getDouble("power"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelEnergy", reader.getInt("energy"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCapacity", reader.getInt("capacity"), "RF", showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCoolingRate", reader.getDouble("cooling"), showLabels));
                result.add(new PanelString("msg.ec.InfoPanelCells", reader.getInt("cells"), showLabels));
                this.addOnOff(result, isServer, reader.getBoolean("active"));
                break;
            }
            case 7: {
                if (!reader.getString("gasTankName").equals("")) {
                    result.add(new PanelString(I18n.func_135052_a(reader.getString("gasTankName"), new Object[0]) + ": " + reader.getString("gasTank")));
                }
                result.add(new PanelString("msg.ec.InfoPanelAtmosphericValve", reader.getInt("valve"), showLabels));
                if (!reader.getString("liquidTankName").equals("")) {
                    result.add(new PanelString(I18n.func_135052_a(reader.getString("liquidTankName"), new Object[0]) + ": " + reader.getString("liquidTank")));
                }
                if (!reader.getString("liquidTank2Name").equals("")) {
                    result.add(new PanelString(I18n.func_135052_a(reader.getString("liquidTank2Name"), new Object[0]) + ": " + reader.getString("liquidTank2")));
                    break;
                }
                break;
            }
            case 8: {
                result.add(new PanelString("msg.ec.InfoPanelSize", reader.getString("size"), showLabels));
                result.add(new PanelString("msg.nc.NumberOfClusters", reader.getInt("clusterCount"), showLabels));
                result.add(new PanelString("msg.nc.MeanEfficiency", reader.getDouble("meanEfficiency"), showLabels));
                result.add(new PanelString("msg.nc.ProductionRate", reader.getDouble("outputRate"), "mB/t", showLabels));
                result.add(new PanelString("msg.nc.SparsityEfficiencyMult", reader.getDouble("sparsityEfficiencyMult"), showLabels));
                result.add(new PanelString("msg.nc.CasingTemp", reader.getInt("temp"), "K", showLabels));
                result.add(new PanelString("msg.nc.NetClusterHeating", reader.getLong("heat"), "H/t", showLabels));
                result.add(new PanelString("msg.nc.CasingHeatLevel", reader.getString("level"), showLabels));
                result.add(new PanelString("msg.nc.TotalClusterCooling", reader.getLong("cooling"), "H/t", showLabels));
                this.addOnOff(result, isServer, reader.getBoolean("active"));
                break;
            }
            case 9: {
                result.add(new PanelString("msg.ec.InfoPanelSize", reader.getString("size"), showLabels));
                result.add(new PanelString("msg.nc.NumberOfClusters", reader.getInt("clusterCount"), showLabels));
                result.add(new PanelString("msg.nc.MeanEfficiency", reader.getDouble("meanEfficiency"), showLabels));
                result.add(new PanelString("msg.nc.SparsityEfficiencyMult", reader.getDouble("sparsityEfficiencyMult"), showLabels));
                result.add(new PanelString("msg.nc.CasingTemp", reader.getInt("temp"), "K", showLabels));
                result.add(new PanelString("msg.nc.NetClusterHeating", reader.getLong("heat"), "H/t", showLabels));
                result.add(new PanelString("msg.nc.CasingHeatLevel", reader.getString("level"), showLabels));
                result.add(new PanelString("msg.nc.TotalClusterCooling", reader.getLong("cooling"), "H/t", showLabels));
                this.addOnOff(result, isServer, reader.getBoolean("active"));
                break;
            }
        }
        return result;
    }
    
    @Override
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        final List<PanelSetting> result = new ArrayList<PanelSetting>(2);
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelStatus", new Object[0]), 1));
        result.add(new PanelSetting(I18n.func_135052_a("msg.ec.cbInfoPanelEnergy", new Object[0]), 2));
        return result;
    }
    
    static {
        ItemCardNuclearCraft.df = new DecimalFormat("0.0");
    }
}
