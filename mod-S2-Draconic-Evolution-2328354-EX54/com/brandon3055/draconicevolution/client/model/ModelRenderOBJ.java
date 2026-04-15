// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import com.brandon3055.brandonscore.utils.ModelUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.function.Function;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelRenderer;

public class ModelRenderOBJ extends ModelRenderer
{
    private ResourceLocation customModel;
    public ResourceLocation texture;
    private int displayList;
    private boolean compiled;
    private IBakedModel objModel;
    public float scale;
    
    public ModelRenderOBJ(final ModelBase baseModel, final ResourceLocation customModel, final ResourceLocation texture) {
        super(baseModel);
        this.compiled = false;
        this.scale = 0.0f;
        this.customModel = customModel;
        try {
            this.objModel = OBJLoader.INSTANCE.loadModel(customModel).bake((IModelState)TransformUtils.DEFAULT_TOOL, DefaultVertexFormats.field_176599_b, (Function)TextureUtils.bakedTextureGetter);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.texture = texture;
    }
    
    public void func_78785_a(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            if (!this.compiled) {
                this.compileDisplayList(scale);
            }
            GlStateManager.func_179109_b(this.field_82906_o, this.field_82908_p, this.field_82907_q);
            if (this.field_78795_f == 0.0f && this.field_78796_g == 0.0f && this.field_78808_h == 0.0f) {
                if (this.field_78800_c == 0.0f && this.field_78797_d == 0.0f && this.field_78798_e == 0.0f) {
                    GlStateManager.func_179148_o(this.displayList);
                }
                else {
                    GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                    GlStateManager.func_179148_o(this.displayList);
                    GlStateManager.func_179109_b(-this.field_78800_c * scale, -this.field_78797_d * scale, -this.field_78798_e * scale);
                }
            }
            else {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                if (this.field_78808_h != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78808_h * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.field_78796_g != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78796_g * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.field_78795_f != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78795_f * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
                GlStateManager.func_179148_o(this.displayList);
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179109_b(-this.field_82906_o, -this.field_82908_p, -this.field_82907_q);
        }
    }
    
    private void compileDisplayList(float scale) {
        if (this.scale == 0.0f) {
            this.scale = scale;
        }
        if (this.objModel == null) {
            this.compiled = true;
            LogHelper.bigError("Armor Model Display List could not be compiled!!! Armor model is broken!", new Object[0]);
            return;
        }
        scale = this.scale;
        GlStateManager.func_187423_f(this.displayList = GLAllocation.func_74526_a(1), 4864);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(scale, scale, scale);
        GlStateManager.func_179114_b(180.0f, -1.0f, 0.0f, 1.0f);
        GlStateManager.func_179144_i(Minecraft.func_71410_x().func_147117_R().func_110552_b());
        ModelUtils.renderQuads(this.objModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
        GlStateManager.func_179121_F();
        GlStateManager.func_187415_K();
        this.compiled = true;
    }
    
    public void func_78791_b(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            if (!this.compiled) {
                this.compileDisplayList(scale);
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
            if (this.field_78796_g != 0.0f) {
                GlStateManager.func_179114_b(this.field_78796_g * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (this.field_78795_f != 0.0f) {
                GlStateManager.func_179114_b(this.field_78795_f * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
            if (this.field_78808_h != 0.0f) {
                GlStateManager.func_179114_b(this.field_78808_h * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            GlStateManager.func_179148_o(this.displayList);
            GlStateManager.func_179121_F();
        }
    }
    
    public void func_78794_c(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            if (this.field_78795_f == 0.0f && this.field_78796_g == 0.0f && this.field_78808_h == 0.0f) {
                if (this.field_78800_c != 0.0f || this.field_78797_d != 0.0f || this.field_78798_e != 0.0f) {
                    GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                }
            }
            else {
                GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                if (this.field_78808_h != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78808_h * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.field_78796_g != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78796_g * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.field_78795_f != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78795_f * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
    }
}
