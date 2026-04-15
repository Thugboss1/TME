// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.power;

import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjPassiveProvider;
import buildcraft.api.mj.IMjRedstoneReceiver;
import buildcraft.api.mj.IMjReadable;
import buildcraft.api.mj.IMjConnector;
import buildcraft.api.mj.IMjReceiver;
import ic2.api.energy.tile.IEnergySink;
import net.minecraftforge.energy.IEnergyStorage;

@Optional.InterfaceList({ @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2"), @Optional.Interface(iface = "buildcraft.api.mj.IMjReceiver", modid = "buildcraftlib"), @Optional.Interface(iface = "buildcraft.api.mj.IMjConnector", modid = "buildcraftlib"), @Optional.Interface(iface = "buildcraft.api.mj.IMjReadable", modid = "buildcraftlib"), @Optional.Interface(iface = "buildcraft.api.mj.IMjRedstoneReceiver", modid = "buildcraftlib"), @Optional.Interface(iface = "buildcraft.api.mj.IMjPassiveProvider", modid = "buildcraftlib") })
public interface IPoweredMachine extends IEnergyStorage, IEnergySink, IMjReceiver, IMjConnector, IMjReadable, IMjRedstoneReceiver, IMjPassiveProvider
{
    PowerInfo getPowerInfo();
    
    PowerInterface getInterface();
    
    boolean canReceive();
}
