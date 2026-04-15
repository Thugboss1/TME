// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import com.brandon3055.brandonscore.client.gui.effects.GuiEffect;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffectRenderer;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class MGuiEffectRenderer extends MGuiElementBase<MGuiEffectRenderer>
{
    public static final ResourceLocation VANILLA_PARTICLE_TEXTURES;
    private final GuiEffectRenderer effectRenderer;
    private ResourceLocation particleTexture;
    
    public MGuiEffectRenderer() {
        this.effectRenderer = new GuiEffectRenderer();
        this.particleTexture = null;
    }
    
    public MGuiEffectRenderer setParticleTexture(final ResourceLocation particleTexture) {
        this.particleTexture = particleTexture;
        return this;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        if (this.particleTexture != null) {
            ResourceHelperBC.bindTexture(this.particleTexture);
        }
        this.effectRenderer.renderEffects(partialTicks);
    }
    
    @Override
    public boolean onUpdate() {
        this.effectRenderer.updateEffects();
        return super.onUpdate();
    }
    
    public MGuiEffectRenderer addEffect(final GuiEffect effect) {
        effect.zLevel = this.getRenderZLevel();
        this.effectRenderer.addEffect(effect);
        return this;
    }
    
    public void clearEffects() {
        this.effectRenderer.clearEffects();
    }
    
    @Override
    public MGuiEffectRenderer translate(final int xAmount, final int yAmount) {
        this.effectRenderer.getActiveEffects().forEach(guiEffect -> guiEffect.moveEntity(xAmount, yAmount));
        return super.translate(xAmount, yAmount);
    }
    
    static {
        VANILLA_PARTICLE_TEXTURES = new ResourceLocation("textures/particle/particles.png");
    }
}
