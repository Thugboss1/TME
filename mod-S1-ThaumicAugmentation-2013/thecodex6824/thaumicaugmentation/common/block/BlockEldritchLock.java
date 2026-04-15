// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.util.SoundCategory;
import thecodex6824.thaumicaugmentation.api.TASounds;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileEldritchLock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.common.block.trait.ILockClosed;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemMultiTexture;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.block.trait.IEldritchLock;
import thecodex6824.thaumicaugmentation.api.block.property.IEldritchLockType;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockEldritchLock extends BlockTABase implements IHorizontallyDirectionalBlock, IEldritchLockType, IEldritchLock, IItemBlockProvider
{
    public BlockEldritchLock() {
        super(Material.field_151576_e);
        this.func_149711_c(-1.0f);
        this.func_149752_b(6000000.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IEldritchLockType.LOCK_TYPE, (Comparable)LockType.LABYRINTH).func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.NORTH));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return (ItemBlock)new ItemMultiTexture(this, null, new String[] { "", "", "", "" }) {
            @SideOnly(Side.CLIENT)
            public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
                if (!TAConfig.disableCreativeOnlyText.getValue()) {
                    tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.creative_only", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
                }
                final LockType type = LockType.fromMeta(stack.func_77960_j());
                if (type != null) {
                    tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.eldritch_lock_type", new Object[] { new TextComponentTranslation(type.getKey().func_77977_a() + ".name", new Object[0]) }).func_150254_d());
                }
            }
            
            public String func_77667_c(final ItemStack stack) {
                return this.field_150939_a.func_149739_a();
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IEldritchLockType.LOCK_TYPE, (IProperty)IHorizontallyDirectionalBlock.DIRECTION, (IProperty)ILockClosed.CLOSED });
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((LockType)state.func_177229_b((IProperty)IEldritchLockType.LOCK_TYPE)).getMeta();
        meta = BitUtil.setBits(meta, 2, 4, ((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)).func_176736_b());
        return meta;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)IEldritchLockType.LOCK_TYPE, (Comparable)LockType.fromMeta(BitUtil.getBits(meta, 0, 2)));
        return state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_176731_b(BitUtil.getBits(meta, 2, 4)));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        boolean closed = true;
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEldritchLock) {
            closed = ((TileEldritchLock)tile).isClosed();
        }
        return state.func_177226_a((IProperty)ILockClosed.CLOSED, (Comparable)closed);
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer, hand).func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final ItemStack held = player.func_184586_b(hand);
        if (((LockType)state.func_177229_b((IProperty)IEldritchLockType.LOCK_TYPE)).isKey(held)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileEldritchLock) {
                ((TileEldritchLock)tile).open();
                if (!player.func_184812_l_()) {
                    held.func_190918_g(1);
                }
                world.func_184133_a((EntityPlayer)null, pos, TASounds.RIFT_ENERGY_ZAP, SoundCategory.BLOCKS, 1.0f, 0.9f);
                return true;
            }
        }
        return super.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((LockType)state.func_177229_b((IProperty)IEldritchLockType.LOCK_TYPE)).getMeta();
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public boolean isReplaceableOreGen(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Predicate<IBlockState> target) {
        return false;
    }
    
    public boolean canBeReplacedByLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 0;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 0;
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.IGNORE;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return false;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileEldritchLock();
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (int i = 0; i < LockType.values().length; ++i) {
                items.add((Object)new ItemStack((Block)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (final LockType t : LockType.values()) {
            final String var = IHorizontallyDirectionalBlock.DIRECTION.func_177701_a() + "=" + EnumFacing.EAST.func_176610_l() + "," + ILockClosed.CLOSED.func_177701_a() + "=true," + IEldritchLockType.LOCK_TYPE.func_177701_a() + "=" + t.func_176610_l();
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), t.getMeta(), new ModelResourceLocation(this.getRegistryName().toString(), var));
        }
    }
}
