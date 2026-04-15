// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.block;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.BlockRenderLayer;
import magicbees.tile.TileEntityEffectJar;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import magicbees.MagicBees;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public class BlockEffectJar extends Block implements ITileEntityProvider
{
    private static final AxisAlignedBB AABB;
    
    public BlockEffectJar() {
        super(Material.field_151592_s);
        this.func_149647_a(MagicBees.creativeTab);
        this.func_149711_c(0.1f);
        this.func_149752_b(1.5f);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockEffectJar.AABB;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!player.func_70093_af()) {
            if (!world.field_72995_K && !player.func_70093_af()) {
                player.openGui((Object)MagicBees.instance, 1, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
            return true;
        }
        return false;
    }
    
    public TileEntity func_149915_a(@Nonnull final World world, final int metadata) {
        return new TileEntityEffectJar();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return super.func_180664_k();
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityEffectJar) {
            final TileEntityEffectJar jar = (TileEntityEffectJar)tile;
            final ItemStack stack = jar.getDropStack();
            if (stack != null && stack.func_190916_E() > 0) {
                final float pX = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
                final float pY = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
                final float pZ = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
                final EntityItem entityItem = new EntityItem(world, (double)(pos.func_177958_n() + pX), (double)(pos.func_177956_o() + pY), (double)(pos.func_177952_p() + pZ), stack.func_77946_l());
                entityItem.field_70159_w = world.field_73012_v.nextGaussian() * 0.05000000074505806;
                entityItem.field_70181_x = world.field_73012_v.nextGaussian() * 0.05000000074505806 + 0.20000000298023224;
                entityItem.field_70179_y = world.field_73012_v.nextGaussian() * 0.05000000074505806;
                world.func_72838_d((Entity)entityItem);
                stack.func_190920_e(0);
            }
        }
        super.func_180663_b(world, pos, state);
    }
    
    static {
        AABB = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.875, 0.75);
    }
}
