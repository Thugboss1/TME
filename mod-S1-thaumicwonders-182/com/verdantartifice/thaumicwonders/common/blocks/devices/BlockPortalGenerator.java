// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.world.Explosion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockEnabled;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePortalGenerator;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockPortalGenerator extends BlockDeviceTW<TilePortalGenerator> implements IBlockEnabled
{
    public BlockPortalGenerator() {
        super(Material.field_151573_f, TilePortalGenerator.class, "portal_generator");
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (!worldIn.field_72995_K && worldIn.func_175623_d(pos.func_177981_b(1)) && worldIn.func_175623_d(pos.func_177981_b(2)) && worldIn.func_175623_d(pos.func_177981_b(3))) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile != null && tile instanceof TilePortalGenerator && stack.func_77942_o()) {
                final TilePortalGenerator generatorTile = (TilePortalGenerator)tile;
                generatorTile.setLink(stack.func_77978_p().func_74762_e("linkX"), stack.func_77978_p().func_74762_e("linkY"), stack.func_77978_p().func_74762_e("linkZ"), stack.func_77978_p().func_74762_e("linkDim"));
                generatorTile.spawnPortal();
            }
        }
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        this.destroyPortal(worldIn, pos);
        super.func_176208_a(worldIn, pos, state, player);
    }
    
    public void onBlockExploded(final World worldIn, final BlockPos pos, final Explosion explosionIn) {
        this.destroyPortal(worldIn, pos);
        super.onBlockExploded(worldIn, pos, explosionIn);
    }
    
    private void destroyPortal(final World worldIn, final BlockPos pos) {
        if (!worldIn.field_72995_K) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile != null && tile instanceof TilePortalGenerator) {
                final TilePortalGenerator generatorTile = (TilePortalGenerator)tile;
                generatorTile.despawnPortal(true);
            }
        }
    }
}
