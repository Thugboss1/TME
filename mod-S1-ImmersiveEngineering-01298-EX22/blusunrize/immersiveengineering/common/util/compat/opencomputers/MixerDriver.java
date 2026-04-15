// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import java.util.Iterator;
import java.util.Map;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class MixerDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityMixer) {
            final TileEntityMixer arc = (TileEntityMixer)te;
            final TileEntityMixer master = ((TileEntityMultiblockPart<TileEntityMixer>)arc).master();
            if (master != null && arc.isRedstonePos()) {
                return (ManagedEnvironment)new MixerEnvironment(w, master.func_174877_v(), TileEntityMixer.class);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityMixer.class;
    }
    
    public class MixerEnvironment extends ManagedEnvMultiblock<TileEntityMixer>
    {
        public MixerEnvironment(final World w, final BlockPos p, final Class<? extends TileEntityIEBase> teClass) {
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
        
        @Callback(doc = "function():boolean -- checks whether the mixer is currently active")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().shouldRenderAsActive() };
        }
        
        @Callback(doc = "function(stack:int):table -- returns the specified input stack as described in the manual")
        public Object[] getInputStack(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 12) {
                throw new IllegalArgumentException("Input slots are 1-12");
            }
            final TileEntityMixer master = this.getTileEntity();
            final Map<String, Object> stack = Utils.saveStack((ItemStack)master.inventory.get(slot - 1));
        Label_0179:
            for (final TileEntityMultiblockMetal.MultiblockProcess<MixerRecipe> p : master.processQueue) {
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
        
        @Callback(doc = "function():table -- get bottom fluid in tank")
        public Object[] getTank(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().tank.getInfo() };
        }
        
        @Callback(doc = "function():boolean -- check whether a valid recipe exists for the current inputs")
        public Object[] isValidRecipe(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().processQueue.get(0).recipe != null };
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
            return "ie_mixer";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
