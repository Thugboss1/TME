// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.effects;

import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class GuiEffectRenderer
{
    private List<GuiEffect> effects;
    
    public GuiEffectRenderer() {
        this.effects = new ArrayList<GuiEffect>();
    }
    
    public void updateEffects() {
        final Iterator<GuiEffect> i = this.effects.iterator();
        while (i.hasNext()) {
            final GuiEffect effect = i.next();
            if (effect.isAlive()) {
                effect.onUpdate();
            }
            else {
                i.remove();
            }
        }
    }
    
    public void renderEffects(final float partialTick) {
        for (final GuiEffect effect : this.effects) {
            if (effect.isTransparent()) {
                GlStateManager.func_179147_l();
                GlStateManager.func_179092_a(516, 0.0f);
            }
            GlStateManager.func_179140_f();
            effect.renderParticle(partialTick);
            if (effect.isTransparent()) {
                GlStateManager.func_179092_a(516, 0.1f);
            }
        }
    }
    
    public void addEffect(final GuiEffect effect) {
        this.effects.add(effect);
    }
    
    public void clearEffects() {
        this.effects.clear();
    }
    
    public List<GuiEffect> getActiveEffects() {
        return this.effects;
    }
}
