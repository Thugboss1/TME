// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.hooks;

import com.zuxelus.hooklib.minecraft.PrimaryClassTransformer;
import com.zuxelus.hooklib.minecraft.HookLoader;

public class ECHookLoader extends HookLoader
{
    @Override
    public String[] getASMTransformerClass() {
        return new String[] { PrimaryClassTransformer.class.getName() };
    }
    
    public void registerHooks() {
        HookLoader.registerHookContainer("com.zuxelus.energycontrol.hooks.DraconicEvolutionHooks");
        HookLoader.registerHookContainer("com.zuxelus.energycontrol.hooks.GalacticraftHooks");
        HookLoader.registerHookContainer("com.zuxelus.energycontrol.hooks.HBMHooks");
        HookLoader.registerHookContainer("com.zuxelus.energycontrol.hooks.IC2Hooks");
        HookLoader.registerHookContainer("com.zuxelus.energycontrol.hooks.IC2ClassicHooks");
        HookLoader.registerHookContainer("com.zuxelus.energycontrol.hooks.MekanismHooks");
    }
}
