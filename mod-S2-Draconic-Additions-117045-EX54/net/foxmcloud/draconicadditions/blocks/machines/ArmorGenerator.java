// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.machines;

import net.minecraft.block.BlockHorizontal;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Random;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import net.foxmcloud.draconicadditions.DraconicAdditions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.MathHelper;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileArmorGenerator;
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
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ArmorGenerator extends BlockBCore implements ITileEntityProvider
{
    public static final PropertyDirection FACING;
    public static final PropertyBool ACTIVE;
    
    public ArmorGenerator() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)ArmorGenerator.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)ArmorGenerator.ACTIVE, (Comparable)false));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ArmorGenerator.FACING, (IProperty)ArmorGenerator.ACTIVE });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileArmorGenerator tileArmorGenerator = (worldIn.func_175625_s(pos) instanceof TileArmorGenerator) ? worldIn.func_175625_s(pos) : null;
        return state.func_177226_a((IProperty)ArmorGenerator.ACTIVE, (Comparable)(tileArmorGenerator != null && tileArmorGenerator.active.value));
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.field_82609_l[MathHelper.func_76130_a(meta % EnumFacing.field_82609_l.length)];
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)ArmorGenerator.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)ArmorGenerator.FACING)).func_176745_a();
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)ArmorGenerator.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)ArmorGenerator.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)ArmorGenerator.FACING)));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)ArmorGenerator.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)ArmorGenerator.FACING, (Comparable)placer.func_174811_aO().func_176734_d()), 2);
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileArmorGenerator();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return 0;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)DraconicAdditions.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (stateIn.func_185899_b((IBlockAccess)worldIn, pos).func_177229_b((IProperty)ArmorGenerator.ACTIVE)) {
            final EnumFacing enumfacing = (EnumFacing)stateIn.func_177229_b((IProperty)ArmorGenerator.FACING);
            final double d0 = pos.func_177958_n() + 0.5;
            final double d2 = pos.func_177956_o() + 0.4 + rand.nextDouble() * 0.2;
            final double d3 = pos.func_177952_p() + 0.5;
            final double d4 = 0.52;
            final double d5 = rand.nextDouble() * 0.4 - 0.2;
            if (rand.nextDouble() < 0.1) {
                worldIn.func_184134_a(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, SoundEvents.field_187540_ab, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
            }
            switch (enumfacing) {
                case WEST: {
                    worldIn.func_175688_a(EnumParticleTypes.CRIT, d0 - d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.CRIT_MAGIC, d0 - d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case EAST: {
                    worldIn.func_175688_a(EnumParticleTypes.CRIT, d0 + d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.CRIT_MAGIC, d0 + d4, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case NORTH: {
                    worldIn.func_175688_a(EnumParticleTypes.CRIT, d0 + d5, d2, d3 - d4, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.CRIT_MAGIC, d0 + d5, d2, d3 - d4, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case SOUTH: {
                    worldIn.func_175688_a(EnumParticleTypes.CRIT, d0 + d5, d2, d3 + d4, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.CRIT_MAGIC, d0 + d5, d2, d3 + d4, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
            }
        }
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        ACTIVE = PropertyBool.func_177716_a("active");
    }
}
