// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.world;

import java.util.Iterator;
import net.minecraft.network.Packet;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.HashSet;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;

public abstract class ChunkExtension
{
    public final Chunk chunk;
    public final ChunkPos coord;
    public final WorldExtension world;
    public HashSet<EntityPlayerMP> watchedPlayers;
    
    public ChunkExtension(final Chunk chunk, final WorldExtension world) {
        this.chunk = chunk;
        this.coord = chunk.func_76632_l();
        this.world = world;
        this.watchedPlayers = new HashSet<EntityPlayerMP>();
    }
    
    public void loadData(final NBTTagCompound tag) {
    }
    
    public void saveData(final NBTTagCompound tag) {
    }
    
    public void load() {
    }
    
    public void unload() {
    }
    
    public final void sendPacketToPlayers(final Packet packet) {
        for (final EntityPlayerMP player : this.watchedPlayers) {
            player.field_71135_a.func_147359_a(packet);
        }
    }
    
    public final void watchPlayer(final EntityPlayerMP player) {
        this.watchedPlayers.add(player);
        this.onWatchPlayer(player);
    }
    
    public void onWatchPlayer(final EntityPlayerMP player) {
    }
    
    public final void unwatchPlayer(final EntityPlayerMP player) {
        this.watchedPlayers.remove(player);
        this.onUnWatchPlayer(player);
    }
    
    public void onUnWatchPlayer(final EntityPlayerMP player) {
    }
    
    public void sendUpdatePackets() {
    }
    
    @Override
    public int hashCode() {
        return this.coord.field_77276_a ^ this.coord.field_77275_b;
    }
    
    @Override
    public boolean equals(final Object o) {
        return (o instanceof ChunkExtension && ((ChunkExtension)o).coord.equals((Object)this.coord)) || (o instanceof ChunkPos && this.coord.equals(o)) || (o instanceof Long && (long)o == ((long)this.coord.field_77276_a << 32 | (long)this.coord.field_77275_b));
    }
}
