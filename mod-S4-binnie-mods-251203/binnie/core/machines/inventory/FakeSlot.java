// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class FakeSlot extends InventorySlot
{
    public static final FakeSlot INSTANCE;
    
    private FakeSlot() {
        super(0, null);
    }
    
    @Override
    public boolean isFake() {
        return true;
    }
    
    @Override
    public void setType(final Type type) {
    }
    
    @Override
    public void setContent(final ItemStack itemStack) {
    }
    
    @Override
    public ItemStack decrStackSize(final int amount) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack getContent() {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack getItemStack() {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public String getName() {
        return "Fake Slot!";
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound slotNBT) {
        return slotNBT;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound slotNBT) {
    }
    
    static {
        INSTANCE = new FakeSlot();
    }
}
