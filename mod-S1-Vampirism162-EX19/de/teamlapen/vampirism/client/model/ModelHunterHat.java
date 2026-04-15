// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;

@SideOnly(Side.CLIENT)
public class ModelHunterHat extends ModelBiped
{
    public static final ModelHunterHat hat0;
    public static final ModelHunterHat hat1;
    private ModelRenderer hatTop;
    private ModelRenderer hatRim;
    
    public ModelHunterHat(final int type) {
        super(0.0f, 0.0f, 64, 64);
        if (type == 0) {
            (this.hatTop = new ModelRenderer((ModelBase)this, 0, 31)).func_78789_a(-4.0f, -14.0f, -4.0f, 8, 5, 8);
            this.hatTop.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
            this.hatTop.func_78787_b(128, 64);
            this.hatTop.field_78809_i = true;
            (this.hatRim = new ModelRenderer((ModelBase)this, 0, 35)).func_78789_a(-6.0f, -9.0f, -6.0f, 12, 1, 12);
            this.hatRim.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
            this.hatRim.func_78787_b(128, 64);
            this.hatRim.field_78809_i = true;
        }
        else if (type == 1) {
            (this.hatTop = new ModelRenderer((ModelBase)this, 0, 31)).func_78789_a(-4.0f, -12.0f, -4.0f, 8, 3, 8);
            this.hatTop.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
            this.hatTop.func_78787_b(128, 64);
            this.hatTop.field_78809_i = true;
            (this.hatRim = new ModelRenderer((ModelBase)this, 0, 31)).func_78789_a(-8.0f, -9.0f, -8.0f, 16, 1, 16);
            this.hatRim.func_78793_a(super.field_78116_c.field_78800_c, super.field_78116_c.field_78797_d, super.field_78116_c.field_78798_e);
            this.hatRim.func_78787_b(128, 64);
            this.hatRim.field_78809_i = true;
        }
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        super.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        this.hatTop.func_78785_a(scale);
        this.hatRim.func_78785_a(scale);
    }
    
    public void func_78087_a(final float f1, final float f2, final float f3, final float f4, final float f5, final float f6, final Entity e) {
        super.func_78087_a(f1, f2, f3, f4, f5, f6, e);
        this.hatRim.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatRim.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatRim.field_78808_h = super.field_78116_c.field_78808_h;
        this.hatTop.field_78795_f = super.field_78116_c.field_78795_f;
        this.hatTop.field_78796_g = super.field_78116_c.field_78796_g;
        this.hatTop.field_78808_h = super.field_78116_c.field_78808_h;
        if (this.field_78117_n) {
            this.hatRim.field_78797_d = super.field_78116_c.field_78797_d + 3.2f;
            this.hatTop.field_78797_d = super.field_78116_c.field_78797_d + 3.2f;
        }
        else {
            this.hatRim.field_78797_d = super.field_78116_c.field_78797_d;
            this.hatTop.field_78797_d = super.field_78116_c.field_78797_d;
        }
    }
    
    public void func_178719_a(final boolean invisible) {
        super.func_178719_a(false);
        this.hatRim.field_78806_j = true;
        this.hatTop.field_78806_j = true;
    }
    
    static {
        hat0 = new ModelHunterHat(0);
        hat1 = new ModelHunterHat(1);
    }
}
