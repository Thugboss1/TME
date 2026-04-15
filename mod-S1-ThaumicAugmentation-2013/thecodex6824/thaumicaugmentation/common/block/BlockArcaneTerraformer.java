// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import thecodex6824.thaumicaugmentation.init.GUIHandler;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thaumcraft.api.casters.ICaster;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTerraformer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockNoImpetusNodeNBT;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IArcaneTerraformerHalf;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockArcaneTerraformer extends BlockTABase implements IArcaneTerraformerHalf, IItemBlockProvider
{
    protected static final AxisAlignedBB BOX_LOWER;
    protected static final AxisAlignedBB BOX_UPPER;
    
    public BlockArcaneTerraformer() {
        super(Material.field_151573_f);
        this.func_149711_c(1.5f);
        this.func_149752_b(15.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF, (Comparable)ArcaneTerraformerHalf.LOWER));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlockNoImpetusNodeNBT(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ELDRITCH;
            }
        };
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF, (IProperty)IEnabledBlock.ENABLED });
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        switch ((ArcaneTerraformerHalf)state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF)) {
            case UPPER: {
                return BlockArcaneTerraformer.BOX_UPPER;
            }
            default: {
                return BlockArcaneTerraformer.BOX_LOWER;
            }
        }
    }
    
    public int func_176201_c(final IBlockState state) {
        return BitUtil.setBit(0, 0, state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.UPPER);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF, (Comparable)((meta == 0) ? ArcaneTerraformerHalf.LOWER : ArcaneTerraformerHalf.UPPER));
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.LOWER) {
            final TileEntity te = world.func_175625_s(pos);
            if (te != null) {
                final IItemHandler items = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                if (items != null && !items.getStackInSlot(0).func_190926_b()) {
                    state = state.func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)true);
                    return state;
                }
            }
            state = state.func_177226_a((IProperty)IEnabledBlock.ENABLED, (Comparable)false);
        }
        return state;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.LOWER;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileArcaneTerraformer();
    }
    
    protected void dropContentsAndCleanup(final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileArcaneTerraformer) {
                ((TileArcaneTerraformer)te).endTerraforming(true);
                final IItemHandler items = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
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
        if (state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.LOWER) {
            this.dropContentsAndCleanup(world, pos);
            final IBlockState up = world.func_180495_p(pos.func_177984_a());
            if (up.func_177230_c() != this || up.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.UPPER) {
                world.func_175698_g(pos.func_177984_a());
            }
            final TileEntity t = world.func_175625_s(pos);
            if (t instanceof IBreakCallback) {
                ((IBreakCallback)t).onBlockBroken();
            }
        }
        else {
            final IBlockState down = world.func_180495_p(pos.func_177977_b());
            if (down.func_177230_c() != this || down.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.LOWER) {
                world.func_175698_g(pos.func_177984_a());
            }
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.UPPER) {
            final IBlockState down = world.func_180495_p(pos.func_177977_b());
            if (down.func_177230_c() != this || down.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) != ArcaneTerraformerHalf.LOWER) {
                world.func_175698_g(pos);
            }
        }
        else if (state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.LOWER) {
            final IBlockState up = world.func_180495_p(pos.func_177984_a());
            if (up.func_177230_c() != this || up.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) != ArcaneTerraformerHalf.UPPER) {
                world.func_175698_g(pos);
            }
        }
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return world.func_175623_d(pos.func_177984_a()) && !world.func_189509_E(pos.func_177984_a());
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos.func_177984_a(), this.func_176223_P().func_177226_a((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF, (Comparable)ArcaneTerraformerHalf.UPPER));
    }
    
    public boolean func_180639_a(final World world, BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.UPPER) {
            pos = pos.func_177977_b();
        }
        if (world.field_72995_K || !(world.func_175625_s(pos) instanceof TileArcaneTerraformer)) {
            return true;
        }
        if (!(player.func_184586_b(hand).func_77973_b() instanceof ICaster) || !player.func_70093_af()) {
            player.openGui((Object)ThaumicAugmentation.instance, GUIHandler.TAInventory.ARCANE_TERRAFORMER.getID(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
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
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.SOLID;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return (state.func_177229_b((IProperty)IArcaneTerraformerHalf.TERRAFORMER_HALF) == ArcaneTerraformerHalf.LOWER) ? EnumBlockRenderType.MODEL : EnumBlockRenderType.INVISIBLE;
    }
    
    static {
        BOX_LOWER = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        BOX_UPPER = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.55, 1.0);
    }
}
