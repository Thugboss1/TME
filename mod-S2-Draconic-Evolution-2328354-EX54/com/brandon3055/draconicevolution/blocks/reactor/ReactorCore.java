// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.item.IItemRenderer;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemReactorComponent;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileReactorCore;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ReactorCore extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    private static final AxisAlignedBB NO_AABB;
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileReactorCore();
    }
    
    public float func_176195_g(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileReactorCore) {
            return ((TileReactorCore.ReactorState)((TileReactorCore)tile).reactorState.value).isShieldActive() ? -1.0f : super.func_176195_g(blockState, world, pos);
        }
        return super.func_176195_g(blockState, world, pos);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileReactorCore) {
            return ((TileReactorCore.ReactorState)((TileReactorCore)tile).reactorState.value).isShieldActive() ? 6000000.0f : super.getExplosionResistance(world, pos, exploder, explosion);
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileReactorCore.class, (TileEntitySpecialRenderer)new RenderTileReactorCore());
        ModelRegistryHelper.registerItemRenderer(Item.func_150898_a((Block)this), (IItemRenderer)new RenderItemReactorComponent());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return ReactorCore.NO_AABB;
    }
    
    @Nullable
    public AxisAlignedBB getCollisionBoundingBox(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileReactorCore && ((TileReactorCore.ReactorState)((TileReactorCore)tile).reactorState.value).isShieldActive()) {
            return ReactorCore.field_185506_k;
        }
        return super.func_180646_a(blockState, (IBlockAccess)worldIn, pos);
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileReactorCore && ((TileReactorCore.ReactorState)((TileReactorCore)tile).reactorState.value).isShieldActive()) {
            return;
        }
        super.onBlockExploded(world, pos, explosion);
    }
    
    @Nullable
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        RayTraceResult result = super.func_180636_a(blockState, worldIn, pos, start, end);
        if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof TileReactorCore && ((TileReactorCore.ReactorState)((TileReactorCore)tile).reactorState.value).isShieldActive()) {
                result = new RayTraceResult(RayTraceResult.Type.MISS, result.field_72307_f, result.field_178784_b, pos);
            }
        }
        return result;
    }
    
    static {
        NO_AABB = new AxisAlignedBB(0.5, 0.5, 0.5, 0.5, 0.5, 0.5);
    }
}
