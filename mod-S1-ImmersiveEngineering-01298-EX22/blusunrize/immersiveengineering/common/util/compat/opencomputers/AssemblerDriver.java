// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.opencomputers;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import java.util.HashMap;
import li.cil.oc.api.machine.Callback;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.tool.AssemblerHandler;
import net.minecraft.item.ItemStack;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import li.cil.oc.api.network.ManagedEnvironment;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import li.cil.oc.api.prefab.DriverSidedTileEntity;

public class AssemblerDriver extends DriverSidedTileEntity
{
    public ManagedEnvironment createEnvironment(final World w, final BlockPos bp, final EnumFacing s) {
        final TileEntity te = w.func_175625_s(bp);
        if (te instanceof TileEntityAssembler) {
            final TileEntityAssembler assembler = (TileEntityAssembler)te;
            final TileEntityAssembler master = ((TileEntityMultiblockPart<TileEntityAssembler>)assembler).master();
            if (master != null && assembler.isRedstonePos()) {
                return (ManagedEnvironment)new AssemblerEnvironment(w, master.func_174877_v(), TileEntityAssembler.class);
            }
        }
        return null;
    }
    
    public Class<?> getTileEntityClass() {
        return TileEntityAssembler.class;
    }
    
    public class AssemblerEnvironment extends ManagedEnvMultiblock<TileEntityAssembler>
    {
        public String preferredName() {
            return "ie_assembler";
        }
        
        public int priority() {
            return 1000;
        }
        
        public AssemblerEnvironment(final World w, final BlockPos bp, final Class<? extends TileEntityIEBase> teClass) {
            super(w, bp, teClass);
        }
        
        @Callback(doc = "function(recipe:int):boolean -- get whether the ingredients for the specified recipe are available")
        public Object[] hasIngredients(final Context context, final Arguments args) {
            final int recipe = args.checkInteger(0);
            if (recipe > 3 || recipe < 1) {
                throw new IllegalArgumentException("Only recipes 1-3 are available");
            }
            final TileEntityAssembler master = this.getTileEntity();
            if (((ItemStack)master.patterns[recipe - 1].inv.get(9)).func_190926_b()) {
                throw new IllegalArgumentException("The requested recipe is invalid");
            }
            final TileEntityAssembler.CrafterPatternInventory pattern = master.patterns[recipe - 1];
            final AssemblerHandler.IRecipeAdapter adapter = AssemblerHandler.findAdapter(pattern.recipe);
            final ArrayList<ItemStack> queryList = new ArrayList<ItemStack>();
            for (final ItemStack stack : master.inventory) {
                if (!stack.func_190926_b()) {
                    queryList.add(stack.func_77946_l());
                }
            }
            final AssemblerHandler.RecipeQuery[] queries = adapter.getQueriedInputs(pattern.recipe, pattern.inv);
            if (queries == null) {
                throw new IllegalArgumentException("The Assembler cannot craft this recipe");
            }
            return new Object[] { master.consumeIngredients(queries, queryList, false, null) };
        }
        
        @Callback(doc = "function(recipe:int):table -- get the recipe in the specified position")
        public Object[] getRecipe(final Context context, final Arguments args) {
            final int recipe = args.checkInteger(0);
            if (recipe > 3 || recipe < 1) {
                throw new IllegalArgumentException("Only recipes 1-3 are available");
            }
            final TileEntityAssembler te = this.getTileEntity();
            final HashMap<String, Object> ret = new HashMap<String, Object>();
            for (int i = 0; i < 9; ++i) {
                ret.put("in" + (i + 1), te.patterns[recipe - 1].inv.get(i));
            }
            ret.put("out", te.patterns[recipe - 1].inv.get(9));
            return new Object[] { ret };
        }
        
        @Callback(doc = "function(recipe:int):boolean -- check whether the recipe in the specified position has an output")
        public Object[] isValidRecipe(final Context context, final Arguments args) {
            final int recipe = args.checkInteger(0);
            if (recipe > 3 || recipe < 1) {
                throw new IllegalArgumentException("Only recipes 1-3 are available");
            }
            return new Object[] { !((ItemStack)this.getTileEntity().patterns[recipe - 1].inv.get(9)).func_190926_b() };
        }
        
        @Callback(doc = "function(tank:int):table -- gets the specified tank")
        public Object[] getTank(final Context context, final Arguments args) {
            final int tank = args.checkInteger(0);
            if (tank > 3 || tank < 1) {
                throw new IllegalArgumentException("Only tanks 1-3 are available");
            }
            return new Object[] { this.getTileEntity().tanks[tank - 1].getInfo() };
        }
        
        @Callback(doc = "function():int -- returns the maximum amount of energy that can be stored")
        public Object[] getMaxEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getMaxEnergyStored() };
        }
        
        @Callback(doc = "function():int -- returns the amount of energy stored")
        public Object[] getEnergyStored(final Context context, final Arguments args) {
            return new Object[] { this.getTileEntity().energyStorage.getEnergyStored() };
        }
        
        @Callback(doc = "function(slot:int):table -- returns the stack in the specified slot")
        public Object[] getStackInSlot(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 18) {
                throw new IllegalArgumentException("Only slots 1-18 are available");
            }
            return new Object[] { this.getTileEntity().inventory.get(slot - 1) };
        }
        
        @Callback(doc = "function(slot:int):table -- returns the stack in the output slot of the specified recipe")
        public Object[] getBufferStack(final Context context, final Arguments args) {
            final int slot = args.checkInteger(0);
            if (slot < 1 || slot > 3) {
                throw new IllegalArgumentException("Only recipes 1-3 are available");
            }
            return new Object[] { this.getTileEntity().inventory.get(17 + slot) };
        }
        
        @Callback(doc = "function(enabled:bool):nil -- Enables or disables computer control for the attached machine")
        public Object[] enableComputerControl(final Context context, final Arguments args) {
            final TileEntityAssembler te = this.getTileEntity();
            te.isComputerControlled = args.checkBoolean(0);
            for (int i = 0; i < 3; ++i) {
                te.computerOn[i] = true;
            }
            return null;
        }
        
        @Callback(doc = "function(recipe:int) -- enables or disables the specified recipe")
        public Object[] setEnabled(final Context context, final Arguments args) {
            final boolean on = args.checkBoolean(1);
            final int recipe = args.checkInteger(0);
            if (recipe > 3 || recipe < 1) {
                throw new IllegalArgumentException("Only recipes 1-3 are available");
            }
            this.getTileEntity().computerOn[recipe - 1] = on;
            return null;
        }
    }
}
