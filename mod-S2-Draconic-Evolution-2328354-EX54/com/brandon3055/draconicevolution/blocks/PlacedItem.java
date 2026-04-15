// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraft.util.math.Vec3d;
import codechicken.lib.raytracer.IndexedCuboid6;
import codechicken.lib.raytracer.ICuboidProvider;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import java.util.List;
import codechicken.lib.vec.Vector3;
import codechicken.lib.raytracer.RayTracer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTilePlacedItem;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumBlockRenderType;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePlacedItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class PlacedItem extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public static final PropertyDirection FACING;
    
    public PlacedItem() {
        super(Material.field_151576_e);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149711_c(1.5f).func_149752_b(10.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)PlacedItem.FACING, (Comparable)EnumFacing.UP));
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)PlacedItem.FACING });
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing enumfacing = EnumFacing.func_82600_a(meta);
        return this.func_176223_P().func_177226_a((IProperty)PlacedItem.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)PlacedItem.FACING)).func_176745_a();
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)PlacedItem.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)PlacedItem.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)PlacedItem.FACING)));
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TilePlacedItem();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePlacedItem.class, (TileEntitySpecialRenderer)new RenderTilePlacedItem());
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePlacedItem) {
            RayTraceResult hit = RayTracer.retraceBlock(world, player, pos);
            final RayTraceResult subHitResult = (RayTraceResult)RayTracer.rayTraceCuboidsClosest(new Vector3(RayTracer.getStartVec(player)), new Vector3(RayTracer.getEndVec(player)), pos, (List)((TilePlacedItem)tile).getIndexedCuboids());
            if (subHitResult != null) {
                hit = subHitResult;
            }
            else if (hit == null) {
                return true;
            }
            ((TilePlacedItem)tile).handleClick(hit.subHit, player);
        }
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        if (!(source instanceof World)) {
            return PlacedItem.field_185505_j;
        }
        final TileEntity tile = source.func_175625_s(pos);
        if (tile instanceof ICuboidProvider) {
            return ((ICuboidProvider)tile).getIndexedCuboids().get(0).aabb();
        }
        return super.func_185496_a(state, source, pos);
    }
    
    public RayTraceResult func_180636_a(final IBlockState state, final World world, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ICuboidProvider) {
            return (RayTraceResult)RayTracer.rayTraceCuboidsClosest(start, end, pos, ((ICuboidProvider)tile).getIndexedCuboids());
        }
        return super.func_180636_a(state, world, pos, start, end);
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        return false;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePlacedItem) {
            RayTraceResult hit = target;
            final RayTraceResult subHitResult = (RayTraceResult)RayTracer.rayTraceCuboidsClosest(new Vector3(RayTracer.getStartVec(player)), new Vector3(RayTracer.getEndVec(player)), pos, (List)((TilePlacedItem)tile).getIndexedCuboids());
            if (subHitResult != null) {
                hit = subHitResult;
            }
            else if (hit == null) {
                return ItemStack.field_190927_a;
            }
            if (hit.subHit > 0 && ((TilePlacedItem)tile).inventory.func_70301_a(hit.subHit - 1) != null) {
                final ItemStack stack = ((TilePlacedItem)tile).inventory.func_70301_a(hit.subHit - 1).func_77946_l();
                if (stack.func_77942_o()) {
                    stack.func_77978_p().func_82580_o("BlockEntityTag");
                }
                return stack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack heldStack) {
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePlacedItem) {
            ((TilePlacedItem)tile).breakBlock();
        }
        super.func_180663_b(world, pos, state);
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
    }
}
