// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory.base;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import io.github.phantamanta44.libnine.util.world.BlockSide;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.threng.tile.base.TileSimpleProcessor;

public abstract class ContainerSimpleProcessor<T extends TileSimpleProcessor<?, ?, ?, ?, ?>> extends ContainerEnergized<T> implements IAllocableSides<SlotType.BasicIO>
{
    public ContainerSimpleProcessor(final T tile, final InventoryPlayer ipl) {
        super((TileEntity)tile, ipl);
        this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)tile.getUpgradeSlot(), 0, 146, 62));
    }
    
    public float getWorkFraction() {
        return this.tile.getWorkFraction();
    }
    
    public void setFace(final BlockSide face, final SlotType.BasicIO state) {
        this.sendInteraction(new byte[] { 0, (byte)face.ordinal(), (byte)state.ordinal() });
    }
    
    public SlotType.BasicIO getFace(final BlockSide face) {
        return this.tile.getFace(face);
    }
    
    public void onClientInteraction(final ByteUtils.Reader data) {
        final byte opcode = data.readByte();
        if (opcode == 0) {
            this.tile.setFace(BlockSide.values()[data.readByte()], SlotType.BasicIO.get(data.readByte()));
            return;
        }
        throw new IllegalStateException("Unknown opcode: " + opcode);
    }
}
