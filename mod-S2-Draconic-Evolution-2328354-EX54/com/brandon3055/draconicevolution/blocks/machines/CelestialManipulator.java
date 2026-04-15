// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileCelestialManipulator;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCelestialManipulator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class CelestialManipulator extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    private AxisAlignedBB AABB;
    
    public CelestialManipulator() {
        this.AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.8125, 0.9375);
        this.canProvidePower = true;
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return this.AABB;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileCelestialManipulator();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            FMLNetworkHandler.openGui(playerIn, (Object)DraconicEvolution.instance, 0, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCelestialManipulator.class, (TileEntitySpecialRenderer)new RenderTileCelestialManipulator());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
}
