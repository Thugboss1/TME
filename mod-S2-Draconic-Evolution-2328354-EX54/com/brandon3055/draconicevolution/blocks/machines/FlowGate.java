// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.machines;

import net.minecraft.block.BlockDirectional;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.blocks.tileentity.flowgate.TileFluidGate;
import com.brandon3055.draconicevolution.blocks.tileentity.flowgate.TileFluxGate;
import net.minecraft.tileentity.TileEntity;
import codechicken.lib.util.RotationUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import com.brandon3055.draconicevolution.lib.PropertyStringTemp;
import com.brandon3055.brandonscore.registry.IRegistryOverride;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class FlowGate extends BlockBCore implements IRegistryOverride
{
    public static final PropertyStringTemp TYPE;
    public static final PropertyDirection FACING;
    
    public FlowGate() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)FlowGate.TYPE, (Comparable)"flux").func_177226_a((IProperty)FlowGate.FACING, (Comparable)EnumFacing.NORTH));
        this.addName(0, "flux_gate");
        this.addName(8, "fluid_gate");
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)FlowGate.TYPE, (IProperty)FlowGate.FACING });
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = null;
        switch (meta & 0x7) {
            case 0: {
                enumfacing = EnumFacing.DOWN;
                break;
            }
            case 1: {
                enumfacing = EnumFacing.EAST;
                break;
            }
            case 2: {
                enumfacing = EnumFacing.WEST;
                break;
            }
            case 3: {
                enumfacing = EnumFacing.SOUTH;
                break;
            }
            case 4: {
                enumfacing = EnumFacing.NORTH;
                break;
            }
            default: {
                enumfacing = EnumFacing.UP;
                break;
            }
        }
        return this.func_176223_P().func_177226_a((IProperty)FlowGate.FACING, (Comparable)enumfacing).func_177226_a((IProperty)FlowGate.TYPE, (Comparable)(((meta & 0x8) > 0) ? "fluid" : "flux"));
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        switch ((EnumFacing)state.func_177229_b((IProperty)FlowGate.FACING)) {
            case EAST: {
                i = 1;
                break;
            }
            case WEST: {
                i = 2;
                break;
            }
            case SOUTH: {
                i = 3;
                break;
            }
            case NORTH: {
                i = 4;
                break;
            }
            default: {
                i = 5;
                break;
            }
            case DOWN: {
                i = 0;
                break;
            }
        }
        if (((String)state.func_177229_b((IProperty)FlowGate.TYPE)).equals("fluid")) {
            i |= 0x8;
        }
        return i;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
        list.add((Object)new ItemStack((Block)this, 1, 8));
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        EnumFacing facing = RotationUtils.getPlacedRotation(pos, placer);
        if (placer.func_70093_af()) {
            facing = facing.func_176734_d();
        }
        world.func_180501_a(pos, state.func_177226_a((IProperty)FlowGate.FACING, (Comparable)facing).func_177226_a((IProperty)FlowGate.TYPE, (Comparable)(((stack.func_77952_i() & 0x8) > 0) ? "fluid" : "flux")), 2);
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)(((String)state.func_177229_b((IProperty)FlowGate.TYPE)).equals("flux") ? new TileFluxGate() : new TileFluidGate());
    }
    
    public void handleCustomRegistration(final Feature feature) {
        GameRegistry.registerTileEntity((Class)TileFluxGate.class, feature.getModid() + ":flux_gate");
        GameRegistry.registerTileEntity((Class)TileFluidGate.class, feature.getModid() + ":fluid_gate");
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            FMLNetworkHandler.openGui(playerIn, (Object)DraconicEvolution.instance, 13, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = super.getPickBlock(state, target, world, pos, player);
        stack.func_77964_b(((String)state.func_177229_b((IProperty)FlowGate.TYPE)).equals("flux") ? 0 : 8);
        return stack;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((String)state.func_177229_b((IProperty)FlowGate.TYPE)).equals("fluid") ? 8 : 0;
    }
    
    static {
        TYPE = new PropertyStringTemp("type", new String[] { "flux", "fluid" });
        FACING = BlockDirectional.field_176387_N;
    }
}
