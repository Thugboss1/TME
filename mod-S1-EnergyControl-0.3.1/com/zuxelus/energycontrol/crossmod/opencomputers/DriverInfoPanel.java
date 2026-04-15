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
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class DriverInfoPanel extends DriverSidedTileEntity
{
    public Class<?> getTileEntityClass() {
        return TileEntityInfoPanel.class;
    }
    
    public ManagedEnvironment createEnvironment(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityAdvancedInfoPanel) {
            return null;
        }
        return (ManagedEnvironment)new Environment((TileEntityInfoPanel)world.func_175625_s(pos));
    }
    
    public static final class Environment extends ManagedTileEntityEnvironment<TileEntityInfoPanel> implements NamedBlock
    {
        public Environment(final TileEntityInfoPanel tileentity) {
            super((Object)tileentity, "info_panel");
        }
        
        public String preferredName() {
            return "info_panel";
        }
        
        public int priority() {
            return 0;
        }
        
        @Callback(doc = "function():boolean -- Check if panel has color upgrade.")
        public Object[] hasColorUpgrade(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityInfoPanel)this.tileEntity).getColored() };
        }
        
        @Callback(doc = "function():boolean -- Check if panel is active.")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityInfoPanel)this.tileEntity).powered };
        }
        
        @Callback(doc = "function():number -- Get panel range.")
        public Object[] getRange(final Context context, final Arguments args) {
            final ItemStack itemStack = ((TileEntityInfoPanel)this.tileEntity).func_70301_a(((TileEntityInfoPanel)this.tileEntity).getSlotUpgradeRange());
            int upgradeCountRange = 0;
            if (itemStack != ItemStack.field_190927_a && itemStack.func_77973_b() instanceof ItemUpgrade && itemStack.func_77952_i() == 0) {
                upgradeCountRange = itemStack.func_190916_E();
            }
            return new Object[] { 8 * (int)Math.pow(2.0, Math.min(upgradeCountRange, 7)) };
        }
        
        @Callback(doc = "function():list<string> -- Get card data.")
        public Object[] getCardData(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityInfoPanel)this.tileEntity).getPanelStringList(false) };
        }
        
        @Callback(doc = "function():list<string> -- Get raw card data.")
        public Object[] getCardDataRaw(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityInfoPanel)this.tileEntity).getPanelStringList(true) };
        }
        
        @Callback(doc = "function():number -- Get background color.")
        public Object[] getColorBack(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityInfoPanel)this.tileEntity).getColorBackground() };
        }
        
        @Callback(doc = "function():number -- Get font color.")
        public Object[] getColorText(final Context context, final Arguments args) {
            return new Object[] { ((TileEntityInfoPanel)this.tileEntity).getColorText() };
        }
        
        @Callback(doc = "function(number) -- Set background color.")
        public Object[] setColorBack(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value >= 0 && value < 16) {
                ((TileEntityInfoPanel)this.tileEntity).setColorBackground(value);
            }
            return null;
        }
        
        @Callback(doc = "function(number) -- Set font color.")
        public Object[] setColorText(final Context context, final Arguments args) {
            final int value = args.checkInteger(0);
            if (value >= 0 && value < 16) {
                ((TileEntityInfoPanel)this.tileEntity).setColorText(value);
            }
            return null;
        }
        
        @Callback(doc = "function():string -- Get card title.")
        public Object[] getCardTitle(final Context context, final Arguments args) {
            final ItemStack stack = ((TileEntityInfoPanel)this.tileEntity).func_70301_a(0);
            if (!ItemCardMain.isCard(stack)) {
                return new Object[] { "" };
            }
            return new Object[] { new ItemCardReader(stack).getTitle() };
        }
        
        @Callback(doc = "function(string) -- Set card title.")
        public Object[] setCardTitle(final Context context, final Arguments args) {
            final String title = args.checkString(0);
            final ItemStack stack = ((TileEntityInfoPanel)this.tileEntity).func_70301_a(0);
            if (ItemCardMain.isCard(stack)) {
                new ItemCardReader(stack).setTitle(title);
            }
            return null;
        }
    }
}
