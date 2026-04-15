// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.EntityLivingBase;
import binnie.extratrees.modules.ModuleCore;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockCrops;

public class BlockHops extends BlockCrops
{
    public static final PropertyEnum<HopsHalf> HALF;
    
    public BlockHops() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.func_185524_e(), (Comparable)0).func_177226_a((IProperty)BlockHops.HALF, (Comparable)HopsHalf.DOWN));
        this.func_149663_c("hops");
        this.setRegistryName("hops");
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        state = this.func_176221_a(state, (IBlockAccess)world, pos);
        final int age = this.func_185527_x(state);
        if (age == this.func_185526_g()) {
            if (!world.field_72995_K) {
                final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                this.getDrops((NonNullList)items, (IBlockAccess)world, pos, state, 0);
                for (final ItemStack item : items) {
                    func_180635_a(world, pos, item);
                }
                BlockPos cropPos = pos;
                if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
                    cropPos = cropPos.func_177977_b();
                }
                this.placeAt(world, cropPos, 2);
            }
            return true;
        }
        return false;
    }
    
    protected int func_185529_b(final World worldIn) {
        return super.func_185529_b(worldIn) / 2;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockHops.field_185505_j;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Crop;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return super.func_176196_c(worldIn, pos) && worldIn.func_175623_d(pos.func_177984_a());
    }
    
    protected void func_176475_e(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (!this.func_180671_f(worldIn, pos, state)) {
            final boolean flag = state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP;
            final BlockPos blockpos = flag ? pos : pos.func_177984_a();
            final BlockPos blockpos2 = flag ? pos.func_177977_b() : pos;
            final Block block = (Block)(flag ? this : worldIn.func_180495_p(blockpos).func_177230_c());
            final Block block2 = (Block)(flag ? worldIn.func_180495_p(blockpos2).func_177230_c() : this);
            if (!flag) {
                this.func_176226_b(worldIn, pos, state, 0);
            }
            if (block == this) {
                worldIn.func_180501_a(blockpos, Blocks.field_150350_a.func_176223_P(), 2);
            }
            if (block2 == this) {
                worldIn.func_180501_a(blockpos2, Blocks.field_150350_a.func_176223_P(), 3);
            }
        }
    }
    
    public boolean func_180671_f(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
            return worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == this;
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177984_a());
        return iblockstate.func_177230_c() == this && super.func_180671_f(worldIn, pos, iblockstate);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
            return Items.field_190931_a;
        }
        return super.func_180660_a(state, rand, fortune);
    }
    
    protected Item func_149865_P() {
        return ModuleCore.itemHops;
    }
    
    protected Item func_149866_i() {
        return ModuleCore.itemHops;
    }
    
    public void placeAt(final World worldIn, final BlockPos lowerPos, final int flags) {
        worldIn.func_180501_a(lowerPos, this.func_176223_P().func_177226_a((IProperty)BlockHops.HALF, (Comparable)HopsHalf.DOWN), flags);
        worldIn.func_180501_a(lowerPos.func_177984_a(), this.func_176223_P().func_177226_a((IProperty)BlockHops.HALF, (Comparable)HopsHalf.UP), flags);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos.func_177984_a(), this.func_176223_P().func_177226_a((IProperty)BlockHops.HALF, (Comparable)HopsHalf.UP), 2);
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
            if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == this) {
                if (player.field_71075_bZ.field_75098_d) {
                    worldIn.func_175698_g(pos.func_177977_b());
                }
                else {
                    worldIn.func_175655_b(pos.func_177977_b(), true);
                }
            }
        }
        else if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == this) {
            worldIn.func_180501_a(pos.func_177984_a(), Blocks.field_150350_a.func_176223_P(), 2);
        }
        super.func_176208_a(worldIn, pos, state, player);
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack(this.func_149865_P());
    }
    
    public boolean func_176473_a(final World world, final BlockPos pos, final IBlockState state, final boolean isClient) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
            final IBlockState stateDrown = world.func_180495_p(pos.func_177977_b());
            final Block block = stateDrown.func_177230_c();
            return block instanceof BlockHops && ((BlockHops)block).func_176473_a(world, pos.func_177977_b(), stateDrown, isClient);
        }
        return super.func_176473_a(world, pos, state, isClient);
    }
    
    public void func_176487_g(final World world, final BlockPos pos, final IBlockState state) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
            final IBlockState stateDrown = world.func_180495_p(pos.func_177977_b());
            final Block block = stateDrown.func_177230_c();
            if (block instanceof BlockHops) {
                ((BlockHops)block).func_176487_g(world, pos.func_177977_b(), stateDrown);
            }
            return;
        }
        super.func_176487_g(world, pos, state);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.DOWN) {
            super.func_180650_b(worldIn, pos, state, rand);
        }
        else {
            this.func_176475_e(worldIn, pos, state);
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (state.func_177230_c() == this && state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.DOWN && world.func_180495_p(pos.func_177984_a()).func_177230_c() == this) {
            world.func_175698_g(pos.func_177984_a());
        }
        return world.func_175698_g(pos);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockHops.field_176488_a, (IProperty)BlockHops.HALF });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return ((meta & 0x8) > 0) ? this.func_176223_P().func_177226_a((IProperty)BlockHops.HALF, (Comparable)HopsHalf.UP) : this.func_176223_P().func_177226_a((IProperty)BlockHops.HALF, (Comparable)HopsHalf.DOWN).func_177226_a((IProperty)this.func_185524_e(), (Comparable)(meta & 0x7));
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        if (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) {
            final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177977_b());
            if (iblockstate.func_177230_c() == this) {
                state = state.func_177226_a((IProperty)this.func_185524_e(), iblockstate.func_177229_b((IProperty)this.func_185524_e()));
            }
        }
        return state;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (state.func_177229_b((IProperty)BlockHops.HALF) == HopsHalf.UP) ? 8 : this.func_185527_x(state);
    }
    
    static {
        HALF = PropertyEnum.func_177709_a("half", (Class)HopsHalf.class);
    }
    
    public enum HopsHalf implements IStringSerializable
    {
        UP, 
        DOWN;
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
    }
}
