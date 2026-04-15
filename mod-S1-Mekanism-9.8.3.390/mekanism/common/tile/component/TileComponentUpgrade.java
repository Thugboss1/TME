// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.component;

import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import mekanism.common.Mekanism;
import mekanism.common.base.IUpgradeItem;
import net.minecraft.item.ItemStack;
import java.util.EnumSet;
import java.util.EnumMap;
import java.util.Set;
import mekanism.common.Upgrade;
import java.util.Map;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.base.ITileComponent;

public class TileComponentUpgrade implements ITileComponent
{
    public static int UPGRADE_TICKS_REQUIRED;
    public int upgradeTicks;
    public TileEntityContainerBlock tileEntity;
    private Map<Upgrade, Integer> upgrades;
    private Set<Upgrade> supported;
    private int upgradeSlot;
    
    public TileComponentUpgrade(final TileEntityContainerBlock tile, final int slot) {
        this.upgrades = new EnumMap<Upgrade, Integer>(Upgrade.class);
        this.supported = EnumSet.noneOf(Upgrade.class);
        this.tileEntity = tile;
        this.upgradeSlot = slot;
        this.setSupported(Upgrade.SPEED);
        this.setSupported(Upgrade.ENERGY);
        tile.components.add(this);
    }
    
    public void readFrom(final TileComponentUpgrade upgrade) {
        this.upgrades = upgrade.upgrades;
        this.supported = upgrade.supported;
        this.upgradeSlot = upgrade.upgradeSlot;
        this.upgradeTicks = upgrade.upgradeTicks;
    }
    
    @Override
    public void tick() {
        if (!this.tileEntity.func_145831_w().field_72995_K) {
            if (!((ItemStack)this.tileEntity.inventory.get(this.upgradeSlot)).func_190926_b() && ((ItemStack)this.tileEntity.inventory.get(this.upgradeSlot)).func_77973_b() instanceof IUpgradeItem) {
                final Upgrade type = ((IUpgradeItem)((ItemStack)this.tileEntity.inventory.get(this.upgradeSlot)).func_77973_b()).getUpgradeType((ItemStack)this.tileEntity.inventory.get(this.upgradeSlot));
                if (this.supports(type) && this.getUpgrades(type) < type.getMax()) {
                    if (this.upgradeTicks < TileComponentUpgrade.UPGRADE_TICKS_REQUIRED) {
                        ++this.upgradeTicks;
                    }
                    else if (this.upgradeTicks == TileComponentUpgrade.UPGRADE_TICKS_REQUIRED) {
                        this.upgradeTicks = 0;
                        this.addUpgrade(type);
                        ((ItemStack)this.tileEntity.inventory.get(this.upgradeSlot)).func_190918_g(1);
                        Mekanism.packetHandler.sendUpdatePacket(this.tileEntity);
                        this.tileEntity.func_70296_d();
                    }
                }
                else {
                    this.upgradeTicks = 0;
                }
            }
            else {
                this.upgradeTicks = 0;
            }
        }
    }
    
    public int getUpgradeSlot() {
        return this.upgradeSlot;
    }
    
    public void setUpgradeSlot(final int i) {
        this.upgradeSlot = i;
    }
    
    public int getScaledUpgradeProgress(final int i) {
        return this.upgradeTicks * i / TileComponentUpgrade.UPGRADE_TICKS_REQUIRED;
    }
    
    public int getUpgrades(final Upgrade upgrade) {
        if (this.upgrades.get(upgrade) == null) {
            return 0;
        }
        return this.upgrades.get(upgrade);
    }
    
    public void addUpgrade(final Upgrade upgrade) {
        this.upgrades.put(upgrade, Math.min(upgrade.getMax(), this.getUpgrades(upgrade) + 1));
        this.tileEntity.recalculateUpgradables(upgrade);
    }
    
    public void removeUpgrade(final Upgrade upgrade) {
        this.upgrades.put(upgrade, Math.max(0, this.getUpgrades(upgrade) - 1));
        if (this.upgrades.get(upgrade) == 0) {
            this.upgrades.remove(upgrade);
        }
        this.tileEntity.recalculateUpgradables(upgrade);
    }
    
    public void setSupported(final Upgrade upgrade) {
        this.setSupported(upgrade, true);
    }
    
    public void setSupported(final Upgrade upgrade, final boolean isSupported) {
        if (isSupported) {
            this.supported.add(upgrade);
        }
        else {
            this.supported.remove(upgrade);
        }
    }
    
    public boolean supports(final Upgrade upgrade) {
        return this.supported.contains(upgrade);
    }
    
    public Set<Upgrade> getInstalledTypes() {
        return this.upgrades.keySet();
    }
    
    public Set<Upgrade> getSupportedTypes() {
        return this.supported;
    }
    
    public void clearSupportedTypes() {
        this.supported.clear();
    }
    
    @Override
    public void read(final ByteBuf dataStream) {
        this.upgrades.clear();
        for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
            this.upgrades.put(Upgrade.values()[dataStream.readInt()], dataStream.readInt());
        }
        this.upgradeTicks = dataStream.readInt();
        for (final Upgrade upgrade : this.getSupportedTypes()) {
            this.tileEntity.recalculateUpgradables(upgrade);
        }
    }
    
    @Override
    public void write(final TileNetworkList data) {
        data.add((Object)this.upgrades.size());
        for (final Map.Entry<Upgrade, Integer> entry : this.upgrades.entrySet()) {
            data.add((Object)entry.getKey().ordinal());
            data.add((Object)entry.getValue());
        }
        data.add((Object)this.upgradeTicks);
    }
    
    @Override
    public void read(final NBTTagCompound nbtTags) {
        this.upgrades = Upgrade.buildMap(nbtTags);
        for (final Upgrade upgrade : this.getSupportedTypes()) {
            this.tileEntity.recalculateUpgradables(upgrade);
        }
    }
    
    @Override
    public void write(final NBTTagCompound nbtTags) {
        Upgrade.saveMap(this.upgrades, nbtTags);
    }
    
    @Override
    public void invalidate() {
    }
    
    static {
        TileComponentUpgrade.UPGRADE_TICKS_REQUIRED = 40;
    }
}
