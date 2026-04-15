// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import appeng.api.config.Upgrades;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotRestrictedInput;
import appeng.fluids.util.IAEFluidTank;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.fluids.parts.PartFluidFormationPlane;

public class ContainerFluidFormationPlane extends ContainerFluidConfigurable
{
    private final PartFluidFormationPlane plane;
    
    public ContainerFluidFormationPlane(final InventoryPlayer ip, final PartFluidFormationPlane te) {
        super(ip, te);
        this.plane = te;
    }
    
    @Override
    protected int getHeight() {
        return 251;
    }
    
    @Override
    public IAEFluidTank getFluidConfigInventory() {
        return this.plane.getConfig();
    }
    
    @Override
    protected void setupConfig() {
        final IItemHandler upgrades = this.getUpgradeable().getInventoryByName("upgrades");
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 0, 187, 8, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 1, 187, 26, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 2, 187, 44, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 3, 187, 62, this.getInventoryPlayer()).setNotDraggable());
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, upgrades, 4, 187, 80, this.getInventoryPlayer()).setNotDraggable());
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        this.checkToolbox();
        this.standardDetectAndSendChanges();
    }
    
    @Override
    protected boolean isValidForConfig(final int slot, final IAEFluidStack fs) {
        if (this.supportCapacity()) {
            final int upgrades = this.getUpgradeable().getInstalledUpgrades(Upgrades.CAPACITY);
            final int y = slot / 9;
            if (y >= upgrades + 2) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isSlotEnabled(final int idx) {
        final int upgrades = this.getUpgradeable().getInstalledUpgrades(Upgrades.CAPACITY);
        return upgrades > idx;
    }
    
    @Override
    protected boolean supportCapacity() {
        return true;
    }
    
    @Override
    public int availableUpgrades() {
        return 5;
    }
}
