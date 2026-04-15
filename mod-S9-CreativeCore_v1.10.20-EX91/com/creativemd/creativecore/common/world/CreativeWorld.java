// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import net.minecraft.entity.player.EntityPlayer;
import javax.vecmath.Vector3d;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.crash.ICrashReportDetail;
import net.minecraft.crash.CrashReport;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.client.rendering.IRenderChunkSupplier;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public abstract class CreativeWorld extends World implements IOrientatedWorld
{
    public Entity parent;
    @SideOnly(Side.CLIENT)
    public IRenderChunkSupplier renderChunkSupplier;
    public boolean hasChanged;
    public boolean preventNeighborUpdate;
    
    protected CreativeWorld(final ISaveHandler saveHandlerIn, final WorldInfo info, final WorldProvider providerIn, final Profiler profilerIn, final boolean client) {
        super(saveHandlerIn, info, providerIn, profilerIn, client);
        this.hasChanged = false;
        this.preventNeighborUpdate = false;
    }
    
    public void func_190524_a(final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (this.preventNeighborUpdate) {
            return;
        }
        if (this.field_72995_K) {
            final IBlockState iblockstate = this.func_180495_p(pos);
            try {
                iblockstate.func_189546_a((World)this, pos, blockIn, fromPos);
            }
            catch (final Throwable throwable) {
                final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Exception while updating neighbours");
                final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Block being updated");
                crashreportcategory.func_189529_a("Source block type", (ICrashReportDetail)new ICrashReportDetail<String>() {
                    public String call() throws Exception {
                        try {
                            return String.format("ID #%d (%s // %s // %s)", Block.func_149682_b(blockIn), blockIn.func_149739_a(), blockIn.getClass().getName(), blockIn.getRegistryName());
                        }
                        catch (final Throwable var2) {
                            return "ID #" + Block.func_149682_b(blockIn);
                        }
                    }
                });
                CrashReportCategory.func_175750_a(crashreportcategory, pos, iblockstate);
                throw new ReportedException(crashreport);
            }
        }
        else {
            super.func_190524_a(pos, blockIn, fromPos);
        }
    }
    
    public void func_175685_c(final BlockPos pos, final Block blockType, final boolean updateObservers) {
        if (this.preventNeighborUpdate) {
            return;
        }
        super.func_175685_c(pos, blockType, updateObservers);
    }
    
    public void func_175695_a(final BlockPos pos, final Block blockType, final EnumFacing skipSide) {
        if (this.preventNeighborUpdate) {
            return;
        }
        super.func_175695_a(pos, blockType, skipSide);
    }
    
    public void func_175722_b(final BlockPos pos, final Block blockType, final boolean p_175722_3_) {
        if (this.preventNeighborUpdate) {
            return;
        }
        super.func_175722_b(pos, blockType, p_175722_3_);
    }
    
    public BlockPos transformToRealWorld(final BlockPos pos) {
        return new BlockPos(this.getOrigin().transformPointToWorld(new Vec3d((Vec3i)pos)));
    }
    
    public void func_175669_a(final int id, final BlockPos pos, final int data) {
        if (this.getOrigin() == null) {
            return;
        }
        this.getRealWorld().func_175669_a(id, this.transformToRealWorld(pos), data);
    }
    
    public void func_184134_a(final double x, final double y, final double z, final SoundEvent soundIn, final SoundCategory category, final float volume, final float pitch, final boolean distanceDelay) {
        if (this.getOrigin() == null) {
            return;
        }
        final Vector3d vec = new Vector3d(x, y, z);
        this.getOrigin().transformPointToWorld(vec);
        this.getRealWorld().func_184134_a(vec.x, vec.y, vec.z, soundIn, category, volume, pitch, distanceDelay);
    }
    
    public void func_184133_a(final EntityPlayer player, final BlockPos pos, final SoundEvent soundIn, final SoundCategory category, final float volume, final float pitch) {
        if (this.getOrigin() == null) {
            return;
        }
        this.getRealWorld().func_184133_a(player, this.transformToRealWorld(pos), soundIn, category, volume, pitch);
    }
    
    public void func_184148_a(final EntityPlayer player, final double x, final double y, final double z, final SoundEvent soundIn, final SoundCategory category, final float volume, final float pitch) {
        if (this.getOrigin() == null) {
            return;
        }
        final Vector3d vec = new Vector3d(x, y, z);
        this.getOrigin().transformPointToWorld(vec);
        this.getRealWorld().func_184148_a(player, x, y, z, soundIn, category, volume, pitch);
    }
    
    public void func_184149_a(final BlockPos blockPositionIn, final SoundEvent soundEventIn) {
        if (this.getOrigin() == null) {
            return;
        }
        this.getRealWorld().func_184149_a(this.transformToRealWorld(blockPositionIn), soundEventIn);
    }
}
