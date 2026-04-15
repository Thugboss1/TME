// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.machines;

import net.minecraft.block.BlockHorizontal;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.foxmcloud.draconicadditions.client.render.tile.RenderTileCapacitorSupplier;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.MathHelper;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileCapacitorSupplier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class CapacitorSupplier extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public static final PropertyDirection FACING;
    public static final PropertyBool ACTIVE;
    
    public CapacitorSupplier() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)CapacitorSupplier.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)CapacitorSupplier.ACTIVE, (Comparable)false));
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)CapacitorSupplier.FACING, (IProperty)CapacitorSupplier.ACTIVE });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileCapacitorSupplier tileCapacitorDischarger = (worldIn.func_175625_s(pos) instanceof TileCapacitorSupplier) ? worldIn.func_175625_s(pos) : null;
        return state.func_177226_a((IProperty)CapacitorSupplier.ACTIVE, (Comparable)(tileCapacitorDischarger != null && tileCapacitorDischarger.active.value));
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.field_82609_l[MathHelper.func_76130_a(meta % EnumFacing.field_82609_l.length)];
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)CapacitorSupplier.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)CapacitorSupplier.FACING)).func_176745_a();
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)CapacitorSupplier.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)CapacitorSupplier.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)CapacitorSupplier.FACING)));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)CapacitorSupplier.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)CapacitorSupplier.FACING, (Comparable)placer.func_174811_aO().func_176734_d()), 2);
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileCapacitorSupplier();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 0;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileCapacitorSupplier tileCapacitorDischarger = (world.func_175625_s(pos) instanceof TileCapacitorSupplier) ? world.func_175625_s(pos) : null;
            if (tileCapacitorDischarger != null) {
                ItemStack stack = player.func_184586_b(hand);
                if (!stack.func_190926_b()) {
                    stack = tileCapacitorDischarger.insertItem(stack);
                    player.func_184611_a(hand, stack);
                }
                else {
                    stack = tileCapacitorDischarger.extractItem();
                    player.func_184611_a(hand, stack);
                }
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCapacitorSupplier.class, (TileEntitySpecialRenderer)new RenderTileCapacitorSupplier());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (stateIn.func_185899_b((IBlockAccess)worldIn, pos).func_177229_b((IProperty)CapacitorSupplier.ACTIVE)) {
            final double dx = pos.func_177958_n() + 0.5;
            final double dy = pos.func_177956_o() + 0.825;
            final double dz = pos.func_177952_p() + 0.5;
            worldIn.func_175688_a(EnumParticleTypes.REDSTONE, dx, dy, dz, 0.0, 0.1, 0.0, new int[0]);
        }
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
