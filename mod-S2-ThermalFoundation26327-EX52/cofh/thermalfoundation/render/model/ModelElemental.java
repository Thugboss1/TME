// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.render.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelElemental extends ModelBase
{
    public static final ModelElemental INSTANCE;
    final ModelRenderer[] elementalRods;
    final ModelRenderer elementalHead;
    
    public ModelElemental() {
        this.elementalRods = new ModelRenderer[12];
        for (int i = 0; i < this.elementalRods.length; ++i) {
            (this.elementalRods[i] = new ModelRenderer((ModelBase)this, 0, 16)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 8, 2);
        }
        (this.elementalHead = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-4.0f, -4.0f, -4.0f, 8, 8, 8);
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        this.elementalHead.func_78785_a(scale);
        for (final ModelRenderer elementalRod : this.elementalRods) {
            elementalRod.func_78785_a(scale);
        }
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        float f = ageInTicks * 3.1415927f * -0.1f;
        for (int i = 0; i < 4; ++i) {
            this.elementalRods[i].field_78797_d = -2.0f + MathHelper.func_76134_b((i * 2 + ageInTicks) * 0.25f);
            this.elementalRods[i].field_78800_c = MathHelper.func_76134_b(f) * 9.0f;
            this.elementalRods[i].field_78798_e = MathHelper.func_76126_a(f) * 9.0f;
            ++f;
        }
        f = 0.7853982f + ageInTicks * 3.1415927f * 0.03f;
        for (int i = 4; i < 8; ++i) {
            this.elementalRods[i].field_78797_d = 2.0f + MathHelper.func_76134_b((i * 2 + ageInTicks) * 0.25f);
            this.elementalRods[i].field_78800_c = MathHelper.func_76134_b(f) * 7.0f;
            this.elementalRods[i].field_78798_e = MathHelper.func_76126_a(f) * 7.0f;
            ++f;
        }
        f = 0.47123894f + ageInTicks * 3.1415927f * -0.05f;
        for (int i = 8; i < 12; ++i) {
            this.elementalRods[i].field_78797_d = 11.0f + MathHelper.func_76134_b((i * 1.5f + ageInTicks) * 0.5f);
            this.elementalRods[i].field_78800_c = MathHelper.func_76134_b(f) * 5.0f;
            this.elementalRods[i].field_78798_e = MathHelper.func_76126_a(f) * 5.0f;
            ++f;
        }
        this.elementalHead.field_78796_g = netHeadYaw / 57.295776f;
        this.elementalHead.field_78795_f = headPitch / 57.295776f;
    }
    
    static {
        INSTANCE = new ModelElemental();
    }
}
