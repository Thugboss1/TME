// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IImpetusCellInfo;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMatrix;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockNoImpetusNodeNBT;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockImpetusMatrix extends BlockTABase implements IItemBlockProvider
{
    public BlockImpetusMatrix() {
        super(Material.field_151576_e);
        this.func_149711_c(7.5f);
        this.func_149752_b(500.0f);
        this.func_149672_a(SoundType.field_185851_d);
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
        return new BlockStateContainer.Builder((Block)this).add(new IUnlistedProperty[] { Properties.AnimationProperty }).build();
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileImpetusMatrix) {
            return ((TileImpetusMatrix)tile).getComparatorOutput();
        }
        return 0;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileImpetusMatrix();
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.add((Object)new ItemStack(BlocksTC.infusionMatrix));
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (world.func_180495_p(pos.func_177977_b()).func_177230_c() == TABlocks.IMPETUS_MATRIX_BASE) {
            final int cellCount = IImpetusCellInfo.getNumberOfCells((int)world.func_180495_p(pos.func_177977_b()).func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO));
            if (cellCount > 0) {
                func_180635_a(world, pos.func_177977_b(), new ItemStack(TAItems.MATERIAL, cellCount, 3));
            }
            world.func_175656_a(pos.func_177977_b(), BlocksTC.pedestalEldritch.func_176223_P());
        }
        if (world.func_180495_p(pos.func_177984_a()).func_177230_c() == TABlocks.IMPETUS_MATRIX_BASE) {
            final int cellCount = IImpetusCellInfo.getNumberOfCells((int)world.func_180495_p(pos.func_177984_a()).func_177229_b((IProperty)IImpetusCellInfo.CELL_INFO));
            if (cellCount > 0) {
                func_180635_a(world, pos.func_177984_a(), new ItemStack(TAItems.MATERIAL, cellCount, 3));
            }
            world.func_175656_a(pos.func_177984_a(), BlocksTC.pedestalEldritch.func_176223_P());
        }
        final TileEntity t = world.func_175625_s(pos);
        if (t instanceof IBreakCallback) {
            ((IBreakCallback)t).onBlockBroken();
        }
        super.func_180663_b(world, pos, state);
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
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
}
