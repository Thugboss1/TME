// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import net.minecraft.world.IBlockAccess;
import appeng.tile.misc.TileCondenser;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseTileBlock;

public class BlockCondenser extends AEBaseTileBlock
{
    public BlockCondenser() {
        super(Material.field_151573_f);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        if (Platform.isServer()) {
            final TileCondenser tc = this.getTileEntity((IBlockAccess)w, pos);
            if (tc != null && !player.func_70093_af()) {
                Platform.openGUI(player, tc, AEPartLocation.fromFacing(side), GuiBridge.GUI_CONDENSER);
                return true;
            }
        }
        return true;
    }
}
