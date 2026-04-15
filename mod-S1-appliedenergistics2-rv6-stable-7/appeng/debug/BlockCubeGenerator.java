// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseTileBlock;

public class BlockCubeGenerator extends AEBaseTileBlock
{
    public BlockCubeGenerator() {
        super(Material.field_151573_f);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileCubeGenerator tcg = this.getTileEntity((IBlockAccess)w, pos);
        if (tcg != null) {
            tcg.click(player);
        }
        return true;
    }
}
