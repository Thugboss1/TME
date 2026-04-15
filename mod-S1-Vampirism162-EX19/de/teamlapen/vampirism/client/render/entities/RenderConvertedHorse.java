// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import de.teamlapen.vampirism.client.render.LayerVampireEntity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderHorse;

public class RenderConvertedHorse extends RenderHorse
{
    private final ResourceLocation overlay;
    
    public RenderConvertedHorse(final RenderManager renderManager) {
        super(renderManager);
        this.overlay = new ResourceLocation("vampirism", "textures/entity/vanilla/horse_overlay.png");
        this.func_177094_a((LayerRenderer)new LayerVampireEntity((RenderLivingBase)this, this.overlay, false));
    }
}
