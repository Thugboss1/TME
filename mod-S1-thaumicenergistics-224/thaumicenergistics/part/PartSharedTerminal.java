// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.part;

import appeng.api.parts.IPartCollisionHelper;
import appeng.me.GridAccessException;
import appeng.api.networking.IGridHost;
import thaumicenergistics.integration.appeng.grid.GridUtil;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import net.minecraft.nbt.NBTTagCompound;
import thaumicenergistics.integration.appeng.util.ThEConfigManager;
import thaumicenergistics.item.ItemPartBase;
import appeng.api.util.IConfigManager;
import appeng.api.storage.ITerminalHost;

public abstract class PartSharedTerminal extends PartBase implements ITerminalHost
{
    private IConfigManager cm;
    
    public PartSharedTerminal(final ItemPartBase item) {
        super(item);
        this.cm = (IConfigManager)new ThEConfigManager();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.getConfigManager().readFromNBT(nbt);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        this.getConfigManager().writeToNBT(nbt);
    }
    
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        try {
            return (IMEMonitor<T>)GridUtil.getStorageGrid((IGridHost)this).getInventory((IStorageChannel)channel);
        }
        catch (final GridAccessException ex) {
            return null;
        }
    }
    
    @Override
    public double getIdlePowerUsage() {
        return 0.5;
    }
    
    @Override
    public final void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 16.0);
        bch.addBox(4.0, 4.0, 13.0, 12.0, 12.0, 14.0);
    }
    
    public IConfigManager getConfigManager() {
        return this.cm;
    }
}
