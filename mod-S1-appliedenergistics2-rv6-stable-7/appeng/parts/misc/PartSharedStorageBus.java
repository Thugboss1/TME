// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import appeng.api.util.AECableType;
import appeng.api.parts.IPartCollisionHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.IConfigManager;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.storage.ICellInventory;
import java.util.Collections;
import appeng.api.storage.IMEInventoryHandler;
import java.util.List;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import net.minecraft.item.ItemStack;
import appeng.helpers.IPriorityHost;
import appeng.api.storage.ICellContainer;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.automation.PartUpgradeable;

public abstract class PartSharedStorageBus extends PartUpgradeable implements IGridTickable, ICellContainer, IPriorityHost
{
    private boolean wasActive;
    private int priority;
    
    public PartSharedStorageBus(final ItemStack is) {
        super(is);
        this.wasActive = false;
        this.priority = 0;
    }
    
    protected void updateStatus() {
        final boolean currentActive = this.getProxy().isActive();
        if (this.wasActive != currentActive) {
            this.wasActive = currentActive;
            try {
                this.getProxy().getGrid().postEvent(new MENetworkCellArrayUpdate());
                this.getHost().markForUpdate();
            }
            catch (final GridAccessException ex) {}
        }
    }
    
    @MENetworkEventSubscribe
    public void updateChannels(final MENetworkChannelsChanged changedChannels) {
        this.updateStatus();
    }
    
    public IStorageChannel getStorageChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    protected abstract void resetCache();
    
    protected abstract void resetCache(final boolean p0);
    
    @Override
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel channel) {
        return (List<IMEInventoryHandler>)Collections.emptyList();
    }
    
    @Override
    public void blinkCell(final int slot) {
    }
    
    @Override
    public void saveChanges(final ICellInventory<?> cellInventory) {
    }
    
    @Override
    public int getPriority() {
        return this.priority;
    }
    
    @Override
    public void setPriority(final int newValue) {
        this.priority = newValue;
        this.getHost().markForSave();
        this.resetCache(true);
    }
    
    @MENetworkEventSubscribe
    @Override
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.updateStatus();
    }
    
    @Override
    public void upgradesChanged() {
        super.upgradesChanged();
        this.resetCache(true);
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
        this.resetCache(true);
        this.getHost().markForSave();
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (pos.func_177972_a(this.getSide().getFacing()).equals((Object)neighbor)) {
            this.resetCache(false);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.priority = data.func_74762_e("priority");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74768_a("priority", this.priority);
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(3.0, 3.0, 15.0, 13.0, 13.0, 16.0);
        bch.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 15.0);
        bch.addBox(5.0, 5.0, 12.0, 11.0, 11.0, 14.0);
    }
    
    @Override
    protected int getUpgradeSlots() {
        return 5;
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 4.0f;
    }
}
