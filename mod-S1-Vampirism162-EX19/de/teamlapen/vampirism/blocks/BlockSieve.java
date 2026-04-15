// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.tileentity.TileSieve;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;

public class BlockSieve extends VampirismBlockContainer
{
    public static final PropertyBool PROPERTY_ACTIVE;
    private static final String regName = "blood_sieve";
    
    public BlockSieve() {
        super("blood_sieve", Material.field_151575_d);
        this.func_149711_c(2.5f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockSieve.PROPERTY_ACTIVE, (Comparable)false));
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileSieve();
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileSieve tile = (TileSieve)((world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos));
        if (tile != null) {
            return state.func_177226_a((IProperty)BlockSieve.PROPERTY_ACTIVE, (Comparable)tile.isActive());
        }
        return state.func_177226_a((IProperty)BlockSieve.PROPERTY_ACTIVE, (Comparable)false);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return (face == EnumFacing.UP || face == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP || side == EnumFacing.DOWN;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSieve.PROPERTY_ACTIVE });
    }
    
    static {
        PROPERTY_ACTIVE = PropertyBool.func_177716_a("active");
    }
}
