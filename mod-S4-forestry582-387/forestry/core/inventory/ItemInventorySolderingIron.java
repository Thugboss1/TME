// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.item.Item;
import forestry.core.errors.EnumErrorCode;
import forestry.api.core.IErrorState;
import com.google.common.collect.ImmutableSet;
import forestry.core.circuits.ItemCircuitBoard;
import forestry.core.circuits.EnumCircuitBoardType;
import forestry.core.circuits.CircuitRegistry;
import forestry.core.circuits.CircuitRecipe;
import forestry.core.circuits.SolderManager;
import forestry.api.circuits.ICircuit;
import java.util.Collection;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.circuits.ICircuitLayout;
import forestry.core.utils.datastructures.RevolvingList;
import forestry.api.core.IErrorSource;

public class ItemInventorySolderingIron extends ItemInventory implements IErrorSource
{
    private final RevolvingList<ICircuitLayout> layouts;
    private static final short inputCircuitBoardSlot = 0;
    private static final short finishedCircuitBoardSlot = 1;
    private static final short ingredientSlot1 = 2;
    private static final short ingredientSlotCount = 4;
    
    public ItemInventorySolderingIron(final EntityPlayer player, final ItemStack itemStack) {
        super(player, 6, itemStack);
        (this.layouts = new RevolvingList<ICircuitLayout>(ChipsetManager.circuitRegistry.getRegisteredLayouts().values())).setCurrent(ChipsetManager.circuitRegistry.getDefaultLayout());
    }
    
    @Override
    public int func_70297_j_() {
        return 1;
    }
    
    public ICircuitLayout getLayout() {
        return this.layouts.getCurrent();
    }
    
    public void setLayout(final ICircuitLayout layout) {
        this.layouts.setCurrent(layout);
    }
    
    public void advanceLayout() {
        this.layouts.rotateRight();
    }
    
    public void regressLayout() {
        this.layouts.rotateLeft();
    }
    
    private ICircuit[] getCircuits(final boolean doConsume) {
        final ICircuit[] circuits = new ICircuit[4];
        for (short i = 0; i < 4; ++i) {
            final ItemStack ingredient = this.func_70301_a(2 + i);
            if (!ingredient.func_190926_b()) {
                final CircuitRecipe recipe = SolderManager.getMatchingRecipe(this.layouts.getCurrent(), ingredient);
                if (recipe != null) {
                    if (doConsume) {
                        this.func_70298_a(2 + i, recipe.getResource().func_190916_E());
                    }
                    circuits[i] = recipe.getCircuit();
                }
            }
        }
        return circuits;
    }
    
    @Override
    public void onSlotClick(final int slotIndex, final EntityPlayer player) {
        if (this.layouts.getCurrent() == CircuitRegistry.DUMMY_LAYOUT) {
            return;
        }
        final ItemStack inputCircuitBoard = this.func_70301_a(0);
        if (inputCircuitBoard.func_190926_b() || inputCircuitBoard.func_190916_E() > 1) {
            return;
        }
        if (!this.func_70301_a(1).func_190926_b()) {
            return;
        }
        if (!ChipsetManager.circuitRegistry.isChipset(inputCircuitBoard)) {
            return;
        }
        if (inputCircuitBoard.func_77952_i() < 0 || inputCircuitBoard.func_77952_i() >= EnumCircuitBoardType.values().length) {
            return;
        }
        final EnumCircuitBoardType type = EnumCircuitBoardType.values()[inputCircuitBoard.func_77952_i()];
        if (this.getCircuitCount() != type.getSockets()) {
            return;
        }
        final ICircuit[] circuits = this.getCircuits(true);
        final ItemStack outputCircuitBoard = ItemCircuitBoard.createCircuitboard(type, this.layouts.getCurrent(), circuits);
        this.func_70299_a(1, outputCircuitBoard);
        this.func_70299_a(0, ItemStack.field_190927_a);
    }
    
    private int getCircuitCount() {
        final ICircuit[] circuits = this.getCircuits(false);
        int count = 0;
        for (final ICircuit circuit : circuits) {
            if (circuit != null) {
                ++count;
            }
        }
        return count;
    }
    
    @Override
    public ImmutableSet<IErrorState> getErrorStates() {
        final ImmutableSet.Builder<IErrorState> errorStates = (ImmutableSet.Builder<IErrorState>)ImmutableSet.builder();
        if (this.layouts.getCurrent() == CircuitRegistry.DUMMY_LAYOUT) {
            errorStates.add((Object)EnumErrorCode.NO_CIRCUIT_LAYOUT);
        }
        final ItemStack blankCircuitBoard = this.func_70301_a(0);
        if (blankCircuitBoard.func_190926_b()) {
            errorStates.add((Object)EnumErrorCode.NO_CIRCUIT_BOARD);
        }
        else {
            final EnumCircuitBoardType type = EnumCircuitBoardType.values()[blankCircuitBoard.func_77952_i()];
            int circuitCount = 0;
            for (short i = 0; i < type.getSockets(); ++i) {
                if (!this.func_70301_a(2 + i).func_190926_b()) {
                    ++circuitCount;
                }
            }
            if (circuitCount != type.getSockets()) {
                errorStates.add((Object)EnumErrorCode.CIRCUIT_MISMATCH);
            }
            else {
                final int count = this.getCircuitCount();
                if (count != type.getSockets()) {
                    errorStates.add((Object)EnumErrorCode.NO_CIRCUIT_LAYOUT);
                }
            }
        }
        return (ImmutableSet<IErrorState>)errorStates.build();
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return false;
        }
        final Item item = itemStack.func_77973_b();
        if (slotIndex == 0) {
            return item instanceof ItemCircuitBoard;
        }
        if (slotIndex >= 2 && slotIndex < 6) {
            final CircuitRecipe recipe = SolderManager.getMatchingRecipe(this.layouts.getCurrent(), itemStack);
            return recipe != null;
        }
        return false;
    }
}
