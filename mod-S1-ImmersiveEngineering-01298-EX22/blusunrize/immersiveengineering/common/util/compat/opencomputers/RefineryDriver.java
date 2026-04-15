// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.HashMap;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRefinery;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class RefineryDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityRefinery) {
            final TileEntityRefinery ref = (TileEntityRefinery)te;
            final TileEntityRefinery master = ((TileEntityMultiblockPart<TileEntityRefinery>)ref).master();
            if (master != null && ref.isRedstonePos()) {
                return (ManagedEnvironment)new RefineryEnvironment(w, master.func_174877_v(), TileEntityRefinery.class);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityRefinery.class;
    }
    
    public class RefineryEnvironment extends ManagedEnvMultiblock<TileEntityRefinery>
    {
        public RefineryEnvironment(final World w, final BlockPos bp, final Class<? extends TileEntityIEBase> teClass) {
            super(w, bp, teClass);
        }
        
        @Callback(doc = "function():number -- get energy storage capacity")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback(doc = "function():number -- get currently stored energy")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback(doc = "function():table -- get tankinfo for input tanks")
        public Object[] getInputFluidTanks(final Context context, final Arguments args) {
            final TileEntityRefinery master = this.getTileEntity();
            final HashMap<String, FluidTankInfo> ret = new HashMap<String, FluidTankInfo>(2);
            ret.put("input1", master.tanks[0].getInfo());
            ret.put("input2", master.tanks[1].getInfo());
            return new Object[] { ret };
        }
        
        @Callback(doc = "function():table -- get tankinfo for output tank")
        public Object[] getOutputTank(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().tanks[2].getInfo() };
        }
        
        @Callback(doc = "function():table -- get current recipe")
        public Object[] getRecipe(final Context context, final Arguments args) {
            final RefineryRecipe recipe = (RefineryRecipe)this.getTileEntity().processQueue.get(0).recipe;
            if (recipe == null) {
                throw new IllegalArgumentException("The recipe of the refinery is invalid");
            }
            final HashMap<String, FluidStack> ret = new HashMap<String, FluidStack>(3);
            ret.put("input1", recipe.input0);
            ret.put("input2", recipe.input1);
            ret.put("output", recipe.output);
            return new Object[] { ret };
        }
        
        @Callback(doc = "function():boolean -- check whether a valid recipe exists for the current inputs")
        public Object[] isValidRecipe(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().processQueue.get(0).recipe != null };
        }
        
        @Callback(doc = "function():table -- return item input slot contents for both input and output tanks")
        public Object[] getEmptyCannisters(final Context context, final Arguments args) {
            final TileEntityRefinery te = this.getTileEntity();
            final HashMap<String, ItemStack> ret = new HashMap<String, ItemStack>(3);
            ret.put("input1", (ItemStack)te.inventory.get(1));
            ret.put("input2", (ItemStack)te.inventory.get(3));
            ret.put("output", (ItemStack)te.inventory.get(4));
            return new Object[] { ret };
        }
        
        @Callback(doc = "function():table -- return item output slot contents for both input and output tanks")
        public Object[] getFullCannisters(final Context context, final Arguments args) {
            final TileEntityRefinery te = this.getTileEntity();
            final HashMap<String, ItemStack> ret = new HashMap<String, ItemStack>(3);
            ret.put("input1", (ItemStack)te.inventory.get(0));
            ret.put("input2", (ItemStack)te.inventory.get(2));
            ret.put("output", (ItemStack)te.inventory.get(5));
            return new Object[] { ret };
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
            return "ie_refinery";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
