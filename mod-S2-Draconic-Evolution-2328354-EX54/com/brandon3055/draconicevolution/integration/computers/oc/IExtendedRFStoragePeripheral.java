// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.computers.oc;

import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.Network;
import li.cil.oc.api.network.Visibility;
import com.brandon3055.draconicevolution.api.IExtendedRFStorage;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.api.network.ManagedPeripheral;
import li.cil.oc.api.prefab.AbstractManagedEnvironment;

public class IExtendedRFStoragePeripheral extends AbstractManagedEnvironment implements ManagedPeripheral, NamedBlock
{
    private IExtendedRFStorage peripheral;
    private final String NAME = "extended_rf_storage";
    
    public IExtendedRFStoragePeripheral(final IExtendedRFStorage peripheral) {
        this.peripheral = peripheral;
        this.setNode(Network.newNode((Environment)this, Visibility.Network).withComponent("extended_rf_storage", Visibility.Network).create());
    }
    
    public String[] methods() {
        return new String[] { "getEnergyStored", "getMaxEnergyStored" };
    }
    
    public Object[] invoke(final String method, final Context context, final Arguments args) throws Exception {
        if (method.equals("getEnergyStored")) {
            return new Object[] { this.peripheral.getExtendedStorage() };
        }
        if (method.equals("getMaxEnergyStored")) {
            return new Object[] { this.peripheral.getExtendedCapacity() };
        }
        return new Object[0];
    }
    
    public String preferredName() {
        return "extended_rf_storage";
    }
    
    public int priority() {
        return 5;
    }
}
