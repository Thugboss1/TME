// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.resource;

public enum ResourceType
{
    ITEM("items"), 
    Block("blocks"), 
    GUI("gui"), 
    FX("fx"), 
    ENTITY("entities");
    
    private final String name;
    
    private ResourceType(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}
