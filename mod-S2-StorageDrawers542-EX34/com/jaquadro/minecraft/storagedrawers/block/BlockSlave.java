// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntitySlave;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.block.material.Material;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;
import net.minecraft.block.BlockContainer;

public class BlockSlave extends BlockContainer implements INetworked
{
    public BlockSlave(final String registryName, final String blockName) {
        super(Material.field_151576_e);
        this.func_149647_a(ModCreativeTabs.tabStorageDrawers);
        this.func_149711_c(5.0f);
        this.func_149663_c(blockName);
        this.setRegistryName(registryName);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public void toggle(final World world, final BlockPos pos, final EntityPlayer player, final EnumKeyType keyType) {
        final TileEntitySlave tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile == null) {
            return;
        }
        final BlockPos controllerPos = tile.getControllerPos();
        if (controllerPos == null) {
            return;
        }
        final Block block = world.func_180495_p(controllerPos).func_177230_c();
        if (block instanceof BlockContainer) {
            final BlockController controller = (BlockController)block;
            controller.toggle(world, controllerPos, player, keyType);
        }
    }
    
    public TileEntitySlave createNewTileEntity(final World world, final int meta) {
        return new TileEntitySlave();
    }
    
    public TileEntitySlave getTileEntity(final IBlockAccess blockAccess, final BlockPos pos) {
        final TileEntity tile = blockAccess.func_175625_s(pos);
        return (tile instanceof TileEntitySlave) ? tile : null;
    }
    
    public TileEntitySlave getTileEntitySafe(final World world, final BlockPos pos) {
        TileEntitySlave tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile == null) {
            tile = this.createNewTileEntity(world, 0);
            world.func_175690_a(pos, (TileEntity)tile);
        }
        return tile;
    }
}
