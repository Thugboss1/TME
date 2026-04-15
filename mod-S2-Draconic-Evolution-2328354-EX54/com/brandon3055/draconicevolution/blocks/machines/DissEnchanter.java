// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileDissEnchanter;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDissEnchanter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class DissEnchanter extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    protected static final AxisAlignedBB AABB;
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileDissEnchanter();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return DissEnchanter.AABB;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            playerIn.openGui((Object)DraconicEvolution.instance, 10, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDissEnchanter.class, (TileEntitySpecialRenderer)new RenderTileDissEnchanter());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.75, 1.0);
    }
}
