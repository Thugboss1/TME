// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelLubricantPipes
{
    public static class Crusher extends ModelBase
    {
        private ModelRenderer base;
        private boolean mirror;
        
        public Crusher(final boolean mirror) {
            this.field_78090_t = 16;
            this.field_78089_u = 16;
            this.mirror = mirror;
            (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(20.0f, 8.0f, 9.0f, 12, 2, 2);
            final ModelRenderer p1 = new ModelRenderer((ModelBase)this, 0, 0);
            p1.func_78793_a(20.0f, 9.0f, 10.0f);
            p1.func_78789_a(-1.0f, -1.0f, 0.0f, 12, 2, 2);
            p1.field_78796_g = (float)Math.toRadians(270.0);
            this.base.func_78792_a(p1);
            final ModelRenderer p2 = new ModelRenderer((ModelBase)this, 0, 0);
            p2.func_78793_a(31.0f, 9.0f, -10.0f);
            p2.func_78789_a(-1.0f, -1.0f, 0.0f, 18, 2, 2);
            p2.field_78796_g = (float)Math.toRadians(270.0);
            this.base.func_78792_a(p2);
            final ModelRenderer p3 = new ModelRenderer((ModelBase)this, 0, 0);
            p3.func_78793_a(30.0f, 10.0f, -10.0f);
            p3.func_78789_a(0.0f, -1.0f, -1.0f, 40, 2, 2);
            p3.field_78808_h = (float)Math.toRadians(90.0);
            this.base.func_78792_a(p3);
            final ModelRenderer p4 = new ModelRenderer((ModelBase)this, 0, 0);
            p4.func_78789_a(31.0f, 8.0f, 5.0f, 1, 2, 2);
            this.base.func_78792_a(p4);
            final ModelRenderer p5 = new ModelRenderer((ModelBase)this, 0, 0);
            p5.func_78789_a(23.0f, 48.0f, -11.0f, 6, 2, 2);
            this.base.func_78792_a(p5);
            final ModelRenderer p6 = new ModelRenderer((ModelBase)this, 0, 0);
            p6.func_78789_a(8.0f, 8.0f, 19.0f, 10, 2, 2);
            this.base.func_78792_a(p6);
            final ModelRenderer p7 = new ModelRenderer((ModelBase)this, 0, 0);
            p7.func_78793_a(8.0f, 9.0f, 17.0f);
            p7.func_78789_a(-1.0f, -1.0f, 0.0f, 5, 2, 2);
            p7.field_78796_g = (float)Math.toRadians(270.0);
            this.base.func_78792_a(p7);
            final ModelRenderer p8 = new ModelRenderer((ModelBase)this, 0, 0);
            p8.func_78793_a(7.0f, 10.0f, 17.0f);
            p8.func_78789_a(0.0f, -1.0f, -1.0f, 14, 2, 2);
            p8.field_78808_h = (float)Math.toRadians(90.0);
            this.base.func_78792_a(p8);
        }
        
        public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
            this.base.func_78785_a(f5);
        }
    }
    
    public static class Excavator extends ModelBase
    {
        private ModelRenderer base;
        private boolean mirror;
        
        public Excavator(final boolean mirror) {
            this.field_78090_t = 16;
            this.field_78089_u = 16;
            this.mirror = mirror;
            if (mirror) {
                (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(51.0f, 8.0f, 6.0f, 20, 2, 2);
                final ModelRenderer p1 = new ModelRenderer((ModelBase)this, 0, 0);
                p1.func_78793_a(71.0f, 9.0f, 1.0f);
                p1.func_78789_a(-1.0f, -1.0f, 0.0f, 6, 2, 2);
                p1.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p1);
                final ModelRenderer p2 = new ModelRenderer((ModelBase)this, 0, 0);
                p2.func_78793_a(53.0f, 9.0f, 3.0f);
                p2.func_78789_a(-1.0f, -1.0f, 0.0f, 4, 2, 2);
                p2.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p2);
                final ModelRenderer p3 = new ModelRenderer((ModelBase)this, 0, 0);
                p3.func_78793_a(52.0f, 10.0f, 3.0f);
                p3.func_78789_a(0.0f, -1.0f, -1.0f, 6, 2, 2);
                p3.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p3);
                final ModelRenderer p4 = new ModelRenderer((ModelBase)this, 0, 0);
                p4.func_78793_a(52.0f, 32.0f, 8.0f);
                p4.func_78789_a(0.0f, -1.0f, -1.0f, 9, 2, 2);
                p4.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p4);
                final ModelRenderer p5 = new ModelRenderer((ModelBase)this, 0, 0);
                p5.func_78789_a(48.0f, 39.0f, 7.0f, 3, 2, 2);
                this.base.func_78792_a(p5);
                final ModelRenderer p6 = new ModelRenderer((ModelBase)this, 0, 0);
                p6.func_78793_a(52.0f, 16.0f, -1.0f);
                p6.func_78789_a(0.0f, -1.0f, -1.0f, 18, 2, 2);
                p6.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p6);
                final ModelRenderer p7 = new ModelRenderer((ModelBase)this, 0, 0);
                p7.func_78793_a(53.0f, 15.0f, -1.0f);
                p7.func_78789_a(-1.0f, -1.0f, 0.0f, 4, 2, 2);
                p7.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p7);
                final ModelRenderer p8 = new ModelRenderer((ModelBase)this, 0, 0);
                p8.func_78793_a(53.0f, 33.0f, 1.0f);
                p8.func_78789_a(-1.0f, -1.0f, 0.0f, 7, 2, 2);
                p8.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p8);
                final ModelRenderer p9 = new ModelRenderer((ModelBase)this, 0, 0);
                p9.func_78789_a(48.0f, 39.0f, 39.0f, 3, 2, 2);
                this.base.func_78792_a(p9);
                final ModelRenderer p10 = new ModelRenderer((ModelBase)this, 0, 0);
                p10.func_78793_a(75.0f, 9.0f, 1.0f);
                p10.func_78789_a(-1.0f, -1.0f, 0.0f, 2, 2, 2);
                p10.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p10);
                final ModelRenderer p11 = new ModelRenderer((ModelBase)this, 0, 0);
                p11.func_78789_a(73.0f, 8.0f, 2.0f, 16, 2, 2);
                this.base.func_78792_a(p11);
                final ModelRenderer p12 = new ModelRenderer((ModelBase)this, 0, 0);
                p12.func_78793_a(89.0f, 9.0f, 5.0f);
                p12.func_78789_a(-1.0f, -1.0f, 0.0f, 4, 2, 2);
                p12.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p12);
            }
            else {
                (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(51.0f, 8.0f, 40.0f, 20, 2, 2);
                final ModelRenderer p1 = new ModelRenderer((ModelBase)this, 0, 0);
                p1.func_78793_a(71.0f, 9.0f, 43.0f);
                p1.func_78789_a(-1.0f, -1.0f, 0.0f, 6, 2, 2);
                p1.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p1);
                final ModelRenderer p2 = new ModelRenderer((ModelBase)this, 0, 0);
                p2.func_78793_a(53.0f, 9.0f, 43.0f);
                p2.func_78789_a(-1.0f, -1.0f, 0.0f, 4, 2, 2);
                p2.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p2);
                final ModelRenderer p3 = new ModelRenderer((ModelBase)this, 0, 0);
                p3.func_78793_a(52.0f, 10.0f, 45.0f);
                p3.func_78789_a(0.0f, -1.0f, -1.0f, 6, 2, 2);
                p3.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p3);
                final ModelRenderer p4 = new ModelRenderer((ModelBase)this, 0, 0);
                p4.func_78793_a(52.0f, 32.0f, 40.0f);
                p4.func_78789_a(0.0f, -1.0f, -1.0f, 9, 2, 2);
                p4.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p4);
                final ModelRenderer p5 = new ModelRenderer((ModelBase)this, 0, 0);
                p5.func_78789_a(48.0f, 39.0f, 39.0f, 3, 2, 2);
                this.base.func_78792_a(p5);
                final ModelRenderer p6 = new ModelRenderer((ModelBase)this, 0, 0);
                p6.func_78793_a(52.0f, 16.0f, 49.0f);
                p6.func_78789_a(0.0f, -1.0f, -1.0f, 18, 2, 2);
                p6.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p6);
                final ModelRenderer p7 = new ModelRenderer((ModelBase)this, 0, 0);
                p7.func_78793_a(53.0f, 15.0f, 47.0f);
                p7.func_78789_a(-1.0f, -1.0f, 0.0f, 4, 2, 2);
                p7.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p7);
                final ModelRenderer p8 = new ModelRenderer((ModelBase)this, 0, 0);
                p8.func_78793_a(53.0f, 33.0f, 42.0f);
                p8.func_78789_a(-1.0f, -1.0f, 0.0f, 7, 2, 2);
                p8.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p8);
                final ModelRenderer p9 = new ModelRenderer((ModelBase)this, 0, 0);
                p9.func_78789_a(48.0f, 39.0f, 39.0f, 3, 2, 2);
                this.base.func_78792_a(p9);
                final ModelRenderer p10 = new ModelRenderer((ModelBase)this, 0, 0);
                p10.func_78793_a(75.0f, 9.0f, 47.0f);
                p10.func_78789_a(-1.0f, -1.0f, 0.0f, 2, 2, 2);
                p10.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p10);
                final ModelRenderer p11 = new ModelRenderer((ModelBase)this, 0, 0);
                p11.func_78789_a(73.0f, 8.0f, 44.0f, 16, 2, 2);
                this.base.func_78792_a(p11);
                final ModelRenderer p12 = new ModelRenderer((ModelBase)this, 0, 0);
                p12.func_78793_a(89.0f, 9.0f, 41.0f);
                p12.func_78789_a(-1.0f, -1.0f, 0.0f, 4, 2, 2);
                p12.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p12);
            }
        }
        
        public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
            this.base.func_78785_a(f5);
        }
    }
    
    public static class Pumpjack extends ModelBase
    {
        private ModelRenderer base;
        boolean mirror;
        
        public Pumpjack(final boolean mirror) {
            this.mirror = false;
            this.field_78090_t = 16;
            this.field_78089_u = 16;
            this.mirror = mirror;
            if (mirror) {
                (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(21.0f, 8.0f, 12.0f, 15, 2, 2);
                final ModelRenderer p1 = new ModelRenderer((ModelBase)this, 0, 0);
                p1.func_78793_a(23.0f, 9.0f, 1.0f);
                p1.func_78789_a(-1.0f, -1.0f, 0.0f, 12, 2, 2);
                p1.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p1);
                final ModelRenderer p2 = new ModelRenderer((ModelBase)this, 0, 0);
                p2.func_78793_a(38.0f, 9.0f, 13.0f);
                p2.func_78789_a(-1.0f, -1.0f, 0.0f, 13, 2, 2);
                p2.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p2);
                final ModelRenderer p3 = new ModelRenderer((ModelBase)this, 0, 0);
                p3.func_78789_a(34.0f, 8.0f, 23.0f, 2, 2, 2);
                this.base.func_78792_a(p3);
                final ModelRenderer p4 = new ModelRenderer((ModelBase)this, 0, 0);
                p4.func_78793_a(33.0f, 8.0f, 24.0f);
                p4.func_78789_a(0.0f, -1.0f, -1.0f, 30, 2, 2);
                p4.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p4);
                final ModelRenderer p5 = new ModelRenderer((ModelBase)this, 0, 0);
                p5.func_78789_a(24.0f, 36.0f, 23.0f, 8, 2, 2);
                this.base.func_78792_a(p5);
                final ModelRenderer p6 = new ModelRenderer((ModelBase)this, 0, 0);
                p6.func_78793_a(26.0f, 9.01f, 0.0f);
                p6.func_78789_a(0.0f, -1.0f, -1.0f, 9, 2, 2);
                p6.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p6);
                final ModelRenderer p7 = new ModelRenderer((ModelBase)this, 0, 0);
                p7.func_78789_a(25.0f, 8.0f, 8.5f, 18, 2, 2);
                this.base.func_78792_a(p7);
                final ModelRenderer leg1 = new ModelRenderer((ModelBase)this, 176, 56);
                leg1.func_78793_a(42.4f, 8.0f, 12.0f);
                leg1.field_78795_f = (float)Math.toRadians(10.0);
                leg1.field_78796_g = (float)Math.toRadians(20.0);
                leg1.field_78808_h = (float)Math.toRadians(-15.0);
                this.base.func_78792_a(leg1);
                final ModelRenderer leg2 = new ModelRenderer((ModelBase)this, 176, 56);
                leg2.func_78789_a(1.0f, -1.0f, -4.0f, 38, 2, 2);
                leg2.field_78808_h = (float)Math.toRadians(90.0);
                leg1.func_78792_a(leg2);
                final ModelRenderer p8 = new ModelRenderer((ModelBase)this, 0, 0);
                p8.func_78793_a(52.5f, 43.3f, 14.7f);
                p8.func_78789_a(0.0f, 0.0f, 0.0f, 4, 2, 2);
                p8.field_78796_g = (float)Math.toRadians(30.0);
                this.base.func_78792_a(p8);
                final ModelRenderer p9 = new ModelRenderer((ModelBase)this, 0, 0);
                p9.func_78793_a(55.0f, 43.3f, 13.0f);
                p9.func_78789_a(0.0f, -2.0f, 0.0f, 6, 2, 2);
                p9.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p9);
            }
            else {
                (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(21.0f, 8.0f, 34.0f, 15, 2, 2);
                final ModelRenderer p1 = new ModelRenderer((ModelBase)this, 0, 0);
                p1.func_78793_a(23.0f, 9.0f, 37.0f);
                p1.func_78789_a(-1.0f, -1.0f, 0.0f, 12, 2, 2);
                p1.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p1);
                final ModelRenderer p2 = new ModelRenderer((ModelBase)this, 0, 0);
                p2.func_78793_a(38.0f, 9.0f, 24.0f);
                p2.func_78789_a(-1.0f, -1.0f, 0.0f, 13, 2, 2);
                p2.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p2);
                final ModelRenderer p3 = new ModelRenderer((ModelBase)this, 0, 0);
                p3.func_78789_a(34.0f, 8.0f, 23.0f, 2, 2, 2);
                this.base.func_78792_a(p3);
                final ModelRenderer p4 = new ModelRenderer((ModelBase)this, 0, 0);
                p4.func_78793_a(33.0f, 8.0f, 24.0f);
                p4.func_78789_a(0.0f, -1.0f, -1.0f, 30, 2, 2);
                p4.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p4);
                final ModelRenderer p5 = new ModelRenderer((ModelBase)this, 0, 0);
                p5.func_78789_a(24.0f, 36.0f, 23.0f, 8, 2, 2);
                this.base.func_78792_a(p5);
                final ModelRenderer p6 = new ModelRenderer((ModelBase)this, 0, 0);
                p6.func_78793_a(26.0f, 9.01f, 0.0f);
                p6.func_78789_a(39.0f, -1.0f, -1.0f, 9, 2, 2);
                p6.field_78796_g = (float)Math.toRadians(270.0);
                this.base.func_78792_a(p6);
                final ModelRenderer p7 = new ModelRenderer((ModelBase)this, 0, 0);
                p7.func_78789_a(25.0f, 8.0f, 38.5f, 18, 2, 2);
                this.base.func_78792_a(p7);
                final ModelRenderer leg1 = new ModelRenderer((ModelBase)this, 176, 56);
                leg1.func_78793_a(42.4f, 8.0f, 36.0f);
                leg1.field_78795_f = (float)Math.toRadians(-10.0);
                leg1.field_78796_g = (float)Math.toRadians(-20.0);
                leg1.field_78808_h = (float)Math.toRadians(-15.0);
                this.base.func_78792_a(leg1);
                final ModelRenderer leg2 = new ModelRenderer((ModelBase)this, 176, 56);
                leg2.func_78789_a(1.0f, -1.0f, 3.0f, 38, 2, 2);
                leg2.field_78808_h = (float)Math.toRadians(90.0);
                leg1.func_78792_a(leg2);
                final ModelRenderer p8 = new ModelRenderer((ModelBase)this, 0, 0);
                p8.func_78793_a(53.0f, 43.3f, 31.7f);
                p8.func_78789_a(0.0f, 0.0f, 0.0f, 4, 2, 2);
                p8.field_78796_g = (float)Math.toRadians(-30.0);
                this.base.func_78792_a(p8);
                final ModelRenderer p9 = new ModelRenderer((ModelBase)this, 0, 0);
                p9.func_78793_a(55.0f, 43.3f, 33.0f);
                p9.func_78789_a(0.0f, -2.0f, 0.0f, 6, 2, 2);
                p9.field_78808_h = (float)Math.toRadians(90.0);
                this.base.func_78792_a(p9);
            }
        }
        
        public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
            this.base.func_78785_a(f5);
        }
    }
    
    public static class Base extends ModelBase
    {
        private ModelRenderer base;
        private ModelRenderer tank;
        private ModelRenderer plunger;
        
        public Base() {
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            (this.tank = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(3.0f, 14.0f, 3.0f, 10, 17, 10);
            (this.base = new ModelRenderer((ModelBase)this, 24, 42)).func_78789_a(12.0f, 8.0f, 5.0f, 4, 2, 2);
            final ModelRenderer tankSide1 = new ModelRenderer((ModelBase)this, 32, 46);
            tankSide1.func_78789_a(3.0f, 14.01f, 2.99f, 10, 17, 1);
            this.base.func_78792_a(tankSide1);
            final ModelRenderer tankSide2 = new ModelRenderer((ModelBase)this, 32, 46);
            tankSide2.func_78789_a(3.0f, 14.01f, 12.01f, 10, 17, 1);
            this.base.func_78792_a(tankSide2);
            final ModelRenderer tankSide3 = new ModelRenderer((ModelBase)this, 32, 46);
            tankSide3.func_78793_a(2.99f, 14.01f, 13.0f);
            tankSide3.field_78796_g = (float)Math.toRadians(90.0);
            tankSide3.func_78789_a(0.0f, 0.0f, 0.0f, 10, 17, 1);
            this.base.func_78792_a(tankSide3);
            final ModelRenderer tankSide4 = new ModelRenderer((ModelBase)this, 32, 46);
            tankSide4.func_78793_a(12.01f, 14.01f, 13.0f);
            tankSide4.field_78796_g = (float)Math.toRadians(90.0);
            tankSide4.func_78789_a(0.0f, 0.0f, 0.0f, 10, 17, 1);
            this.base.func_78792_a(tankSide4);
            final ModelRenderer p2 = new ModelRenderer((ModelBase)this, 24, 42);
            p2.func_78789_a(12.0f, 8.0f, 9.0f, 4, 2, 2);
            this.base.func_78792_a(p2);
            final ModelRenderer p3 = new ModelRenderer((ModelBase)this, 0, 28);
            p3.func_78789_a(2.0f, 12.0f, 2.0f, 12, 2, 12);
            this.base.func_78792_a(p3);
            final ModelRenderer p4 = new ModelRenderer((ModelBase)this, 0, 42);
            p4.func_78789_a(4.0f, 7.0f, 4.0f, 8, 5, 8);
            this.base.func_78792_a(p4);
            final ModelRenderer p5 = new ModelRenderer((ModelBase)this, 32, 19);
            p5.func_78789_a(4.0f, 31.0f, 4.0f, 8, 1, 8);
            this.base.func_78792_a(p5);
            final ModelRenderer leg1 = new ModelRenderer((ModelBase)this, 48, 28);
            leg1.func_78793_a(2.0f, 0.0f, 2.0f);
            leg1.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 12, 3);
            leg1.field_78796_g = (float)Math.toRadians(45.0);
            leg1.field_78795_f = (float)Math.toRadians(9.5);
            this.base.func_78792_a(leg1);
            final ModelRenderer leg2 = new ModelRenderer((ModelBase)this, 48, 28);
            leg2.func_78793_a(2.0f, 0.0f, 14.0f);
            leg2.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 12, 3);
            leg2.field_78796_g = (float)Math.toRadians(135.0);
            leg2.field_78795_f = (float)Math.toRadians(9.5);
            this.base.func_78792_a(leg2);
            final ModelRenderer leg3 = new ModelRenderer((ModelBase)this, 48, 28);
            leg3.func_78793_a(14.0f, 0.0f, 14.0f);
            leg3.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 12, 3);
            leg3.field_78796_g = (float)Math.toRadians(225.0);
            leg3.field_78795_f = (float)Math.toRadians(9.5);
            this.base.func_78792_a(leg3);
            final ModelRenderer leg4 = new ModelRenderer((ModelBase)this, 48, 28);
            leg4.func_78793_a(14.0f, 0.0f, 2.0f);
            leg4.func_78789_a(-1.5f, 0.0f, -1.5f, 3, 12, 3);
            leg4.field_78796_g = (float)Math.toRadians(315.0);
            leg4.field_78795_f = (float)Math.toRadians(9.5);
            this.base.func_78792_a(leg4);
            final ModelRenderer connector1 = new ModelRenderer((ModelBase)this, 40, 0);
            connector1.func_78789_a(3.0f, 9.0f, 1.75f, 10, 2, 2);
            this.base.func_78792_a(connector1);
            final ModelRenderer connector2 = new ModelRenderer((ModelBase)this, 40, 0);
            connector2.func_78789_a(3.0f, 9.0f, 12.25f, 10, 2, 2);
            this.base.func_78792_a(connector2);
            final ModelRenderer connector3 = new ModelRenderer((ModelBase)this, 40, 4);
            connector3.func_78789_a(1.75f, 9.0f, 3.0f, 2, 2, 10);
            this.base.func_78792_a(connector3);
            final ModelRenderer connector4 = new ModelRenderer((ModelBase)this, 40, 0);
            connector4.func_78789_a(3.0f, 3.5f, 1.0f, 10, 2, 2);
            this.base.func_78792_a(connector4);
            final ModelRenderer connector5 = new ModelRenderer((ModelBase)this, 40, 0);
            connector5.func_78789_a(3.0f, 3.5f, 13.0f, 10, 2, 2);
            this.base.func_78792_a(connector5);
            final ModelRenderer connector6 = new ModelRenderer((ModelBase)this, 40, 4);
            connector6.func_78789_a(1.0f, 3.5f, 3.0f, 2, 2, 10);
            this.base.func_78792_a(connector6);
            final ModelRenderer connector7 = new ModelRenderer((ModelBase)this, 40, 4);
            connector7.func_78789_a(13.0f, 3.5f, 3.0f, 2, 2, 10);
            this.base.func_78792_a(connector7);
            (this.plunger = new ModelRenderer((ModelBase)this, 23, 46)).func_78789_a(3.5f, 27.0f, 3.5f, 9, 2, 9);
        }
        
        public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
            this.base.func_78785_a(f5);
        }
        
        public void renderTank(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
            this.tank.func_78785_a(f5);
        }
        
        public void renderPlunger(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
            this.plunger.func_78785_a(f5);
        }
    }
}
