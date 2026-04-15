// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import li.cil.oc.api.machine.Callback;
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import net.minecraft.item.ItemStack;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFermenter;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class FermenterDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityFermenter) {
            final TileEntityFermenter ferment = (TileEntityFermenter)te;
            final TileEntityFermenter master = ((TileEntityMultiblockPart<TileEntityFermenter>)ferment).master();
            if (master != null && ferment.isRedstonePos()) {
                return (ManagedEnvironment)new FermenterEnvironment(w, master.func_174877_v());
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityFermenter.class;
    }
    
    public class FermenterEnvironment extends ManagedEnvMultiblock<TileEntityFermenter>
    {
        public FermenterEnvironment(final World w, final BlockPos bp) {
            super(w, bp, TileEntityFermenter.class);
        }
        
        @Callback(doc = "function(slot:int):table, table, table, int -- returns the recipe for the specified input slot")
        public Object[] getRecipe(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 8) {
                throw new IllegalArgumentException("Input slots are 1-8");
            }
            final TileEntityFermenter master = this.getTileEntity();
            final FermenterRecipe recipe = FermenterRecipe.findRecipe((ItemStack)master.inventory.get(slot - 1));
            if (recipe != null) {
                return new Object[] { master.inventory.get(slot - 1), recipe.itemOutput, recipe.fluidOutput, recipe.getTotalProcessTime() };
            }
            return null;
        }
        
        @Callback(doc = "function(slot:int) -- returns the stack in the specified input slot")
        public Object[] getInputStack(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 8) {
                throw new IllegalArgumentException("Input slots are 1-8");
            }
            return new Object[] { this.getTileEntity().inventory.get(slot - 1) };
        }
        
        @Callback(doc = "function():table -- returns the stack in the output slot")
        public Object[] getOutputStack(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().inventory.get(8) };
        }
        
        @Callback(doc = "function():table -- returns the output fluid tank")
        public Object[] getFluid(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().tanks[0].getInfo() };
        }
        
        @Callback(doc = "function():table -- returns the stack in the empty cannisters slot")
        public Object[] getEmptyCannisters(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().inventory.get(9) };
        }
        
        @Callback(doc = "function():table -- returns the stack in the filled cannisters slot")
        public Object[] getFilledCannisters(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().inventory.get(10) };
        }
        
        @Callback(doc = "function():int -- returns the maximum amount of energy stored")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback(doc = "function():int -- returns the amount of energy stored")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback(doc = "function():boolean -- returns whether the fermenter is running")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().shouldRenderAsActive() };
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables computer control for the attached machine")
        public Object[] enableComputerControl(final Context context, final Arguments args) {
            return super.enableComputerControl(context, args);
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables the machine. Call \"enableComputerControl(true)\" before using this and disable computer control before removing the computer")
        public Object[] setEnabled(final Context context, final Arguments args) {
            return super.setEnabled(context, args);
        }
        
        public String preferredName() {
            return "ie_fermenter";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
