// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPumpjack extends ModelBase
{
    public ModelRenderer base;
    public ModelRenderer swingy;
    public ModelRenderer connector;
    public ModelRenderer arm;
    public ModelRenderer wellConnector;
    public ModelRenderer wellConnector2;
    public boolean mirror;
    public float ticks;
    
    public ModelPumpjack(final boolean mirror) {
        this.ticks = 0.0f;
        this.field_78090_t = 512;
        this.field_78089_u = 128;
        this.mirror = mirror;
        this.refresh();
    }
    
    public void refresh() {
        (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 80, 8, 48);
        final ModelRenderer box = new ModelRenderer((ModelBase)this, 128, 56);
        box.func_78789_a(16.0f, 8.0f, 20.0f, 16, 28, 8);
        this.base.func_78792_a(box);
        (this.arm = new ModelRenderer((ModelBase)this, 0, 92)).func_78789_a(-40.0f, 0.0f, -4.0f, 70, 10, 8);
        this.arm.func_78793_a(56.0f, 48.0f, 24.0f);
        this.base.func_78792_a(this.arm);
        final ModelRenderer head = new ModelRenderer((ModelBase)this, 272, 0);
        head.func_78789_a(30.0f, -15.0f, -5.0f, 12, 30, 10);
        this.arm.func_78792_a(head);
        final ModelRenderer barBack = new ModelRenderer((ModelBase)this, 260, 40);
        barBack.func_78789_a(-35.0f, 3.0f, -11.0f, 4, 4, 22);
        this.arm.func_78792_a(barBack);
        final ModelRenderer leg1 = new ModelRenderer((ModelBase)this, 176, 56);
        leg1.func_78789_a(-2.0f, -2.0f, -2.0f, 4, 43, 4);
        leg1.func_78793_a(42.4f, 8.0f, 12.0f);
        leg1.field_78795_f = (float)Math.toRadians(10.0);
        leg1.field_78808_h = (float)Math.toRadians(-15.0);
        leg1.field_78796_g = (float)Math.toRadians(20.0);
        this.base.func_78792_a(leg1);
        final ModelRenderer leg2 = new ModelRenderer((ModelBase)this, 176, 56);
        leg2.func_78789_a(-2.0f, -2.0f, -2.0f, 4, 43, 4);
        leg2.func_78793_a(69.6f, 8.0f, 12.0f);
        leg2.field_78795_f = (float)Math.toRadians(10.0);
        leg2.field_78808_h = (float)Math.toRadians(15.0);
        leg2.field_78796_g = (float)Math.toRadians(-20.0);
        this.base.func_78792_a(leg2);
        final ModelRenderer leg3 = new ModelRenderer((ModelBase)this, 176, 56);
        leg3.func_78789_a(-2.0f, -2.0f, -1.0f, 4, 43, 4);
        leg3.func_78793_a(42.4f, 8.0f, 36.0f);
        leg3.field_78795_f = (float)Math.toRadians(-10.0);
        leg3.field_78808_h = (float)Math.toRadians(-15.0);
        leg3.field_78796_g = (float)Math.toRadians(-20.0);
        this.base.func_78792_a(leg3);
        final ModelRenderer leg4 = new ModelRenderer((ModelBase)this, 176, 56);
        leg4.func_78789_a(-2.0f, -2.0f, -2.0f, 4, 43, 4);
        leg4.func_78793_a(69.6f, 8.0f, 36.0f);
        leg4.field_78795_f = (float)Math.toRadians(-10.0);
        leg4.field_78808_h = (float)Math.toRadians(15.0);
        leg4.field_78796_g = (float)Math.toRadians(20.0);
        this.base.func_78792_a(leg4);
        final ModelRenderer bar = new ModelRenderer((ModelBase)this, 238, 40);
        bar.func_78789_a(54.0f, 46.0f, 15.0f, 4, 4, 18);
        this.base.func_78792_a(bar);
        (this.swingy = new ModelRenderer((ModelBase)this, 290, 40)).func_78789_a(-4.0f, -2.0f, -14.0f, 8, 10, 4);
        this.swingy.func_78793_a(24.0f, 30.0f, 30.0f);
        this.base.func_78792_a(this.swingy);
        final ModelRenderer counter = new ModelRenderer((ModelBase)this, 200, 62);
        counter.func_78789_a(-12.0f, 8.0f, -14.0f, 24, 10, 4);
        this.swingy.func_78792_a(counter);
        final ModelRenderer swingy2 = new ModelRenderer((ModelBase)this, 290, 40);
        swingy2.func_78789_a(-4.0f, -2.0f, -2.0f, 8, 10, 4);
        this.swingy.func_78792_a(swingy2);
        final ModelRenderer counter2 = new ModelRenderer((ModelBase)this, 200, 62);
        counter2.func_78789_a(-12.0f, 8.0f, -2.0f, 24, 10, 4);
        this.swingy.func_78792_a(counter2);
        (this.connector = new ModelRenderer((ModelBase)this, 192, 56)).func_78789_a(-1.0f, -1.0f, -12.0f, 2, 24, 2);
        this.base.func_78792_a(this.connector);
        final ModelRenderer connector2 = new ModelRenderer((ModelBase)this, 192, 56);
        connector2.func_78789_a(-1.0f, -1.0f, 6.0f, 2, 24, 2);
        this.connector.func_78792_a(connector2);
        final ModelRenderer out1 = new ModelRenderer((ModelBase)this, 0, 56);
        out1.func_78789_a(48.0f, 0.01f, -0.01f, 16, 16, 16);
        this.base.func_78792_a(out1);
        final ModelRenderer out2 = new ModelRenderer((ModelBase)this, 64, 56);
        out2.func_78789_a(48.0f, 0.01f, 32.01f, 16, 16, 16);
        this.base.func_78792_a(out2);
        final ModelRenderer well = new ModelRenderer((ModelBase)this, 192, 89);
        well.func_78789_a(83.0f, 0.0f, 19.0f, 10, 16, 10);
        this.base.func_78792_a(well);
        final ModelRenderer pipe1 = new ModelRenderer((ModelBase)this, 194, 77);
        pipe1.func_78789_a(59.0f, 8.0f, 21.0f, 24, 6, 6);
        this.base.func_78792_a(pipe1);
        final ModelRenderer pipe2 = new ModelRenderer((ModelBase)this, 140, 94);
        pipe2.func_78789_a(53.0f, 8.0f, 16.0f, 6, 6, 16);
        this.base.func_78792_a(pipe2);
        final ModelRenderer redControlsF2 = new ModelRenderer((ModelBase)this, 0, 0);
        redControlsF2.func_78789_a(2.0f, 8.0f, this.mirror ? 34.0f : 2.0f, 4, 8, 2);
        this.base.func_78792_a(redControlsF2);
        final ModelRenderer redControlsF3 = new ModelRenderer((ModelBase)this, 0, 0);
        redControlsF3.func_78789_a(2.0f, 8.0f, this.mirror ? 44.0f : 12.0f, 4, 8, 2);
        this.base.func_78792_a(redControlsF3);
        final ModelRenderer redControls = new ModelRenderer((ModelBase)this, 0, 0);
        redControls.func_78789_a(0.0f, 16.0f, this.mirror ? 32.0f : 0.0f, 8, 16, 16);
        this.base.func_78792_a(redControls);
        final ModelRenderer powerThing = new ModelRenderer((ModelBase)this, 208, 0);
        powerThing.func_78789_a(0.0f, 8.0f, this.mirror ? 0.0f : 32.0f, 16, 24, 16);
        this.base.func_78792_a(powerThing);
        (this.wellConnector = new ModelRenderer((ModelBase)this, 256, 66)).func_78789_a(-1.0f, 0.0f, -1.0f, 2, 30, 2);
        (this.wellConnector2 = new ModelRenderer((ModelBase)this, 256, 66)).func_78789_a(-1.0f, 0.0f, -1.0f, 2, 16, 2);
        this.base.func_78792_a(this.wellConnector);
        this.base.func_78792_a(this.wellConnector2);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.arm.field_78808_h = (float)Math.toRadians(15.0 * Math.sin(this.ticks / 25.0));
        this.swingy.field_78808_h = (float)(1.5707963267948966 + this.ticks / 25.0);
        final float dist = 8.5f;
        final float sin = (float)Math.sin(this.swingy.field_78808_h);
        final float cos = (float)Math.cos(this.swingy.field_78808_h);
        this.connector.func_78793_a(24.0f - dist * sin, 30.0f + dist * cos, 26.0f);
        if (sin < 0.0f) {
            this.connector.field_78808_h = (float)(1.5707963267948966 + Math.atan(25.0f / (dist * sin)));
        }
        else if (sin > 0.0f) {
            this.connector.field_78808_h = (float)(4.71238898038469 + Math.atan(25.0f / (dist * sin)));
        }
        final float sin2 = (float)Math.sin(this.arm.field_78808_h);
        final float cos2 = (float)Math.cos(this.arm.field_78808_h);
        final float x = 24.0f - dist * sin;
        final float y = 30.0f + dist * cos;
        final float w = 33.0f;
        final float h = 4.0f;
        final float tx = 56.0f + w * -cos2 - h * sin2;
        final float ty = 48.0f + w * -sin2 + h * cos2;
        this.connector.func_78793_a(x, y, 26.0f);
        this.connector.field_78808_h = (float)(4.71238898038469 + Math.atan2(ty - y, tx - x));
        this.wellConnector.func_78793_a(88.0f, 16.0f, 24.0f);
        this.wellConnector2.func_78793_a(88.0f, 16.0f, 24.0f);
        final float w2 = -34.0f;
        final float h2 = -13.0f;
        final float x2 = w2 * -cos2 - h2 * sin2;
        final float y2 = w2 * -sin2 + h2 * cos2;
        final float tx2 = 32.0f;
        final float ty2 = -32.0f;
        this.wellConnector.func_78793_a(56.0f + x2, 48.0f + y2, 24.0f);
        this.wellConnector.field_78808_h = (float)(4.71238898038469 + Math.atan2(ty2 - y2, tx2 - x2));
        this.wellConnector2.func_78793_a(56.0f + x2, 48.0f + y2, 24.0f);
        this.wellConnector2.field_78808_h = (float)(4.71238898038469 + Math.atan2(ty2 - y2, tx2 - x2));
        if (Math.sqrt((tx2 - x2) * (tx2 - x2) + (ty2 - y2) * (ty2 - y2)) <= 16.0) {
            this.wellConnector.field_78807_k = true;
            this.wellConnector2.field_78807_k = false;
        }
        else {
            this.wellConnector2.field_78807_k = true;
            this.wellConnector.field_78807_k = false;
        }
        this.base.func_78785_a(f5);
    }
}
