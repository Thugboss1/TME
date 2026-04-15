// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import appeng.api.util.IOrientable;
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
import appeng.tile.misc.TileInterface;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import appeng.block.AEBaseTileBlock;

public class BlockInterface extends AEBaseTileBlock
{
    private static final PropertyBool OMNIDIRECTIONAL;
    
    public BlockInterface() {
        super(Material.field_151573_f);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockInterface.OMNIDIRECTIONAL };
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileInterface te = this.getTileEntity(world, pos);
        boolean omniDirectional = true;
        if (te != null) {
            omniDirectional = te.isOmniDirectional();
        }
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)BlockInterface.OMNIDIRECTIONAL, (Comparable)omniDirectional);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileInterface tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_INTERFACE);
            }
            return true;
        }
        return false;
    }
    
    @Override
    protected boolean hasCustomRotation() {
        return true;
    }
    
    @Override
    protected void customRotateBlock(final IOrientable rotatable, final EnumFacing axis) {
        if (rotatable instanceof TileInterface) {
            ((TileInterface)rotatable).setSide(axis);
        }
    }
    
    static {
        OMNIDIRECTIONAL = PropertyBool.func_177716_a("omnidirectional");
    }
}
