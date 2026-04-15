// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model.entity;

import artifacts.common.entity.EntityMimic;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelMimic extends ModelBase
{
    public ModelRenderer chestLid;
    public ModelRenderer chestBelow;
    public ModelRenderer chestKnob;
    public ModelRenderer chestLidTeeth;
    public ModelRenderer chestBelowTeeth;
    
    public ModelMimic() {
        this.field_78090_t = 128;
        this.field_78089_u = 64;
        this.chestBelow = new ModelRenderer((ModelBase)this, 0, 19);
        this.chestBelowTeeth = new ModelRenderer((ModelBase)this, 56, 13);
        this.chestLid = new ModelRenderer((ModelBase)this, 0, 0);
        this.chestLidTeeth = new ModelRenderer((ModelBase)this, 56, 0);
        this.chestKnob = new ModelRenderer((ModelBase)this, 0, 0);
        this.chestBelow.func_78793_a(0.0f, 14.0f, 7.0f);
        this.chestBelowTeeth.func_78793_a(0.0f, 14.0f, 7.0f);
        this.chestLid.func_78793_a(0.0f, 15.0f, 7.0f);
        this.chestLidTeeth.func_78793_a(0.0f, 15.0f, 7.0f);
        this.chestKnob.func_78793_a(0.0f, 15.0f, 7.0f);
        this.chestBelow.func_78789_a(-7.0f, 0.0f, -14.0f, 14, 10, 14);
        this.chestBelowTeeth.func_78789_a(-6.0f, -1.0f, -13.0f, 12, 1, 12);
        this.chestLid.func_78789_a(-7.0f, -5.0f, -14.0f, 14, 5, 14);
        this.chestLidTeeth.func_78789_a(-6.0f, 0.0f, -13.0f, 12, 1, 12);
        this.chestKnob.func_78789_a(-1.0f, -2.0f, -15.0f, 2, 4, 1);
    }
    
    public void func_78088_a(final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.chestKnob.func_78785_a(scale);
        this.chestBelow.func_78785_a(scale);
        this.chestBelowTeeth.func_78785_a(scale);
        this.chestLid.func_78785_a(scale);
        this.chestLidTeeth.func_78785_a(scale);
    }
    
    public void func_78086_a(final EntityLivingBase entity, final float limbSwing, final float limbSwingAmount, final float partialTickTime) {
        super.func_78086_a(entity, limbSwing, limbSwingAmount, partialTickTime);
        if (((EntityMimic)entity).ticksInAir > 0) {
            final float angle = Math.min(60.0f, (((EntityMimic)entity).ticksInAir - 1 + partialTickTime) * 6.0f);
            this.chestLid.field_78795_f = -angle * 0.0174533f;
            this.chestLidTeeth.field_78795_f = -angle * 0.0174533f;
            this.chestKnob.field_78795_f = -angle * 0.0174533f;
        }
        else {
            this.chestLid.field_78795_f = 0.0f;
            this.chestLidTeeth.field_78795_f = 0.0f;
            this.chestKnob.field_78795_f = 0.0f;
        }
        if (((EntityMimic)entity).ticksInAir > 0) {
            final float angle = Math.max(-30.0f, (((EntityMimic)entity).ticksInAir - 1 + partialTickTime) * -3.0f);
            this.chestBelow.field_78795_f = -angle * 0.0174533f;
            this.chestBelowTeeth.field_78795_f = -angle * 0.0174533f;
        }
        else {
            this.chestBelow.field_78795_f = 0.0f;
            this.chestBelowTeeth.field_78795_f = 0.0f;
        }
    }
}
