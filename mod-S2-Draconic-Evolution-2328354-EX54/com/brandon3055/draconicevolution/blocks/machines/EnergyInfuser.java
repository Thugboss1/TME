// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileEnergyInfuser;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyInfuser;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class EnergyInfuser extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public EnergyInfuser() {
        super(Material.field_151573_f);
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileEnergyInfuser();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 7, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.375, 1.0);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEnergyInfuser.class, (TileEntitySpecialRenderer)new RenderTileEnergyInfuser());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
}
