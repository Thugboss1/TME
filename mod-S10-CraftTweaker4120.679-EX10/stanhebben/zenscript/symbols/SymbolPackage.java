// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import stanhebben.zenscript.dump.IDumpable;
import java.util.List;
import stanhebben.zenscript.expression.partial.PartialPackage;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.util.Arrays;
import stanhebben.zenscript.util.StringUtil;
import stanhebben.zenscript.IZenErrorLogger;
import java.util.Map;
import java.util.HashMap;

public class SymbolPackage implements IZenSymbol
{
    private final HashMap<String, IZenSymbol> members;
    private final String name;
    
    public SymbolPackage(final String name) {
        this.name = name;
        this.members = new HashMap<String, IZenSymbol>();
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<String, IZenSymbol> getPackages() {
        return this.members;
    }
    
    public IZenSymbol get(final String name) {
        return this.members.get(name);
    }
    
    public void put(final String name, final IZenSymbol symbol, final IZenErrorLogger errors) {
        final String[] parts = StringUtil.split(name, '.');
        final String[] pkgParts = Arrays.copyOf(parts, parts.length - 1);
        SymbolPackage pkgCurrent = this;
        String pkgName = null;
        for (final String part : pkgParts) {
            if (pkgName == null) {
                pkgName = part;
            }
            else {
                pkgName = pkgName + '.' + part;
            }
            if (pkgCurrent.members.containsKey(part)) {
                final IZenSymbol member = pkgCurrent.members.get(part);
                if (!(member instanceof SymbolPackage)) {
                    errors.error(null, part + " is not a package");
                    return;
                }
                pkgCurrent = (SymbolPackage)member;
            }
            else {
                final SymbolPackage child = new SymbolPackage(pkgName);
                pkgCurrent.members.put(part, child);
                pkgCurrent = child;
            }
        }
        if (pkgCurrent.members.containsKey(parts[parts.length - 1])) {
            errors.error(null, parts[parts.length - 1] + " is already defined in that package");
        }
        else {
            pkgCurrent.members.put(parts[parts.length - 1], symbol);
        }
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new PartialPackage(position, this);
    }
    
    @Override
    public String toString() {
        return "SymbolPackage: " + this.name;
    }
    
    @Override
    public List<? extends IDumpable> asDumpedObject() {
        final List<IDumpable> list = new ArrayList<IDumpable>();
        for (final Map.Entry<String, IZenSymbol> entry : this.members.entrySet()) {
            list.addAll(entry.getValue().asDumpedObject());
        }
        return list;
    }
}
