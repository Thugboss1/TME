// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.Settings;
import appeng.api.util.IConfigManager;
import appeng.api.config.SecurityPermissions;
import appeng.container.slot.SlotNormal;
import appeng.container.slot.SlotFake;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.helpers.IInterfaceHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.api.config.YesNo;
import appeng.helpers.DualityInterface;

public class ContainerInterface extends ContainerUpgradeable
{
    private final DualityInterface myDuality;
    @GuiSync(3)
    public YesNo bMode;
    @GuiSync(4)
    public YesNo iTermMode;
    
    public ContainerInterface(final InventoryPlayer ip, final IInterfaceHost te) {
        super(ip, te.getInterfaceDuality().getHost());
        this.bMode = YesNo.NO;
        this.iTermMode = YesNo.YES;
        this.myDuality = te.getInterfaceDuality();
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ENCODED_PATTERN, this.myDuality.getPatterns(), x, 8 + 18 * x, 97, this.getInventoryPlayer()));
        }
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new SlotFake(this.myDuality.getConfig(), x, 8 + 18 * x, 35));
        }
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new SlotNormal(this.myDuality.getStorage(), x, 8 + 18 * x, 53));
        }
    }
    
    @Override
    protected int getHeight() {
        return 211;
    }
    
    @Override
    protected void setupConfig() {
        this.setupUpgrades();
    }
    
    @Override
    public int availableUpgrades() {
        return 1;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        super.func_75142_b();
    }
    
    @Override
    protected void loadSettingsFromHost(final IConfigManager cm) {
        this.setBlockingMode((YesNo)cm.getSetting(Settings.BLOCK));
        this.setInterfaceTerminalMode((YesNo)cm.getSetting(Settings.INTERFACE_TERMINAL));
    }
    
    public YesNo getBlockingMode() {
        return this.bMode;
    }
    
    private void setBlockingMode(final YesNo bMode) {
        this.bMode = bMode;
    }
    
    public YesNo getInterfaceTerminalMode() {
        return this.iTermMode;
    }
    
    private void setInterfaceTerminalMode(final YesNo iTermMode) {
        this.iTermMode = iTermMode;
    }
}
