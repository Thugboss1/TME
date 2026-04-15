// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import appeng.tile.storage.TileIOPort;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseTileBlock;

public class BlockIOPort extends AEBaseTileBlock
{
    public BlockIOPort() {
        super(Material.field_151573_f);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileIOPort te = this.getTileEntity((IBlockAccess)world, pos);
        if (te != null) {
            te.updateRedstoneState();
        }
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileIOPort tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_IOPORT);
            }
            return true;
        }
        return false;
    }
}
