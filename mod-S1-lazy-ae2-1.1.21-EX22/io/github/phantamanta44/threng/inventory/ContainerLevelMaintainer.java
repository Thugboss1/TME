// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotFake;
import java.util.Objects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import io.github.phantamanta44.threng.tile.TileLevelMaintainer;
import io.github.phantamanta44.libnine.gui.L9Container;

public class ContainerLevelMaintainer extends L9Container
{
    private final TileLevelMaintainer tile;
    
    ContainerLevelMaintainer(final EntityPlayer player, final World world, final int x, final int y, final int z) {
        super(player.field_71071_by, 214);
        this.tile = Objects.requireNonNull((TileLevelMaintainer)world.func_175625_s(new BlockPos(x, y, z)));
        final TileLevelMaintainer.InventoryRequest reqInv = this.tile.getRequestInventory();
        for (int i = 0; i < 5; ++i) {
            this.func_75146_a((Slot)new SlotFake((IItemHandler)reqInv, i, 17, 19 + 20 * i));
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickType, final EntityPlayer player) {
        if (slotId >= 0 && slotId < this.field_75151_b.size()) {
            final Slot slot = this.func_75139_a(slotId);
            if (slot instanceof SlotFake) {
                final ItemStack hand = player.field_71071_by.func_70445_o();
                switch (clickType) {
                    case PICKUP: {
                        slot.func_75215_d(hand.func_190926_b() ? ItemStack.field_190927_a : hand.func_77946_l());
                        break;
                    }
                    case QUICK_MOVE: {
                        slot.func_75215_d(ItemStack.field_190927_a);
                        break;
                    }
                }
                return ItemStack.field_190927_a;
            }
        }
        return super.func_184996_a(slotId, dragType, clickType, player);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int index) {
        return ItemStack.field_190927_a;
    }
    
    public long getRequestQuantity(final int index) {
        return this.tile.getRequestInventory().getQuantity(index);
    }
    
    public void updateRequestQuantity(final int index, final long quantity) {
        this.sendInteraction(ByteUtils.writer().writeByte((byte)0).writeInt(index).writeLong(quantity).toArray());
    }
    
    public long getBatchSize(final int index) {
        return this.tile.getRequestInventory().getBatchSize(index);
    }
    
    public void updateBatchSize(final int index, final long quantity) {
        this.sendInteraction(ByteUtils.writer().writeByte((byte)1).writeInt(index).writeLong(quantity).toArray());
    }
    
    public void onClientInteraction(final ByteUtils.Reader data) {
        switch (data.readByte()) {
            case 0: {
                this.tile.getRequestInventory().updateQuantity(data.readInt(), data.readLong());
                break;
            }
            case 1: {
                this.tile.getRequestInventory().updateBatchSize(data.readInt(), data.readLong());
                break;
            }
        }
    }
}
