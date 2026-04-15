// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.computers.cc;

import dan200.computercraft.api.lua.LuaException;
import com.brandon3055.draconicevolution.integration.computers.ArgHelper;
import dan200.computercraft.api.lua.ILuaContext;
import dan200.computercraft.api.peripheral.IComputerAccess;
import com.brandon3055.draconicevolution.integration.computers.IDEPeripheral;
import dan200.computercraft.api.peripheral.IPeripheral;

public class CCAdapter implements IPeripheral
{
    private IDEPeripheral peripheral;
    
    public CCAdapter(final IDEPeripheral peripheral) {
        this.peripheral = peripheral;
    }
    
    public String getType() {
        return this.peripheral.getPeripheralName();
    }
    
    public String[] getMethodNames() {
        return this.peripheral.getMethodNames();
    }
    
    public Object[] callMethod(final IComputerAccess computer, final ILuaContext context, final int method, final Object[] arguments) throws LuaException, InterruptedException {
        try {
            return this.peripheral.callMethod(this.peripheral.getMethodNames()[method], new ArgHelper(arguments));
        }
        catch (final Exception e) {
            throw new LuaException(e.getMessage());
        }
    }
    
    public void attach(final IComputerAccess iComputerAccess) {
    }
    
    public void detach(final IComputerAccess iComputerAccess) {
    }
    
    public boolean equals(final IPeripheral iPeripheral) {
        return false;
    }
}
