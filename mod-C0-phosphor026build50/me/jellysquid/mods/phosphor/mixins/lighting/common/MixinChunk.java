// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.common;

import me.jellysquid.mods.phosphor.mod.world.WorldChunkSlice;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.world.EnumSkyBlock;
import me.jellysquid.mods.phosphor.mod.world.lighting.LightingHooks;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import me.jellysquid.mods.phosphor.api.ILightingEngine;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.chunk.Chunk;
import org.spongepowered.asm.mixin.Mixin;
import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;
import me.jellysquid.mods.phosphor.api.IChunkLightingData;
import me.jellysquid.mods.phosphor.api.IChunkLighting;

@Mixin({ Chunk.class })
public abstract class MixinChunk implements IChunkLighting, IChunkLightingData, ILightingEngineProvider
{
    private static final EnumFacing[] HORIZONTAL;
    @Shadow
    @Final
    private ExtendedBlockStorage[] field_76652_q;
    @Shadow
    private boolean field_76643_l;
    @Shadow
    @Final
    private int[] field_76634_f;
    @Shadow
    private int field_82912_p;
    @Shadow
    @Final
    private int[] field_76638_b;
    @Shadow
    @Final
    private World field_76637_e;
    @Shadow
    private boolean field_76646_k;
    @Final
    @Shadow
    private boolean[] field_76639_c;
    @Final
    @Shadow
    public int field_76635_g;
    @Final
    @Shadow
    public int field_76647_h;
    @Shadow
    private boolean field_76650_s;
    private short[] neighborLightChecks;
    private boolean isLightInitialized;
    private ILightingEngine lightingEngine;
    
    @Shadow
    public abstract TileEntity func_177424_a(final BlockPos p0, final Chunk.EnumCreateEntityType p1);
    
    @Shadow
    public abstract IBlockState func_177435_g(final BlockPos p0);
    
    @Shadow
    protected abstract int func_150808_b(final int p0, final int p1, final int p2);
    
    @Shadow
    public abstract boolean func_177444_d(final BlockPos p0);
    
    @Inject(method = { "<init>" }, at = { @At("RETURN") })
    private void onConstructed(final CallbackInfo ci) {
        this.lightingEngine = ((ILightingEngineProvider)this.field_76637_e).getLightingEngine();
    }
    
    @Inject(method = { "getLightSubtracted" }, at = { @At("HEAD") })
    private void onGetLightSubtracted(final BlockPos pos, final int amount, final CallbackInfoReturnable<Integer> cir) {
        this.lightingEngine.processLightUpdates();
    }
    
    @Inject(method = { "onLoad" }, at = { @At("RETURN") })
    private void onLoad(final CallbackInfo ci) {
        LightingHooks.scheduleRelightChecksForChunkBoundaries(this.field_76637_e, (Chunk)this);
    }
    
    @Redirect(method = { "setLightFor" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/Chunk;generateSkylightMap()V"), expect = 0)
    private void setLightForRedirectGenerateSkylightMap(final Chunk chunk, final EnumSkyBlock type, final BlockPos pos, int value) {
        LightingHooks.initSkylightForSection(this.field_76637_e, (Chunk)this, this.field_76652_q[pos.func_177956_o() >> 4]);
    }
    
    @Overwrite
    private void func_76615_h(final int x, final int y, final int z) {
        int j;
        final int i = j = (this.field_76634_f[z << 4 | x] & 0xFF);
        if (y > i) {
            j = y;
        }
        while (j > 0 && this.func_150808_b(x, j - 1, z) == 0) {
            --j;
        }
        if (j != i) {
            this.field_76634_f[z << 4 | x] = j;
            if (this.field_76637_e.field_73011_w.func_191066_m()) {
                LightingHooks.relightSkylightColumn(this.field_76637_e, (Chunk)this, x, z, i, j);
            }
            final int l1 = this.field_76634_f[z << 4 | x];
            if (l1 < this.field_82912_p) {
                this.field_82912_p = l1;
            }
        }
    }
    
    @Overwrite
    public int func_177413_a(final EnumSkyBlock type, final BlockPos pos) {
        this.lightingEngine.processLightUpdatesForType(type);
        return this.getCachedLightFor(type, pos);
    }
    
    @Overwrite
    public void func_150809_p() {
        this.field_76646_k = true;
        LightingHooks.checkChunkLighting((Chunk)this, this.field_76637_e);
    }
    
    @Overwrite
    private void func_150803_c(final boolean onlyOne) {
        this.field_76637_e.field_72984_F.func_76320_a("recheckGaps");
        final WorldChunkSlice slice = new WorldChunkSlice(this.field_76637_e, this.field_76635_g, this.field_76647_h);
        if (this.field_76637_e.func_175697_a(new BlockPos(this.field_76635_g * 16 + 8, 0, this.field_76647_h * 16 + 8), 16)) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    if (this.recheckGapsForColumn(slice, x, z) && onlyOne) {
                        this.field_76637_e.field_72984_F.func_76319_b();
                        return;
                    }
                }
            }
            this.field_76650_s = false;
        }
        this.field_76637_e.field_72984_F.func_76319_b();
    }
    
    private boolean recheckGapsForColumn(final WorldChunkSlice slice, final int x, final int z) {
        final int i = x + z * 16;
        if (this.field_76639_c[i]) {
            this.field_76639_c[i] = false;
            final int height = this.func_76611_b(x, z);
            final int x2 = this.field_76635_g * 16 + x;
            final int z2 = this.field_76647_h * 16 + z;
            final int max = this.recheckGapsGetLowestHeight(slice, x2, z2);
            this.recheckGapsSkylightNeighborHeight(slice, x2, z2, height, max);
            return true;
        }
        return false;
    }
    
    private int recheckGapsGetLowestHeight(final WorldChunkSlice slice, final int x, final int z) {
        int max = Integer.MAX_VALUE;
        for (final EnumFacing facing : MixinChunk.HORIZONTAL) {
            final int j = x + facing.func_82601_c();
            final int k = z + facing.func_82599_e();
            max = Math.min(max, slice.getChunkFromWorldCoords(j, k).func_177442_v());
        }
        return max;
    }
    
    private void recheckGapsSkylightNeighborHeight(final WorldChunkSlice slice, final int x, final int z, final int height, final int max) {
        this.checkSkylightNeighborHeight(slice, x, z, max);
        for (final EnumFacing facing : MixinChunk.HORIZONTAL) {
            final int j = x + facing.func_82601_c();
            final int k = z + facing.func_82599_e();
            this.checkSkylightNeighborHeight(slice, j, k, height);
        }
    }
    
    private void checkSkylightNeighborHeight(final WorldChunkSlice slice, final int x, final int z, final int maxValue) {
        final int i = slice.getChunkFromWorldCoords(x, z).func_76611_b(x & 0xF, z & 0xF);
        if (i > maxValue) {
            this.updateSkylightNeighborHeight(slice, x, z, maxValue, i + 1);
        }
        else if (i < maxValue) {
            this.updateSkylightNeighborHeight(slice, x, z, i, maxValue + 1);
        }
    }
    
    private void updateSkylightNeighborHeight(final WorldChunkSlice slice, final int x, final int z, final int startY, final int endY) {
        if (endY > startY) {
            if (!slice.isLoaded(x, z, 16)) {
                return;
            }
            for (int i = startY; i < endY; ++i) {
                this.field_76637_e.func_180500_c(EnumSkyBlock.SKY, new BlockPos(x, i, z));
            }
            this.field_76643_l = true;
        }
    }
    
    @Shadow
    public abstract int func_76611_b(final int p0, final int p1);
    
    @Override
    public short[] getNeighborLightChecks() {
        return this.neighborLightChecks;
    }
    
    @Override
    public void setNeighborLightChecks(final short[] data) {
        this.neighborLightChecks = data;
    }
    
    @Override
    public ILightingEngine getLightingEngine() {
        return this.lightingEngine;
    }
    
    @Override
    public boolean isLightInitialized() {
        return this.isLightInitialized;
    }
    
    @Override
    public void setLightInitialized(final boolean lightInitialized) {
        this.isLightInitialized = lightInitialized;
    }
    
    @Shadow
    protected abstract void func_177441_y();
    
    @Override
    public void setSkylightUpdatedPublic() {
        this.func_177441_y();
    }
    
    @Override
    public int getCachedLightFor(final EnumSkyBlock type, final BlockPos pos) {
        final int i = pos.func_177958_n() & 0xF;
        final int j = pos.func_177956_o();
        final int k = pos.func_177952_p() & 0xF;
        final ExtendedBlockStorage extendedblockstorage = this.field_76652_q[j >> 4];
        if (extendedblockstorage == Chunk.field_186036_a) {
            if (this.func_177444_d(pos)) {
                return type.field_77198_c;
            }
            return 0;
        }
        else if (type == EnumSkyBlock.SKY) {
            if (!this.field_76637_e.field_73011_w.func_191066_m()) {
                return 0;
            }
            return extendedblockstorage.func_76670_c(i, j & 0xF, k);
        }
        else {
            if (type == EnumSkyBlock.BLOCK) {
                return extendedblockstorage.func_76674_d(i, j & 0xF, k);
            }
            return type.field_77198_c;
        }
    }
    
    static {
        HORIZONTAL = EnumFacing.Plane.HORIZONTAL.func_179516_a();
    }
}
