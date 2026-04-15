// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import java.util.Iterator;
import crafttweaker.IAction;
import java.util.LinkedList;

public class BaseMultiModification extends BaseAction
{
    protected final LinkedList<IAction> actions;
    
    protected BaseMultiModification(final String name) {
        super(name);
        this.actions = new LinkedList<IAction>();
    }
    
    public void apply() {
        for (final IAction action : this.actions) {
            action.apply();
        }
    }
    
    @Override
    public String describe() {
        return String.format("Applying %d actions for %s Recipe change", this.actions.size(), this.name);
    }
}
