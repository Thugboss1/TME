// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import net.minecraft.item.Item;
import appeng.util.Platform;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import appeng.api.implementations.items.IUpgradeModule;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import appeng.api.config.Upgrades;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;

public abstract class UpgradeInventory extends AppEngInternalInventory implements IAEAppEngInventory
{
    private final IAEAppEngInventory parent;
    private boolean cached;
    private int fuzzyUpgrades;
    private int speedUpgrades;
    private int redstoneUpgrades;
    private int capacityUpgrades;
    private int inverterUpgrades;
    private int craftingUpgrades;
    
    public UpgradeInventory(final IAEAppEngInventory parent, final int s) {
        super(null, s, 1);
        this.cached = false;
        this.fuzzyUpgrades = 0;
        this.speedUpgrades = 0;
        this.redstoneUpgrades = 0;
        this.capacityUpgrades = 0;
        this.inverterUpgrades = 0;
        this.craftingUpgrades = 0;
        this.setTileEntity(this);
        this.parent = parent;
        this.setFilter(new UpgradeInvFilter());
    }
    
    @Override
    protected boolean eventsEnabled() {
        return true;
    }
    
    public int getInstalledUpgrades(final Upgrades u) {
        if (!this.cached) {
            this.updateUpgradeInfo();
        }
        switch (u) {
            case CAPACITY: {
                return this.capacityUpgrades;
            }
            case FUZZY: {
                return this.fuzzyUpgrades;
            }
            case REDSTONE: {
                return this.redstoneUpgrades;
            }
            case SPEED: {
                return this.speedUpgrades;
            }
            case INVERTER: {
                return this.inverterUpgrades;
            }
            case CRAFTING: {
                return this.craftingUpgrades;
            }
            default: {
                return 0;
            }
        }
    }
    
    public abstract int getMaxInstalled(final Upgrades p0);
    
    private void updateUpgradeInfo() {
        this.cached = true;
        final int n = 0;
        this.craftingUpgrades = n;
        this.fuzzyUpgrades = n;
        this.speedUpgrades = n;
        this.redstoneUpgrades = n;
        this.capacityUpgrades = n;
        this.inverterUpgrades = n;
        for (final ItemStack is : this) {
            if (is != null && is.func_77973_b() != Items.field_190931_a) {
                if (!(is.func_77973_b() instanceof IUpgradeModule)) {
                    continue;
                }
                final Upgrades myUpgrade = ((IUpgradeModule)is.func_77973_b()).getType(is);
                switch (myUpgrade) {
                    case CAPACITY: {
                        ++this.capacityUpgrades;
                        continue;
                    }
                    case FUZZY: {
                        ++this.fuzzyUpgrades;
                        continue;
                    }
                    case REDSTONE: {
                        ++this.redstoneUpgrades;
                        continue;
                    }
                    case SPEED: {
                        ++this.speedUpgrades;
                        continue;
                    }
                    case INVERTER: {
                        ++this.inverterUpgrades;
                        continue;
                    }
                    case CRAFTING: {
                        ++this.craftingUpgrades;
                        continue;
                    }
                }
            }
        }
        this.capacityUpgrades = Math.min(this.capacityUpgrades, this.getMaxInstalled(Upgrades.CAPACITY));
        this.fuzzyUpgrades = Math.min(this.fuzzyUpgrades, this.getMaxInstalled(Upgrades.FUZZY));
        this.redstoneUpgrades = Math.min(this.redstoneUpgrades, this.getMaxInstalled(Upgrades.REDSTONE));
        this.speedUpgrades = Math.min(this.speedUpgrades, this.getMaxInstalled(Upgrades.SPEED));
        this.inverterUpgrades = Math.min(this.inverterUpgrades, this.getMaxInstalled(Upgrades.INVERTER));
        this.craftingUpgrades = Math.min(this.craftingUpgrades, this.getMaxInstalled(Upgrades.CRAFTING));
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound target) {
        super.readFromNBT(target);
        this.updateUpgradeInfo();
    }
    
    @Override
    public void saveChanges() {
        if (this.parent != null) {
            this.parent.saveChanges();
        }
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        this.cached = false;
        if (this.parent != null && Platform.isServer()) {
            this.parent.onChangeInventory(inv, slot, mc, removedStack, newStack);
        }
    }
    
    private class UpgradeInvFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return true;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack itemstack) {
            if (itemstack.func_190926_b()) {
                return false;
            }
            final Item it = itemstack.func_77973_b();
            if (it instanceof IUpgradeModule) {
                final Upgrades u = ((IUpgradeModule)it).getType(itemstack);
                if (u != null) {
                    return UpgradeInventory.this.getInstalledUpgrades(u) < UpgradeInventory.this.getMaxInstalled(u);
                }
            }
            return false;
        }
    }
}
