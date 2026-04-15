// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.models;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.Items;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.AbstractSkeleton;
import net.minecraft.entity.item.EntityArmorStand;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelBiped;

public class ModelArmorBase extends ModelBiped
{
    protected final EntityEquipmentSlot slot;
    
    public ModelArmorBase(final EntityEquipmentSlot slot) {
        this.slot = slot;
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, @Nullable final Entity entityIn) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
        if (entityIn instanceof EntityArmorStand) {
            final EntityArmorStand entityarmorstand = (EntityArmorStand)entityIn;
            this.field_78116_c.field_78795_f = 0.017453292f * entityarmorstand.func_175418_s().func_179415_b();
            this.field_78116_c.field_78796_g = 0.017453292f * entityarmorstand.func_175418_s().func_179416_c();
            this.field_78116_c.field_78808_h = 0.017453292f * entityarmorstand.func_175418_s().func_179413_d();
            this.field_78116_c.func_78793_a(0.0f, 1.0f, 0.0f);
            this.field_78115_e.field_78795_f = 0.017453292f * entityarmorstand.func_175408_t().func_179415_b();
            this.field_78115_e.field_78796_g = 0.017453292f * entityarmorstand.func_175408_t().func_179416_c();
            this.field_78115_e.field_78808_h = 0.017453292f * entityarmorstand.func_175408_t().func_179413_d();
            this.field_178724_i.field_78795_f = 0.017453292f * entityarmorstand.func_175404_u().func_179415_b();
            this.field_178724_i.field_78796_g = 0.017453292f * entityarmorstand.func_175404_u().func_179416_c();
            this.field_178724_i.field_78808_h = 0.017453292f * entityarmorstand.func_175404_u().func_179413_d();
            this.field_178723_h.field_78795_f = 0.017453292f * entityarmorstand.func_175411_v().func_179415_b();
            this.field_178723_h.field_78796_g = 0.017453292f * entityarmorstand.func_175411_v().func_179416_c();
            this.field_178723_h.field_78808_h = 0.017453292f * entityarmorstand.func_175411_v().func_179413_d();
            this.field_178723_h.func_78793_a(-5.0f, 2.0f, 0.0f);
            this.field_178722_k.field_78795_f = 0.017453292f * entityarmorstand.func_175403_w().func_179415_b();
            this.field_178722_k.field_78796_g = 0.017453292f * entityarmorstand.func_175403_w().func_179416_c();
            this.field_178722_k.field_78808_h = 0.017453292f * entityarmorstand.func_175403_w().func_179413_d();
            this.field_178722_k.func_78793_a(0.0f, 11.0f, 0.0f);
            this.field_178721_j.field_78795_f = 0.017453292f * entityarmorstand.func_175407_x().func_179415_b();
            this.field_178721_j.field_78796_g = 0.017453292f * entityarmorstand.func_175407_x().func_179416_c();
            this.field_178721_j.field_78808_h = 0.017453292f * entityarmorstand.func_175407_x().func_179413_d();
            this.field_178721_j.func_78793_a(0.0f, 11.0f, 0.0f);
            func_178685_a(this.field_78116_c, this.field_178720_f);
        }
        else if (entityIn instanceof AbstractSkeleton) {
            final ItemStack itemstack = ((EntityLivingBase)entityIn).func_184614_ca();
            final AbstractSkeleton abstractskeleton = (AbstractSkeleton)entityIn;
            if (abstractskeleton.func_184725_db() && (itemstack.func_190926_b() || itemstack.func_77973_b() != Items.field_151031_f)) {
                final float f = MathHelper.func_76126_a(this.field_78095_p * 3.1415927f);
                final float f2 = MathHelper.func_76126_a((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * 3.1415927f);
                this.field_178723_h.field_78808_h = 0.0f;
                this.field_178724_i.field_78808_h = 0.0f;
                this.field_178723_h.field_78796_g = -(0.1f - f * 0.6f);
                this.field_178724_i.field_78796_g = 0.1f - f * 0.6f;
                this.field_178723_h.field_78795_f = -1.5707964f;
                this.field_178724_i.field_78795_f = -1.5707964f;
                final ModelRenderer field_178723_h = this.field_178723_h;
                field_178723_h.field_78795_f -= f * 1.2f - f2 * 0.4f;
                final ModelRenderer field_178724_i = this.field_178724_i;
                field_178724_i.field_78795_f -= f * 1.2f - f2 * 0.4f;
                final ModelRenderer field_178723_h2 = this.field_178723_h;
                field_178723_h2.field_78808_h += MathHelper.func_76134_b(ageInTicks * 0.09f) * 0.05f + 0.05f;
                final ModelRenderer field_178724_i2 = this.field_178724_i;
                field_178724_i2.field_78808_h -= MathHelper.func_76134_b(ageInTicks * 0.09f) * 0.05f + 0.05f;
                final ModelRenderer field_178723_h3 = this.field_178723_h;
                field_178723_h3.field_78795_f += MathHelper.func_76126_a(ageInTicks * 0.067f) * 0.05f;
                final ModelRenderer field_178724_i3 = this.field_178724_i;
                field_178724_i3.field_78795_f -= MathHelper.func_76126_a(ageInTicks * 0.067f) * 0.05f;
            }
        }
        else if (entityIn instanceof EntityZombie) {
            final boolean flag = ((EntityZombie)entityIn).func_184734_db();
            final float f3 = MathHelper.func_76126_a(this.field_78095_p * 3.1415927f);
            final float f4 = MathHelper.func_76126_a((1.0f - (1.0f - this.field_78095_p) * (1.0f - this.field_78095_p)) * 3.1415927f);
            this.field_178723_h.field_78808_h = 0.0f;
            this.field_178724_i.field_78808_h = 0.0f;
            this.field_178723_h.field_78796_g = -(0.1f - f3 * 0.6f);
            this.field_178724_i.field_78796_g = 0.1f - f3 * 0.6f;
            final float f5 = -3.1415927f / (flag ? 1.5f : 2.25f);
            this.field_178723_h.field_78795_f = f5;
            this.field_178724_i.field_78795_f = f5;
            final ModelRenderer field_178723_h4 = this.field_178723_h;
            field_178723_h4.field_78795_f += f3 * 1.2f - f4 * 0.4f;
            final ModelRenderer field_178724_i4 = this.field_178724_i;
            field_178724_i4.field_78795_f += f3 * 1.2f - f4 * 0.4f;
            final ModelRenderer field_178723_h5 = this.field_178723_h;
            field_178723_h5.field_78808_h += MathHelper.func_76134_b(ageInTicks * 0.09f) * 0.05f + 0.05f;
            final ModelRenderer field_178724_i5 = this.field_178724_i;
            field_178724_i5.field_78808_h -= MathHelper.func_76134_b(ageInTicks * 0.09f) * 0.05f + 0.05f;
            final ModelRenderer field_178723_h6 = this.field_178723_h;
            field_178723_h6.field_78795_f += MathHelper.func_76126_a(ageInTicks * 0.067f) * 0.05f;
            final ModelRenderer field_178724_i6 = this.field_178724_i;
            field_178724_i6.field_78795_f -= MathHelper.func_76126_a(ageInTicks * 0.067f) * 0.05f;
        }
    }
    
    protected void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
