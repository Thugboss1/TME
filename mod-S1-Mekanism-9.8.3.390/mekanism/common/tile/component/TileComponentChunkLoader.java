// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.component;

import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTBase;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.MekanismUtils;
import mekanism.common.Mekanism;
import mekanism.common.security.ISecurityTile;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.Upgrade;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.config.MekanismConfig;
import mekanism.common.chunkloading.IChunkLoader;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.HashSet;
import mekanism.api.Coord4D;
import net.minecraft.util.math.ChunkPos;
import java.util.Set;
import net.minecraftforge.common.ForgeChunkManager;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.base.ITileComponent;

public class TileComponentChunkLoader implements ITileComponent
{
    public TileEntityContainerBlock tileEntity;
    public ForgeChunkManager.Ticket chunkTicket;
    public Set<ChunkPos> chunkSet;
    public Coord4D prevCoord;
    
    public TileComponentChunkLoader(final TileEntityContainerBlock tile) {
        this.chunkSet = new HashSet<ChunkPos>();
        this.tileEntity = tile;
        tile.components.add(this);
    }
    
    public void setTicket(final ForgeChunkManager.Ticket t) {
        if (this.chunkTicket != t && this.chunkTicket != null && this.chunkTicket.world == this.tileEntity.func_145831_w()) {
            for (final ChunkPos chunk : this.chunkTicket.getChunkList()) {
                if (ForgeChunkManager.getPersistentChunksFor(this.tileEntity.func_145831_w()).keys().contains((Object)chunk)) {
                    ForgeChunkManager.unforceChunk(this.chunkTicket, chunk);
                }
            }
            ForgeChunkManager.releaseTicket(this.chunkTicket);
        }
        this.chunkTicket = t;
    }
    
    public void release() {
        this.setTicket(null);
    }
    
    public void sortChunks() {
        if (this.chunkTicket != null) {
            for (final ChunkPos chunk : this.chunkTicket.getChunkList()) {
                if (!this.chunkSet.contains(chunk) && ForgeChunkManager.getPersistentChunksFor(this.tileEntity.func_145831_w()).keys().contains((Object)chunk)) {
                    ForgeChunkManager.unforceChunk(this.chunkTicket, chunk);
                }
            }
            for (final ChunkPos chunk : this.chunkSet) {
                if (!this.chunkTicket.getChunkList().contains((Object)chunk)) {
                    ForgeChunkManager.forceChunk(this.chunkTicket, chunk);
                }
            }
        }
    }
    
    public void refreshChunkSet() {
        final IChunkLoader loader = (IChunkLoader)this.tileEntity;
        if (!this.chunkSet.equals(loader.getChunkSet())) {
            this.chunkSet = loader.getChunkSet();
            this.sortChunks();
        }
    }
    
    public void forceChunks(final ForgeChunkManager.Ticket ticket) {
        this.setTicket(ticket);
        for (final ChunkPos chunk : this.chunkSet) {
            ForgeChunkManager.forceChunk(this.chunkTicket, chunk);
        }
    }
    
    public boolean canOperate() {
        return MekanismConfig.current().general.allowChunkloading.val() && ((IUpgradeTile)this.tileEntity).getComponent().getInstalledTypes().contains(Upgrade.ANCHOR);
    }
    
    @Override
    public void tick() {
        if (!this.tileEntity.func_145831_w().field_72995_K) {
            if (this.prevCoord == null || !this.prevCoord.equals(Coord4D.get(this.tileEntity))) {
                this.release();
                this.prevCoord = Coord4D.get(this.tileEntity);
            }
            if (this.chunkTicket != null && (!this.canOperate() || this.chunkTicket.world != this.tileEntity.func_145831_w())) {
                this.release();
            }
            this.refreshChunkSet();
            if (this.canOperate() && this.chunkTicket == null) {
                ForgeChunkManager.Ticket ticket;
                if (this.tileEntity instanceof ISecurityTile) {
                    ticket = ForgeChunkManager.requestPlayerTicket((Object)Mekanism.instance, MekanismUtils.getLastKnownUsername(((ISecurityTile)this.tileEntity).getSecurity().getOwnerUUID()), this.tileEntity.func_145831_w(), ForgeChunkManager.Type.NORMAL);
                }
                else {
                    ticket = ForgeChunkManager.requestTicket((Object)Mekanism.instance, this.tileEntity.func_145831_w(), ForgeChunkManager.Type.NORMAL);
                }
                if (ticket != null) {
                    ticket.getModData().func_74768_a("x", this.tileEntity.func_174877_v().func_177958_n());
                    ticket.getModData().func_74768_a("y", this.tileEntity.func_174877_v().func_177956_o());
                    ticket.getModData().func_74768_a("z", this.tileEntity.func_174877_v().func_177952_p());
                    this.forceChunks(ticket);
                }
            }
        }
    }
    
    @Override
    public void read(final NBTTagCompound nbtTags) {
        this.prevCoord = Coord4D.read(nbtTags.func_74775_l("prevCoord"));
        this.chunkSet.clear();
        final NBTTagList list = nbtTags.func_150295_c("chunkSet", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            this.chunkSet.add(new ChunkPos(compound.func_74762_e("chunkX"), compound.func_74762_e("chunkZ")));
        }
    }
    
    @Override
    public void read(final ByteBuf dataStream) {
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        if (this.prevCoord != null) {
            nbtTags.func_74782_a("prevCoord", (NBTBase)this.prevCoord.write(new NBTTagCompound()));
        }
        final NBTTagList list = new NBTTagList();
        for (final ChunkPos pos : this.chunkSet) {
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74768_a("chunkX", pos.field_77276_a);
            compound.func_74768_a("chunkZ", pos.field_77275_b);
            list.func_74742_a((NBTBase)compound);
        }
        nbtTags.func_74782_a("chunkSet", (NBTBase)list);
    }
    
    @Override
    public void write(final TileNetworkList data) {
    }
    
    @Override
    public void invalidate() {
        if (!this.tileEntity.func_145831_w().field_72995_K) {
            this.release();
        }
    }
}
