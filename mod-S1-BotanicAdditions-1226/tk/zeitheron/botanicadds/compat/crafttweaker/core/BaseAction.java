// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.compat.crafttweaker.core;

import java.util.Objects;
import crafttweaker.IAction;

public abstract class BaseAction implements IAction
{
    protected final String name;
    protected final Runnable apply;
    
    protected BaseAction(final String name, final Runnable apply) {
        this.name = name;
        this.apply = apply;
    }
    
    protected String getRecipeInfo() {
        return "Unnamed";
    }
    
    public String describe() {
        return String.format("Altering %s Recipe(s) for %s", this.name, this.getRecipeInfo());
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj != null && obj instanceof BaseAction && Objects.equals(((BaseAction)obj).name, this.name);
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    public void apply() {
        this.apply.run();
    }
}
