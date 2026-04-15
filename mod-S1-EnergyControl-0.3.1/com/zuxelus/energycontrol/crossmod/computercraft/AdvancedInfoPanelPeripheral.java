// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.computercraft;

import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import java.util.HashMap;
import net.minecraftforge.fml.common.Loader;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import dan200.computercraft.api.lua.ILuaContext;
import dan200.computercraft.api.peripheral.IComputerAccess;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import dan200.computercraft.api.peripheral.IPeripheral;

public class AdvancedInfoPanelPeripheral implements IPeripheral
{
    private final TileEntityAdvancedInfoPanel te;
    
    public AdvancedInfoPanelPeripheral(final TileEntityAdvancedInfoPanel te) {
        this.te = te;
    }
    
    public String getType() {
        return "info_panel_advanced";
    }
    
    public String[] getMethodNames() {
        return new String[] { "isActive", "getRange", "getCardData", "getCardDataRaw", "getColorBack", "getColorText", "setColorBack", "setColorText", "getCardTitle", "setCardTitle", "getThickness", "setThickness", "getRotHor", "setRotHor", "getRotVert", "setRotVert" };
    }
    
    public Object[] callMethod(final IComputerAccess computer, final ILuaContext context, final int method, final Object[] args) {
        switch (method) {
            case 0: {
                return new Object[] { this.te.powered };
            }
            case 1: {
                final ItemStack itemStack = this.te.func_70301_a(this.te.getSlotUpgradeRange());
                int upgradeCountRange = 0;
                if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemUpgrade && itemStack.func_77952_i() == 0) {
                    upgradeCountRange = itemStack.func_190916_E();
                }
                return new Object[] { 8 * (int)Math.pow(2.0, Math.min(upgradeCountRange, 7)) };
            }
            case 2: {
                if (!Loader.isModLoaded("cctweaked")) {
                    final Map<Integer, String> map = new HashMap<Integer, String>();
                    int i = 1;
                    for (final String line : this.te.getPanelStringList(false)) {
                        map.put(i, line);
                        ++i;
                    }
                    return new Object[] { map };
                }
                return new Object[] { this.te.getPanelStringList(false) };
            }
            case 3: {
                if (!Loader.isModLoaded("cctweaked")) {
                    final Map<Integer, String> map = new HashMap<Integer, String>();
                    int i = 1;
                    for (final String line : this.te.getPanelStringList(true)) {
                        map.put(i, line);
                        ++i;
                    }
                    return new Object[] { map };
                }
                return new Object[] { this.te.getPanelStringList(true) };
            }
            case 4: {
                return new Object[] { this.te.getColorBackground() };
            }
            case 5: {
                return new Object[] { this.te.getColorText() };
            }
            case 6: {
                final int value = ArgumentHelper.getInt(args, 0);
                if (value >= 0 && value < 16) {
                    this.te.setColorBackground(value);
                }
                return null;
            }
            case 7: {
                final int value = ArgumentHelper.getInt(args, 0);
                if (value >= 0 && value < 16) {
                    this.te.setColorText(value);
                }
                return null;
            }
            case 8: {
                final int value = ArgumentHelper.getInt(args, 0);
                if (value < 0 || value > 2) {
                    return new Object[] { "" };
                }
                final ItemStack stack = this.te.func_70301_a(value);
                if (!ItemCardMain.isCard(stack)) {
                    return new Object[] { "" };
                }
                return new Object[] { new ItemCardReader(stack).getTitle() };
            }
            case 9: {
                final int value = ArgumentHelper.getInt(args, 0);
                final String title = ArgumentHelper.getString(args, 1);
                if (value < 0 || value > 2) {
                    return null;
                }
                final ItemStack stack = this.te.func_70301_a(value);
                if (ItemCardMain.isCard(stack)) {
                    new ItemCardReader(stack).setTitle(title);
                }
                return null;
            }
            case 10: {
                return new Object[] { this.te.thickness };
            }
            case 11: {
                final int value = ArgumentHelper.getInt(args, 0);
                if (value > 0 && value <= 16) {
                    this.te.thickness = (byte)value;
                    this.te.updateTileEntity();
                }
                return null;
            }
            case 12: {
                return new Object[] { this.te.rotateHor / 7 };
            }
            case 13: {
                final int value = ArgumentHelper.getInt(args, 0);
                if (value > -9 && value < 9) {
                    this.te.rotateHor = (byte)(value * 7);
                    this.te.updateTileEntity();
                }
                return null;
            }
            case 14: {
                return new Object[] { this.te.rotateVert / 7 };
            }
            case 15: {
                final int value = ArgumentHelper.getInt(args, 0);
                if (value > -9 && value < 9) {
                    this.te.rotateVert = (byte)(value * 7);
                    this.te.updateTileEntity();
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean equals(final IPeripheral other) {
        return other instanceof AdvancedInfoPanelPeripheral && ((AdvancedInfoPanelPeripheral)other).te == this.te;
    }
}
