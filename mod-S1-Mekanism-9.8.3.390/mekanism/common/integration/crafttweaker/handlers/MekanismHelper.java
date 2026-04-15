// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import stanhebben.zenscript.annotations.ZenMethod;
import mekanism.common.integration.crafttweaker.gas.GasBracketHandler;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.MekanismHelper")
@ZenRegister
public class MekanismHelper
{
    @ZenMethod
    public static IGasStack getGas(final String name) {
        return GasBracketHandler.getGas(name);
    }
}
