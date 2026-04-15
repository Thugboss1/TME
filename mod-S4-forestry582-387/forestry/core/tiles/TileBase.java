// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import forestry.core.blocks.BlockBase;
import forestry.core.gui.IGuiHandlerTile;
import forestry.core.gui.GuiHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public abstract class TileBase extends TileForestry
{
    public void openGui(final EntityPlayer player, final ItemStack heldItem) {
        GuiHandler.openGui(player, this);
    }
    
    @Override
    public String getUnlocalizedTitle() {
        final Block block = this.func_145838_q();
        if (block instanceof BlockBase) {
            return block.func_149739_a() + ".name";
        }
        return super.getUnlocalizedTitle();
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        final Block oldBlock = oldState.func_177230_c();
        final Block newBlock = newState.func_177230_c();
        return oldBlock != newBlock || !(oldBlock instanceof BlockBase) || !(newBlock instanceof BlockBase);
    }
    
    @Nonnull
    public EnumFacing getFacing() {
        return (EnumFacing)this.func_145831_w().func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BlockBase.FACING);
    }
}
