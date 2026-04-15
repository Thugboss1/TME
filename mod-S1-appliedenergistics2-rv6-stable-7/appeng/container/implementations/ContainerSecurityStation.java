// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.features.IWirelessTermHandler;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import appeng.api.AEApi;
import appeng.api.features.INetworkEncodable;
import appeng.util.inv.InvOperation;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.items.IBiometricCard;
import appeng.api.config.SecurityPermissions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.tile.misc.TileSecurityStation;
import appeng.container.slot.SlotOutput;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.container.slot.SlotRestrictedInput;
import appeng.util.inv.IAEAppEngInventory;

public class ContainerSecurityStation extends ContainerMEMonitorable implements IAEAppEngInventory
{
    private final SlotRestrictedInput configSlot;
    private final AppEngInternalInventory wirelessEncoder;
    private final SlotRestrictedInput wirelessIn;
    private final SlotOutput wirelessOut;
    private final TileSecurityStation securityBox;
    @GuiSync(0)
    public int permissionMode;
    
    public ContainerSecurityStation(final InventoryPlayer ip, final ITerminalHost monitorable) {
        super(ip, monitorable, false);
        this.wirelessEncoder = new AppEngInternalInventory(this, 2);
        this.permissionMode = 0;
        this.securityBox = (TileSecurityStation)monitorable;
        this.func_75146_a(this.configSlot = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.BIOMETRIC_CARD, (IItemHandler)this.securityBox.getConfigSlot(), 0, 37, -33, ip));
        this.func_75146_a(this.wirelessIn = new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ENCODABLE_ITEM, (IItemHandler)this.wirelessEncoder, 0, 212, 10, ip));
        this.func_75146_a(this.wirelessOut = new SlotOutput((IItemHandler)this.wirelessEncoder, 1, 212, 68, -1));
        this.bindPlayerInventory(ip, 0, 0);
    }
    
    public void toggleSetting(final String value, final EntityPlayer player) {
        try {
            final SecurityPermissions permission = SecurityPermissions.valueOf(value);
            final ItemStack a = this.configSlot.func_75211_c();
            if (!a.func_190926_b() && a.func_77973_b() instanceof IBiometricCard) {
                final IBiometricCard bc = (IBiometricCard)a.func_77973_b();
                if (bc.hasPermission(a, permission)) {
                    bc.removePermission(a, permission);
                }
                else {
                    bc.addPermission(a, permission);
                }
            }
        }
        catch (final EnumConstantNotPresentException ex) {}
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.SECURITY, false);
        this.setPermissionMode(0);
        final ItemStack a = this.configSlot.func_75211_c();
        if (!a.func_190926_b() && a.func_77973_b() instanceof IBiometricCard) {
            final IBiometricCard bc = (IBiometricCard)a.func_77973_b();
            for (final SecurityPermissions sp : bc.getPermissions(a)) {
                this.setPermissionMode(this.getPermissionMode() | 1 << sp.ordinal());
            }
        }
        this.updatePowerStatus();
        super.func_75142_b();
    }
    
    @Override
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (this.wirelessIn.func_75216_d()) {
            player.func_71019_a(this.wirelessIn.func_75211_c(), false);
        }
        if (this.wirelessOut.func_75216_d()) {
            player.func_71019_a(this.wirelessOut.func_75211_c(), false);
        }
    }
    
    @Override
    public void saveChanges() {
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        if (!this.wirelessOut.func_75216_d() && this.wirelessIn.func_75216_d()) {
            final ItemStack term = this.wirelessIn.func_75211_c().func_77946_l();
            INetworkEncodable networkEncodable = null;
            if (term.func_77973_b() instanceof INetworkEncodable) {
                networkEncodable = (INetworkEncodable)term.func_77973_b();
            }
            final IWirelessTermHandler wTermHandler = AEApi.instance().registries().wireless().getWirelessTerminalHandler(term);
            if (wTermHandler != null) {
                networkEncodable = wTermHandler;
            }
            if (networkEncodable != null) {
                networkEncodable.setEncryptionKey(term, String.valueOf(this.securityBox.getSecurityKey()), "");
                this.wirelessIn.func_75215_d(ItemStack.field_190927_a);
                this.wirelessOut.func_75215_d(term);
                for (final IContainerListener listener : this.field_75149_d) {
                    listener.func_71111_a((Container)this, this.wirelessIn.field_75222_d, this.wirelessIn.func_75211_c());
                    listener.func_71111_a((Container)this, this.wirelessOut.field_75222_d, this.wirelessOut.func_75211_c());
                }
            }
        }
    }
    
    public int getPermissionMode() {
        return this.permissionMode;
    }
    
    private void setPermissionMode(final int permissionMode) {
        this.permissionMode = permissionMode;
    }
}
