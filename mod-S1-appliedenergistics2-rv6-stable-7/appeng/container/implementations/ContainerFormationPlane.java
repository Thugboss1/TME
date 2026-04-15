// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.config.Upgrades;
import appeng.api.config.Settings;
import appeng.api.config.FuzzyMode;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotRestrictedInput;
import appeng.container.slot.IOptionalSlotHost;
import appeng.container.slot.OptionalSlotFakeTypeOnly;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotFakeTypeOnly;
import appeng.api.implementations.IUpgradeableHost;
import appeng.parts.automation.PartFormationPlane;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.api.config.YesNo;

public class ContainerFormationPlane extends ContainerUpgradeable
{
    @GuiSync(6)
    public YesNo placeMode;
    
    public ContainerFormationPlane(final InventoryPlayer ip, final PartFormationPlane te) {
        super(ip, te);
    }
    
    @Override
    protected int getHeight() {
        return 251;
    }
    
    @Override
    protected void setupConfig() {
        final int xo = 8;
        final int yo = 29;
        final IItemHandler config = this.getUpgradeable().getInventoryByName("config");
        for (int y = 0; y < 7; ++y) {
            for (int x = 0; x < 9; ++x) {
                if (y < 2) {
                    this.func_75146_a(new SlotFakeTypeOnly(config, y * 9 + x, 8 + x * 18, 29 + y * 18));
                }
                else {
                    this.func_75146_a(new OptionalSlotFakeTypeOnly(config, this, y * 9 + x, 8, 29, x, y, y - 2));
                }
            }
        }
        final IItemHandler upgrades = this.getUpgradeable().getInventoryByName("upgrades");
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 0, 187, 8, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 1, 187, 26, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 2, 187, 44, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 3, 187, 62, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 4, 187, 80, this.getInventoryPlayer()).setNotDraggable());
    }
    
    @Override
    protected boolean supportCapacity() {
        return true;
    }
    
    @Override
    public int availableUpgrades() {
        return 5;
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.setFuzzyMode((FuzzyMode)this.getUpgradeable().getConfigManager().getSetting(Settings.FUZZY_MODE));
            this.setPlaceMode((YesNo)this.getUpgradeable().getConfigManager().getSetting(Settings.PLACE_BLOCK));
        }
        this.standardDetectAndSendChanges();
    }
    
    @Override
    public boolean isSlotEnabled(final int idx) {
        final int upgrades = this.getUpgradeable().getInstalledUpgrades(Upgrades.CAPACITY);
        return upgrades > idx;
    }
    
    public YesNo getPlaceMode() {
        return this.placeMode;
    }
    
    private void setPlaceMode(final YesNo placeMode) {
        this.placeMode = placeMode;
    }
}
