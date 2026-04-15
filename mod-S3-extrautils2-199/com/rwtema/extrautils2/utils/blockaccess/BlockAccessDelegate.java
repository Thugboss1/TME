// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.blockaccess;

import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;

public class BlockAccessDelegate extends CompatBlockAccess implements IBlockAccess
{
    @Nullable
    private IBlockAccess base;
    
    public BlockAccessDelegate() {
        this(null);
    }
    
    public BlockAccessDelegate(@Nullable final IBlockAccess base) {
        this.setBase(base);
    }
    
    public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
        if (this.getBase() == null) {
            return null;
        }
        return this.getBase().func_175625_s(pos);
    }
    
    @SideOnly(Side.CLIENT)
    public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
        if (this.getBase() == null) {
            return 0;
        }
        return this.getBase().func_175626_b(pos, lightValue);
    }
    
    @Nonnull
    public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
        if (this.getBase() == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        return this.getBase().func_180495_p(pos);
    }
    
    public boolean func_175623_d(@Nonnull final BlockPos pos) {
        return this.getBase() == null || this.getBase().func_175623_d(pos);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public Biome func_180494_b(@Nonnull final BlockPos pos) {
        if (this.getBase() == null) {
            return Biomes.field_76772_c;
        }
        return this.getBase().func_180494_b(pos);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean extendedLevelsInChunkCache() {
        return true;
    }
    
    public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
        if (this.getBase() == null) {
            return 0;
        }
        return this.getBase().func_175627_a(pos, direction);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public WorldType func_175624_G() {
        if (this.getBase() == null) {
            return WorldType.field_77137_b;
        }
        return this.getBase().func_175624_G();
    }
    
    public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
        return this.getBase() != null && this.getBase().isSideSolid(pos, side, _default);
    }
    
    @Nullable
    public IBlockAccess getBase() {
        if (this.base == this) {
            return null;
        }
        return this.base;
    }
    
    public void setBase(@Nullable final IBlockAccess base) {
        if (base == this) {
            throw new IllegalStateException();
        }
        if (base instanceof BlockAccessDelegate) {
            this.setBase(((BlockAccessDelegate)base).getBase());
        }
        this.base = base;
    }
}
