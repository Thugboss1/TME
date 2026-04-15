// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods.base;

import java.util.List;
import com.blamejared.mtlib.utils.BaseAction;

public class RemoveAll<T> extends BaseAction
{
    private List<T> list;
    
    public RemoveAll(final String name, final List<T> list) {
        super(name);
        this.list = list;
    }
    
    public void apply() {
        this.list.clear();
    }
    
    protected String getRecipeInfo() {
        return String.format("Removing all recipes for %s", this.name);
    }
}
