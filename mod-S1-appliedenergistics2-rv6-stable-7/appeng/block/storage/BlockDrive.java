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
import net.minecraft.world.World;
import appeng.api.implementations.tiles.IChestOrDrive;
import net.minecraftforge.common.property.IExtendedBlockState;
import appeng.tile.storage.TileDrive;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.Material;
import appeng.client.UnlistedProperty;
import appeng.block.AEBaseTileBlock;

public class BlockDrive extends AEBaseTileBlock
{
    public static final UnlistedProperty<DriveSlotsState> SLOTS_STATE;
    
    public BlockDrive() {
        super(Material.field_151573_f);
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)BlockDrive.SLOTS_STATE, (IUnlistedProperty)BlockDrive.FORWARD, (IUnlistedProperty)BlockDrive.UP });
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileDrive te = this.getTileEntity(world, pos);
        final IExtendedBlockState extState = (IExtendedBlockState)super.getExtendedState(state, world, pos);
        return (IBlockState)extState.withProperty((IUnlistedProperty)BlockDrive.SLOTS_STATE, (Object)((te == null) ? DriveSlotsState.createEmpty(10) : DriveSlotsState.fromChestOrDrive(te)));
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (p.func_70093_af()) {
            return false;
        }
        final TileDrive tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null) {
            if (Platform.isServer()) {
                Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_DRIVE);
            }
            return true;
        }
        return false;
    }
    
    static {
        SLOTS_STATE = new UnlistedProperty<DriveSlotsState>("drive_slots_state", DriveSlotsState.class);
    }
}
