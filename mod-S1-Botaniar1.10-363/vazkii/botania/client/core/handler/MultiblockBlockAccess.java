// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.util.math.Vec3i;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class MultiblockBlockAccess implements IBlockAccess
{
    private IBlockAccess originalBlockAccess;
    private boolean hasBlockAccess;
    private BlockPos anchorPos;
    protected Multiblock multiblock;
    
    public MultiblockBlockAccess() {
        this.hasBlockAccess = false;
    }
    
    @Nonnull
    public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
        final MultiblockComponent comp = this.getComponent(pos);
        if (comp != null) {
            return comp.getBlockState();
        }
        if (this.hasBlockAccess) {
            return this.originalBlockAccess.func_180495_p(pos);
        }
        return Blocks.field_150350_a.func_176223_P();
    }
    
    public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
        final MultiblockComponent comp = this.getComponent(pos);
        if (comp != null) {
            return comp.getTileEntity();
        }
        if (this.hasBlockAccess) {
            return this.originalBlockAccess.func_175625_s(pos);
        }
        return null;
    }
    
    public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
        if (this.hasBlockAccess) {
            return this.originalBlockAccess.func_175626_b(pos, lightValue);
        }
        return 15728640;
    }
    
    public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
        return 0;
    }
    
    @Nonnull
    public WorldType func_175624_G() {
        return WorldType.field_77137_b;
    }
    
    public boolean func_175623_d(@Nonnull final BlockPos pos) {
        final MultiblockComponent comp = this.getComponent(pos);
        return comp == null && (!this.hasBlockAccess || this.originalBlockAccess.func_175623_d(pos));
    }
    
    @Nonnull
    public Biome func_180494_b(@Nonnull final BlockPos pos) {
        if (this.hasBlockAccess) {
            return this.originalBlockAccess.func_180494_b(pos);
        }
        return Biomes.field_180279_ad;
    }
    
    public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
        if (this.hasBlockAccess) {
            return this.originalBlockAccess.isSideSolid(pos, side, _default);
        }
        return _default;
    }
    
    public void update(final IBlockAccess access, final Multiblock mb, final BlockPos anchorPos) {
        this.originalBlockAccess = access;
        this.multiblock = mb;
        this.anchorPos = anchorPos;
        this.hasBlockAccess = (access != null);
    }
    
    private MultiblockComponent getComponent(final BlockPos pos) {
        return this.multiblock.getComponentForLocation(pos.func_177971_a((Vec3i)new BlockPos(-this.anchorPos.func_177958_n(), -this.anchorPos.func_177956_o(), -this.anchorPos.func_177952_p())));
    }
}
