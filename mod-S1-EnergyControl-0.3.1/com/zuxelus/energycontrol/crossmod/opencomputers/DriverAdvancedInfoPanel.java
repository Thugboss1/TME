// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.opencomputers;

import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import net.minecraft.item.ItemStack;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.integration.ManagedTileEntityEnvironment;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverAdvancedInfoPanel extends DriverSidedTileEntity
{
    public Class<?> getTileEntityClass() {
        return TileEntityAdvancedInfoPanel.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        return (ManagedEnvironment)new Environment((TileEntityAdvancedInfoPanel)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityAdvancedInfoPanel> implements NamedBlock
    {
        public Environment(final TileEntityAdvancedInfoPanel tileentity) {
            super((Object)tileentity, "info_panel_advanced");
        }
        
        public String preferredName() {
            return "info_panel_advanced";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():boolean -- Check if panel is active.")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).powered };
        }
        
        @Callback(doc = "function():number -- Get panel range.")
        public Object[] getRange(final Context context, final Arguments args) {
            final ItemStack itemStack = ((TileEntityAdvancedInfoPanel)this.tileEntity).func_70301_a(((TileEntityAdvancedInfoPanel)this.tileEntity).getSlotUpgradeRange());
            int upgradeCountRange = 0;
            if (itemStack != ItemStack.field_190927_a && itemStack.func_77973_b() instanceof ItemUpgrade && itemStack.func_77952_i() == 0) {
                upgradeCountRange = itemStack.func_190916_E();
            }
            return new Object[] { 8 * (int)Math.pow(2.0, Math.min(upgradeCountRange, 7)) };
        }
        
        @Callback(doc = "function():list<string> -- Get card data.")
        public Object[] getCardData(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).getPanelStringList(false) };
        }
        
        @Callback(doc = "function():list<string> -- Get raw card data.")
        public Object[] getCardDataRaw(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).getPanelStringList(true) };
        }
        
        @Callback(doc = "function():number -- Get background color.")
        public Object[] getColorBack(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).getColorBackground() };
        }
        
        @Callback(doc = "function():number -- Get font color.")
        public Object[] getColorText(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).getColorText() };
        }
        
        @Callback(doc = "function(number) -- Set background color.")
        public Object[] setColorBack(final Context context, final Arguments args) {
            final int newColor = args.checkInteger(0);
            if (newColor >= 0 && newColor < 16) {
                ((TileEntityAdvancedInfoPanel)this.tileEntity).setColorBackground(newColor);
            }
            return null;
        }
        
        @Callback(doc = "function(number) -- Set font color.")
        public Object[] setColorText(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value >= 0 && value < 16) {
                ((TileEntityAdvancedInfoPanel)this.tileEntity).setColorText(value);
            }
            return null;
        }
        
        @Callback(doc = "function(number):string -- Get card title.")
        public Object[] getCardTitle(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value < 0 || value > 2) {
                return new Object[] { "" };
            }
            final ItemStack stack = ((TileEntityAdvancedInfoPanel)this.tileEntity).func_70301_a(value);
            if (!ItemCardMain.isCard(stack)) {
                return new Object[] { "" };
            }
            return new Object[] { new ItemCardReader(stack).getTitle() };
        }
        
        @Callback(doc = "function(number,string) -- Set card title.")
        public Object[] setCardTitle(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            final String title = args.checkString(1);
            if (value < 0 || value > 2) {
                return null;
            }
            final ItemStack stack = ((TileEntityAdvancedInfoPanel)this.tileEntity).func_70301_a(value);
            if (ItemCardMain.isCard(stack)) {
                new ItemCardReader(stack).setTitle(title);
            }
            return null;
        }
        
        @Callback(doc = "function():number -- Get panel thickness.")
        public Object[] getThickness(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).thickness };
        }
        
        @Callback(doc = "function(number) -- Set panel thickness.")
        public Object[] setThickness(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value > 0 && value <= 16) {
                ((TileEntityAdvancedInfoPanel)this.tileEntity).thickness = (byte)value;
                ((TileEntityAdvancedInfoPanel)this.tileEntity).updateTileEntity();
            }
            return null;
        }
        
        @Callback(doc = "function():number -- Get panel horizonal rotation.")
        public Object[] getRotHor(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).rotateHor / 7 };
        }
        
        @Callback(doc = "function(number) -- Set panel horizonal rotation.")
        public Object[] setRotHor(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value > -9 && value < 9) {
                ((TileEntityAdvancedInfoPanel)this.tileEntity).rotateHor = (byte)(value * 7);
                ((TileEntityAdvancedInfoPanel)this.tileEntity).updateTileEntity();
            }
            return null;
        }
        
        @Callback(doc = "function():number -- Get panel vertical rotation.")
        public Object[] getRotVert(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityAdvancedInfoPanel)this.tileEntity).rotateVert / 7 };
        }
        
        @Callback(doc = "function(number) -- Set panel vertical rotation.")
        public Object[] setRotVert(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value > -9 && value < 9) {
                ((TileEntityAdvancedInfoPanel)this.tileEntity).rotateVert = (byte)(value * 7);
                ((TileEntityAdvancedInfoPanel)this.tileEntity).updateTileEntity();
            }
            return null;
        }
    }
}
