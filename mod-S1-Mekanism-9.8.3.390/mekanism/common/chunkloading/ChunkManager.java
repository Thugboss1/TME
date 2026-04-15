// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.chunkloading;

import com.google.common.collect.ListMultimap;
import mekanism.common.tile.component.TileComponentChunkLoader;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import net.minecraftforge.common.ForgeChunkManager;

public class ChunkManager implements ForgeChunkManager.LoadingCallback, ForgeChunkManager.PlayerOrderedLoadingCallback
{
    public void ticketsLoaded(final List<ForgeChunkManager.Ticket> tickets, final World world) {
        for (final ForgeChunkManager.Ticket ticket : tickets) {
            final int x = ticket.getModData().func_74762_e("x");
            final int y = ticket.getModData().func_74762_e("y");
            final int z = ticket.getModData().func_74762_e("z");
            final TileEntity tileEntity = world.func_175625_s(new BlockPos(x, y, z));
            if (tileEntity instanceof IChunkLoader) {
                final TileComponentChunkLoader chunkLoader = ((IChunkLoader)tileEntity).getChunkLoader();
                chunkLoader.refreshChunkSet();
                chunkLoader.forceChunks(ticket);
            }
        }
    }
    
    public ListMultimap<String, ForgeChunkManager.Ticket> playerTicketsLoaded(final ListMultimap<String, ForgeChunkManager.Ticket> tickets, final World world) {
        return tickets;
    }
}
