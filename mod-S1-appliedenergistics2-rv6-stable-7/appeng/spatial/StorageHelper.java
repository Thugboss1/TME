// 
// Decompiled by Procyon v0.6.0
// 

package appeng.spatial;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import appeng.util.Platform;
import appeng.api.util.WorldCoord;
import net.minecraft.util.math.AxisAlignedBB;
import appeng.api.AEApi;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.common.util.ITeleporter;
import appeng.core.AppEng;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.Entity;

public class StorageHelper
{
    private static StorageHelper instance;
    
    public static StorageHelper getInstance() {
        if (StorageHelper.instance == null) {
            StorageHelper.instance = new StorageHelper();
        }
        return StorageHelper.instance;
    }
    
    private Entity teleportEntity(final Entity entity, final TelDestination link) {
        WorldServer oldWorld;
        WorldServer newWorld;
        try {
            oldWorld = (WorldServer)entity.field_70170_p;
            newWorld = (WorldServer)link.dim;
        }
        catch (final Throwable e) {
            return entity;
        }
        if (oldWorld == null) {
            return entity;
        }
        if (newWorld == null) {
            return entity;
        }
        if (newWorld == oldWorld) {
            return entity;
        }
        if (entity.func_184218_aH()) {
            return this.teleportEntity(entity.func_184187_bx(), link);
        }
        final List<Entity> passangers = entity.func_184188_bt();
        final List<Entity> passangersOnOtherSide = new ArrayList<Entity>();
        if (!passangers.isEmpty()) {
            for (final Entity passanger : passangers) {
                passanger.func_184210_p();
                passangersOnOtherSide.add(this.teleportEntity(passanger, link));
            }
        }
        newWorld.func_72863_F().func_186025_d(MathHelper.func_76128_c(link.x) >> 4, MathHelper.func_76128_c(link.z) >> 4);
        if (entity instanceof EntityPlayerMP && link.dim.field_73011_w instanceof StorageWorldProvider) {
            AppEng.instance().getAdvancementTriggers().getSpatialExplorer().trigger((EntityPlayerMP)entity);
        }
        entity.changeDimension(link.dim.field_73011_w.getDimension(), (ITeleporter)new METeleporter(link));
        if (!passangersOnOtherSide.isEmpty()) {
            for (final Entity passanger : passangersOnOtherSide) {
                passanger.func_184205_a(entity, true);
            }
        }
        return entity;
    }
    
    private void transverseEdges(final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ, final ISpatialVisitor visitor) {
        for (int y = minY; y < maxY; ++y) {
            for (int z = minZ; z < maxZ; ++z) {
                visitor.visit(new BlockPos(minX, y, z));
                visitor.visit(new BlockPos(maxX, y, z));
            }
        }
        for (int x = minX; x < maxX; ++x) {
            for (int z = minZ; z < maxZ; ++z) {
                visitor.visit(new BlockPos(x, minY, z));
                visitor.visit(new BlockPos(x, maxY, z));
            }
        }
        for (int x = minX; x < maxX; ++x) {
            for (int y2 = minY; y2 < maxY; ++y2) {
                visitor.visit(new BlockPos(x, y2, minZ));
                visitor.visit(new BlockPos(x, y2, maxZ));
            }
        }
    }
    
    public void swapRegions(final World srcWorld, final int srcX, final int srcY, final int srcZ, final World dstWorld, final int dstX, final int dstY, final int dstZ, final int scaleX, final int scaleY, final int scaleZ) {
        AEApi.instance().definitions().blocks().matrixFrame().maybeBlock().ifPresent(matrixFrameBlock -> this.transverseEdges(dstX - 1, dstY - 1, dstZ - 1, dstX + scaleX + 1, dstY + scaleY + 1, dstZ + scaleZ + 1, new WrapInMatrixFrame(matrixFrameBlock.func_176223_P(), dstWorld)));
        final AxisAlignedBB srcBox = new AxisAlignedBB((double)srcX, (double)srcY, (double)srcZ, (double)(srcX + scaleX + 1), (double)(srcY + scaleY + 1), (double)(srcZ + scaleZ + 1));
        final AxisAlignedBB dstBox = new AxisAlignedBB((double)dstX, (double)dstY, (double)dstZ, (double)(dstX + scaleX + 1), (double)(dstY + scaleY + 1), (double)(dstZ + scaleZ + 1));
        final CachedPlane cDst = new CachedPlane(dstWorld, dstX, dstY, dstZ, dstX + scaleX, dstY + scaleY, dstZ + scaleZ);
        final CachedPlane cSrc = new CachedPlane(srcWorld, srcX, srcY, srcZ, srcX + scaleX, srcY + scaleY, srcZ + scaleZ);
        cSrc.swap(cDst);
        final List<Entity> srcE = srcWorld.func_72872_a((Class)Entity.class, srcBox);
        final List<Entity> dstE = dstWorld.func_72872_a((Class)Entity.class, dstBox);
        for (final Entity e : dstE) {
            this.teleportEntity(e, new TelDestination(srcWorld, srcBox, e.field_70165_t, e.field_70163_u, e.field_70161_v, -dstX + srcX, -dstY + srcY, -dstZ + srcZ));
        }
        for (final Entity e : srcE) {
            this.teleportEntity(e, new TelDestination(dstWorld, dstBox, e.field_70165_t, e.field_70163_u, e.field_70161_v, -srcX + dstX, -srcY + dstY, -srcZ + dstZ));
        }
        for (final WorldCoord wc : cDst.getUpdates()) {
            cSrc.getWorld().func_175685_c(wc.getPos(), Platform.AIR_BLOCK, true);
        }
        for (final WorldCoord wc : cSrc.getUpdates()) {
            cSrc.getWorld().func_175685_c(wc.getPos(), Platform.AIR_BLOCK, true);
        }
        this.transverseEdges(srcX - 1, srcY - 1, srcZ - 1, srcX + scaleX + 1, srcY + scaleY + 1, srcZ + scaleZ + 1, new TriggerUpdates(srcWorld));
        this.transverseEdges(dstX - 1, dstY - 1, dstZ - 1, dstX + scaleX + 1, dstY + scaleY + 1, dstZ + scaleZ + 1, new TriggerUpdates(dstWorld));
        this.transverseEdges(srcX, srcY, srcZ, srcX + scaleX, srcY + scaleY, srcZ + scaleZ, new TriggerUpdates(srcWorld));
        this.transverseEdges(dstX, dstY, dstZ, dstX + scaleX, dstY + scaleY, dstZ + scaleZ, new TriggerUpdates(dstWorld));
    }
    
    private static class TriggerUpdates implements ISpatialVisitor
    {
        private final World dst;
        
        public TriggerUpdates(final World dst2) {
            this.dst = dst2;
        }
        
        @Override
        public void visit(final BlockPos pos) {
            final IBlockState state = this.dst.func_180495_p(pos);
            final Block blk = state.func_177230_c();
            blk.func_189540_a(state, this.dst, pos, blk, pos);
        }
    }
    
    private static class WrapInMatrixFrame implements ISpatialVisitor
    {
        private final World dst;
        private final IBlockState state;
        
        public WrapInMatrixFrame(final IBlockState state, final World dst2) {
            this.dst = dst2;
            this.state = state;
        }
        
        @Override
        public void visit(final BlockPos pos) {
            this.dst.func_175656_a(pos, this.state);
        }
    }
    
    private static class TelDestination
    {
        private final World dim;
        private final double x;
        private final double y;
        private final double z;
        
        TelDestination(final World dimension, final AxisAlignedBB srcBox, final double x, final double y, final double z, final int tileX, final int tileY, final int tileZ) {
            this.dim = dimension;
            this.x = Math.min(srcBox.field_72336_d - 0.5, Math.max(srcBox.field_72340_a + 0.5, x + tileX));
            this.y = Math.min(srcBox.field_72337_e - 0.5, Math.max(srcBox.field_72338_b + 0.5, y + tileY));
            this.z = Math.min(srcBox.field_72334_f - 0.5, Math.max(srcBox.field_72339_c + 0.5, z + tileZ));
        }
    }
    
    private static class METeleporter implements ITeleporter
    {
        private final TelDestination destination;
        
        METeleporter(final TelDestination d) {
            this.destination = d;
        }
        
        public void placeEntity(final World world, final Entity entity, final float yaw) {
            entity.func_70012_b(this.destination.x, this.destination.y, this.destination.z, yaw, entity.field_70125_A);
            final double field_70159_w = 0.0;
            entity.field_70179_y = field_70159_w;
            entity.field_70181_x = field_70159_w;
            entity.field_70159_w = field_70159_w;
        }
    }
}
