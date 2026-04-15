// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.storage;

import appeng.core.localization.PlayerMessages;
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
import appeng.tile.storage.TileChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import appeng.block.AEBaseTileBlock;

public class BlockChest extends AEBaseTileBlock
{
    private static final PropertyEnum<DriveSlotState> SLOT_STATE;
    
    public BlockChest() {
        super(Material.field_151573_f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockChest.SLOT_STATE, (Comparable)DriveSlotState.EMPTY));
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockChest.SLOT_STATE };
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        DriveSlotState slotState = DriveSlotState.EMPTY;
        final TileChest te = this.getTileEntity(worldIn, pos);
        if (te != null) {
            if (te.getCellCount() >= 1) {
                slotState = DriveSlotState.fromCellStatus(te.getCellStatus(0));
            }
            if (!te.isPowered() && slotState != DriveSlotState.EMPTY) {
                slotState = DriveSlotState.OFFLINE;
            }
        }
        return super.func_176221_a(state, worldIn, pos).func_177226_a((IProperty)BlockChest.SLOT_STATE, (Comparable)slotState);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer p, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileChest tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg == null || p.func_70093_af()) {
            return false;
        }
        if (Platform.isClient()) {
            return true;
        }
        if (side != tg.getUp()) {
            Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_CHEST);
        }
        else if (!tg.openGui(p)) {
            p.func_145747_a(PlayerMessages.ChestCannotReadStorageCell.get());
        }
        return true;
    }
    
    static {
        SLOT_STATE = PropertyEnum.func_177709_a("slot_state", (Class)DriveSlotState.class);
    }
}
