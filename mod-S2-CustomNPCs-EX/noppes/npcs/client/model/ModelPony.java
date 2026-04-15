// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import java.awt.image.BufferedImage;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import java.awt.Color;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import noppes.npcs.entity.EntityNpcPony;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPony extends ModelBase
{
    private boolean rainboom;
    private float WingRotateAngleX;
    private float WingRotateAngleY;
    private float WingRotateAngleZ;
    private float TailRotateAngleY;
    public ModelRenderer Head;
    public ModelRenderer[] Headpiece;
    public ModelRenderer Helmet;
    public ModelRenderer Body;
    public ModelPlaneRenderer[] Bodypiece;
    public ModelRenderer RightArm;
    public ModelRenderer LeftArm;
    public ModelRenderer RightLeg;
    public ModelRenderer LeftLeg;
    public ModelRenderer unicornarm;
    public ModelPlaneRenderer[] Tail;
    public ModelRenderer[] LeftWing;
    public ModelRenderer[] RightWing;
    public ModelRenderer[] LeftWingExt;
    public ModelRenderer[] RightWingExt;
    public boolean isPegasus;
    public boolean isUnicorn;
    public boolean isFlying;
    public boolean isGlow;
    public boolean isSleeping;
    public boolean isSneak;
    public boolean aimedBow;
    public int heldItemRight;
    
    public ModelPony(final float f) {
        this.init(f, 0.0f);
    }
    
    public void init(final float strech, final float f) {
        final float f2 = 0.0f;
        final float f3 = 0.0f;
        final float f4 = 0.0f;
        (this.Head = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-4.0f, -4.0f, -6.0f, 8, 8, 8, strech);
        this.Head.func_78793_a(f2, f3 + f, f4);
        this.Headpiece = new ModelRenderer[3];
        (this.Headpiece[0] = new ModelRenderer((ModelBase)this, 12, 16)).func_78790_a(-4.0f, -6.0f, -1.0f, 2, 2, 2, strech);
        this.Headpiece[0].func_78793_a(f2, f3 + f, f4);
        (this.Headpiece[1] = new ModelRenderer((ModelBase)this, 12, 16)).func_78790_a(2.0f, -6.0f, -1.0f, 2, 2, 2, strech);
        this.Headpiece[1].func_78793_a(f2, f3 + f, f4);
        (this.Headpiece[2] = new ModelRenderer((ModelBase)this, 56, 0)).func_78790_a(-0.5f, -10.0f, -4.0f, 1, 4, 1, strech);
        this.Headpiece[2].func_78793_a(f2, f3 + f, f4);
        (this.Helmet = new ModelRenderer((ModelBase)this, 32, 0)).func_78790_a(-4.0f, -4.0f, -6.0f, 8, 8, 8, strech + 0.5f);
        this.Helmet.func_78793_a(f2, f3, f4);
        final float f5 = 0.0f;
        final float f6 = 0.0f;
        final float f7 = 0.0f;
        (this.Body = new ModelRenderer((ModelBase)this, 16, 16)).func_78790_a(-4.0f, 4.0f, -2.0f, 8, 8, 4, strech);
        this.Body.func_78793_a(f5, f6 + f, f7);
        this.Bodypiece = new ModelPlaneRenderer[13];
        (this.Bodypiece[0] = new ModelPlaneRenderer(this, 24, 0)).addSidePlane(-4.0f, 4.0f, 2.0f, 8, 8, strech);
        this.Bodypiece[0].func_78793_a(f5, f6 + f, f7);
        (this.Bodypiece[1] = new ModelPlaneRenderer(this, 24, 0)).addSidePlane(4.0f, 4.0f, 2.0f, 8, 8, strech);
        this.Bodypiece[1].func_78793_a(f5, f6 + f, f7);
        (this.Bodypiece[2] = new ModelPlaneRenderer(this, 24, 0)).addTopPlane(-4.0f, 4.0f, 2.0f, 8, 8, strech);
        this.Bodypiece[2].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[3] = new ModelPlaneRenderer(this, 24, 0)).addTopPlane(-4.0f, 12.0f, 2.0f, 8, 8, strech);
        this.Bodypiece[3].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[4] = new ModelPlaneRenderer(this, 0, 20)).addSidePlane(-4.0f, 4.0f, 10.0f, 8, 4, strech);
        this.Bodypiece[4].func_78793_a(f5, f6 + f, f7);
        (this.Bodypiece[5] = new ModelPlaneRenderer(this, 0, 20)).addSidePlane(4.0f, 4.0f, 10.0f, 8, 4, strech);
        this.Bodypiece[5].func_78793_a(f5, f6 + f, f7);
        (this.Bodypiece[6] = new ModelPlaneRenderer(this, 24, 0)).addTopPlane(-4.0f, 4.0f, 10.0f, 8, 4, strech);
        this.Bodypiece[6].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[7] = new ModelPlaneRenderer(this, 24, 0)).addTopPlane(-4.0f, 12.0f, 10.0f, 8, 4, strech);
        this.Bodypiece[7].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[8] = new ModelPlaneRenderer(this, 24, 0)).addBackPlane(-4.0f, 4.0f, 14.0f, 8, 8, strech);
        this.Bodypiece[8].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[9] = new ModelPlaneRenderer(this, 32, 0)).addTopPlane(-1.0f, 10.0f, 8.0f, 2, 6, strech);
        this.Bodypiece[9].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[10] = new ModelPlaneRenderer(this, 32, 0)).addTopPlane(-1.0f, 12.0f, 8.0f, 2, 6, strech);
        this.Bodypiece[10].func_78793_a(f2, f3 + f, f4);
        this.Bodypiece[11] = new ModelPlaneRenderer(this, 32, 0);
        this.Bodypiece[11].field_78809_i = true;
        this.Bodypiece[11].addSidePlane(-1.0f, 10.0f, 8.0f, 2, 6, strech);
        this.Bodypiece[11].func_78793_a(f2, f3 + f, f4);
        (this.Bodypiece[12] = new ModelPlaneRenderer(this, 32, 0)).addSidePlane(1.0f, 10.0f, 8.0f, 2, 6, strech);
        this.Bodypiece[12].func_78793_a(f2, f3 + f, f4);
        (this.RightArm = new ModelRenderer((ModelBase)this, 40, 16)).func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.RightArm.func_78793_a(-3.0f, 8.0f + f, 0.0f);
        this.LeftArm = new ModelRenderer((ModelBase)this, 40, 16);
        this.LeftArm.field_78809_i = true;
        this.LeftArm.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.LeftArm.func_78793_a(3.0f, 8.0f + f, 0.0f);
        (this.RightLeg = new ModelRenderer((ModelBase)this, 40, 16)).func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.RightLeg.func_78793_a(-3.0f, 0.0f + f, 0.0f);
        this.LeftLeg = new ModelRenderer((ModelBase)this, 40, 16);
        this.LeftLeg.field_78809_i = true;
        this.LeftLeg.func_78790_a(-2.0f, 4.0f, -2.0f, 4, 12, 4, strech);
        this.LeftLeg.func_78793_a(3.0f, 0.0f + f, 0.0f);
        (this.unicornarm = new ModelRenderer((ModelBase)this, 40, 16)).func_78790_a(-3.0f, -2.0f, -2.0f, 4, 12, 4, strech);
        this.unicornarm.func_78793_a(-5.0f, 2.0f + f, 0.0f);
        final float f8 = 0.0f;
        final float f9 = 8.0f;
        final float f10 = -14.0f;
        final float f11 = 0.0f - f8;
        final float f12 = 10.0f - f9;
        final float f13 = 0.0f;
        this.Tail = new ModelPlaneRenderer[10];
        (this.Tail[0] = new ModelPlaneRenderer(this, 32, 0)).addTopPlane(-2.0f + f8, -7.0f + f9, 16.0f + f10, 4, 4, strech);
        this.Tail[0].func_78793_a(f11, f12 + f, f13);
        (this.Tail[1] = new ModelPlaneRenderer(this, 32, 0)).addTopPlane(-2.0f + f8, 9.0f + f9, 16.0f + f10, 4, 4, strech);
        this.Tail[1].func_78793_a(f11, f12 + f, f13);
        (this.Tail[2] = new ModelPlaneRenderer(this, 32, 0)).addBackPlane(-2.0f + f8, -7.0f + f9, 16.0f + f10, 4, 8, strech);
        this.Tail[2].func_78793_a(f11, f12 + f, f13);
        (this.Tail[3] = new ModelPlaneRenderer(this, 32, 0)).addBackPlane(-2.0f + f8, -7.0f + f9, 20.0f + f10, 4, 8, strech);
        this.Tail[3].func_78793_a(f11, f12 + f, f13);
        (this.Tail[4] = new ModelPlaneRenderer(this, 32, 0)).addBackPlane(-2.0f + f8, 1.0f + f9, 16.0f + f10, 4, 8, strech);
        this.Tail[4].func_78793_a(f11, f12 + f, f13);
        (this.Tail[5] = new ModelPlaneRenderer(this, 32, 0)).addBackPlane(-2.0f + f8, 1.0f + f9, 20.0f + f10, 4, 8, strech);
        this.Tail[5].func_78793_a(f11, f12 + f, f13);
        this.Tail[6] = new ModelPlaneRenderer(this, 36, 0);
        this.Tail[6].field_78809_i = true;
        this.Tail[6].addSidePlane(2.0f + f8, -7.0f + f9, 16.0f + f10, 8, 4, strech);
        this.Tail[6].func_78793_a(f11, f12 + f, f13);
        (this.Tail[7] = new ModelPlaneRenderer(this, 36, 0)).addSidePlane(-2.0f + f8, -7.0f + f9, 16.0f + f10, 8, 4, strech);
        this.Tail[7].func_78793_a(f11, f12 + f, f13);
        this.Tail[8] = new ModelPlaneRenderer(this, 36, 0);
        this.Tail[8].field_78809_i = true;
        this.Tail[8].addSidePlane(2.0f + f8, 1.0f + f9, 16.0f + f10, 8, 4, strech);
        this.Tail[8].func_78793_a(f11, f12 + f, f13);
        (this.Tail[9] = new ModelPlaneRenderer(this, 36, 0)).addSidePlane(-2.0f + f8, 1.0f + f9, 16.0f + f10, 8, 4, strech);
        this.Tail[9].func_78793_a(f11, f12 + f, f13);
        this.TailRotateAngleY = this.Tail[0].field_78796_g;
        this.TailRotateAngleY = this.Tail[0].field_78796_g;
        final float f14 = 0.0f;
        final float f15 = 0.0f;
        final float f16 = 0.0f;
        (this.LeftWing = new ModelRenderer[3])[0] = new ModelRenderer((ModelBase)this, 56, 16);
        this.LeftWing[0].field_78809_i = true;
        this.LeftWing[0].func_78790_a(4.0f, 5.0f, 2.0f, 2, 6, 2, strech);
        this.LeftWing[0].func_78793_a(f14, f15 + f, f16);
        this.LeftWing[1] = new ModelRenderer((ModelBase)this, 56, 16);
        this.LeftWing[1].field_78809_i = true;
        this.LeftWing[1].func_78790_a(4.0f, 5.0f, 4.0f, 2, 8, 2, strech);
        this.LeftWing[1].func_78793_a(f14, f15 + f, f16);
        this.LeftWing[2] = new ModelRenderer((ModelBase)this, 56, 16);
        this.LeftWing[2].field_78809_i = true;
        this.LeftWing[2].func_78790_a(4.0f, 5.0f, 6.0f, 2, 6, 2, strech);
        this.LeftWing[2].func_78793_a(f14, f15 + f, f16);
        this.RightWing = new ModelRenderer[3];
        (this.RightWing[0] = new ModelRenderer((ModelBase)this, 56, 16)).func_78790_a(-6.0f, 5.0f, 2.0f, 2, 6, 2, strech);
        this.RightWing[0].func_78793_a(f14, f15 + f, f16);
        (this.RightWing[1] = new ModelRenderer((ModelBase)this, 56, 16)).func_78790_a(-6.0f, 5.0f, 4.0f, 2, 8, 2, strech);
        this.RightWing[1].func_78793_a(f14, f15 + f, f16);
        (this.RightWing[2] = new ModelRenderer((ModelBase)this, 56, 16)).func_78790_a(-6.0f, 5.0f, 6.0f, 2, 6, 2, strech);
        this.RightWing[2].func_78793_a(f14, f15 + f, f16);
        final float f17 = f2 + 4.5f;
        final float f18 = f3 + 5.0f;
        final float f19 = f4 + 6.0f;
        (this.LeftWingExt = new ModelRenderer[7])[0] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[0].field_78809_i = true;
        this.LeftWingExt[0].func_78790_a(0.0f, 0.0f, 0.0f, 1, 8, 2, strech + 0.1f);
        this.LeftWingExt[0].func_78793_a(f17, f18 + f, f19);
        this.LeftWingExt[1] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[1].field_78809_i = true;
        this.LeftWingExt[1].func_78790_a(0.0f, 8.0f, 0.0f, 1, 6, 2, strech + 0.1f);
        this.LeftWingExt[1].func_78793_a(f17, f18 + f, f19);
        this.LeftWingExt[2] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[2].field_78809_i = true;
        this.LeftWingExt[2].func_78790_a(0.0f, -1.2f, -0.2f, 1, 8, 2, strech - 0.2f);
        this.LeftWingExt[2].func_78793_a(f17, f18 + f, f19);
        this.LeftWingExt[3] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[3].field_78809_i = true;
        this.LeftWingExt[3].func_78790_a(0.0f, 1.8f, 1.3f, 1, 8, 2, strech - 0.1f);
        this.LeftWingExt[3].func_78793_a(f17, f18 + f, f19);
        this.LeftWingExt[4] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[4].field_78809_i = true;
        this.LeftWingExt[4].func_78790_a(0.0f, 5.0f, 2.0f, 1, 8, 2, strech);
        this.LeftWingExt[4].func_78793_a(f17, f18 + f, f19);
        this.LeftWingExt[5] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[5].field_78809_i = true;
        this.LeftWingExt[5].func_78790_a(0.0f, 0.0f, -0.2f, 1, 6, 2, strech + 0.3f);
        this.LeftWingExt[5].func_78793_a(f17, f18 + f, f19);
        this.LeftWingExt[6] = new ModelRenderer((ModelBase)this, 56, 19);
        this.LeftWingExt[6].field_78809_i = true;
        this.LeftWingExt[6].func_78790_a(0.0f, 0.0f, 0.2f, 1, 3, 2, strech + 0.2f);
        this.LeftWingExt[6].func_78793_a(f17, f18 + f, f19);
        final float f20 = f2 - 4.5f;
        final float f21 = f3 + 5.0f;
        final float f22 = f4 + 6.0f;
        (this.RightWingExt = new ModelRenderer[7])[0] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[0].field_78809_i = true;
        this.RightWingExt[0].func_78790_a(0.0f, 0.0f, 0.0f, 1, 8, 2, strech + 0.1f);
        this.RightWingExt[0].func_78793_a(f20, f21 + f, f22);
        this.RightWingExt[1] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[1].field_78809_i = true;
        this.RightWingExt[1].func_78790_a(0.0f, 8.0f, 0.0f, 1, 6, 2, strech + 0.1f);
        this.RightWingExt[1].func_78793_a(f20, f21 + f, f22);
        this.RightWingExt[2] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[2].field_78809_i = true;
        this.RightWingExt[2].func_78790_a(0.0f, -1.2f, -0.2f, 1, 8, 2, strech - 0.2f);
        this.RightWingExt[2].func_78793_a(f20, f21 + f, f22);
        this.RightWingExt[3] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[3].field_78809_i = true;
        this.RightWingExt[3].func_78790_a(0.0f, 1.8f, 1.3f, 1, 8, 2, strech - 0.1f);
        this.RightWingExt[3].func_78793_a(f20, f21 + f, f22);
        this.RightWingExt[4] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[4].field_78809_i = true;
        this.RightWingExt[4].func_78790_a(0.0f, 5.0f, 2.0f, 1, 8, 2, strech);
        this.RightWingExt[4].func_78793_a(f20, f21 + f, f22);
        this.RightWingExt[5] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[5].field_78809_i = true;
        this.RightWingExt[5].func_78790_a(0.0f, 0.0f, -0.2f, 1, 6, 2, strech + 0.3f);
        this.RightWingExt[5].func_78793_a(f20, f21 + f, f22);
        this.RightWingExt[6] = new ModelRenderer((ModelBase)this, 56, 19);
        this.RightWingExt[6].field_78809_i = true;
        this.RightWingExt[6].func_78790_a(0.0f, 0.0f, 0.2f, 1, 3, 2, strech + 0.2f);
        this.RightWingExt[6].func_78793_a(f20, f21 + f, f22);
        this.WingRotateAngleX = this.LeftWingExt[0].field_78795_f;
        this.WingRotateAngleY = this.LeftWingExt[0].field_78796_g;
        this.WingRotateAngleZ = this.LeftWingExt[0].field_78808_h;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        final EntityNPCInterface npc = (EntityNPCInterface)entity;
        this.field_78093_q = npc.func_184218_aH();
        if (this.isSneak && (npc.currentAnimation == 7 || npc.currentAnimation == 2)) {
            this.isSneak = false;
        }
        this.rainboom = false;
        float f6;
        float f7;
        if (this.isSleeping) {
            f6 = 1.4f;
            f7 = 0.1f;
        }
        else {
            f6 = f3 / 57.29578f;
            f7 = f4 / 57.29578f;
        }
        this.Head.field_78796_g = f6;
        this.Head.field_78795_f = f7;
        this.Headpiece[0].field_78796_g = f6;
        this.Headpiece[0].field_78795_f = f7;
        this.Headpiece[1].field_78796_g = f6;
        this.Headpiece[1].field_78795_f = f7;
        this.Headpiece[2].field_78796_g = f6;
        this.Headpiece[2].field_78795_f = f7;
        this.Helmet.field_78796_g = f6;
        this.Helmet.field_78795_f = f7;
        this.Headpiece[2].field_78795_f = f7 + 0.5f;
        float f8;
        float f9;
        float f10;
        float f11;
        if (!this.isFlying || !this.isPegasus) {
            f8 = MathHelper.func_76134_b(f * 0.6662f + 3.141593f) * 0.6f * f1;
            f9 = MathHelper.func_76134_b(f * 0.6662f) * 0.6f * f1;
            f10 = MathHelper.func_76134_b(f * 0.6662f) * 0.3f * f1;
            f11 = MathHelper.func_76134_b(f * 0.6662f + 3.141593f) * 0.3f * f1;
            this.RightArm.field_78796_g = 0.0f;
            this.unicornarm.field_78796_g = 0.0f;
            this.LeftArm.field_78796_g = 0.0f;
            this.RightLeg.field_78796_g = 0.0f;
            this.LeftLeg.field_78796_g = 0.0f;
        }
        else {
            if (f1 < 0.9999f) {
                this.rainboom = false;
                f8 = MathHelper.func_76126_a(0.0f - f1 * 0.5f);
                f9 = MathHelper.func_76126_a(0.0f - f1 * 0.5f);
                f10 = MathHelper.func_76126_a(f1 * 0.5f);
                f11 = MathHelper.func_76126_a(f1 * 0.5f);
            }
            else {
                this.rainboom = true;
                f8 = 4.712f;
                f9 = 4.712f;
                f10 = 1.571f;
                f11 = 1.571f;
            }
            this.RightArm.field_78796_g = 0.2f;
            this.LeftArm.field_78796_g = -0.2f;
            this.RightLeg.field_78796_g = -0.2f;
            this.LeftLeg.field_78796_g = 0.2f;
        }
        if (this.isSleeping) {
            f8 = 4.712f;
            f9 = 4.712f;
            f10 = 1.571f;
            f11 = 1.571f;
        }
        this.RightArm.field_78795_f = f8;
        this.unicornarm.field_78795_f = 0.0f;
        this.LeftArm.field_78795_f = f9;
        this.RightLeg.field_78795_f = f10;
        this.LeftLeg.field_78795_f = f11;
        this.RightArm.field_78808_h = 0.0f;
        this.unicornarm.field_78808_h = 0.0f;
        this.LeftArm.field_78808_h = 0.0f;
        for (int i = 0; i < this.Tail.length; ++i) {
            if (this.rainboom) {
                this.Tail[i].field_78808_h = 0.0f;
            }
            else {
                this.Tail[i].field_78808_h = MathHelper.func_76134_b(f * 0.8f) * 0.2f * f1;
            }
        }
        if (this.heldItemRight != 0 && !this.rainboom && !this.isUnicorn) {
            this.RightArm.field_78795_f = this.RightArm.field_78795_f * 0.5f - 0.3141593f;
        }
        float f12 = 0.0f;
        if (f5 > -9990.0f && !this.isUnicorn) {
            f12 = MathHelper.func_76126_a(MathHelper.func_76129_c(f5) * 3.141593f * 2.0f) * 0.2f;
        }
        this.Body.field_78796_g = (float)(f12 * 0.2);
        for (int j = 0; j < this.Bodypiece.length; ++j) {
            this.Bodypiece[j].field_78796_g = (float)(f12 * 0.2);
        }
        for (int k = 0; k < this.LeftWing.length; ++k) {
            this.LeftWing[k].field_78796_g = (float)(f12 * 0.2);
        }
        for (int l = 0; l < this.RightWing.length; ++l) {
            this.RightWing[l].field_78796_g = (float)(f12 * 0.2);
        }
        for (int i2 = 0; i2 < this.Tail.length; ++i2) {
            this.Tail[i2].field_78796_g = f12;
        }
        final float f13 = MathHelper.func_76126_a(this.Body.field_78796_g) * 5.0f;
        final float f14 = MathHelper.func_76134_b(this.Body.field_78796_g) * 5.0f;
        float f15 = 4.0f;
        if (this.isSneak && !this.isFlying) {
            f15 = 0.0f;
        }
        if (this.isSleeping) {
            f15 = 2.6f;
        }
        if (this.rainboom) {
            this.RightArm.field_78798_e = f13 + 2.0f;
            this.LeftArm.field_78798_e = 0.0f - f13 + 2.0f;
        }
        else {
            this.RightArm.field_78798_e = f13 + 1.0f;
            this.LeftArm.field_78798_e = 0.0f - f13 + 1.0f;
        }
        this.RightArm.field_78800_c = 0.0f - f14 - 1.0f + f15;
        this.LeftArm.field_78800_c = f14 + 1.0f - f15;
        this.RightLeg.field_78800_c = 0.0f - f14 - 1.0f + f15;
        this.LeftLeg.field_78800_c = f14 + 1.0f - f15;
        final ModelRenderer rightArm = this.RightArm;
        rightArm.field_78796_g += this.Body.field_78796_g;
        final ModelRenderer leftArm = this.LeftArm;
        leftArm.field_78796_g += this.Body.field_78796_g;
        final ModelRenderer leftArm2 = this.LeftArm;
        leftArm2.field_78795_f += this.Body.field_78796_g;
        this.RightArm.field_78797_d = 8.0f;
        this.LeftArm.field_78797_d = 8.0f;
        this.RightLeg.field_78797_d = 4.0f;
        this.LeftLeg.field_78797_d = 4.0f;
        if (f5 > -9990.0f) {
            float f16 = f5;
            f16 = 1.0f - f5;
            f16 *= f16 * f16;
            f16 = 1.0f - f16;
            final float f17 = MathHelper.func_76126_a(f16 * 3.141593f);
            final float f18 = MathHelper.func_76126_a(f5 * 3.141593f);
            final float f19 = f18 * -(this.Head.field_78795_f - 0.7f) * 0.75f;
            if (this.isUnicorn) {
                final ModelRenderer unicornarm = this.unicornarm;
                unicornarm.field_78795_f -= (float)(f17 * 1.2 + f19);
                final ModelRenderer unicornarm2 = this.unicornarm;
                unicornarm2.field_78796_g += this.Body.field_78796_g * 2.0f;
                this.unicornarm.field_78808_h = f18 * -0.4f;
            }
            else {
                final ModelRenderer unicornarm3 = this.unicornarm;
                unicornarm3.field_78795_f -= (float)(f17 * 1.2 + f19);
                final ModelRenderer unicornarm4 = this.unicornarm;
                unicornarm4.field_78796_g += this.Body.field_78796_g * 2.0f;
                this.unicornarm.field_78808_h = f18 * -0.4f;
            }
        }
        if (this.isSneak && !this.isFlying) {
            final float f20 = 0.4f;
            final float f21 = 7.0f;
            final float f22 = -4.0f;
            this.Body.field_78795_f = f20;
            this.Body.field_78797_d = f21;
            this.Body.field_78798_e = f22;
            for (int i3 = 0; i3 < this.Bodypiece.length; ++i3) {
                this.Bodypiece[i3].field_78795_f = f20;
                this.Bodypiece[i3].field_78797_d = f21;
                this.Bodypiece[i3].field_78798_e = f22;
            }
            final float f23 = 3.5f;
            final float f24 = 6.0f;
            for (int i4 = 0; i4 < this.LeftWingExt.length; ++i4) {
                this.LeftWingExt[i4].field_78795_f = (float)(f20 + 2.3561947345733643);
                this.LeftWingExt[i4].field_78797_d = f21 + f23;
                this.LeftWingExt[i4].field_78798_e = f22 + f24;
                this.LeftWingExt[i4].field_78795_f = 2.5f;
                this.LeftWingExt[i4].field_78808_h = -6.0f;
            }
            final float f25 = 4.5f;
            final float f26 = 6.0f;
            for (int i5 = 0; i5 < this.LeftWingExt.length; ++i5) {
                this.RightWingExt[i5].field_78795_f = (float)(f20 + 2.3561947345733643);
                this.RightWingExt[i5].field_78797_d = f21 + f25;
                this.RightWingExt[i5].field_78798_e = f22 + f26;
                this.RightWingExt[i5].field_78795_f = 2.5f;
                this.RightWingExt[i5].field_78808_h = 6.0f;
            }
            final ModelRenderer rightLeg = this.RightLeg;
            rightLeg.field_78795_f -= 0.0f;
            final ModelRenderer leftLeg = this.LeftLeg;
            leftLeg.field_78795_f -= 0.0f;
            final ModelRenderer rightArm2 = this.RightArm;
            rightArm2.field_78795_f -= 0.4f;
            final ModelRenderer unicornarm5 = this.unicornarm;
            unicornarm5.field_78795_f += 0.4f;
            final ModelRenderer leftArm3 = this.LeftArm;
            leftArm3.field_78795_f -= 0.4f;
            this.RightLeg.field_78798_e = 10.0f;
            this.LeftLeg.field_78798_e = 10.0f;
            this.RightLeg.field_78797_d = 7.0f;
            this.LeftLeg.field_78797_d = 7.0f;
            float f27;
            float f28;
            float f29;
            if (this.isSleeping) {
                f27 = 2.0f;
                f28 = -1.0f;
                f29 = 1.0f;
            }
            else {
                f27 = 6.0f;
                f28 = -2.0f;
                f29 = 0.0f;
            }
            this.Head.field_78797_d = f27;
            this.Head.field_78798_e = f28;
            this.Head.field_78800_c = f29;
            this.Helmet.field_78797_d = f27;
            this.Helmet.field_78798_e = f28;
            this.Helmet.field_78800_c = f29;
            this.Headpiece[0].field_78797_d = f27;
            this.Headpiece[0].field_78798_e = f28;
            this.Headpiece[0].field_78800_c = f29;
            this.Headpiece[1].field_78797_d = f27;
            this.Headpiece[1].field_78798_e = f28;
            this.Headpiece[1].field_78800_c = f29;
            this.Headpiece[2].field_78797_d = f27;
            this.Headpiece[2].field_78798_e = f28;
            this.Headpiece[2].field_78800_c = f29;
            final float f30 = 0.0f;
            final float f31 = 8.0f;
            final float f32 = -14.0f;
            final float f33 = 0.0f - f30;
            final float f34 = 9.0f - f31;
            final float f35 = -4.0f - f32;
            final float f36 = 0.0f;
            for (int i6 = 0; i6 < this.Tail.length; ++i6) {
                this.Tail[i6].field_78800_c = f33;
                this.Tail[i6].field_78797_d = f34;
                this.Tail[i6].field_78798_e = f35;
                this.Tail[i6].field_78795_f = f36;
            }
        }
        else {
            final float f37 = 0.0f;
            final float f38 = 0.0f;
            final float f39 = 0.0f;
            this.Body.field_78795_f = f37;
            this.Body.field_78797_d = f38;
            this.Body.field_78798_e = f39;
            for (int j2 = 0; j2 < this.Bodypiece.length; ++j2) {
                this.Bodypiece[j2].field_78795_f = f37;
                this.Bodypiece[j2].field_78797_d = f38;
                this.Bodypiece[j2].field_78798_e = f39;
            }
            if (this.isPegasus) {
                if (!this.isFlying) {
                    for (int k2 = 0; k2 < this.LeftWing.length; ++k2) {
                        this.LeftWing[k2].field_78795_f = (float)(f37 + 1.5707964897155762);
                        this.LeftWing[k2].field_78797_d = f38 + 13.0f;
                        this.LeftWing[k2].field_78798_e = f39 - 3.0f;
                    }
                    for (int l2 = 0; l2 < this.RightWing.length; ++l2) {
                        this.RightWing[l2].field_78795_f = (float)(f37 + 1.5707964897155762);
                        this.RightWing[l2].field_78797_d = f38 + 13.0f;
                        this.RightWing[l2].field_78798_e = f39 - 3.0f;
                    }
                }
                else {
                    final float f40 = 5.5f;
                    final float f41 = 3.0f;
                    for (int j3 = 0; j3 < this.LeftWingExt.length; ++j3) {
                        this.LeftWingExt[j3].field_78795_f = (float)(f37 + 1.5707964897155762);
                        this.LeftWingExt[j3].field_78797_d = f38 + f40;
                        this.LeftWingExt[j3].field_78798_e = f39 + f41;
                    }
                    final float f42 = 6.5f;
                    final float f43 = 3.0f;
                    for (int j4 = 0; j4 < this.RightWingExt.length; ++j4) {
                        this.RightWingExt[j4].field_78795_f = (float)(f37 + 1.5707964897155762);
                        this.RightWingExt[j4].field_78797_d = f38 + f42;
                        this.RightWingExt[j4].field_78798_e = f39 + f43;
                    }
                }
            }
            this.RightLeg.field_78798_e = 10.0f;
            this.LeftLeg.field_78798_e = 10.0f;
            this.RightLeg.field_78797_d = 8.0f;
            this.LeftLeg.field_78797_d = 8.0f;
            final float f44 = MathHelper.func_76134_b(f2 * 0.09f) * 0.05f + 0.05f;
            final float f45 = MathHelper.func_76126_a(f2 * 0.067f) * 0.05f;
            final ModelRenderer unicornarm6 = this.unicornarm;
            unicornarm6.field_78808_h += f44;
            final ModelRenderer unicornarm7 = this.unicornarm;
            unicornarm7.field_78795_f += f45;
            if (this.isPegasus && this.isFlying) {
                this.WingRotateAngleY = MathHelper.func_76126_a(f2 * 0.067f * 8.0f) * 1.0f;
                this.WingRotateAngleZ = MathHelper.func_76126_a(f2 * 0.067f * 8.0f) * 1.0f;
                for (int k3 = 0; k3 < this.LeftWingExt.length; ++k3) {
                    this.LeftWingExt[k3].field_78795_f = 2.5f;
                    this.LeftWingExt[k3].field_78808_h = -this.WingRotateAngleZ - 4.712f - 0.4f;
                }
                for (int l3 = 0; l3 < this.RightWingExt.length; ++l3) {
                    this.RightWingExt[l3].field_78795_f = 2.5f;
                    this.RightWingExt[l3].field_78808_h = this.WingRotateAngleZ + 4.712f + 0.4f;
                }
            }
            float f46;
            float f47;
            float f48;
            if (this.isSleeping) {
                f46 = 2.0f;
                f47 = 1.0f;
                f48 = 1.0f;
            }
            else {
                f46 = 0.0f;
                f47 = 0.0f;
                f48 = 0.0f;
            }
            this.Head.field_78797_d = f46;
            this.Head.field_78798_e = f47;
            this.Head.field_78800_c = f48;
            this.Helmet.field_78797_d = f46;
            this.Helmet.field_78798_e = f47;
            this.Helmet.field_78800_c = f48;
            this.Headpiece[0].field_78797_d = f46;
            this.Headpiece[0].field_78798_e = f47;
            this.Headpiece[0].field_78800_c = f48;
            this.Headpiece[1].field_78797_d = f46;
            this.Headpiece[1].field_78798_e = f47;
            this.Headpiece[1].field_78800_c = f48;
            this.Headpiece[2].field_78797_d = f46;
            this.Headpiece[2].field_78798_e = f47;
            this.Headpiece[2].field_78800_c = f48;
            final float f49 = 0.0f;
            final float f50 = 8.0f;
            final float f51 = -14.0f;
            final float f52 = 0.0f - f49;
            final float f53 = 9.0f - f50;
            final float f54 = 0.0f - f51;
            final float f55 = 0.5f * f1;
            for (int k4 = 0; k4 < this.Tail.length; ++k4) {
                this.Tail[k4].field_78800_c = f52;
                this.Tail[k4].field_78797_d = f53;
                this.Tail[k4].field_78798_e = f54;
                if (this.rainboom) {
                    this.Tail[k4].field_78795_f = 1.571f + 0.1f * MathHelper.func_76126_a(f);
                }
                else {
                    this.Tail[k4].field_78795_f = f55;
                }
            }
            for (int l4 = 0; l4 < this.Tail.length; ++l4) {
                if (!this.rainboom) {
                    final ModelPlaneRenderer modelPlaneRenderer = this.Tail[l4];
                    modelPlaneRenderer.field_78795_f += f45;
                }
            }
        }
        this.LeftWingExt[2].field_78795_f -= 0.85f;
        this.LeftWingExt[3].field_78795_f -= 0.75f;
        this.LeftWingExt[4].field_78795_f -= 0.5f;
        this.LeftWingExt[6].field_78795_f -= 0.85f;
        this.RightWingExt[2].field_78795_f -= 0.85f;
        this.RightWingExt[3].field_78795_f -= 0.75f;
        this.RightWingExt[4].field_78795_f -= 0.5f;
        this.RightWingExt[6].field_78795_f -= 0.85f;
        this.Bodypiece[9].field_78795_f += 0.5f;
        this.Bodypiece[10].field_78795_f += 0.5f;
        this.Bodypiece[11].field_78795_f += 0.5f;
        this.Bodypiece[12].field_78795_f += 0.5f;
        if (this.rainboom) {
            for (int j5 = 0; j5 < this.Tail.length; ++j5) {
                this.Tail[j5].field_78797_d += 6.0f;
                ++this.Tail[j5].field_78798_e;
            }
        }
        if (this.isSleeping) {
            this.RightArm.field_78798_e += 6.0f;
            this.LeftArm.field_78798_e += 6.0f;
            this.RightLeg.field_78798_e -= 8.0f;
            this.LeftLeg.field_78798_e -= 8.0f;
            this.RightArm.field_78797_d += 2.0f;
            this.LeftArm.field_78797_d += 2.0f;
            this.RightLeg.field_78797_d += 2.0f;
            this.LeftLeg.field_78797_d += 2.0f;
        }
        if (this.aimedBow) {
            if (this.isUnicorn) {
                final float f56 = 0.0f;
                final float f57 = 0.0f;
                this.unicornarm.field_78808_h = 0.0f;
                this.unicornarm.field_78796_g = -(0.1f - f56 * 0.6f) + this.Head.field_78796_g;
                this.unicornarm.field_78795_f = 4.712f + this.Head.field_78795_f;
                final ModelRenderer unicornarm8 = this.unicornarm;
                unicornarm8.field_78795_f -= f56 * 1.2f - f57 * 0.4f;
                final float f58 = f2;
                final ModelRenderer unicornarm9 = this.unicornarm;
                unicornarm9.field_78808_h += MathHelper.func_76134_b(f58 * 0.09f) * 0.05f + 0.05f;
                final ModelRenderer unicornarm10 = this.unicornarm;
                unicornarm10.field_78795_f += MathHelper.func_76126_a(f58 * 0.067f) * 0.05f;
            }
            else {
                final float f59 = 0.0f;
                final float f60 = 0.0f;
                this.RightArm.field_78808_h = 0.0f;
                this.RightArm.field_78796_g = -(0.1f - f59 * 0.6f) + this.Head.field_78796_g;
                this.RightArm.field_78795_f = 4.712f + this.Head.field_78795_f;
                final ModelRenderer rightArm3 = this.RightArm;
                rightArm3.field_78795_f -= f59 * 1.2f - f60 * 0.4f;
                final float f61 = f2;
                final ModelRenderer rightArm4 = this.RightArm;
                rightArm4.field_78808_h += MathHelper.func_76134_b(f61 * 0.09f) * 0.05f + 0.05f;
                final ModelRenderer rightArm5 = this.RightArm;
                rightArm5.field_78795_f += MathHelper.func_76126_a(f61 * 0.067f) * 0.05f;
                ++this.RightArm.field_78798_e;
            }
        }
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        final EntityNpcPony pony = (EntityNpcPony)entity;
        if (pony.textureLocation != pony.checked && pony.textureLocation != null) {
            try {
                final IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(pony.textureLocation);
                final BufferedImage bufferedimage = ImageIO.read(resource.func_110527_b());
                pony.isPegasus = false;
                pony.isUnicorn = false;
                final Color color = new Color(bufferedimage.getRGB(0, 0), true);
                final Color color2 = new Color(249, 177, 49, 255);
                final Color color3 = new Color(136, 202, 240, 255);
                final Color color4 = new Color(209, 159, 228, 255);
                final Color color5 = new Color(254, 249, 252, 255);
                if (color.equals(color2)) {}
                if (color.equals(color3)) {
                    pony.isPegasus = true;
                }
                if (color.equals(color4)) {
                    pony.isUnicorn = true;
                }
                if (color.equals(color5)) {
                    pony.isPegasus = true;
                    pony.isUnicorn = true;
                }
                pony.checked = pony.textureLocation;
            }
            catch (final IOException ex) {}
        }
        this.isSleeping = pony.func_70608_bn();
        this.isUnicorn = pony.isUnicorn;
        this.isPegasus = pony.isPegasus;
        this.isSneak = pony.func_70093_af();
        this.heldItemRight = ((pony.func_184614_ca() != null) ? 1 : 0);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        GlStateManager.func_179094_E();
        if (this.isSleeping) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -0.5f, -0.9f);
        }
        final float scale = f5;
        this.Head.func_78785_a(scale);
        this.Headpiece[0].func_78785_a(scale);
        this.Headpiece[1].func_78785_a(scale);
        if (this.isUnicorn) {
            this.Headpiece[2].func_78785_a(scale);
        }
        this.Helmet.func_78785_a(scale);
        this.Body.func_78785_a(scale);
        for (int i = 0; i < this.Bodypiece.length; ++i) {
            this.Bodypiece[i].func_78785_a(scale);
        }
        this.LeftArm.func_78785_a(scale);
        this.RightArm.func_78785_a(scale);
        this.LeftLeg.func_78785_a(scale);
        this.RightLeg.func_78785_a(scale);
        for (int j = 0; j < this.Tail.length; ++j) {
            this.Tail[j].func_78785_a(scale);
        }
        if (this.isPegasus) {
            if (this.isFlying || this.isSneak) {
                for (int k = 0; k < this.LeftWingExt.length; ++k) {
                    this.LeftWingExt[k].func_78785_a(scale);
                }
                for (int l = 0; l < this.RightWingExt.length; ++l) {
                    this.RightWingExt[l].func_78785_a(scale);
                }
            }
            else {
                for (int i2 = 0; i2 < this.LeftWing.length; ++i2) {
                    this.LeftWing[i2].func_78785_a(scale);
                }
                for (int j2 = 0; j2 < this.RightWing.length; ++j2) {
                    this.RightWing[j2].func_78785_a(scale);
                }
            }
        }
        GlStateManager.func_179121_F();
    }
}
