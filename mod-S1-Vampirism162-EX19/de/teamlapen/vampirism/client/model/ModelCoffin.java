// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelCoffin extends ModelBase
{
    private ModelRenderer leftPlate;
    private ModelRenderer rightPlate;
    private ModelRenderer backPlate;
    private ModelRenderer topPlate;
    private ModelRenderer bottomPlate;
    private ModelRenderer leftLid;
    private ModelRenderer rightLid;
    private ModelRenderer leftHandle;
    private ModelRenderer rightHandle;
    
    public ModelCoffin() {
        this.field_78090_t = 256;
        this.field_78089_u = 128;
        (this.leftPlate = new ModelRenderer((ModelBase)this, 0, 64)).func_78789_a(-8.0f, -12.0f, 0.0f, 1, 12, 32);
        this.leftPlate.func_78793_a(0.0f, 23.0f, -8.0f);
        this.leftPlate.func_78787_b(256, 128);
        this.leftPlate.field_78809_i = true;
        this.setRotation(this.leftPlate, 0.0f, 0.0f, 0.0f);
        (this.rightPlate = new ModelRenderer((ModelBase)this, 66, 64)).func_78789_a(7.0f, -12.0f, 0.0f, 1, 12, 32);
        this.rightPlate.func_78793_a(0.0f, 23.0f, -8.0f);
        this.rightPlate.func_78787_b(256, 128);
        this.rightPlate.field_78809_i = true;
        this.setRotation(this.rightPlate, 0.0f, 0.0f, 0.0f);
        (this.backPlate = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-8.0f, 0.0f, 0.0f, 16, 1, 32);
        this.backPlate.func_78793_a(0.0f, 23.0f, -8.0f);
        this.backPlate.func_78787_b(256, 128);
        this.backPlate.field_78809_i = true;
        this.setRotation(this.backPlate, 0.0f, 0.0f, 0.0f);
        (this.topPlate = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-7.0f, -12.0f, 31.0f, 14, 12, 1);
        this.topPlate.func_78793_a(0.0f, 23.0f, -8.0f);
        this.topPlate.func_78787_b(256, 128);
        this.topPlate.field_78809_i = true;
        this.setRotation(this.topPlate, 0.0f, 0.0f, 0.0f);
        (this.bottomPlate = new ModelRenderer((ModelBase)this, 0, 15)).func_78789_a(-7.0f, -11.0f, 0.0f, 14, 12, 1);
        this.bottomPlate.func_78793_a(0.0f, 22.0f, -8.0f);
        this.bottomPlate.func_78787_b(256, 128);
        this.bottomPlate.field_78809_i = true;
        this.setRotation(this.bottomPlate, 0.0f, 0.0f, 0.0f);
        (this.leftLid = new ModelRenderer((ModelBase)this, 0, 33)).func_78789_a(0.0f, 0.0f, 0.0f, 7, 1, 30);
        this.leftLid.func_78793_a(-7.0f, 11.0f, -7.0f);
        this.leftLid.func_78787_b(256, 128);
        this.leftLid.field_78809_i = true;
        this.setRotation(this.leftLid, 0.0f, 0.0f, 0.0f);
        (this.rightLid = new ModelRenderer((ModelBase)this, 74, 33)).func_78789_a(-7.0f, 0.0f, 0.0f, 7, 1, 30);
        this.rightLid.func_78793_a(7.0f, 11.0f, -7.0f);
        this.rightLid.func_78787_b(256, 128);
        this.rightLid.field_78809_i = true;
        this.setRotation(this.rightLid, 0.0f, 0.0f, 0.0f);
        (this.leftHandle = new ModelRenderer((ModelBase)this, 64, 0)).func_78789_a(5.5f, -0.5f, 15.0f, 1, 1, 4);
        this.leftHandle.func_78793_a(-7.0f, 11.0f, -7.0f);
        this.leftHandle.func_78787_b(256, 128);
        this.leftHandle.field_78809_i = true;
        this.setRotation(this.leftHandle, 0.0f, 0.0f, 0.0f);
        (this.rightHandle = new ModelRenderer((ModelBase)this, 74, 0)).func_78789_a(-6.5f, -0.5f, 15.0f, 1, 1, 4);
        this.rightHandle.func_78793_a(7.0f, 11.0f, -7.0f);
        this.rightHandle.func_78787_b(256, 128);
        this.rightHandle.field_78809_i = true;
        this.setRotation(this.rightHandle, 0.0f, 0.0f, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.leftPlate.func_78785_a(f5);
        this.rightPlate.func_78785_a(f5);
        this.backPlate.func_78785_a(f5);
        this.topPlate.func_78785_a(f5);
        this.bottomPlate.func_78785_a(f5);
        this.leftLid.func_78785_a(f5);
        this.rightLid.func_78785_a(f5);
        this.leftHandle.func_78785_a(f5);
        this.rightHandle.func_78785_a(f5);
    }
    
    public void rotateLid(final float angle) {
        final ModelRenderer leftLid = this.leftLid;
        final ModelRenderer leftHandle = this.leftHandle;
        final float n = -angle;
        leftHandle.field_78808_h = n;
        leftLid.field_78808_h = n;
        final ModelRenderer rightLid = this.rightLid;
        this.rightHandle.field_78808_h = angle;
        rightLid.field_78808_h = angle;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity e) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, e);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
