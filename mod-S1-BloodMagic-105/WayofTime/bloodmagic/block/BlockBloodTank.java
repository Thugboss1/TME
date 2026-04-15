// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.item.block.ItemBlockBloodTank;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.tile.TileBloodTank;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.block.base.BlockInteger;

public class BlockBloodTank extends BlockInteger implements IVariantProvider, IBMBlock
{
    public static final AxisAlignedBB BOX;
    
    public BlockBloodTank() {
        super(Material.field_151573_f, TileBloodTank.CAPACITIES.length - 1, "tier");
        this.func_149663_c("bloodmagic.bloodTank");
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185853_f);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149713_g(0);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBloodTank.BOX;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity tile, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, tile, stack);
        world.func_175698_g(pos);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public boolean func_180639_a(final World world, final BlockPos blockPos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final boolean success = FluidUtil.interactWithFluidHandler(player, hand, world, blockPos, side);
        if (success) {
            world.func_175664_x(blockPos);
            world.func_175666_e(blockPos, (Block)this);
            world.markAndNotifyBlock(blockPos, world.func_175726_f(blockPos), state, state, 3);
            return true;
        }
        return true;
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (!player.field_71075_bZ.field_75098_d) {
            this.func_176226_b(worldIn, pos, state, 0);
        }
        super.func_176208_a(worldIn, pos, state, player);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState blockState, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileBloodTank) {
            final TileBloodTank bloodTank = (TileBloodTank)tile;
            final ItemStack drop = new ItemStack((Block)this, 1, bloodTank.func_145832_p());
            final NBTTagCompound fluidTag = new NBTTagCompound();
            if (bloodTank.getTank().getFluid() != null) {
                bloodTank.getTank().getFluid().writeToNBT(fluidTag);
                final NBTTagCompound dropTag = new NBTTagCompound();
                dropTag.func_74782_a("Fluid", (NBTBase)fluidTag);
                drop.func_77982_d(dropTag);
            }
            drops.add((Object)drop);
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState blockState, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileBloodTank) {
            final TileBloodTank bloodTank = (TileBloodTank)tile;
            final NBTTagCompound tag = stack.func_77978_p();
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Fluid")) {
                final FluidStack fluidStack = FluidStack.loadFluidStackFromNBT(tag.func_74775_l("Fluid"));
                bloodTank.getTank().setFluid(fluidStack);
            }
        }
        world.func_175664_x(pos);
        world.func_175666_e(pos, (Block)this);
        world.markAndNotifyBlock(pos, world.func_175726_f(pos), blockState, blockState, 3);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileBloodTank) {
            final FluidStack fluidStack = ((TileBloodTank)tile).getTank().getFluid();
            return (fluidStack == null || fluidStack.amount <= 0) ? 0 : fluidStack.getFluid().getLuminosity(fluidStack);
        }
        return super.getLightValue(state, world, pos);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileBloodTank) {
            return ((TileBloodTank)tile).getComparatorOutput();
        }
        return 0;
    }
    
    public TileEntity createTileEntity(final World worldIn, final IBlockState blockState) {
        return new TileBloodTank(this.func_176201_c(blockState));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Override
    public ItemBlock getItem() {
        return new ItemBlockBloodTank(this);
    }
    
    @Override
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        for (int i = 0; i < TileBloodTank.CAPACITIES.length; ++i) {
            variants.put(i, (Object)"inventory");
        }
    }
    
    static {
        BOX = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.8, 0.75);
    }
}
