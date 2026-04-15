// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.cell;

import appeng.util.Platform;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.ICellHandler;
import appeng.api.implementations.tiles.IChestOrDrive;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.ICellGuiHandler;

public class BasicItemCellGuiHandler implements ICellGuiHandler
{
    @Override
    public <T extends IAEStack<T>> boolean isHandlerFor(final IStorageChannel<T> channel) {
        return channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public void openChestGui(final EntityPlayer player, final IChestOrDrive chest, final ICellHandler cellHandler, final IMEInventoryHandler inv, final ItemStack is, final IStorageChannel chan) {
        Platform.openGUI(player, (TileEntity)chest, AEPartLocation.fromFacing(chest.getUp()), GuiBridge.GUI_ME);
    }
}
