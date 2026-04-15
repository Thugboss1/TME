// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.api.storage.data.IItemList;
import java.util.Iterator;
import appeng.api.storage.IMEInventory;
import net.minecraft.item.ItemStack;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.iterators.NullIterator;
import appeng.util.helpers.ItemHandlerUtil;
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
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.config.StorageFilter;
import appeng.container.guisync.GuiSync;
import appeng.api.config.AccessRestriction;
import appeng.parts.misc.PartStorageBus;

public class ContainerStorageBus extends ContainerUpgradeable
{
    private final PartStorageBus storageBus;
    @GuiSync(3)
    public AccessRestriction rwMode;
    @GuiSync(4)
    public StorageFilter storageFilter;
    
    public ContainerStorageBus(final InventoryPlayer ip, final PartStorageBus te) {
        super(ip, te);
        this.rwMode = AccessRestriction.READ_WRITE;
        this.storageFilter = StorageFilter.EXTRACTABLE_ONLY;
        this.storageBus = te;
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
            this.setReadWriteMode((AccessRestriction)this.getUpgradeable().getConfigManager().getSetting(Settings.ACCESS));
            this.setStorageFilter((StorageFilter)this.getUpgradeable().getConfigManager().getSetting(Settings.STORAGE_FILTER));
        }
        this.standardDetectAndSendChanges();
    }
    
    @Override
    public boolean isSlotEnabled(final int idx) {
        final int upgrades = this.getUpgradeable().getInstalledUpgrades(Upgrades.CAPACITY);
        return upgrades > idx;
    }
    
    public void clear() {
        ItemHandlerUtil.clear(this.getUpgradeable().getInventoryByName("config"));
        this.func_75142_b();
    }
    
    public void partition() {
        final IItemHandler inv = this.getUpgradeable().getInventoryByName("config");
        final IMEInventory<IAEItemStack> cellInv = this.storageBus.getInternalHandler();
        Iterator<IAEItemStack> i = new NullIterator<IAEItemStack>();
        if (cellInv != null) {
            final IItemList<IAEItemStack> list = cellInv.getAvailableItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList());
            i = list.iterator();
        }
        for (int x = 0; x < inv.getSlots(); ++x) {
            if (i.hasNext() && this.isSlotEnabled(x / 9 - 2)) {
                final ItemStack g = i.next().asItemStackRepresentation();
                ItemHandlerUtil.setStackInSlot(inv, x, g);
            }
            else {
                ItemHandlerUtil.setStackInSlot(inv, x, ItemStack.field_190927_a);
            }
        }
        this.func_75142_b();
    }
    
    public AccessRestriction getReadWriteMode() {
        return this.rwMode;
    }
    
    private void setReadWriteMode(final AccessRestriction rwMode) {
        this.rwMode = rwMode;
    }
    
    public StorageFilter getStorageFilter() {
        return this.storageFilter;
    }
    
    private void setStorageFilter(final StorageFilter storageFilter) {
        this.storageFilter = storageFilter;
    }
}
