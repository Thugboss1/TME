// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.matrix;

import mekanism.common.multiblock.SynchronizedData;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.common.multiblock.MultiblockCache;

public class MatrixCache extends MultiblockCache<SynchronizedMatrixData>
{
    public NonNullList<ItemStack> inventory;
    
    public MatrixCache() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void apply(final SynchronizedMatrixData data) {
        data.setInventory(this.inventory);
    }
    
    @Override
    public void sync(final SynchronizedMatrixData data) {
        this.inventory = data.getInventory();
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        final NBTTagList tagList = nbtTags.func_150295_c("Items", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
            final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < 2) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
    }
    
    @Override
    public void save(final NBTTagCompound nbtTags) {
        final NBTTagList tagList = new NBTTagList();
        for (int slotCount = 0; slotCount < 2; ++slotCount) {
            if (!((ItemStack)this.inventory.get(slotCount)).func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slotCount);
                ((ItemStack)this.inventory.get(slotCount)).func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        nbtTags.func_74782_a("Items", (NBTBase)tagList);
    }
}
