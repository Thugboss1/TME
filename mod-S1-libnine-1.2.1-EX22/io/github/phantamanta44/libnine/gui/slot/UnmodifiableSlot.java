// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.gui.slot;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class UnmodifiableSlot extends SlotItemHandler
{
    public UnmodifiableSlot(final IItemHandler inv, final int index, final int posX, final int posY) {
        super(inv, index, posX, posY);
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return false;
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return false;
    }
    
    public void func_75215_d(@Nonnull final ItemStack stack) {
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int amount) {
        return ItemStack.field_190927_a;
    }
}
