// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.world.IBlockAccess;
import appeng.tile.misc.TileInscriber;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseTileBlock;

public class BlockInscriber extends AEBaseTileBlock
{
    public BlockInscriber() {
        super(Material.field_151573_f);
        this.func_149713_g(2);
        this.setFullSize(this.setOpaque(false));
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileInscriber tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_INSCRIBER);
            }
            return true;
        }
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public String getUnlocalizedName(final ItemStack is) {
        return super.getUnlocalizedName(is);
    }
}
