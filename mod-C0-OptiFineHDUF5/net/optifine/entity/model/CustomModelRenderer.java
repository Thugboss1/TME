// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.entity.model.anim.ModelUpdater;

public class CustomModelRenderer
{
    private String modelPart;
    private boolean attach;
    private brs modelRenderer;
    private ModelUpdater modelUpdater;
    
    public CustomModelRenderer(final String modelPart, final boolean attach, final brs modelRenderer, final ModelUpdater modelUpdater) {
        this.modelPart = modelPart;
        this.attach = attach;
        this.modelRenderer = modelRenderer;
        this.modelUpdater = modelUpdater;
    }
    
    public brs getModelRenderer() {
        return this.modelRenderer;
    }
    
    public String getModelPart() {
        return this.modelPart;
    }
    
    public boolean isAttach() {
        return this.attach;
    }
    
    public ModelUpdater getModelUpdater() {
        return this.modelUpdater;
    }
}
