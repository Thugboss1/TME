// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import com.brandon3055.brandonscore.client.gui.effects.GuiEffect;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffectRenderer;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiEffectRenderer extends MGuiElementBase
{
    private final GuiEffectRenderer effectRenderer;
    private String particleTexture;
    
    public MGuiEffectRenderer(final IModularGui modularGui) {
        super(modularGui);
        this.effectRenderer = new GuiEffectRenderer();
        this.particleTexture = null;
    }
    
    public MGuiEffectRenderer setParticleTexture(final String particleTexture) {
        this.particleTexture = particleTexture;
        return this;
    }
    
    @Override
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.particleTexture != null) {
            ResourceHelperBC.bindTexture(ResourceHelperBC.getResourceRAW(this.particleTexture));
        }
        this.effectRenderer.renderEffects(partialTicks);
        super.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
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
}
