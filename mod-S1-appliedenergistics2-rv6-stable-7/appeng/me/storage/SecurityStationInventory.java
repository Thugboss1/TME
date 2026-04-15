// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import com.mojang.authlib.GameProfile;
import appeng.api.implementations.items.IBiometricCard;
import appeng.api.config.AccessRestriction;
import appeng.api.storage.IStorageChannel;
import java.util.Iterator;
import appeng.api.storage.data.IAEStack;
import appeng.me.GridAccessException;
import appeng.api.config.SecurityPermissions;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.tile.misc.TileSecurityStation;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventoryHandler;

public class SecurityStationInventory implements IMEInventoryHandler<IAEItemStack>
{
    private final IItemList<IAEItemStack> storedItems;
    private final TileSecurityStation securityTile;
    
    public SecurityStationInventory(final TileSecurityStation ts) {
        this.storedItems = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.securityTile = ts;
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable type, final IActionSource src) {
        if (!this.hasPermission(src) || !AEApi.instance().definitions().items().biometricCard().isSameAs(input.createItemStack()) || !this.canAccept(input)) {
            return input;
        }
        if (type == Actionable.SIMULATE) {
            return null;
        }
        this.getStoredItems().add(input);
        this.securityTile.inventoryChanged();
        return null;
    }
    
    private boolean hasPermission(final IActionSource src) {
        if (src.player().isPresent()) {
            try {
                return this.securityTile.getProxy().getSecurity().hasPermission(src.player().get(), SecurityPermissions.SECURITY);
            }
            catch (final GridAccessException ex) {}
        }
        return false;
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable mode, final IActionSource src) {
        if (this.hasPermission(src)) {
            final IAEItemStack target = this.getStoredItems().findPrecise(request);
            if (target != null) {
                final IAEItemStack output = target.copy();
                if (mode == Actionable.SIMULATE) {
                    return output;
                }
                target.setStackSize(0L);
                this.securityTile.inventoryChanged();
                return output;
            }
        }
        return null;
    }
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList out) {
        for (final IAEItemStack ais : this.getStoredItems()) {
            out.add(ais);
        }
        return out;
    }
    
    @Override
    public IStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public AccessRestriction getAccess() {
        return AccessRestriction.READ_WRITE;
    }
    
    @Override
    public boolean isPrioritized(final IAEItemStack input) {
        return false;
    }
    
    @Override
    public boolean canAccept(final IAEItemStack input) {
        if (!(input.getItem() instanceof IBiometricCard)) {
            return false;
        }
        final IBiometricCard tbc = (IBiometricCard)input.getItem();
        final GameProfile newUser = tbc.getProfile(input.createItemStack());
        final int PlayerID = AEApi.instance().registries().players().getID(newUser);
        if (this.securityTile.getOwner() == PlayerID) {
            return false;
        }
        for (final IAEItemStack ais : this.getStoredItems()) {
            if (ais.isMeaningful()) {
                final GameProfile thisUser = tbc.getProfile(ais.createItemStack());
                if (thisUser == newUser) {
                    return false;
                }
                if (thisUser != null && thisUser.equals((Object)newUser)) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    @Override
    public int getPriority() {
        return 0;
    }
    
    @Override
    public int getSlot() {
        return 0;
    }
    
    @Override
    public boolean validForPass(final int i) {
        return true;
    }
    
    public IItemList<IAEItemStack> getStoredItems() {
        return this.storedItems;
    }
}
