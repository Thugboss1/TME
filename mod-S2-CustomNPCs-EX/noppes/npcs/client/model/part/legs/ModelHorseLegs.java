// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.legs;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import noppes.npcs.ModelData;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelHorseLegs extends ModelRenderer
{
    private ModelRenderer backLeftLeg;
    private ModelRenderer backLeftShin;
    private ModelRenderer backLeftHoof;
    private ModelRenderer backRightLeg;
    private ModelRenderer backRightShin;
    private ModelRenderer backRightHoof;
    private ModelRenderer frontLeftLeg;
    private ModelRenderer frontLeftShin;
    private ModelRenderer frontLeftHoof;
    private ModelRenderer frontRightLeg;
    private ModelRenderer frontRightShin;
    private ModelRenderer frontRightHoof;
    private ModelBiped base;
    
    public ModelHorseLegs(final ModelBiped model) {
        super((ModelBase)model);
        this.base = model;
        final float var1 = 0.0f;
        final byte var2 = 15;
        final int zOffset = 10;
        final float yOffset = 7.0f;
        final ModelRenderer body = new ModelRenderer((ModelBase)model, 0, 34);
        body.func_78787_b(128, 128);
        body.func_78789_a(-5.0f, -8.0f, -19.0f, 10, 10, 24);
        body.func_78793_a(0.0f, 11.0f + yOffset, 9.0f + zOffset);
        this.func_78792_a(body);
        (this.backLeftLeg = new ModelRenderer((ModelBase)model, 78, 29)).func_78787_b(128, 128);
        this.backLeftLeg.func_78789_a(-2.0f, -2.0f, -2.5f, 4, 9, 5);
        this.backLeftLeg.func_78793_a(4.0f, 9.0f + yOffset, 11.0f + zOffset);
        this.func_78792_a(this.backLeftLeg);
        (this.backLeftShin = new ModelRenderer((ModelBase)model, 78, 43)).func_78787_b(128, 128);
        this.backLeftShin.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 5, 3);
        this.backLeftShin.func_78793_a(0.0f, 7.0f, 0.0f);
        this.backLeftLeg.func_78792_a(this.backLeftShin);
        (this.backLeftHoof = new ModelRenderer((ModelBase)model, 78, 51)).func_78787_b(128, 128);
        this.backLeftHoof.func_78789_a(-2.0f, 5.0f, -2.0f, 4, 3, 4);
        this.backLeftHoof.func_78793_a(0.0f, 7.0f, 0.0f);
        this.backLeftLeg.func_78792_a(this.backLeftHoof);
        (this.backRightLeg = new ModelRenderer((ModelBase)model, 96, 29)).func_78787_b(128, 128);
        this.backRightLeg.func_78789_a(-2.0f, -2.0f, -2.5f, 4, 9, 5);
        this.backRightLeg.func_78793_a(-4.0f, 9.0f + yOffset, 11.0f + zOffset);
        this.func_78792_a(this.backRightLeg);
        (this.backRightShin = new ModelRenderer((ModelBase)model, 96, 43)).func_78787_b(128, 128);
        this.backRightShin.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 5, 3);
        this.backRightShin.func_78793_a(0.0f, 7.0f, 0.0f);
        this.backRightLeg.func_78792_a(this.backRightShin);
        (this.backRightHoof = new ModelRenderer((ModelBase)model, 96, 51)).func_78787_b(128, 128);
        this.backRightHoof.func_78789_a(-2.0f, 5.0f, -2.0f, 4, 3, 4);
        this.backRightHoof.func_78793_a(0.0f, 7.0f, 0.0f);
        this.backRightLeg.func_78792_a(this.backRightHoof);
        (this.frontLeftLeg = new ModelRenderer((ModelBase)model, 44, 29)).func_78787_b(128, 128);
        this.frontLeftLeg.func_78789_a(-1.4f, -1.0f, -2.1f, 3, 8, 4);
        this.frontLeftLeg.func_78793_a(4.0f, 9.0f + yOffset, -8.0f + zOffset);
        this.func_78792_a(this.frontLeftLeg);
        (this.frontLeftShin = new ModelRenderer((ModelBase)model, 44, 41)).func_78787_b(128, 128);
        this.frontLeftShin.func_78789_a(-1.4f, 0.0f, -1.6f, 3, 5, 3);
        this.frontLeftShin.func_78793_a(0.0f, 7.0f, 0.0f);
        this.frontLeftLeg.func_78792_a(this.frontLeftShin);
        (this.frontLeftHoof = new ModelRenderer((ModelBase)model, 44, 51)).func_78787_b(128, 128);
        this.frontLeftHoof.func_78789_a(-1.9f, 5.0f, -2.1f, 4, 3, 4);
        this.frontLeftHoof.func_78793_a(0.0f, 7.0f, 0.0f);
        this.frontLeftLeg.func_78792_a(this.frontLeftHoof);
        (this.frontRightLeg = new ModelRenderer((ModelBase)model, 60, 29)).func_78787_b(128, 128);
        this.frontRightLeg.func_78789_a(-1.6f, -1.0f, -2.1f, 3, 8, 4);
        this.frontRightLeg.func_78793_a(-4.0f, 9.0f + yOffset, -8.0f + zOffset);
        this.func_78792_a(this.frontRightLeg);
        (this.frontRightShin = new ModelRenderer((ModelBase)model, 60, 41)).func_78787_b(128, 128);
        this.frontRightShin.func_78789_a(-1.6f, 0.0f, -1.6f, 3, 5, 3);
        this.frontRightShin.func_78793_a(0.0f, 7.0f, 0.0f);
        this.frontRightLeg.func_78792_a(this.frontRightShin);
        (this.frontRightHoof = new ModelRenderer((ModelBase)model, 60, 51)).func_78787_b(128, 128);
        this.frontRightHoof.func_78789_a(-2.1f, 5.0f, -2.1f, 4, 3, 4);
        this.frontRightHoof.func_78793_a(0.0f, 7.0f, 0.0f);
        this.frontRightLeg.func_78792_a(this.frontRightHoof);
    }
    
    public void setRotationAngles(final ModelData data, final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity) {
        this.frontLeftLeg.field_78795_f = MathHelper.func_76134_b(par1 * 0.6662f) * 0.4f * par2;
        this.frontRightLeg.field_78795_f = MathHelper.func_76134_b(par1 * 0.6662f + 3.1415927f) * 0.4f * par2;
        this.backLeftLeg.field_78795_f = MathHelper.func_76134_b(par1 * 0.6662f + 3.1415927f) * 0.4f * par2;
        this.backRightLeg.field_78795_f = MathHelper.func_76134_b(par1 * 0.6662f) * 0.4f * par2;
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
