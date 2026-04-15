// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.computers.oc;

import com.brandon3055.draconicevolution.integration.computers.ArgHelper;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.Network;
import li.cil.oc.api.network.Visibility;
import com.brandon3055.draconicevolution.integration.computers.IDEPeripheral;
import li.cil.oc.api.driver.NamedBlock;
import li.cil.oc.api.network.ManagedPeripheral;
import li.cil.oc.api.prefab.AbstractManagedEnvironment;

public class DEManagedPeripheral extends AbstractManagedEnvironment implements ManagedPeripheral, NamedBlock
{
    private IDEPeripheral peripheral;
    
    public DEManagedPeripheral(final IDEPeripheral peripheral) {
        this.peripheral = peripheral;
        this.setNode(Network.newNode((Environment)this, Visibility.Network).withComponent(peripheral.getPeripheralName(), Visibility.Network).create());
    }
    
    public String[] methods() {
        return this.peripheral.getMethodNames();
    }
    
    public Object[] invoke(final String method, final Context context, final Arguments args) throws Exception {
        return this.peripheral.callMethod(method, new ArgHelper(args.toArray()));
    }
    
    public String preferredName() {
        return this.peripheral.getPeripheralName();
    }
    
    public int priority() {
        return 10;
    }
}
