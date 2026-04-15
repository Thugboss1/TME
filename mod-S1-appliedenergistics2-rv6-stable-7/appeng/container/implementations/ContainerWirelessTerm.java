// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.core.AEConfig;
import appeng.core.localization.PlayerMessages;
import appeng.util.Platform;
import appeng.api.implementations.guiobjects.IPortableCell;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.helpers.WirelessTerminalGuiObject;

public class ContainerWirelessTerm extends ContainerMEPortableCell
{
    private final WirelessTerminalGuiObject wirelessTerminalGUIObject;
    
    public ContainerWirelessTerm(final InventoryPlayer ip, final WirelessTerminalGuiObject gui) {
        super(ip, gui);
        this.wirelessTerminalGUIObject = gui;
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        if (!this.wirelessTerminalGUIObject.rangeCheck()) {
            if (Platform.isServer() && this.isValidContainer()) {
                this.getPlayerInv().field_70458_d.func_145747_a(PlayerMessages.OutOfRange.get());
            }
            this.setValidContainer(false);
        }
        else {
            this.setPowerMultiplier(AEConfig.instance().wireless_getDrainRate(this.wirelessTerminalGUIObject.getRange()));
        }
    }
}
