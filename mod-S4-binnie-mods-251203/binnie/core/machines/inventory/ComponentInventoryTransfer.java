// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import net.minecraft.util.NonNullList;
import binnie.core.machines.transfer.TransferResult;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.machines.transfer.TransferRequest;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import java.util.ArrayList;
import binnie.core.machines.IMachine;
import java.util.List;
import binnie.core.machines.MachineComponent;

public class ComponentInventoryTransfer extends MachineComponent
{
    private final List<Transfer> transfers;
    
    public ComponentInventoryTransfer(final IMachine machine) {
        super(machine);
        this.transfers = new ArrayList<Transfer>();
    }
    
    public void addRestock(final int[] buffer, final int destination, final int limit) {
        final Restock restock = new Restock(this.getMachine(), buffer, destination, limit);
        this.transfers.add(restock);
    }
    
    public void addRestock(final int[] buffer, final int destination) {
        final Restock restock = new Restock(this.getMachine(), buffer, destination);
        this.transfers.add(restock);
    }
    
    public void addStorage(final int source, final int[] destination) {
        final Storage storage = new Storage(this.getMachine(), source, destination);
        this.transfers.add(storage);
    }
    
    @Override
    public void onUpdate() {
        for (final Transfer transfer : this.transfers) {
            transfer.transfer(this.getMachine().getInterface((Class<IInventory>)IInventoryMachine.class));
        }
    }
    
    public void addStorage(final int source, final int[] destination, final Condition condition) {
        final Storage storage = new Storage(this.getMachine(), source, destination);
        final Transfer transfer = storage.setCondition(condition);
        this.transfers.add(transfer);
    }
    
    public abstract static class Transfer
    {
        protected final IMachine machine;
        @Nullable
        protected Condition condition;
        
        private Transfer(final IMachine machine) {
            this.machine = machine;
        }
        
        public final void transfer(final IInventory inv) {
            if (this.condition == null || this.fulfilled(inv)) {
                this.doTransfer(inv);
            }
        }
        
        protected boolean fulfilled(final IInventory inv) {
            return true;
        }
        
        protected void doTransfer(final IInventory inv) {
        }
        
        public final Transfer setCondition(final Condition condition) {
            this.condition = condition;
            return this;
        }
        
        public final IMachine getMachine() {
            return this.machine;
        }
    }
    
    private class Restock extends Transfer
    {
        private final int[] buffer;
        private final int destination;
        private final int limit;
        
        private Restock(final IMachine machine, final int[] buffer, final int destination, final int limit) {
            super(machine);
            this.buffer = buffer;
            this.destination = destination;
            this.limit = limit;
        }
        
        private Restock(final ComponentInventoryTransfer componentInventoryTransfer, final IMachine machine, final int[] buffer, final int destination) {
            this(componentInventoryTransfer, machine, buffer, destination, 64);
        }
        
        @Override
        protected void doTransfer(final IInventory inv) {
            if (inv.func_70301_a(this.destination).func_190926_b()) {
                for (final int i : this.buffer) {
                    if (!inv.func_70301_a(i).func_190926_b()) {
                        final ItemStack newStack = inv.func_70298_a(i, this.limit);
                        if (!newStack.func_190926_b()) {
                            inv.func_70299_a(this.destination, newStack);
                            return;
                        }
                    }
                }
            }
        }
    }
    
    private class Storage extends Transfer
    {
        private final int source;
        private final int[] destination;
        
        private Storage(final IMachine machine, final int source, final int[] destination) {
            super(machine);
            this.source = source;
            this.destination = destination;
        }
        
        @Override
        protected void doTransfer(final IInventory inv) {
            final ItemStack stackInSlot = inv.func_70301_a(this.source);
            if (!stackInSlot.func_190926_b()) {
                final TransferRequest transferRequest = new TransferRequest(stackInSlot, inv).setTargetSlots(this.destination).ignoreValidation();
                final TransferResult transferResult = transferRequest.transfer(null, true);
                if (transferResult.isSuccess()) {
                    final NonNullList<ItemStack> results = transferResult.getRemaining();
                    if (results.size() == 1) {
                        inv.func_70299_a(this.source, (ItemStack)results.get(0));
                    }
                }
            }
        }
        
        @Override
        protected boolean fulfilled(final IInventory inv) {
            final ItemStack stack = inv.func_70301_a(this.source);
            return !stack.func_190926_b() && (this.condition == null || this.condition.fulfilled(stack));
        }
    }
    
    @FunctionalInterface
    public interface Condition
    {
        boolean fulfilled(final ItemStack p0);
    }
}
