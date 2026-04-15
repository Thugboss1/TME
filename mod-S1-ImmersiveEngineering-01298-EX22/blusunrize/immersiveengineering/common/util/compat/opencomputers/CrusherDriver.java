// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import java.util.Iterator;
import java.util.List;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import java.util.HashMap;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class CrusherDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing facing) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityCrusher) {
            final TileEntityCrusher crush = (TileEntityCrusher)te;
            final TileEntityCrusher master = ((TileEntityMultiblockPart<TileEntityCrusher>)crush).master();
            if (master != null && crush.isRedstonePos()) {
                return (ManagedEnvironment)new CrusherEnvironment(w, master.func_174877_v(), TileEntityCrusher.class);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityCrusher.class;
    }
    
    public class CrusherEnvironment extends ManagedEnvMultiblock<TileEntityCrusher>
    {
        public CrusherEnvironment(final World w, final BlockPos bp, final Class<? extends TileEntityIEBase> teClass) {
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
        
        @Callback(doc = "function():boolean -- get whether the crusher is currently crushing items")
        public Object[] isActive(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().shouldRenderAsActive() };
        }
        
        @Callback(doc = "function():table -- returns the entire input queue of the crusher")
        public Object[] getInputQueue(final Context context, final Arguments args) {
            final TileEntityCrusher master = this.getTileEntity();
            final Map<Integer, Object> ret = new HashMap<Integer, Object>();
            final List<TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe>> queue = (List<TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe>>)master.processQueue;
            for (int i = 0; i < queue.size(); ++i) {
                final TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe> currTmp = queue.get(i);
                if (currTmp instanceof TileEntityMultiblockMetal.MultiblockProcessInWorld) {
                    final TileEntityMultiblockMetal.MultiblockProcessInWorld<CrusherRecipe> curr = (TileEntityMultiblockMetal.MultiblockProcessInWorld)currTmp;
                    final Map<String, Object> recipe = new HashMap<String, Object>();
                    recipe.put("progress", curr.processTick);
                    recipe.put("maxProgress", curr.maxTicks);
                    final List<Map<String, Object>> input = new ArrayList<Map<String, Object>>(curr.inputItems.size());
                    for (final ItemStack in : curr.inputItems) {
                        input.add(Utils.saveStack(in));
                    }
                    recipe.put("input", input);
                    recipe.put("output", Utils.saveStack(curr.recipe.output));
                    ret.put(i + 1, recipe);
                }
            }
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
            return "ie_crusher";
        }
        
        public int priority() {
            return 1000;
        }
    }
}
