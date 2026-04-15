// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.mtlib.utils;

import crafttweaker.IAction;

public abstract class BaseAction implements IAction
{
    protected final String name;
    protected boolean success;
    
    protected BaseAction(final String name) {
        this.success = false;
        this.name = name;
    }
    
    protected String getRecipeInfo() {
        return "Unknown item";
    }
    
    public String describe() {
        return String.format("Altering %s Recipe(s) for %s", this.name, this.getRecipeInfo());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof BaseAction)) {
            return false;
        }
        final BaseAction u = (BaseAction)obj;
        return this.name.equals(u.name);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
