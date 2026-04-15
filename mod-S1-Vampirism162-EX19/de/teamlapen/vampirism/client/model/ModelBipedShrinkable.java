// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;

@SideOnly(Side.CLIENT)
public class ModelBipedShrinkable extends ModelBiped
{
    private float size;
    
    public ModelBipedShrinkable() {
        this.size = 1.0f;
    }
    
    public ModelBipedShrinkable(final float modelSize, final float p_i1149_2_, final int textureWidthIn, final int textureHeightIn) {
        super(modelSize, p_i1149_2_, textureWidthIn, textureHeightIn);
        this.size = 1.0f;
    }
    
    public void func_78088_a(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.func_78087_a(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        final float f6 = 2.0f - this.size;
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(1.5f / (1.5f + (1.0f - this.size) * 0.5f), 1.5f / (1.5f + (1.0f - this.size) * 0.5f), 1.5f / (1.5f + (1.0f - this.size) * 0.5f));
        GlStateManager.func_179109_b(0.0f, 16.0f * p_78088_7_ * (-this.size * (this.size - 1.0f) - this.size + 1.0f), 0.0f);
        this.field_78116_c.func_78785_a(p_78088_7_);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(1.0f / f6, 1.0f / f6, 1.0f / f6);
        GlStateManager.func_179109_b(0.0f, 24.0f * p_78088_7_ * (1.0f - this.size), 0.0f);
        this.field_78115_e.func_78785_a(p_78088_7_);
        this.field_178723_h.func_78785_a(p_78088_7_);
        this.field_178724_i.func_78785_a(p_78088_7_);
        this.field_178721_j.func_78785_a(p_78088_7_);
        this.field_178722_k.func_78785_a(p_78088_7_);
        this.field_178720_f.func_78785_a(p_78088_7_);
        GlStateManager.func_179121_F();
    }
    
    public void setSize(float f) {
        if (f > 1.0f) {
            this.size = 1.0f;
        }
        else if (f < 0.0f) {
            f = 0.0f;
        }
        else {
            this.size = f;
        }
    }
}
