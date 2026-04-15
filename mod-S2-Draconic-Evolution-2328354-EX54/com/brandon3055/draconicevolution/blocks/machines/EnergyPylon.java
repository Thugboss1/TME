// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileEnergyPylon;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyPylon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import com.brandon3055.draconicevolution.lib.PropertyStringTemp;
import net.minecraft.block.properties.PropertyBool;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class EnergyPylon extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public static final PropertyBool OUTPUT;
    public static final PropertyStringTemp FACING;
    
    public EnergyPylon() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)EnergyPylon.OUTPUT, (Comparable)false).func_177226_a((IProperty)EnergyPylon.FACING, (Comparable)"null"));
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileEnergyPylon();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnergyPylon.OUTPUT, (IProperty)EnergyPylon.FACING });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((String)state.func_177229_b((IProperty)EnergyPylon.FACING)).equals("up") ? 1 : (((String)state.func_177229_b((IProperty)EnergyPylon.FACING)).equals("down") ? 2 : 0);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)EnergyPylon.FACING, (Comparable)((meta == 1) ? "up" : ((meta == 2) ? "down" : "null")));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        return state.func_177226_a((IProperty)EnergyPylon.OUTPUT, (Comparable)(tile instanceof TileEnergyPylon && ((TileEnergyPylon)tile).isOutputMode.value));
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileEnergyPylon) {
            if (playerIn.func_70093_af()) {
                ((TileEnergyPylon)tile).selectNextCore();
            }
            else {
                ((TileEnergyPylon)tile).validateStructure();
            }
            return ((TileEnergyPylon)tile).structureValid.value;
        }
        return false;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEnergyPylon) {
            ((TileEnergyPylon)tile).validateStructure();
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TileEnergyPylon && ((TileEnergyPylon)tile).getExtendedCapacity() > 0L) {
            return (int)(((TileEnergyPylon)tile).getExtendedStorage() / (double)((TileEnergyPylon)tile).getExtendedCapacity() * 15.0);
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEnergyPylon.class, (TileEntitySpecialRenderer)new RenderTileEnergyPylon());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    static {
        OUTPUT = PropertyBool.func_177716_a("output");
        FACING = new PropertyStringTemp("facing", new String[] { "up", "down", "null" });
    }
}
