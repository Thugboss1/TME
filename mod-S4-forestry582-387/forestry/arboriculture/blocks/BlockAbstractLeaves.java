// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import java.util.Collection;
import com.mojang.authlib.GameProfile;
import net.minecraft.item.Item;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.arboriculture.IToolGrafter;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.block.BlockPlanks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.BlockUtil;
import net.minecraft.util.EnumFacing;
import forestry.core.proxy.Proxies;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Collections;
import forestry.arboriculture.genetics.TreeDefinition;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.creativetab.CreativeTabs;
import forestry.arboriculture.LeafDecayHelper;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import forestry.api.arboriculture.ITree;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.core.blocks.IColoredBlock;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockLeaves;

public abstract class BlockAbstractLeaves extends BlockLeaves implements IItemModelRegister, IColoredBlock
{
    public static final int FOLIAGE_COLOR_INDEX = 0;
    public static final int FRUIT_COLOR_INDEX = 2;
    public static final int DECAYABLE_FLAG = 4;
    public static final int CHECK_DECAY_FLAG = 8;
    private final ThreadLocal<NonNullList<ItemStack>> drops;
    
    public BlockAbstractLeaves() {
        this.drops = new ThreadLocal<NonNullList<ItemStack>>();
    }
    
    @Nullable
    protected abstract ITree getTree(final IBlockAccess p0, final BlockPos p1);
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        LeafDecayHelper.leafDecay(this, world, pos);
    }
    
    public abstract int func_176201_c(final IBlockState p0);
    
    public abstract IBlockState func_176203_a(final int p0);
    
    public final void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public final ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ITree tree = this.getTree((IBlockAccess)world, pos);
        if (tree == null) {
            return ItemStack.field_190927_a;
        }
        return tree.getGenome().getDecorativeLeaves();
    }
    
    public final List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        ITree tree = this.getTree(world, pos);
        if (tree == null) {
            tree = TreeDefinition.Oak.getIndividual();
        }
        final ItemStack decorativeLeaves = tree.getGenome().getDecorativeLeaves();
        if (decorativeLeaves.func_190926_b()) {
            return Collections.emptyList();
        }
        return Collections.singletonList(decorativeLeaves);
    }
    
    @Nullable
    public final AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        final ITree tree = this.getTree(worldIn, pos);
        if (tree != null && TreeDefinition.Willow.getUID().equals(tree.getIdent())) {
            return null;
        }
        return super.func_180646_a(blockState, worldIn, pos);
    }
    
    public final void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        super.func_180634_a(worldIn, pos, state, entityIn);
        entityIn.field_70159_w *= 0.4;
        entityIn.field_70179_y *= 0.4;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return !Proxies.render.fancyGraphicsEnabled();
    }
    
    @SideOnly(Side.CLIENT)
    public final boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return (Proxies.render.fancyGraphicsEnabled() || blockAccess.func_180495_p(pos.func_177972_a(side)).func_177230_c() != this) && BlockUtil.shouldSideBeRendered(blockState, blockAccess, pos, side);
    }
    
    @SideOnly(Side.CLIENT)
    public final BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    public final BlockPlanks.EnumType func_176233_b(final int meta) {
        return BlockPlanks.EnumType.OAK;
    }
    
    public final int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 60;
    }
    
    public final boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return true;
    }
    
    public final int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (face == EnumFacing.DOWN) {
            return 20;
        }
        if (face != EnumFacing.UP) {
            return 10;
        }
        return 5;
    }
    
    public final void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final int fortune = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, player.func_184607_cu());
        float saplingModifier = 1.0f;
        final ItemStack heldStack = player.field_71071_by.func_70448_g();
        final Item heldItem = heldStack.func_77973_b();
        if (heldItem instanceof IToolGrafter) {
            final IToolGrafter grafter = (IToolGrafter)heldItem;
            saplingModifier = grafter.getSaplingModifier(heldStack, world, player, pos);
            heldStack.func_77972_a(1, (EntityLivingBase)player);
            if (heldStack.func_190926_b()) {
                ForgeEventFactory.onPlayerDestroyItem(player, heldStack, EnumHand.MAIN_HAND);
            }
        }
        final GameProfile playerProfile = player.func_146103_bH();
        final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.getLeafDrop(drops, world, playerProfile, pos, saplingModifier, fortune);
        this.drops.set(drops);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final List<ItemStack> ret = (List)this.drops.get();
        this.drops.remove();
        if (ret != null) {
            drops.addAll((Collection)ret);
        }
        else {
            if (!(world instanceof World)) {
                return;
            }
            this.getLeafDrop(drops, (World)world, null, pos, 1.0f, fortune);
        }
    }
    
    protected abstract void getLeafDrop(final NonNullList<ItemStack> p0, final World p1, @Nullable final GameProfile p2, final BlockPos p3, final float p4, final int p5);
}
