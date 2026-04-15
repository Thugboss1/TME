// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections.client;

import net.minecraft.entity.Entity;
import net.minecraftforge.client.model.pipeline.VertexLighterFlat;

public class AnimationModelBaseClearCacheInject
{
    private VertexLighterFlat lighter;
    
    public void render(final Entity entity, final float limbSwing, final float limbSwingSpeed, final float timeAlive, final float yawHead, final float rotationPitch, final float scale) {
        this.render_foamfix_old(entity, limbSwing, limbSwingSpeed, timeAlive, yawHead, rotationPitch, scale);
        this.lighter.resetBlockInfo();
    }
    
    public void render_foamfix_old(final Entity entity, final float limbSwing, final float limbSwingSpeed, final float timeAlive, final float yawHead, final float rotationPitch, final float scale) {
    }
}
