// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileDislocatorPedestal;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorPedestal;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class DislocatorPedestal extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileDislocatorPedestal) {
            final float f = (float)MathHelper.func_76141_d((MathHelper.func_76142_g(placer.field_70177_z - 180.0f) + 11.25f) / 22.5f);
            ((TileDislocatorPedestal)tile).rotation.value = (int)f;
            if (!worldIn.field_72995_K) {
                ((TileDislocatorPedestal)tile).getDataManager().forceSync();
            }
        }
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileDislocatorPedestal();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tileEntity = worldIn.func_175625_s(pos);
        if (tileEntity instanceof TileDislocatorPedestal) {
            return ((TileDislocatorPedestal)tileEntity).onBlockActivated(playerIn);
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, side, hitX, hitY, hitZ);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.3499999940395355, 0.0, 0.3499999940395355, 0.6499999761581421, 0.800000011920929, 0.6499999761581421);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDislocatorPedestal.class, (TileEntitySpecialRenderer)new RenderTileDislocatorPedestal());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
}
