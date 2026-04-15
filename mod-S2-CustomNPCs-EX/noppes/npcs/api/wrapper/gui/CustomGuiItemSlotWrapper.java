// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper.gui;

import net.minecraft.item.ItemStack;
import noppes.npcs.api.NpcAPI;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.Slot;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.gui.IItemSlot;

public class CustomGuiItemSlotWrapper extends CustomGuiComponentWrapper implements IItemSlot
{
    IItemStack stack;
    
    public CustomGuiItemSlotWrapper() {
    }
    
    public CustomGuiItemSlotWrapper(final int x, final int y) {
        this.setPos(x, y);
    }
    
    public CustomGuiItemSlotWrapper(final int x, final int y, final IItemStack stack) {
        this(x, y);
        this.setStack(stack);
    }
    
    @Override
    public boolean hasStack() {
        return this.stack != null && !this.stack.isEmpty();
    }
    
    @Override
    public IItemStack getStack() {
        return this.stack;
    }
    
    @Override
    public IItemSlot setStack(final IItemStack itemStack) {
        this.stack = itemStack;
        return this;
    }
    
    @Override
    public Slot getMCSlot() {
        return null;
    }
    
    @Override
    public int getType() {
        return 5;
    }
    
    @Override
    public NBTTagCompound toNBT(final NBTTagCompound nbt) {
        super.toNBT(nbt);
        if (this.hasStack()) {
            nbt.func_74782_a("stack", (NBTBase)this.stack.getItemNbt().getMCNBT());
        }
        return nbt;
    }
    
    @Override
    public CustomGuiComponentWrapper fromNBT(final NBTTagCompound nbt) {
        super.fromNBT(nbt);
        if (nbt.func_74764_b("stack")) {
            this.setStack(NpcAPI.Instance().getIItemStack(new ItemStack(nbt.func_74775_l("stack"))));
        }
        return this;
    }
}
