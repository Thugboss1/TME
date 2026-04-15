// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import appeng.tile.misc.TileSecurityStation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import appeng.block.AEBaseTileBlock;

public class BlockSecurityStation extends AEBaseTileBlock
{
    private static final PropertyBool POWERED;
    
    public BlockSecurityStation() {
        super(Material.field_151573_f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockSecurityStation.POWERED, (Comparable)false));
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockSecurityStation.POWERED };
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        boolean powered = false;
        final TileSecurityStation te = this.getTileEntity(world, pos);
        if (te != null) {
            powered = te.isActive();
        }
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)BlockSecurityStation.POWERED, (Comparable)powered);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileSecurityStation tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg == null) {
            return false;
        }
        if (Platform.isClient()) {
            return true;
        }
        Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_SECURITY);
        return true;
    }
    
    static {
        POWERED = PropertyBool.func_177716_a("powered");
    }
}
