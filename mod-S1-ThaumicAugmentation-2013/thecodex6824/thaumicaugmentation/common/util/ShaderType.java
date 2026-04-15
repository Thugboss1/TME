// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

public enum ShaderType
{
    RIFT(0), 
    FRACTURE(1), 
    MIRROR(2);
    
    private int index;
    
    private ShaderType(final int i) {
        this.index = i;
    }
    
    public int getIndex() {
        return this.index;
    }
}
