// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.Explosion;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockTorch;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.google.common.base.Function;
import ic2.core.ref.BlockName;
import net.minecraft.block.properties.IProperty;

public class BlockDynamite extends BlockBase
{
    public static final IProperty<Boolean> linked;
    
    public BlockDynamite() {
        super(BlockName.dynamite, MaterialIC2TNT.instance, (java.util.function.Function<Block, Item>)null);
        this.func_149675_a(true);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149647_a((CreativeTabs)null);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockDynamite.linked, (Comparable)false).func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.UP));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockTorch.field_176596_a, BlockDynamite.linked });
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, state.func_177229_b((IProperty)BlockTorch.field_176596_a)).func_185900_c(source, pos);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        for (final EnumFacing dir : BlockTorch.field_176596_a.func_177700_c()) {
            if (world.func_175677_d(pos.func_177972_a(dir.func_176734_d()), false)) {
                return true;
            }
        }
        return false;
    }
    
    public IBlockState func_180642_a(final World world, final BlockPos pos, EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        if (facing == EnumFacing.DOWN || !world.func_175677_d(pos.func_177972_a(facing.func_176734_d()), false)) {
            for (final EnumFacing facing2 : BlockTorch.field_176596_a.func_177700_c()) {
                if (world.func_175677_d(pos.func_177972_a(facing2.func_176734_d()), false)) {
                    facing = facing2;
                    break;
                }
            }
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)facing);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockTorch.field_176596_a)).ordinal() << 1 | (((boolean)state.func_177229_b((IProperty)BlockDynamite.linked)) ? 1 : 0);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDynamite.linked, (Comparable)((meta & 0x1) != 0x0)).func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.field_82609_l[meta >> 1]);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        this.checkPlacement(world, pos, state);
    }
    
    public void func_180645_a(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        this.checkPlacement(world, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        this.checkPlacement(world, pos, state);
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public void func_180652_a(final World world, final BlockPos pos, final Explosion explosion) {
        this.explode(world, pos, (explosion != null) ? explosion.func_94613_c() : null, true);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!world.field_72995_K) {
            this.explode(world, pos, (EntityLivingBase)player, false);
        }
        return false;
    }
    
    private void checkPlacement(final World world, final BlockPos pos, final IBlockState state) {
        if (world.field_72995_K) {
            return;
        }
        if (world.func_175640_z(pos)) {
            this.explode(world, pos, null, false);
        }
        else if (!world.func_175677_d(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)BlockTorch.field_176596_a)).func_176734_d()), false)) {
            world.func_175698_g(pos);
            this.func_176226_b(world, pos, state, 0);
        }
    }
    
    private void explode(final World world, final BlockPos pos, final EntityLivingBase player, final boolean byExplosion) {
        world.func_175698_g(pos);
        final EntityDynamite entity = new EntityStickyDynamite(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5f);
        entity.owner = player;
        entity.fuse = (byExplosion ? 5 : 40);
        world.func_72838_d((Entity)entity);
        world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187904_gd, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }
    
    public RayTraceResult func_180636_a(final IBlockState state, final World world, final BlockPos pos, final Vec3d start, final Vec3d end) {
        return Blocks.field_150478_aa.func_180636_a(state, world, pos, start, end);
    }
    
    static {
        linked = (IProperty)PropertyBool.func_177716_a("linked");
    }
}
