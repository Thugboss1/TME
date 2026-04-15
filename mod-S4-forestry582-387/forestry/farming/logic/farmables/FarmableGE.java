// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.ITreeRoot;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import forestry.farming.logic.crops.CropDestroy;
import net.minecraft.world.IBlockAccess;
import forestry.api.farming.ICrop;
import forestry.arboriculture.ModuleArboriculture;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.farming.IFarmable;

public class FarmableGE implements IFarmable
{
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return ModuleArboriculture.getBlocks().saplingGE == blockState.func_177230_c();
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        final Block block = blockState.func_177230_c();
        if (!block.isWood((IBlockAccess)world, pos)) {
            return null;
        }
        return new CropDestroy(world, blockState, pos, null);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        final ITreeRoot treeRoot = TreeManager.treeRoot;
        final ITree tree = treeRoot.getMember(germling);
        return tree != null && treeRoot.plantSapling(world, tree, player.func_146103_bH(), pos);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return TreeManager.treeRoot.isMember(itemstack);
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
}
