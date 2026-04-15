// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile.tiledata;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStorage;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import net.minecraft.item.Item;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeCreative;
import com.jaquadro.minecraft.storagedrawers.core.ModItems;
import com.jaquadro.minecraft.storagedrawers.item.ItemUpgrade;
import javax.annotation.Nonnull;
import net.minecraft.util.math.MathHelper;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeRedstone;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStatus;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;

public class UpgradeData extends TileDataShim
{
    private final ItemStack[] upgrades;
    private int storageMultiplier;
    private EnumUpgradeStatus statusType;
    private EnumUpgradeRedstone redstoneType;
    private boolean hasOneStack;
    private boolean hasVoid;
    private boolean hasUnlimited;
    private boolean hasVending;
    private boolean hasConversion;
    private IDrawerAttributesModifiable attrs;
    
    public UpgradeData(final int slotCount) {
        this.upgrades = new ItemStack[slotCount];
        for (int i = 0; i < this.upgrades.length; ++i) {
            this.upgrades[i] = ItemStack.field_190927_a;
        }
        this.syncStorageMultiplier();
    }
    
    public void setDrawerAttributes(final IDrawerAttributesModifiable attrs) {
        this.attrs = attrs;
        this.syncUpgrades();
    }
    
    public int getSlotCount() {
        return this.upgrades.length;
    }
    
    @Nonnull
    public ItemStack getUpgrade(int slot) {
        slot = MathHelper.func_76125_a(slot, 0, this.upgrades.length - 1);
        return this.upgrades[slot];
    }
    
    public boolean addUpgrade(@Nonnull final ItemStack upgrade) {
        final int slot = this.getNextUpgradeSlot();
        if (slot == -1) {
            return false;
        }
        this.setUpgrade(slot, upgrade);
        return true;
    }
    
    public boolean setUpgrade(int slot, @Nonnull ItemStack upgrade) {
        slot = MathHelper.func_76125_a(slot, 0, this.upgrades.length - 1);
        if (!upgrade.func_190926_b()) {
            upgrade = upgrade.func_77946_l();
            upgrade.func_190920_e(1);
        }
        final ItemStack prevUpgrade = this.upgrades[slot];
        if (!prevUpgrade.func_190926_b() && !this.canRemoveUpgrade(slot)) {
            return false;
        }
        this.upgrades[slot] = ItemStack.field_190927_a;
        this.syncStorageMultiplier();
        if (!upgrade.func_190926_b() && !this.canAddUpgrade(upgrade)) {
            this.upgrades[slot] = prevUpgrade;
            this.syncStorageMultiplier();
            return false;
        }
        this.upgrades[slot] = upgrade;
        this.syncUpgrades();
        this.onUpgradeChanged(prevUpgrade, upgrade);
        return true;
    }
    
    public boolean canAddUpgrade(@Nonnull final ItemStack upgrade) {
        if (upgrade.func_190926_b()) {
            return false;
        }
        if (!(upgrade.func_77973_b() instanceof ItemUpgrade)) {
            return false;
        }
        final ItemUpgrade candidate = (ItemUpgrade)upgrade.func_77973_b();
        if (candidate.getAllowMultiple()) {
            return true;
        }
        for (final ItemStack stack : this.upgrades) {
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemUpgrade) {
                    final ItemUpgrade reference = (ItemUpgrade)stack.func_77973_b();
                    if (candidate == reference) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean canRemoveUpgrade(int slot) {
        slot = MathHelper.func_76125_a(slot, 0, this.upgrades.length - 1);
        return !this.upgrades[slot].func_190926_b();
    }
    
    public int getStorageMultiplier() {
        return this.storageMultiplier;
    }
    
    public EnumUpgradeStatus getStatusType() {
        return this.statusType;
    }
    
    public EnumUpgradeRedstone getRedstoneType() {
        return this.redstoneType;
    }
    
    public boolean hasOneStackUpgrade() {
        return this.hasOneStack;
    }
    
    public boolean hasUnlimitedUpgrade() {
        return this.hasUnlimited;
    }
    
    public boolean hasVendingUpgrade() {
        return this.hasVending;
    }
    
    public boolean hasConversionUpgrade() {
        return this.hasConversion;
    }
    
    private int getNextUpgradeSlot() {
        for (int i = 0; i < this.upgrades.length; ++i) {
            if (this.upgrades[i].func_190926_b()) {
                return i;
            }
        }
        return -1;
    }
    
    private void syncUpgrades() {
        if (this.attrs == null) {
            return;
        }
        this.syncStorageMultiplier();
        this.syncStatusLevel();
        this.syncRedstoneLevel();
        this.hasOneStack = false;
        this.hasVoid = false;
        this.hasUnlimited = false;
        this.hasVending = false;
        this.hasConversion = false;
        for (final ItemStack stack : this.upgrades) {
            final Item item = stack.func_77973_b();
            if (item == ModItems.upgradeOneStack) {
                this.hasOneStack = true;
            }
            else if (item == ModItems.upgradeVoid) {
                this.hasVoid = true;
            }
            else if (item == ModItems.upgradeConversion) {
                this.hasConversion = true;
            }
            else if (item == ModItems.upgradeCreative) {
                final EnumUpgradeCreative type = EnumUpgradeCreative.byMetadata(stack.func_77960_j());
                if (type == EnumUpgradeCreative.STORAGE) {
                    this.hasUnlimited = true;
                }
                else if (type == EnumUpgradeCreative.VENDING) {
                    this.hasVending = true;
                }
            }
        }
        this.attrs.setIsVoid(this.hasVoid);
        this.attrs.setIsDictConvertible(this.hasConversion);
        this.attrs.setIsUnlimitedStorage(this.hasUnlimited);
        this.attrs.setIsUnlimitedVending(this.hasVending);
    }
    
    private void syncStorageMultiplier() {
        final ConfigManager config = StorageDrawers.config;
        this.storageMultiplier = 0;
        for (final ItemStack stack : this.upgrades) {
            if (stack.func_77973_b() == ModItems.upgradeStorage) {
                final int level = EnumUpgradeStorage.byMetadata(stack.func_77960_j()).getLevel();
                this.storageMultiplier += config.getStorageUpgradeMultiplier(level);
            }
        }
        if (this.storageMultiplier == 0) {
            this.storageMultiplier = config.getStorageUpgradeMultiplier(1);
        }
    }
    
    private void syncStatusLevel() {
        this.statusType = null;
        for (final ItemStack stack : this.upgrades) {
            if (stack.func_77973_b() == ModItems.upgradeStatus) {
                this.statusType = EnumUpgradeStatus.byMetadata(stack.func_77960_j());
                break;
            }
        }
    }
    
    private void syncRedstoneLevel() {
        this.redstoneType = null;
        for (final ItemStack stack : this.upgrades) {
            if (stack.func_77973_b() == ModItems.upgradeRedstone) {
                this.redstoneType = EnumUpgradeRedstone.byMetadata(stack.func_77960_j());
                break;
            }
        }
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        for (int i = 0; i < this.upgrades.length; ++i) {
            this.upgrades[i] = ItemStack.field_190927_a;
        }
        if (!tag.func_74764_b("Upgrades")) {
            return;
        }
        final NBTTagList tagList = tag.func_150295_c("Upgrades", 10);
        for (int j = 0; j < tagList.func_74745_c(); ++j) {
            final NBTTagCompound upgradeTag = tagList.func_150305_b(j);
            final int slot = upgradeTag.func_74771_c("Slot");
            this.upgrades[slot] = new ItemStack(upgradeTag);
        }
        this.syncUpgrades();
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        final NBTTagList tagList = new NBTTagList();
        for (int i = 0; i < this.upgrades.length; ++i) {
            if (!this.upgrades[i].func_190926_b()) {
                final NBTTagCompound upgradeTag = this.upgrades[i].func_77955_b(new NBTTagCompound());
                upgradeTag.func_74774_a("Slot", (byte)i);
                tagList.func_74742_a((NBTBase)upgradeTag);
            }
        }
        tag.func_74782_a("Upgrades", (NBTBase)tagList);
        return tag;
    }
    
    protected void onUpgradeChanged(final ItemStack oldUpgrade, final ItemStack newUpgrade) {
    }
}
