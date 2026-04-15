// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import java.util.Map;

public class UnlistedMapProperty extends UnlistedPropertyBase<Map>
{
    private IMapStringGenerator generator;
    
    public UnlistedMapProperty(final String name) {
        super(name);
        this.generator = null;
    }
    
    public UnlistedMapProperty setStringGenerator(final IMapStringGenerator generator) {
        if (generator == null) {
            this.generator = generator;
        }
        return this;
    }
    
    public Class<Map> getType() {
        return Map.class;
    }
    
    public String valueToString(final Map value) {
        if (value == null) {
            return "null";
        }
        return (this.generator != null) ? this.generator.makeString(value) : value.toString();
    }
    
    public interface IMapStringGenerator
    {
        String makeString(final Map p0);
    }
}
