// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.base;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.tileentity.TileEntity;

public class BlockTileTW<T extends TileEntity> extends BlockTW implements ITileEntityProvider
{
    protected final Class<T> tileClass;
    protected static boolean keepInventory;
    
    public BlockTileTW(final Material mat, final Class<T> tileClass, final String name) {
        super(mat, name);
        this.func_149711_c(2.0f);
        this.func_149752_b(20.0f);
        this.tileClass = tileClass;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        if (this.tileClass == null) {
            return null;
        }
        try {
            return this.tileClass.newInstance();
        }
        catch (final InstantiationException e) {
            ThaumicWonders.LOGGER.catching((Throwable)e);
        }
        catch (final IllegalAccessException e2) {
            ThaumicWonders.LOGGER.catching((Throwable)e2);
        }
        return null;
    }
    
    public boolean func_149716_u() {
        return true;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_175713_t(pos);
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    static {
        BlockTileTW.keepInventory = false;
    }
}
