// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

public class PlayerItemRenderer
{
    private int attachTo;
    private brs modelRenderer;
    
    public PlayerItemRenderer(final int attachTo, final brs modelRenderer) {
        this.attachTo = 0;
        this.modelRenderer = null;
        this.attachTo = attachTo;
        this.modelRenderer = modelRenderer;
    }
    
    public brs getModelRenderer() {
        return this.modelRenderer;
    }
    
    public void render(final bpx modelBiped, final float scale) {
        final brs attachModel = PlayerItemModel.getAttachModel(modelBiped, this.attachTo);
        if (attachModel != null) {
            attachModel.c(scale);
        }
        this.modelRenderer.a(scale);
    }
}
