// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.computercraft;

import dan200.computercraft.api.peripheral.IPeripheralProvider;
import dan200.computercraft.api.ComputerCraftAPI;
import com.zuxelus.energycontrol.crossmod.CrossModBase;

public class CrossComputerCraft extends CrossModBase
{
    public CrossComputerCraft() {
        ComputerCraftAPI.registerPeripheralProvider((IPeripheralProvider)new PeripheralProvider());
    }
}
