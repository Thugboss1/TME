// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelRobit extends ModelBase
{
    public ModelRenderer Body;
    public ModelRenderer Bottom;
    public ModelRenderer RightTrack;
    public ModelRenderer LeftTrack;
    public ModelRenderer Neck;
    public ModelRenderer Head;
    public ModelRenderer Backpack;
    public ModelRenderer headback;
    public ModelRenderer rightarn;
    public ModelRenderer leftarm;
    public ModelRenderer righthand;
    public ModelRenderer lefthand;
    public ModelRenderer backLight;
    public ModelRenderer eyeRight;
    public ModelRenderer eyeLeft;
    
    public ModelRobit() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.Body = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 1.0f, 6, 4, 5);
        this.Body.func_78793_a(-3.0f, 17.0f, -3.0f);
        this.Body.func_78787_b(64, 64);
        this.Body.field_78809_i = true;
        this.setRotation(this.Body, 0.0f, 0.0f, 0.0f);
        (this.Bottom = new ModelRenderer((ModelBase)this, 22, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 6, 2, 7);
        this.Bottom.func_78793_a(-3.0f, 21.0f, -2.5f);
        this.Bottom.func_78787_b(64, 64);
        this.Bottom.field_78809_i = true;
        this.setRotation(this.Bottom, 0.0f, 0.0f, 0.0f);
        (this.RightTrack = new ModelRenderer((ModelBase)this, 26, 9)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 3, 9);
        this.RightTrack.func_78793_a(3.0f, 21.0f, -4.0f);
        this.RightTrack.func_78787_b(64, 64);
        this.RightTrack.field_78809_i = true;
        this.setRotation(this.RightTrack, 0.0f, 0.0f, 0.0f);
        (this.LeftTrack = new ModelRenderer((ModelBase)this, 0, 9)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 3, 9);
        this.LeftTrack.func_78793_a(-5.0f, 21.0f, -4.0f);
        this.LeftTrack.func_78787_b(64, 64);
        this.LeftTrack.field_78809_i = true;
        this.setRotation(this.LeftTrack, 0.0f, 0.0f, 0.0f);
        (this.Neck = new ModelRenderer((ModelBase)this, 0, 26)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 1, 2);
        this.Neck.func_78793_a(-1.5f, 16.0f, -0.5f);
        this.Neck.func_78787_b(64, 64);
        this.Neck.field_78809_i = true;
        this.setRotation(this.Neck, 0.0f, 0.0f, 0.0f);
        (this.Head = new ModelRenderer((ModelBase)this, 26, 21)).func_78789_a(0.0f, 0.0f, 0.0f, 7, 3, 4);
        this.Head.func_78793_a(-3.5f, 13.5f, -1.533333f);
        this.Head.func_78787_b(64, 64);
        this.Head.field_78809_i = true;
        this.setRotation(this.Head, 0.0f, 0.0f, 0.0f);
        (this.Backpack = new ModelRenderer((ModelBase)this, 14, 9)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 3, 6);
        this.Backpack.func_78793_a(-2.0f, 16.8f, -4.0f);
        this.Backpack.func_78787_b(64, 64);
        this.Backpack.field_78809_i = true;
        this.setRotation(this.Backpack, 0.0f, 0.0f, 0.0f);
        (this.headback = new ModelRenderer((ModelBase)this, 17, 1)).func_78789_a(0.0f, 0.0f, 0.0f, 5, 2, 1);
        this.headback.func_78793_a(-2.5f, 14.0f, -2.0f);
        this.headback.func_78787_b(64, 64);
        this.headback.field_78809_i = true;
        this.setRotation(this.headback, 0.0f, 0.0f, 0.0f);
        (this.rightarn = new ModelRenderer((ModelBase)this, 0, 21)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 4);
        this.rightarn.func_78793_a(3.0f, 17.5f, 0.0f);
        this.rightarn.func_78787_b(64, 64);
        this.rightarn.field_78809_i = true;
        this.setRotation(this.rightarn, 0.0f, 0.0f, 0.0f);
        (this.leftarm = new ModelRenderer((ModelBase)this, 12, 21)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 4);
        this.leftarm.func_78793_a(-4.0f, 17.5f, 0.0f);
        this.leftarm.func_78787_b(64, 64);
        this.leftarm.field_78809_i = true;
        this.setRotation(this.leftarm, 0.0f, 0.0f, 0.0f);
        (this.righthand = new ModelRenderer((ModelBase)this, 15, 28)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 0);
        this.righthand.func_78793_a(2.5f, 17.5f, 4.0f);
        this.righthand.func_78787_b(64, 64);
        this.righthand.field_78809_i = true;
        this.setRotation(this.righthand, 0.0f, 0.0f, 0.0f);
        (this.lefthand = new ModelRenderer((ModelBase)this, 15, 28)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 0);
        this.lefthand.func_78793_a(-3.5f, 17.5f, 4.0f);
        this.lefthand.func_78787_b(64, 64);
        this.lefthand.field_78809_i = true;
        this.setRotation(this.lefthand, 0.0f, 0.0f, 0.0f);
        (this.backLight = new ModelRenderer((ModelBase)this, 20, 15)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 1);
        this.backLight.func_78793_a(-1.0f, 17.8f, -4.001f);
        this.backLight.func_78787_b(64, 64);
        this.backLight.field_78809_i = true;
        this.setRotation(this.backLight, 0.0f, 0.0f, 0.0f);
        (this.eyeRight = new ModelRenderer((ModelBase)this, 43, 25)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 1);
        this.eyeRight.func_78793_a(1.5f, 14.5f, 1.50001f);
        this.eyeRight.func_78787_b(64, 64);
        this.eyeRight.field_78809_i = true;
        this.setRotation(this.eyeRight, 0.0f, 0.0f, 0.0f);
        (this.eyeLeft = new ModelRenderer((ModelBase)this, 43, 25)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 1);
        this.eyeLeft.func_78793_a(-2.5f, 14.5f, 1.50001f);
        this.eyeLeft.func_78787_b(64, 64);
        this.eyeLeft.field_78809_i = true;
        this.setRotation(this.eyeLeft, 0.0f, 0.0f, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        this.Body.func_78785_a(f5);
        this.Bottom.func_78785_a(f5);
        this.RightTrack.func_78785_a(f5);
        this.LeftTrack.func_78785_a(f5);
        this.Neck.func_78785_a(f5);
        this.Head.func_78785_a(f5);
        this.Backpack.func_78785_a(f5);
        this.headback.func_78785_a(f5);
        this.rightarn.func_78785_a(f5);
        this.leftarm.func_78785_a(f5);
        this.righthand.func_78785_a(f5);
        this.lefthand.func_78785_a(f5);
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
        this.backLight.func_78785_a(f5);
        this.eyeRight.func_78785_a(f5);
        this.eyeLeft.func_78785_a(f5);
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179121_F();
    }
    
    public void render(final float size) {
        this.Body.func_78785_a(size);
        this.Bottom.func_78785_a(size);
        this.RightTrack.func_78785_a(size);
        this.LeftTrack.func_78785_a(size);
        this.Neck.func_78785_a(size);
        this.Head.func_78785_a(size);
        this.Backpack.func_78785_a(size);
        this.headback.func_78785_a(size);
        this.rightarn.func_78785_a(size);
        this.leftarm.func_78785_a(size);
        this.righthand.func_78785_a(size);
        this.lefthand.func_78785_a(size);
        this.backLight.func_78785_a(size);
        this.eyeRight.func_78785_a(size);
        this.eyeLeft.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
