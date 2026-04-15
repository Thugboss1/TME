// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import java.util.Iterator;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.controllers.ChunkController;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.math.ChunkPos;
import java.util.List;

public class JobChunkLoader extends JobInterface
{
    private List<ChunkPos> chunks;
    private int ticks;
    private long playerLastSeen;
    
    public JobChunkLoader(final EntityNPCInterface npc) {
        super(npc);
        this.chunks = new ArrayList<ChunkPos>();
        this.ticks = 20;
        this.playerLastSeen = 0L;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74772_a("ChunkPlayerLastSeen", this.playerLastSeen);
        return compound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.playerLastSeen = compound.func_74763_f("ChunkPlayerLastSeen");
    }
    
    @Override
    public boolean aiShouldExecute() {
        --this.ticks;
        if (this.ticks > 0) {
            return false;
        }
        this.ticks = 20;
        final List players = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b(48.0, 48.0, 48.0));
        if (!players.isEmpty()) {
            this.playerLastSeen = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() > this.playerLastSeen + 600000L) {
            ChunkController.instance.deleteNPC(this.npc);
            this.chunks.clear();
            return false;
        }
        final ForgeChunkManager.Ticket ticket = ChunkController.instance.getTicket(this.npc);
        if (ticket == null) {
            return false;
        }
        final double x = this.npc.field_70165_t / 16.0;
        final double z = this.npc.field_70161_v / 16.0;
        final List<ChunkPos> list = new ArrayList<ChunkPos>();
        list.add(new ChunkPos(MathHelper.func_76128_c(x), MathHelper.func_76128_c(z)));
        list.add(new ChunkPos(MathHelper.func_76143_f(x), MathHelper.func_76143_f(z)));
        list.add(new ChunkPos(MathHelper.func_76128_c(x), MathHelper.func_76143_f(z)));
        list.add(new ChunkPos(MathHelper.func_76143_f(x), MathHelper.func_76128_c(z)));
        for (final ChunkPos chunk : list) {
            if (!this.chunks.contains(chunk)) {
                ForgeChunkManager.forceChunk(ticket, chunk);
            }
            else {
                this.chunks.remove(chunk);
            }
        }
        for (final ChunkPos chunk : this.chunks) {
            ForgeChunkManager.unforceChunk(ticket, chunk);
        }
        this.chunks = list;
        return false;
    }
    
    @Override
    public boolean aiContinueExecute() {
        return false;
    }
    
    @Override
    public void reset() {
        ChunkController.instance.deleteNPC(this.npc);
        this.chunks.clear();
        this.playerLastSeen = 0L;
    }
    
    @Override
    public void delete() {
    }
}
