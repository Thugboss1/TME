// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks;

import java.util.Iterator;
import binnie.core.block.IBlockMetadata;
import binnie.core.block.BlockMetadata;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import binnie.extratrees.modules.ModuleCarpentry;
import binnie.core.util.I18N;
import binnie.design.DesignHelper;
import binnie.core.block.TileEntityMetadata;
import binnie.design.blocks.DesignBlock;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class BlockCarpentryPanel extends BlockCarpentry
{
    public BlockCarpentryPanel() {
        super("carpentryPanel");
        this.field_149783_u = true;
        this.func_149713_g(0);
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final DesignBlock block = this.getCarpentryBlock(source, pos);
        switch (block.getFacing()) {
            case DOWN: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
            }
            case EAST: {
                return new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0);
            }
            case NORTH: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625);
            }
            case SOUTH: {
                return new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0);
            }
            case UP: {
                return new AxisAlignedBB(0.0, 0.9375, 0.0, 1.0, 1.0, 1.0);
            }
            case WEST: {
                return new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0);
            }
            default: {
                return BlockCarpentryPanel.field_185505_j;
            }
        }
    }
    
    @Override
    public AxisAlignedBB getItemBoundingBox() {
        return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
    }
    
    @Override
    public String getDisplayName(final ItemStack itemStack) {
        final DesignBlock block = DesignHelper.getDesignBlock(this.getDesignSystem(), TileEntityMetadata.getItemDamage(itemStack));
        return I18N.localise("extratrees.block.woodenpanel.name", block.getDesign().getName());
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public DesignBlock getCarpentryBlock(final IBlockAccess world, final BlockPos pos) {
        return ModuleCarpentry.getCarpentryPanel(this.getDesignSystem(), TileEntityMetadata.getTileMetadata(world, pos));
    }
    
    @Override
    public int getPlacedMeta(final ItemStack item, final World world, final BlockPos pos, final EnumFacing clickedBlock) {
        final DesignBlock block = ModuleCarpentry.getCarpentryPanel(this.getDesignSystem(), TileEntityMetadata.getItemDamage(item));
        EnumFacing facing = clickedBlock;
        boolean valid = true;
        if (!DesignHelper.isValidPanelPlacement((IBlockAccess)world, pos, facing)) {
            valid = false;
            for (final EnumFacing direction : EnumFacing.field_82609_l) {
                if (DesignHelper.isValidPanelPlacement((IBlockAccess)world, pos, direction)) {
                    facing = direction;
                    valid = true;
                    break;
                }
            }
        }
        if (!valid) {
            return -1;
        }
        block.setFacing(facing);
        return block.getBlockMetadata(this.getDesignSystem());
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    public void onNeighborChange(final IBlockAccess blockAccess, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborChange(blockAccess, pos, neighbor);
        final World world = (World)blockAccess;
        final DesignBlock block = this.getCarpentryBlock(blockAccess, pos);
        if (!DesignHelper.isValidPanelPlacement(blockAccess, pos, block.getFacing())) {
            final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            BlockMetadata.getDrops(drops, this, blockAccess, pos);
            for (final ItemStack stack : drops) {
                func_180635_a(world, pos, stack);
            }
            world.func_175698_g(pos);
        }
    }
}
