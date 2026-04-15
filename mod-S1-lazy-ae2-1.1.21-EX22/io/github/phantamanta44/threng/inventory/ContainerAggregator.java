// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory;

import net.minecraft.inventory.Slot;
import net.minecraftforge.items.SlotItemHandler;
import java.util.Objects;
import net.minecraft.util.math.BlockPos;
import io.github.phantamanta44.threng.tile.base.TileSimpleProcessor;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import io.github.phantamanta44.threng.tile.TileAggregator;
import io.github.phantamanta44.threng.inventory.base.ContainerSimpleProcessor;

public class ContainerAggregator extends ContainerSimpleProcessor<TileAggregator>
{
    ContainerAggregator(final EntityPlayer player, final World world, final int x, final int y, final int z) {
        super(Objects.requireNonNull((TileAggregator)world.func_175625_s(new BlockPos(x, y, z))), player.field_71071_by);
        for (int i = 0; i < 3; ++i) {
            this.func_75146_a((Slot)new SlotItemHandler(((TileAggregator)this.tile).getInputSlots(), i, 28 + i * 20, 35));
        }
        this.func_75146_a((Slot)new SlotItemHandler(((TileAggregator)this.tile).getOutputSlot(), 0, 128, 35));
    }
}
