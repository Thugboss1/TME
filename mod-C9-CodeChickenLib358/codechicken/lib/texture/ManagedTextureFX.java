// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.texture;

public class ManagedTextureFX extends TextureFX
{
    public boolean changed;
    
    public ManagedTextureFX(final int size, final String name) {
        super(size, name);
        this.imageData = new int[size * size];
    }
    
    @Override
    public void setup() {
    }
    
    public void setData(final int[] data) {
        System.arraycopy(data, 0, this.imageData, 0, this.imageData.length);
        this.changed = true;
    }
    
    @Override
    public boolean changed() {
        final boolean r = this.changed;
        this.changed = false;
        return r;
    }
}
