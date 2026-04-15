// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import net.minecraft.block.material.EnumPushReaction;
import com.google.common.base.Predicate;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import thecodex6824.thaumicaugmentation.init.GUIHandler;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thaumcraft.api.casters.ICaster;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedTile;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.tile.CapabilityWardedInventory;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedInventory;
import net.minecraft.world.IBlockAccess;
import thecodex6824.thaumicaugmentation.common.tile.TileWardedChest;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.api.block.property.IWardParticles;
import thecodex6824.thaumicaugmentation.api.block.property.IUnwardableBlock;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockWardedChest extends BlockTABase implements IHorizontallyDirectionalBlock, IItemBlockProvider, IUnwardableBlock, IWardParticles
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockWardedChest() {
        super(Material.field_151573_f);
        this.func_149722_s();
        this.func_149752_b(2.1267647E37f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.SOUTH));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlock(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ARCANE;
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)IHorizontallyDirectionalBlock.DIRECTION }).add(new IUnlistedProperty[] { Properties.AnimationProperty }).add(new IProperty[] { (IProperty)Properties.StaticProperty }).build();
    }
    
    public int func_176201_c(final IBlockState state) {
        return BitUtil.setBits(0, 1, 3, ((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)).func_176736_b());
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)EnumFacing.func_176731_b(BitUtil.getBits(meta, 1, 3)));
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileWardedChest();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockWardedChest.BOUNDING_BOX;
    }
    
    protected void dropContents(final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            final TileEntity te = world.func_175625_s(pos);
            if (te != null) {
                final IWardedInventory items = (IWardedInventory)te.getCapability((Capability)CapabilityWardedInventory.WARDED_INVENTORY, (EnumFacing)null);
                if (items != null) {
                    for (int i = 0; i < items.getSlots(); ++i) {
                        final ItemStack stack = items.getStackInSlot(i);
                        if (!stack.func_190926_b()) {
                            world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5 + world.field_73012_v.nextGaussian() / 2.0, pos.func_177956_o() + 0.5 + Math.abs(world.field_73012_v.nextGaussian() / 2.0), pos.func_177952_p() + 0.5 + world.field_73012_v.nextGaussian() / 2.0, stack));
                        }
                    }
                }
            }
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        this.dropContents(world, pos);
        super.func_180663_b(world, pos, state);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null && warded.hasPermission((EntityLivingBase)player)) {
                    if (!(player.func_184586_b(hand).func_77973_b() instanceof ICaster) || !player.func_70093_af()) {
                        player.openGui((Object)ThaumicAugmentation.instance, GUIHandler.TAInventory.WARDED_CHEST.getID(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                    }
                    return true;
                }
                return false;
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IWardedTile warded = (IWardedTile)tile.getCapability((Capability)CapabilityWardedTile.WARDED_TILE, (EnumFacing)null);
                if (warded != null) {
                    warded.setOwner(placer.func_110124_au());
                }
            }
        }
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)IHorizontallyDirectionalBlock.DIRECTION, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION)));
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
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_185481_k(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)player) && super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.SOLID;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
    }
}
