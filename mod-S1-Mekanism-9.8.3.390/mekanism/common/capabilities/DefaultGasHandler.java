// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import javax.annotation.Nonnull;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import net.minecraft.util.EnumFacing;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.gas.IGasHandler;

public class DefaultGasHandler implements IGasHandler
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IGasHandler.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultGasHandler::new);
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return IGasHandler.NONE;
    }
}
