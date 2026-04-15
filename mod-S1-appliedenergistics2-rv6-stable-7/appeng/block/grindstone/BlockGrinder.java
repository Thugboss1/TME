// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.grindstone;

import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import net.minecraft.world.IBlockAccess;
import appeng.tile.grindstone.TileGrinder;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseTileBlock;

public class BlockGrinder extends AEBaseTileBlock
{
    public BlockGrinder() {
        super(Material.field_151576_e);
        this.func_149711_c(3.2f);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileGrinder tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null && !p.func_70093_af()) {
            Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_GRINDER);
            return true;
        }
        return false;
    }
}
