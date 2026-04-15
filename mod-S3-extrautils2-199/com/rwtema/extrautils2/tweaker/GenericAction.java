// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;

public class GenericAction implements IAction
{
    final Runnable runnable;
    final String description;
    
    public GenericAction(final Runnable runnable, final String description) {
        this.runnable = runnable;
        this.description = description;
    }
    
    public static void run(final Runnable runnable, final String description) {
        CraftTweakerAPI.apply((IAction)new GenericAction(runnable, description));
    }
    
    public void apply() {
        this.runnable.run();
    }
    
    public String describe() {
        return this.description;
    }
}
