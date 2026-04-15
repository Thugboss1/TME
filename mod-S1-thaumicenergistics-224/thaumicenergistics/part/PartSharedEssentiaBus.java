// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import appeng.api.util.AECableType;
import appeng.api.util.IConfigManager;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.AEApi;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import appeng.api.config.Upgrades;
import net.minecraft.item.ItemStack;
import appeng.api.parts.PartItemStack;
import thaumicenergistics.item.ItemPartBase;
import thaumicenergistics.util.inventory.ThEUpgradeInventory;
import thaumicenergistics.util.EssentiaFilter;
import appeng.api.implementations.IUpgradeableHost;
import appeng.api.networking.ticking.IGridTickable;

public abstract class PartSharedEssentiaBus extends PartBase implements IGridTickable, IUpgradeableHost
{
    public EssentiaFilter config;
    public ThEUpgradeInventory upgrades;
    
    public PartSharedEssentiaBus(final ItemPartBase item) {
        this(item, 9, 4);
    }
    
    public PartSharedEssentiaBus(final ItemPartBase item, final int configSlots, final int upgradeSlots) {
        super(item);
        this.config = new EssentiaFilter(configSlots) {
            @Override
            protected void onContentsChanged() {
                super.onContentsChanged();
                PartSharedEssentiaBus.this.host.markForSave();
            }
        };
        this.upgrades = new ThEUpgradeInventory("", upgradeSlots, 1, this.getItemStack(PartItemStack.NETWORK)) {
            @Override
            public void func_70296_d() {
                super.func_70296_d();
                PartSharedEssentiaBus.this.host.markForSave();
            }
        };
    }
    
    protected int calculateAmountToSend() {
        switch (this.getInstalledUpgrades(Upgrades.SPEED)) {
            case 4: {
                return 128;
            }
            case 3: {
                return 64;
            }
            case 2: {
                return 16;
            }
            case 1: {
                return 4;
            }
            default: {
                return 1;
            }
        }
    }
    
    @Override
    public double getIdlePowerUsage() {
        return 1.0;
    }
    
    public TileEntity getConnectedTE() {
        final TileEntity self = this.host.getTile();
        final World w = self.func_145831_w();
        final BlockPos pos = self.func_174877_v().func_177972_a(this.side.getFacing());
        if (w.func_72863_F().func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) != null) {
            return w.func_175625_s(pos);
        }
        return null;
    }
    
    protected IEssentiaStorageChannel getChannel() {
        return (IEssentiaStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class);
    }
    
    public EssentiaFilter getConfig() {
        return this.config;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        if (tag.func_74764_b("config")) {
            this.config.deserializeNBT(tag.func_74775_l("config"));
        }
        if (tag.func_74764_b("upgrades")) {
            this.upgrades.deserializeNBT(tag.func_150295_c("upgrades", 10));
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74782_a("config", (NBTBase)this.config.serializeNBT());
        tag.func_74782_a("upgrades", (NBTBase)this.upgrades.serializeNBT());
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades upgrade) {
        return this.upgrades.getUpgrades(upgrade);
    }
    
    @Override
    public TileEntity getTile() {
        return this.hostTile;
    }
    
    @Override
    public IItemHandler getInventoryByName(final String s) {
        if (s.equalsIgnoreCase("upgrades")) {
            return (IItemHandler)new InvWrapper((IInventory)this.upgrades);
        }
        return null;
    }
    
    public IConfigManager getConfigManager() {
        return null;
    }
    
    @Override
    public float getCableConnectionLength(final AECableType aeCableType) {
        return 5.0f;
    }
}
