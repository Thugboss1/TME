// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotOutput;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.implementations.IUpgradeableHost;
import appeng.tile.storage.TileIOPort;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.config.OperationMode;
import appeng.container.guisync.GuiSync;
import appeng.api.config.FullnessMode;

public class ContainerIOPort extends ContainerUpgradeable
{
    @GuiSync(2)
    public FullnessMode fMode;
    @GuiSync(3)
    public OperationMode opMode;
    
    public ContainerIOPort(final InventoryPlayer ip, final TileIOPort te) {
        super(ip, te);
        this.fMode = FullnessMode.EMPTY;
        this.opMode = OperationMode.EMPTY;
    }
    
    @Override
    protected int getHeight() {
        return 166;
    }
    
    @Override
    protected void setupConfig() {
        int offX = 19;
        int offY = 17;
        final IItemHandler cells = this.getUpgradeable().getInventoryByName("cells");
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 2; ++x) {
                this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.STORAGE_CELLS, cells, x + y * 2, offX + x * 18, offY + y * 18, this.getInventoryPlayer()));
            }
        }
        offX = 122;
        offY = 17;
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 2; ++x) {
                this.func_75146_a(new SlotOutput(cells, 6 + x + y * 2, offX + x * 18, offY + y * 18, SlotRestrictedInput.PlacableItemType.STORAGE_CELLS.IIcon));
            }
        }
        final IItemHandler upgrades = this.getUpgradeable().getInventoryByName("upgrades");
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 0, 187, 8, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 1, 187, 26, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 2, 187, 44, this.getInventoryPlayer()).setNotDraggable());
    }
    
    @Override
    protected boolean supportCapacity() {
        return false;
    }
    
    @Override
    public int availableUpgrades() {
        return 3;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.setOperationMode((OperationMode)this.getUpgradeable().getConfigManager().getSetting(Settings.OPERATION_MODE));
            this.setFullMode((FullnessMode)this.getUpgradeable().getConfigManager().getSetting(Settings.FULLNESS_MODE));
            this.setRedStoneMode((RedstoneMode)this.getUpgradeable().getConfigManager().getSetting(Settings.REDSTONE_CONTROLLED));
        }
        this.standardDetectAndSendChanges();
    }
    
    public FullnessMode getFullMode() {
        return this.fMode;
    }
    
    private void setFullMode(final FullnessMode fMode) {
        this.fMode = fMode;
    }
    
    public OperationMode getOperationMode() {
        return this.opMode;
    }
    
    private void setOperationMode(final OperationMode opMode) {
        this.opMode = opMode;
    }
}
