// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.light;

import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.server.management.PlayerChunkMap;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import cofh.thermaldynamics.multiblock.IGridTile;
import net.minecraft.world.World;
import cofh.thermaldynamics.util.WorldGridList;
import cofh.core.util.ChunkCoord;
import java.util.HashSet;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;

public class GridLight extends MultiBlockGrid<DuctUnitLight>
{
    public HashSet<ChunkCoord> chunks;
    public boolean upToDate;
    boolean lit;
    
    public GridLight(final WorldGridList worldGrid) {
        super(worldGrid);
        this.upToDate = false;
        this.lit = false;
    }
    
    public GridLight(final World worldObj) {
        super(worldObj);
        this.upToDate = false;
        this.lit = false;
    }
    
    @Override
    public boolean canAddBlock(final IGridTile aBlock) {
        return aBlock instanceof DuctUnitLight;
    }
    
    @Override
    public void onMajorGridChange() {
        super.onMajorGridChange();
        this.upToDate = false;
        this.chunks = null;
    }
    
    @Override
    public void onMinorGridChange() {
        super.onMinorGridChange();
        this.upToDate = false;
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
        final RedstoneControl rs = null;
        if (this.upToDate && this.worldGrid.worldObj.func_82737_E() % 160L != 0L) {
            if (rs != null) {
                for (int i = 0; i < 16; ++i) {
                    if (rs.nextRedstoneLevel[i] != -128) {
                        this.upToDate = false;
                    }
                }
            }
            return;
        }
        if (rs != null) {
            for (int i = 0; i < 16; ++i) {
                if (rs.nextRedstoneLevel[i] == -128) {
                    this.upToDate = false;
                }
            }
        }
        else {
            this.upToDate = true;
        }
        boolean shouldBeLit = rs != null && rs.shouldEmitLight();
        if (!shouldBeLit) {
            for (final Object object : Iterables.concat((Iterable)this.nodeSet, (Iterable)this.idleSet)) {
                final DuctUnitLight lamp = (DuctUnitLight)object;
                if (lamp.lit) {
                    shouldBeLit = true;
                    break;
                }
            }
        }
        if (this.lit != shouldBeLit) {
            this.setLight(shouldBeLit);
        }
    }
    
    public void setLight(final boolean lit) {
        this.lit = lit;
        if (this.chunks == null) {
            this.buildMap();
        }
        if (this.worldGrid.worldObj instanceof WorldServer) {
            final PacketBase packet = new PacketLight(lit, this);
            final WorldServer dimension = (WorldServer)this.worldGrid.worldObj;
            final PlayerChunkMap manger = dimension.func_184164_w();
            for (final EntityPlayer player : dimension.field_73010_i) {
                for (final ChunkCoord chunk : this.chunks) {
                    final PlayerChunkMapEntry inst = manger.func_187301_b(chunk.chunkX, chunk.chunkZ);
                    if (inst != null && inst.func_187275_d((EntityPlayerMP)player)) {
                        PacketHandler.sendTo(packet, player);
                        break;
                    }
                }
            }
            for (final DuctUnitLight block : Iterables.concat((Iterable)this.nodeSet, (Iterable)this.idleSet)) {
                block.checkLight();
            }
        }
    }
    
    public void buildMap() {
        this.chunks = new HashSet<ChunkCoord>();
        for (final DuctUnitLight iGridTile : Iterables.concat((Iterable)this.nodeSet, (Iterable)this.idleSet)) {
            this.buildMapEntry(iGridTile);
        }
    }
    
    private void buildMapEntry(final DuctUnitLight iGridTile) {
        this.chunks.add(new ChunkCoord(iGridTile.x() >> 4, iGridTile.z() >> 4));
    }
}
