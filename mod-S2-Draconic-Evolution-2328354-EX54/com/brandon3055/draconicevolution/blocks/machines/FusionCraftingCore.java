// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileFusionCraftingCore;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class FusionCraftingCore extends BlockBCore implements IRenderOverride, ITileEntityProvider
{
    public FusionCraftingCore() {
        super(Material.field_151573_f);
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileFusionCraftingCore();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileFusionCraftingCore) {
            ((TileFusionCraftingCore)tile).updateInjectors();
        }
        if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 17, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileFusionCraftingCore.class, (TileEntitySpecialRenderer)new RenderTileFusionCraftingCore());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.0625, 0.0625, 0.0625, 0.9375, 0.9375, 0.9375);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!world.field_72995_K && world.func_175640_z(pos)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileFusionCraftingCore) {
                ((TileFusionCraftingCore)tile).attemptStartCrafting();
            }
        }
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileFusionCraftingCore) {
            return ((TileFusionCraftingCore)tile).getComparatorOutput();
        }
        return super.func_180641_l(blockState, worldIn, pos);
    }
}
