// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.items.ItemGraphiteElectrode;
import java.util.Iterator;
import java.util.Map;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class ArcFurnaceDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityArcFurnace) {
            final TileEntityArcFurnace arc = (TileEntityArcFurnace)te;
            final TileEntityArcFurnace master = ((TileEntityMultiblockPart<TileEntityArcFurnace>)arc).master();
            if (master != null && arc.isRedstonePos()) {
                return (ManagedEnvironment)new ArcFurnaceEnvironment(w, master.func_174877_v(), TileEntityArcFurnace.class);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityArcFurnace.class;
    }
    
    public class ArcFurnaceEnvironment extends ManagedEnvMultiblock<TileEntityArcFurnace>
    {
        public String preferredName() {
            return "ie_arc_furnace";
        }
        
        public int priority() {
            return 1000;
        }
        
        public ArcFurnaceEnvironment(final World w, final BlockPos p, final Class<? extends TileEntityIEBase> teClass) {
            super(w, p, teClass);
        }
        
        @Callback(doc = "function():int -- gets the maximum amount of energy stored")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback(doc = "function():int -- gets the amount of energy stored")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback(doc = "function():boolean -- checks whether the arc furnace is currently active")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().shouldRenderAsActive() };
        }
        
        @Callback(doc = "function(stack:int):table -- returns the specified input stack as described in the manual")
        public Object[] getInputStack(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 12) {
                throw new IllegalArgumentException("Input slots are 1-12");
            }
            final TileEntityArcFurnace master = this.getTileEntity();
            final Map<String, Object> stack = Utils.saveStack((ItemStack)master.inventory.get(slot - 1));
        Label_0179:
            for (final TileEntityMultiblockMetal.MultiblockProcess<ArcFurnaceRecipe> p : master.processQueue) {
                for (final int i : ((TileEntityMultiblockMetal.MultiblockProcessInMachine)p).getInputSlots()) {
                    if (i == slot - 1) {
                        stack.put("progress", p.processTick);
                        stack.put("maxProgress", p.maxTicks);
                        break Label_0179;
                    }
                }
            }
            if (!stack.containsKey("progress")) {
                stack.put("progress", 0);
                stack.put("maxProgress", 0);
            }
            return new Object[] { stack };
        }
        
        @Callback(doc = "function(stack:int):table -- returns the specified output stack")
        public Object[] getOutputStack(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 6) {
                throw new IllegalArgumentException("Output slots are 1-6");
            }
            return new Object[] { this.getTileEntity().inventory.get(slot + 15) };
        }
        
        @Callback(doc = "function(stack:int):table -- returns the specified additive stack")
        public Object[] getAdditiveStack(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 4) {
                throw new IllegalArgumentException("Additive slots are 1-4");
            }
            return new Object[] { this.getTileEntity().inventory.get(slot + 11) };
        }
        
        @Callback(doc = "function():table -- returns the slag stack")
        public Object[] getSlagStack(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().inventory.get(22) };
        }
        
        @Callback(doc = "function():boolean -- checks whether the arc furnace has all 3 electrodes")
        public Object[] hasElectrodes(final Context context, final Arguments args) {
            final TileEntityArcFurnace master = this.getTileEntity();
            return new Object[] { master.hasElectrodes() };
        }
        
        @Callback(doc = "function(electrode:int):table -- returns the specified electrode as an item stack")
        public Object[] getElectrode(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 3) {
                throw new IllegalArgumentException("Electrode slots are 1-3");
            }
            final ItemStack stack = (ItemStack)this.getTileEntity().inventory.get(slot + 22);
            final Map<String, Object> map = Utils.saveStack(stack);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemGraphiteElectrode) {
                map.put("damage", ItemNBTHelper.getInt(stack, "graphDmg"));
            }
            return new Object[] { map };
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables computer control for the attached machine")
        public Object[] enableComputerControl(final Context context, final Arguments args) {
            return super.enableComputerControl(context, args);
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables the machine. Call \"enableComputerControl(true)\" before using this and disable computer control before removing the computer")
        public Object[] setEnabled(final Context context, final Arguments args) {
            return super.setEnabled(context, args);
        }
    }
}
