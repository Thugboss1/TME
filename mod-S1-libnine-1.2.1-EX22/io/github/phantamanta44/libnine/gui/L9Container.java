// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.gui;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import io.github.phantamanta44.libnine.network.PacketClientContainerInteraction;
import io.github.phantamanta44.libnine.LibNine;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public class L9Container extends Container
{
    private boolean hasInvPlayer;
    private boolean hasInvOther;
    
    public L9Container(final InventoryPlayer ipl, final int height) {
        this.hasInvPlayer = false;
        this.hasInvOther = false;
        this.initPlayerInventory(ipl, height);
    }
    
    public L9Container(final InventoryPlayer ipl) {
        this(ipl, 166);
    }
    
    public L9Container() {
        this.hasInvPlayer = false;
        this.hasInvOther = false;
    }
    
    protected void initPlayerInventory(final InventoryPlayer ipl, final int height) {
        final int offset = height - 82;
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)ipl, col + row * 9 + 9, 8 + col * 18, offset + row * 18));
            }
        }
        for (int col2 = 0; col2 < 9; ++col2) {
            this.func_75146_a(new Slot((IInventory)ipl, col2, 8 + col2 * 18, offset + 58));
        }
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int index) {
        if (this.hasInvPlayer) {
            final Slot slot = this.field_75151_b.get(index);
            if (slot != null && slot.func_75216_d()) {
                final ItemStack orig = slot.func_75211_c();
                final ItemStack stack = orig.func_77946_l();
                boolean shouldDoPlayerInvTransfer = true;
                if (this.hasInvOther) {
                    if (index >= 36) {
                        if (!this.func_75135_a(stack, 0, 36, false)) {
                            return ItemStack.field_190927_a;
                        }
                        shouldDoPlayerInvTransfer = false;
                    }
                    else {
                        boolean changed = false;
                        for (int i = 36; i < this.field_75151_b.size(); ++i) {
                            if (this.field_75151_b.get(i).func_75214_a(stack) && this.func_75135_a(stack, i, i + 1, false)) {
                                changed = true;
                                if (stack.func_190926_b()) {
                                    break;
                                }
                            }
                        }
                        if (!changed) {
                            return ItemStack.field_190927_a;
                        }
                        shouldDoPlayerInvTransfer = false;
                    }
                }
                if (shouldDoPlayerInvTransfer) {
                    if (index < 27) {
                        if (!this.func_75135_a(stack, 27, 36, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (!this.func_75135_a(stack, 0, 27, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                if (stack.func_190916_E() == 0) {
                    slot.func_75215_d(ItemStack.field_190927_a);
                }
                else {
                    if (stack.func_190916_E() != orig.func_190916_E()) {
                        slot.func_75215_d(stack);
                        return orig;
                    }
                    slot.func_75218_e();
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected Slot func_75146_a(final Slot slot) {
        if (slot.field_75224_c instanceof InventoryPlayer) {
            this.hasInvPlayer = true;
        }
        else {
            this.hasInvOther = true;
        }
        return super.func_75146_a(slot);
    }
    
    protected void sendInteraction(final byte[] data) {
        LibNine.PROXY.getRegistrar().lookUpContainerVirtue(this.getClass()).getNetworkHandler().sendToServer((IMessage)new PacketClientContainerInteraction(data));
    }
    
    public void onClientInteraction(final ByteUtils.Reader data) {
        throw new UnsupportedOperationException("This container supports no custom client interaction!");
    }
}
