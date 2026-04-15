// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime;

import java.util.Iterator;
import java.util.StringJoiner;
import crafttweaker.CraftTweakerAPI;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ScriptLoader
{
    private String mainName;
    private final Set<String> names;
    private final Set<String> delayUntil;
    private LoaderStage loaderStage;
    
    public ScriptLoader(final String... nameAndAliases) {
        this.names = new HashSet<String>();
        this.delayUntil = new HashSet<String>();
        this.loaderStage = LoaderStage.NOT_LOADED;
        this.addAliases(nameAndAliases);
    }
    
    public void delayUntil(final String... name) {
        this.delayUntil.addAll(Arrays.asList(name));
    }
    
    public boolean isDelayed() {
        return !this.delayUntil.isEmpty();
    }
    
    public ScriptLoader removeDelay(final String... name) {
        this.delayUntil.removeAll(Arrays.asList(name));
        return this;
    }
    
    public Set<String> getNames() {
        return this.names;
    }
    
    public String getMainName() {
        if (this.mainName == null) {
            this.mainName = this.names.iterator().next();
        }
        return this.mainName;
    }
    
    public void setMainName(final String mainName) {
        if (!this.canExecute(mainName)) {
            this.addAliases(mainName);
        }
        this.mainName = mainName;
    }
    
    public boolean isLoaded() {
        return this.loaderStage != LoaderStage.NOT_LOADED;
    }
    
    public LoaderStage getLoaderStage() {
        return this.loaderStage;
    }
    
    public void setLoaderStage(final LoaderStage loaderStage) {
        this.loaderStage = loaderStage;
    }
    
    public void addAliases(final String... names) {
        if (this.isLoaded()) {
            CraftTweakerAPI.logInfo("Trying to add loader aliases [" + String.join(" | ", (CharSequence[])names) + "] to already loaded ScriptLoader " + this.toString());
        }
        for (final String name : names) {
            this.names.add(name.trim().toLowerCase());
        }
        if (this.names.isEmpty()) {
            throw new IllegalArgumentException("Loader is empty after all aliases have been added");
        }
    }
    
    public boolean canExecute(final String... loaderNames) {
        for (final String loaderName : loaderNames) {
            if (this.names.contains(loaderName.trim().toLowerCase())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        final StringJoiner joiner = new StringJoiner(" | ", "[", "]");
        final String mainName = this.getMainName();
        joiner.add(mainName);
        for (final String name : this.names) {
            if (!mainName.equals(name)) {
                joiner.add(name);
            }
        }
        return joiner.toString();
    }
    
    public enum LoaderStage
    {
        NOT_LOADED, 
        LOADING, 
        LOADED_SUCCESSFUL, 
        ERROR, 
        INVALIDATED, 
        UNKNOWN;
    }
}
