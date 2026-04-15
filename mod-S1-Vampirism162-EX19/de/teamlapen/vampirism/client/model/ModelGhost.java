// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelGhost extends ModelBase
{
    private ModelRenderer head;
    private ModelRenderer body;
    private ModelRenderer rightarm;
    private ModelRenderer leftarm;
    private ModelRenderer rightleg;
    private ModelRenderer leftleg;
    
    public ModelGhost() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.head = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-3.0f, -7.0f, -3.0f, 6, 6, 6);
        this.head.func_78793_a(0.0f, 0.0f, 0.0f);
        this.head.func_78787_b(64, 64);
        this.head.field_78809_i = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
        (this.body = new ModelRenderer((ModelBase)this, 16, 16)).func_78789_a(-2.0f, 0.0f, -2.0f, 4, 12, 4);
        this.body.func_78793_a(0.0f, 0.0f, 0.0f);
        this.body.func_78787_b(64, 64);
        this.body.field_78809_i = true;
        this.setRotation(this.body, 0.0f, 45.0f, 0.0f);
        (this.rightarm = new ModelRenderer((ModelBase)this, 40, 16)).func_78789_a(-2.0f, -2.0f, -2.0f, 2, 12, 3);
        this.rightarm.func_78793_a(-4.0f, 2.0f, 0.0f);
        this.rightarm.func_78787_b(64, 64);
        this.rightarm.field_78809_i = true;
        this.setRotation(this.rightarm, 0.0f, 0.0f, 0.0f);
        (this.leftarm = new ModelRenderer((ModelBase)this, 40, 16)).func_78789_a(-1.0f, -2.0f, -2.0f, 2, 12, 3);
        this.leftarm.func_78793_a(5.0f, 2.0f, 1.0f);
        this.leftarm.func_78787_b(64, 64);
        this.leftarm.field_78809_i = true;
        this.setRotation(this.leftarm, 0.0f, 0.0f, 0.0f);
        (this.rightleg = new ModelRenderer((ModelBase)this, 0, 16)).func_78789_a(-1.0f, 0.0f, -1.0f, 2, 11, 2);
        this.rightleg.func_78793_a(-2.0f, 13.0f, 0.0f);
        this.rightleg.func_78787_b(64, 64);
        this.rightleg.field_78809_i = true;
        this.setRotation(this.rightleg, 0.0f, 0.0f, 0.0f);
        (this.leftleg = new ModelRenderer((ModelBase)this, 0, 16)).func_78789_a(-1.0f, 0.0f, -1.0f, 2, 11, 2);
        this.leftleg.func_78793_a(2.0f, 13.0f, 0.0f);
        this.leftleg.func_78787_b(64, 64);
        this.leftleg.field_78809_i = true;
        this.setRotation(this.leftleg, 0.0f, 0.0f, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.head.func_78785_a(f5);
        this.body.func_78785_a(f5);
        this.rightarm.func_78785_a(f5);
        this.leftarm.func_78785_a(f5);
        this.rightleg.func_78785_a(f5);
        this.leftleg.func_78785_a(f5);
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.head.field_78796_g = f3 / 57.295776f;
        this.head.field_78795_f = f4 / 57.295776f;
        final float f6 = MathHelper.func_76126_a(this.field_78095_p * 3.1415927f);
        final float f7 = MathHelper.func_76126_a((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * 3.1415927f);
        this.rightarm.field_78808_h = 0.0f;
        this.leftarm.field_78808_h = 0.0f;
        this.rightarm.field_78796_g = -(0.1f - f6 * 0.6f);
        this.leftarm.field_78796_g = 0.1f - f6 * 0.6f;
        this.rightarm.field_78795_f = -1.5707964f;
        this.leftarm.field_78795_f = -1.5707964f;
        final ModelRenderer rightarm = this.rightarm;
        rightarm.field_78795_f -= f6 * 1.2f - f7 * 0.4f;
        final ModelRenderer leftarm = this.leftarm;
        leftarm.field_78795_f -= f6 * 1.2f - f7 * 0.4f;
        final ModelRenderer rightarm2 = this.rightarm;
        rightarm2.field_78808_h += MathHelper.func_76134_b(f2 * 0.09f) * 0.05f + 0.05f;
        final ModelRenderer leftarm2 = this.leftarm;
        leftarm2.field_78808_h -= MathHelper.func_76134_b(f2 * 0.09f) * 0.05f + 0.05f;
        final ModelRenderer rightarm3 = this.rightarm;
        rightarm3.field_78795_f += MathHelper.func_76126_a(f2 * 0.067f) * 0.05f;
        final ModelRenderer leftarm3 = this.leftarm;
        leftarm3.field_78795_f -= MathHelper.func_76126_a(f2 * 0.067f) * 0.05f;
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
