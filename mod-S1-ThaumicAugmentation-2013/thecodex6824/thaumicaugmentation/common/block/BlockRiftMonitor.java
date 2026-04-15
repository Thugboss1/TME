// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMonitor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockRiftMonitor extends BlockTABase implements IItemBlockProvider
{
    public BlockRiftMonitor() {
        super(Material.field_151576_e);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlock(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ELDRITCH;
            }
        };
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileRiftMonitor) {
            return ((TileRiftMonitor)tile).getComparatorOutput();
        }
        return 0;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileRiftMonitor) {
            if (player.func_70093_af()) {
                ((TileRiftMonitor)tile).cycleTarget();
            }
            else {
                ((TileRiftMonitor)tile).cycleMode();
            }
            return true;
        }
        return super.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileRiftMonitor();
    }
    
    public boolean func_185481_k(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.SOLID;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
