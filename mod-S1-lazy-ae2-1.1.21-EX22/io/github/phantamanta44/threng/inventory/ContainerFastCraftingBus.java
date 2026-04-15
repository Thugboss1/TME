// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import io.github.phantamanta44.libnine.util.world.BlockSide;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import java.util.Objects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import io.github.phantamanta44.threng.tile.TileFastCraftingBus;
import io.github.phantamanta44.threng.util.SlotType;
import io.github.phantamanta44.libnine.util.world.IAllocableSides;
import io.github.phantamanta44.libnine.gui.L9Container;

public class ContainerFastCraftingBus extends L9Container implements IAllocableSides<SlotType.BasicIO>
{
    private final TileFastCraftingBus tile;
    
    ContainerFastCraftingBus(final EntityPlayer player, final World world, final int x, final int y, final int z) {
        super(player.field_71071_by);
        this.tile = Objects.requireNonNull((TileFastCraftingBus)world.func_175625_s(new BlockPos(x, y, z)));
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)this.tile.getPatternInventory(), i, 8 + 18 * i, 62));
        }
        for (int yPos = 0; yPos < 3; ++yPos) {
            for (int xPos = 0; xPos < 3; ++xPos) {
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)this.tile.getImportInventory(), yPos * 3 + xPos, 62 + xPos * 18, 8 + yPos * 18));
            }
        }
        for (int yPos = 0; yPos < 3; ++yPos) {
            for (int xPos = 0; xPos < 3; ++xPos) {
                this.func_75146_a((Slot)new SlotItemHandler((IItemHandler)this.tile.getExportInventory(), yPos * 3 + xPos, 116 + xPos * 18, 8 + yPos * 18));
            }
        }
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
