// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.chaosritual;

import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.item.IItemRenderer;
import codechicken.lib.model.ModelRegistryHelper;
import net.foxmcloud.draconicadditions.client.render.item.RenderItemChaosStabilizerCore;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.foxmcloud.draconicadditions.client.render.tile.RenderTileChaosStabilizerCore;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.foxmcloud.draconicadditions.blocks.chaosritual.tileentity.TileChaosStabilizerCore;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ChaosStabilizerCore extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    private static final AxisAlignedBB FULL_AABB;
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileChaosStabilizerCore();
    }
    
    public float func_176195_g(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileChaosStabilizerCore) {
            return 200.0f;
        }
        return super.func_176195_g(blockState, world, pos);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileChaosStabilizerCore) {
            return 6000000.0f;
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileChaosStabilizerCore.class, (TileEntitySpecialRenderer)new RenderTileChaosStabilizerCore());
        ModelRegistryHelper.registerItemRenderer(Item.func_150898_a((Block)this), (IItemRenderer)new RenderItemChaosStabilizerCore());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return ChaosStabilizerCore.FULL_AABB;
    }
    
    @Nullable
    public AxisAlignedBB getCollisionBoundingBox(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileChaosStabilizerCore) {
            return ChaosStabilizerCore.FULL_AABB;
        }
        return super.func_180646_a(blockState, (IBlockAccess)worldIn, pos);
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileChaosStabilizerCore)) {
            super.onBlockExploded(world, pos, explosion);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (worldIn.func_175625_s(pos) instanceof TileChaosStabilizerCore) {
            final TileChaosStabilizerCore tile = (TileChaosStabilizerCore)worldIn.func_175625_s(pos);
            if (tile.isMultiblock.value) {
                for (int i = 0; i < 10; ++i) {
                    final double x = pos.func_177958_n() + 0.5 + (0.5 - rand.nextDouble()) * 2.0;
                    final double y = pos.func_177956_o() + 0.5 + (0.5 - rand.nextDouble()) * 2.0;
                    final double z = pos.func_177952_p() + 0.5 + (0.5 - rand.nextDouble()) * 2.0;
                    final double xspeed = (x - pos.func_177958_n()) / 1.0;
                    final double yspeed = -0.5 + (y - pos.func_177956_o()) / 1.0;
                    final double zspeed = (z - pos.func_177952_p()) / 1.0;
                    worldIn.func_175688_a(EnumParticleTypes.PORTAL, x, y, z, xspeed, yspeed, zspeed, new int[0]);
                }
            }
        }
    }
    
    static {
        FULL_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
    }
}
