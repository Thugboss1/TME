// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.base;

import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.inventory.IInventory;
import net.minecraft.block.state.IBlockState;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.tileentity.TileEntity;

public class BlockTileHC<T extends TileEntity> extends BlockHC implements ITileEntityProvider, ITileBlock<T>
{
    protected final Class<T> tileClass;
    protected static boolean keepInventory;
    
    public BlockTileHC(final Material mat, final Class<T> tc, final String name) {
        super(mat, name);
        this.func_149711_c(2.0f);
        this.func_149752_b(20.0f);
        this.tileClass = tc;
    }
    
    public Class<T> getTileClass() {
        return this.tileClass;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        if (this.tileClass == null) {
            return null;
        }
        try {
            return this.tileClass.newInstance();
        }
        catch (final InstantiationException e) {
            HammerCore.LOG.catching((Throwable)e);
        }
        catch (final IllegalAccessException e2) {
            HammerCore.LOG.catching((Throwable)e2);
        }
        return null;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        InventoryDummy.drop(WorldUtil.cast(worldIn.func_175625_s(pos), IInventory.class), worldIn, pos);
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_175713_t(pos);
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        super.func_189539_a(state, worldIn, pos, id, param);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(id, param);
    }
    
    static {
        BlockTileHC.keepInventory = false;
    }
}
