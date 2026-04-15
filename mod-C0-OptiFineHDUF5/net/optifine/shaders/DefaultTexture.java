// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

public class DefaultTexture extends cdf
{
    public DefaultTexture() {
        this.a(null);
    }
    
    public void a(final cep resourcemanager) {
        final int[] aint = ShadersTex.createAIntImage(1, -1);
        ShadersTex.setupTexture(this.getMultiTexID(), aint, 1, 1, false, false);
    }
}
