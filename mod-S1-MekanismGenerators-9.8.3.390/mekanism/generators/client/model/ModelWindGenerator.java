// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelWindGenerator extends ModelBase
{
    ModelRenderer head;
    ModelRenderer plateConnector2;
    ModelRenderer plateConnector;
    ModelRenderer plate;
    ModelRenderer bladeCap;
    ModelRenderer bladeCenter;
    ModelRenderer baseRim;
    ModelRenderer base;
    ModelRenderer wire;
    ModelRenderer rearPlate1;
    ModelRenderer rearPlate2;
    ModelRenderer blade1a;
    ModelRenderer blade2a;
    ModelRenderer blade3a;
    ModelRenderer blade1b;
    ModelRenderer blade2b;
    ModelRenderer blade3b;
    ModelRenderer post1a;
    ModelRenderer post1b;
    ModelRenderer post1c;
    ModelRenderer post1d;
    
    public ModelWindGenerator() {
        this.field_78090_t = 128;
        this.field_78089_u = 128;
        (this.head = new ModelRenderer((ModelBase)this, 20, 0)).func_78789_a(-3.5f, -3.5f, 0.0f, 7, 7, 9);
        this.head.func_78793_a(0.0f, -48.0f, -4.0f);
        this.head.func_78787_b(128, 128);
        this.head.field_78809_i = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
        (this.plateConnector2 = new ModelRenderer((ModelBase)this, 42, 34)).func_78789_a(0.0f, 0.0f, 0.0f, 6, 6, 10);
        this.plateConnector2.func_78793_a(-3.0f, 13.0f, -7.0f);
        this.plateConnector2.func_78787_b(128, 128);
        this.plateConnector2.field_78809_i = true;
        this.setRotation(this.plateConnector2, 0.0f, 0.0f, 0.0f);
        (this.plateConnector = new ModelRenderer((ModelBase)this, 0, 75)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 2, 2);
        this.plateConnector.func_78793_a(-2.0f, 19.0f, -5.5f);
        this.plateConnector.func_78787_b(128, 128);
        this.plateConnector.field_78809_i = true;
        this.setRotation(this.plateConnector, 0.0f, 0.0f, 0.0f);
        (this.plate = new ModelRenderer((ModelBase)this, 42, 25)).func_78789_a(0.0f, 0.0f, 0.0f, 8, 8, 1);
        this.plate.func_78793_a(-4.0f, 12.0f, -8.0f);
        this.plate.func_78787_b(128, 128);
        this.plate.field_78809_i = true;
        this.setRotation(this.plate, 0.0f, 0.0f, 0.0f);
        (this.bladeCap = new ModelRenderer((ModelBase)this, 22, 0)).func_78789_a(-1.0f, -1.0f, -8.0f, 2, 2, 1);
        this.bladeCap.func_78793_a(0.0f, -48.0f, 0.0f);
        this.bladeCap.func_78787_b(128, 128);
        this.bladeCap.field_78809_i = true;
        this.setRotation(this.bladeCap, 0.0f, 0.0f, 0.0f);
        (this.bladeCenter = new ModelRenderer((ModelBase)this, 20, 25)).func_78789_a(-2.0f, -2.0f, -7.0f, 4, 4, 3);
        this.bladeCenter.func_78793_a(0.0f, -48.0f, 0.0f);
        this.bladeCenter.func_78787_b(128, 128);
        this.bladeCenter.field_78809_i = true;
        this.setRotation(this.bladeCenter, 0.0f, 0.0f, 0.0f);
        (this.baseRim = new ModelRenderer((ModelBase)this, 26, 50)).func_78789_a(0.0f, 0.0f, 0.0f, 12, 2, 12);
        this.baseRim.func_78793_a(-6.0f, 21.0f, -6.0f);
        this.baseRim.func_78787_b(128, 128);
        this.baseRim.field_78809_i = true;
        this.setRotation(this.baseRim, 0.0f, 0.0f, 0.0f);
        (this.base = new ModelRenderer((ModelBase)this, 10, 64)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 2, 16);
        this.base.func_78793_a(-8.0f, 22.0f, -8.0f);
        this.base.func_78787_b(128, 128);
        this.base.field_78809_i = true;
        this.setRotation(this.base, 0.0f, 0.0f, 0.0f);
        (this.wire = new ModelRenderer((ModelBase)this, 74, 0)).func_78789_a(-1.0f, 0.0f, -1.1f, 2, 65, 2);
        this.wire.func_78793_a(0.0f, -46.0f, -1.5f);
        this.wire.func_78787_b(128, 128);
        this.wire.field_78809_i = true;
        this.setRotation(this.wire, -0.0349066f, 0.0f, 0.0f);
        (this.rearPlate1 = new ModelRenderer((ModelBase)this, 20, 16)).func_78789_a(-2.5f, -6.0f, 0.0f, 5, 6, 3);
        this.rearPlate1.func_78793_a(0.0f, -44.5f, 4.0f);
        this.rearPlate1.func_78787_b(128, 128);
        this.rearPlate1.field_78809_i = true;
        this.setRotation(this.rearPlate1, 0.122173f, 0.0f, 0.0f);
        (this.rearPlate2 = new ModelRenderer((ModelBase)this, 36, 16)).func_78789_a(-1.5f, -5.0f, -1.0f, 3, 5, 2);
        this.rearPlate2.func_78793_a(0.0f, -45.0f, 7.0f);
        this.rearPlate2.func_78787_b(128, 128);
        this.rearPlate2.field_78809_i = true;
        this.setRotation(this.rearPlate2, 0.2094395f, 0.0f, 0.0f);
        (this.blade1a = new ModelRenderer((ModelBase)this, 20, 32)).func_78789_a(-1.0f, -32.0f, 0.0f, 2, 32, 1);
        this.blade1a.func_78793_a(0.0f, -48.0f, -5.99f);
        this.blade1a.func_78787_b(128, 128);
        this.blade1a.field_78809_i = true;
        this.setRotation(this.blade1a, 0.0f, 0.0f, 0.0f);
        (this.blade2a = new ModelRenderer((ModelBase)this, 20, 32)).func_78789_a(-1.0f, 0.0f, 0.0f, 2, 32, 1);
        this.blade2a.func_78793_a(0.0f, -48.0f, -6.0f);
        this.blade2a.func_78787_b(128, 128);
        this.blade2a.field_78809_i = true;
        this.setRotation(this.blade2a, 0.0f, 0.0f, 1.047198f);
        (this.blade3a = new ModelRenderer((ModelBase)this, 20, 32)).func_78789_a(-1.0f, 0.0f, 0.0f, 2, 32, 1);
        this.blade3a.func_78793_a(0.0f, -48.0f, -6.0f);
        this.blade3a.func_78787_b(128, 128);
        this.blade3a.field_78809_i = true;
        this.setRotation(this.blade3a, 0.0f, 0.0f, -1.047198f);
        (this.blade1b = new ModelRenderer((ModelBase)this, 26, 32)).func_78789_a(-2.0f, -28.0f, 0.0f, 2, 28, 1);
        this.blade1b.func_78793_a(0.0f, -48.0f, -6.0f);
        this.blade1b.func_78787_b(128, 128);
        this.blade1b.field_78809_i = true;
        this.setRotation(this.blade1b, 0.0f, 0.0f, 0.0349066f);
        (this.blade2b = new ModelRenderer((ModelBase)this, 26, 32)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 28, 1);
        this.blade2b.func_78793_a(0.0f, -48.0f, -6.01f);
        this.blade2b.func_78787_b(128, 128);
        this.blade2b.field_78809_i = true;
        this.setRotation(this.blade2b, 0.0f, 0.0f, 1.082104f);
        (this.blade3b = new ModelRenderer((ModelBase)this, 26, 32)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 28, 1);
        this.blade3b.func_78793_a(0.0f, -48.0f, -6.01f);
        this.blade3b.func_78787_b(128, 128);
        this.blade3b.field_78809_i = true;
        this.setRotation(this.blade3b, 0.0f, 0.0f, -1.012291f);
        (this.post1a = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-2.5f, 0.0f, -2.5f, 5, 68, 5);
        this.post1a.func_78793_a(0.0f, -46.0f, 0.0f);
        this.post1a.func_78787_b(128, 128);
        this.post1a.field_78809_i = true;
        this.setRotation(this.post1a, -0.0349066f, 0.0f, 0.0349066f);
        (this.post1b = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-2.5f, 0.0f, -2.5f, 5, 68, 5);
        this.post1b.func_78793_a(0.0f, -46.0f, 0.0f);
        this.post1b.func_78787_b(128, 128);
        this.post1b.field_78809_i = true;
        this.setRotation(this.post1b, 0.0349066f, 0.0f, -0.0349066f);
        (this.post1c = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-2.5f, 0.0f, -2.5f, 5, 68, 5);
        this.post1c.func_78793_a(0.0f, -46.0f, 0.0f);
        this.post1c.func_78787_b(128, 128);
        this.post1c.field_78809_i = true;
        this.setRotation(this.post1c, 0.0347321f, 0.0f, 0.0347321f);
        (this.post1d = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-2.5f, 0.0f, -2.5f, 5, 68, 5);
        this.post1d.func_78793_a(0.0f, -46.0f, 0.0f);
        this.post1d.func_78787_b(128, 128);
        this.post1d.field_78809_i = true;
        this.setRotation(this.post1d, -0.0347321f, 0.0f, -0.0347321f);
    }
    
    public void render(final float size, final double angle) {
        this.head.func_78785_a(size);
        this.plateConnector2.func_78785_a(size);
        this.plateConnector.func_78785_a(size);
        this.plate.func_78785_a(size);
        this.baseRim.func_78785_a(size);
        this.base.func_78785_a(size);
        this.wire.func_78785_a(size);
        this.rearPlate1.func_78785_a(size);
        this.rearPlate2.func_78785_a(size);
        this.post1a.func_78785_a(size);
        this.post1b.func_78785_a(size);
        this.post1c.func_78785_a(size);
        this.post1d.func_78785_a(size);
        this.setRotation(this.blade1a, 0.0f, 0.0f, this.getRotation(this.getAbsoluteAngle(angle)));
        this.setRotation(this.blade1b, 0.0f, 0.0f, 0.0349066f + this.getRotation(this.getAbsoluteAngle(angle)));
        this.setRotation(this.blade2a, 0.0f, 0.0f, this.getRotation(this.getAbsoluteAngle(angle - 60.0)));
        this.setRotation(this.blade2b, 0.0f, 0.0f, 0.0349066f + this.getRotation(this.getAbsoluteAngle(angle - 60.0)));
        this.setRotation(this.blade3a, 0.0f, 0.0f, this.getRotation(this.getAbsoluteAngle(angle + 60.0)));
        this.setRotation(this.blade3b, 0.0f, 0.0f, 0.0349066f + this.getRotation(this.getAbsoluteAngle(angle + 60.0)));
        this.setRotation(this.bladeCap, 0.0f, 0.0f, this.getRotation(this.getAbsoluteAngle(angle)));
        this.setRotation(this.bladeCenter, 0.0f, 0.0f, this.getRotation(this.getAbsoluteAngle(angle)));
        this.blade1a.func_78785_a(size);
        this.blade2a.func_78785_a(size);
        this.blade3a.func_78785_a(size);
        this.blade1b.func_78785_a(size);
        this.blade2b.func_78785_a(size);
        this.blade3b.func_78785_a(size);
        this.bladeCap.func_78785_a(size);
        this.bladeCenter.func_78785_a(size);
    }
    
    public float getRotation(final double angle) {
        return (float)angle / 180.0f * 3.1415927f;
    }
    
    public double getAbsoluteAngle(final double angle) {
        return angle % 360.0;
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
