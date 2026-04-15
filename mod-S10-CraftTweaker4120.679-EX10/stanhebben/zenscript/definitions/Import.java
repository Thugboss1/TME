// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions;

import java.util.List;
import stanhebben.zenscript.util.ZenPosition;

public class Import
{
    private final ZenPosition position;
    private final List<String> name;
    private final String rename;
    
    public Import(final ZenPosition position, final List<String> name, final String rename) {
        this.position = position;
        this.name = name;
        this.rename = rename;
    }
    
    public ZenPosition getPosition() {
        return this.position;
    }
    
    public List<String> getName() {
        return this.name;
    }
    
    public String getRename() {
        return (this.rename == null) ? this.name.get(this.name.size() - 1) : this.rename;
    }
}
