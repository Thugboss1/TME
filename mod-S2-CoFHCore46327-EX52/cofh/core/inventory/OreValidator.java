// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.inventory;

import java.util.Iterator;
import gnu.trove.set.hash.THashSet;
import java.util.Set;

public class OreValidator
{
    public Set<String> orePrefix;
    public Set<String> oreExact;
    public Set<String> oreBlacklist;
    
    public OreValidator() {
        this.orePrefix = (Set<String>)new THashSet();
        this.oreExact = (Set<String>)new THashSet();
        this.oreBlacklist = (Set<String>)new THashSet();
    }
    
    public boolean validate(final String oreName) {
        if (this.oreExact.contains(oreName)) {
            return true;
        }
        if (this.oreBlacklist.contains(oreName)) {
            return false;
        }
        for (final String prefix : this.orePrefix) {
            if (oreName.startsWith(prefix) && oreName.length() > prefix.length() && Character.isUpperCase(oreName.codePointAt(prefix.length()))) {
                return true;
            }
        }
        return false;
    }
    
    public boolean addPrefix(final String oreName) {
        return this.orePrefix.add(oreName);
    }
    
    public boolean addExact(final String oreName) {
        return this.oreExact.add(oreName);
    }
    
    public boolean addBlacklist(final String oreName) {
        return this.oreBlacklist.add(oreName);
    }
}
