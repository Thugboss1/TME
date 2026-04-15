// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.block;

import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import appeng.fluids.tile.TileFluidInterface;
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

public class BlockFluidInterface extends AEBaseTileBlock
{
    public BlockFluidInterface() {
        super(Material.field_151573_f);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileEntity tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg instanceof TileFluidInterface) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_FLUID_INTERFACE);
            }
            return true;
        }
        return false;
    }
}
