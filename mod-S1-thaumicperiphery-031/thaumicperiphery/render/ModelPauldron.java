// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;

@SideOnly(Side.CLIENT)
public class ModelPauldron extends ModelBiped
{
    public ModelPauldron() {
        this(0.0f);
    }
    
    public ModelPauldron(final float modelSize) {
        super(modelSize);
        final ModelRenderer bipedShoulderPlate = new ModelRenderer((ModelBase)this, 0, 0);
        bipedShoulderPlate.func_78790_a(-4.5f, -3.5f, -2.5f, 6, 3, 5, modelSize);
        bipedShoulderPlate.field_78808_h = -0.5235988f;
        final ModelRenderer platePart1 = new ModelRenderer((ModelBase)this, 22, 0);
        platePart1.func_78790_a(0.0f, -5.0f, -3.5f, 1, 3, 7, modelSize);
        bipedShoulderPlate.func_78792_a(platePart1);
        this.field_178723_h.func_78792_a(bipedShoulderPlate);
    }
    
    public void func_178719_a(final boolean visible) {
        super.func_178719_a(visible);
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        GlStateManager.func_179094_E();
        if (this.field_78091_s) {
            final float f = 2.0f;
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179109_b(0.0f, 24.0f * scale, 0.0f);
            this.field_78115_e.func_78785_a(scale);
            this.field_178723_h.func_78785_a(scale);
        }
        else {
            if (entityIn.func_70093_af()) {
                GlStateManager.func_179109_b(0.0f, 3.2f, 0.0f);
            }
            this.field_78115_e.func_78785_a(scale);
            this.field_178723_h.func_78785_a(scale);
        }
        GlStateManager.func_179121_F();
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
    }
}
