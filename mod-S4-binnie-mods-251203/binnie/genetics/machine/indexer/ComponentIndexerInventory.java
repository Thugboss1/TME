// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.indexer;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.machines.inventory.SetList;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.inventory.IInventory;
import binnie.core.machines.inventory.ComponentInventory;

public abstract class ComponentIndexerInventory<T> extends ComponentInventory implements IInventory
{
    protected int guiRefreshCounter;
    protected List<Integer> sortedInventory;
    private final int indexerSize;
    private final List<ItemStack> indexerInventory;
    @Nullable
    private T sortingMode;
    private boolean needsSorting;
    
    public ComponentIndexerInventory(final Machine machine) {
        super(machine);
        this.indexerSize = -1;
        this.guiRefreshCounter = 0;
        this.indexerInventory = new SetList<ItemStack>();
        this.sortedInventory = new SetList<Integer>();
        this.needsSorting = true;
    }
    
    public int func_70302_i_() {
        if (this.indexerSize > 0) {
            return this.indexerSize + 1;
        }
        return this.indexerInventory.size() + 1;
    }
    
    public ItemStack func_70301_a(final int index) {
        if (index >= 0 && index < this.indexerInventory.size()) {
            return this.indexerInventory.get(index);
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70298_a(final int index, final int amount) {
        final ItemStack stackInSlot = this.func_70301_a(index);
        if (!stackInSlot.func_190926_b()) {
            final ItemStack returnStack = stackInSlot.func_77946_l();
            this.func_70299_a(index, ItemStack.field_190927_a);
            return returnStack;
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void func_70296_d() {
        super.func_70296_d();
        ++this.guiRefreshCounter;
    }
    
    public void func_70299_a(final int index, final ItemStack itemStack) {
        if (index >= 0 && index < this.indexerInventory.size()) {
            this.indexerInventory.set(index, itemStack);
        }
        else if (!itemStack.func_190926_b()) {
            this.indexerInventory.add(itemStack);
        }
        this.needsSorting = true;
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return true;
    }
    
    @Nullable
    public T getMode() {
        return this.sortingMode;
    }
    
    public void setMode(final T mode) {
        this.sortingMode = mode;
        this.needsSorting = true;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound2) {
        final NBTTagCompound nbttagcompound3 = super.writeToNBT(nbttagcompound2);
        final NBTTagList indexerNBT = new NBTTagList();
        for (final ItemStack item : this.indexerInventory) {
            final NBTTagCompound itemNBT = new NBTTagCompound();
            item.func_77955_b(itemNBT);
            indexerNBT.func_74742_a((NBTBase)itemNBT);
        }
        nbttagcompound3.func_74782_a("indexer", (NBTBase)indexerNBT);
        return nbttagcompound3;
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        super.readFromNBT(nbttagcompound);
        final NBTTagList indexerNBT = nbttagcompound.func_150295_c("indexer", 10);
        this.indexerInventory.clear();
        for (int i = 0; i < indexerNBT.func_74745_c(); ++i) {
            final NBTTagCompound itemNBT = indexerNBT.func_150305_b(i);
            this.func_70299_a(i, new ItemStack(itemNBT));
        }
        this.needsSorting = true;
        this.func_70296_d();
    }
    
    public abstract void Sort();
    
    public List<ItemStack> getIndexerInventory() {
        return this.indexerInventory;
    }
    
    @Nullable
    public T getSortingMode() {
        return this.sortingMode;
    }
    
    public boolean isNeedsSorting() {
        return this.needsSorting;
    }
    
    public void setNeedsSorting(final boolean needsSorting) {
        this.needsSorting = needsSorting;
    }
    
    public int getGuiRefreshCounter() {
        return this.guiRefreshCounter;
    }
    
    public List<Integer> getSortedInventory() {
        return this.sortedInventory;
    }
}
