// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.model;

import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelQuadruped;

@SideOnly(Side.CLIENT)
public class ModelCorruptedSheep extends ModelQuadruped
{
    private float headRotationAngleX;
    
    public ModelCorruptedSheep(final float scale) {
        super(12, scale);
        (this.field_78150_a = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-3.0f, -4.0f, -4.0f, 6, 6, 6, 0.6f * scale);
        this.field_78150_a.func_78793_a(0.0f, 6.0f, -8.0f);
        (this.field_78148_b = new ModelRenderer((ModelBase)this, 28, 8)).func_78790_a(-4.0f, -10.0f, -7.0f, 8, 16, 6, 1.75f * scale);
        this.field_78148_b.func_78793_a(0.0f, 5.0f, 2.0f);
        final float f = 0.5f;
        (this.field_78149_c = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 6, 4, 0.5f * scale);
        this.field_78149_c.func_78793_a(-3.0f, 12.0f, 7.0f);
        (this.field_78146_d = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 6, 4, 0.5f * scale);
        this.field_78146_d.func_78793_a(3.0f, 12.0f, 7.0f);
        (this.field_78147_e = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 6, 4, 0.5f * scale);
        this.field_78147_e.func_78793_a(-3.0f, 12.0f, -5.0f);
        (this.field_78144_f = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 6, 4, 0.5f * scale);
        this.field_78144_f.func_78793_a(3.0f, 12.0f, -5.0f);
    }
    
    public void func_78086_a(final EntityLivingBase entitylivingbaseIn, final float p_78086_2_, final float p_78086_3_, final float partialTickTime) {
        super.func_78086_a(entitylivingbaseIn, p_78086_2_, p_78086_3_, partialTickTime);
        this.field_78150_a.field_78797_d = 6.0f + ((EntityCorruptedSheep)entitylivingbaseIn).getHeadRotationPointY(partialTickTime) * 9.0f;
        this.headRotationAngleX = ((EntityCorruptedSheep)entitylivingbaseIn).getHeadRotationAngleX(partialTickTime);
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
        this.field_78150_a.field_78795_f = this.headRotationAngleX;
    }
}
