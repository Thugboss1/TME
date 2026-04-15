// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import appeng.api.features.ILocatable;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.AEApi;
import appeng.core.localization.PlayerMessages;
import appeng.util.Platform;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import appeng.api.features.IWirelessTermHandler;
import java.util.List;
import appeng.api.features.IWirelessTermRegistry;

public final class WirelessRegistry implements IWirelessTermRegistry
{
    private final List<IWirelessTermHandler> handlers;
    
    public WirelessRegistry() {
        this.handlers = new ArrayList<IWirelessTermHandler>();
    }
    
    @Override
    public void registerWirelessHandler(final IWirelessTermHandler handler) {
        if (handler != null) {
            this.handlers.add(handler);
        }
    }
    
    @Override
    public boolean isWirelessTerminal(final ItemStack is) {
        for (final IWirelessTermHandler h : this.handlers) {
            if (h.canHandle(is)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public IWirelessTermHandler getWirelessTerminalHandler(final ItemStack is) {
        for (final IWirelessTermHandler h : this.handlers) {
            if (h.canHandle(is)) {
                return h;
            }
        }
        return null;
    }
    
    @Override
    public void openWirelessTerminalGui(final ItemStack item, final World w, final EntityPlayer player) {
        if (Platform.isClient()) {
            return;
        }
        if (!this.isWirelessTerminal(item)) {
            player.func_145747_a(PlayerMessages.DeviceNotWirelessTerminal.get());
            return;
        }
        final IWirelessTermHandler handler = this.getWirelessTerminalHandler(item);
        final String unparsedKey = handler.getEncryptionKey(item);
        if (unparsedKey.isEmpty()) {
            player.func_145747_a(PlayerMessages.DeviceNotLinked.get());
            return;
        }
        final long parsedKey = Long.parseLong(unparsedKey);
        final ILocatable securityStation = AEApi.instance().registries().locatable().getLocatableBy(parsedKey);
        if (securityStation == null) {
            player.func_145747_a(PlayerMessages.StationCanNotBeLocated.get());
            return;
        }
        if (handler.hasPower(player, 0.5, item)) {
            Platform.openGUI(player, null, null, GuiBridge.GUI_WIRELESS_TERM);
        }
        else {
            player.func_145747_a(PlayerMessages.DeviceNotPowered.get());
        }
    }
}
