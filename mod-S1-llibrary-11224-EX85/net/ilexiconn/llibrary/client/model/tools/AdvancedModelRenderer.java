// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tools;

import javax.vecmath.Point3d;
import javax.vecmath.Vector3d;
import javax.vecmath.Matrix4d;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GLAllocation;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.TextureOffset;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelRenderer;

@SideOnly(Side.CLIENT)
public class AdvancedModelRenderer extends ModelRenderer
{
    public float defaultRotationX;
    public float defaultRotationY;
    public float defaultRotationZ;
    public float defaultOffsetX;
    public float defaultOffsetY;
    public float defaultOffsetZ;
    public float defaultPositionX;
    public float defaultPositionY;
    public float defaultPositionZ;
    public float scaleX;
    public float scaleY;
    public float scaleZ;
    public float opacity;
    public int field_78803_o;
    public int field_78813_p;
    public boolean scaleChildren;
    private AdvancedModelBase model;
    private AdvancedModelRenderer parent;
    private int displayList;
    private boolean compiled;
    
    public AdvancedModelRenderer(final AdvancedModelBase model, final String name) {
        super((ModelBase)model, name);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.scaleZ = 1.0f;
        this.opacity = 1.0f;
        this.model = model;
    }
    
    public AdvancedModelRenderer(final AdvancedModelBase model) {
        this(model, null);
    }
    
    public AdvancedModelRenderer(final AdvancedModelBase model, final int textureOffsetX, final int textureOffsetY) {
        this(model);
        this.setTextureOffset(textureOffsetX, textureOffsetY);
    }
    
    public AdvancedModelRenderer add3DTexture(final float posX, final float posY, final float posZ, final int width, final int height) {
        this.field_78804_l.add(new Model3DTexture(this, this.field_78803_o, this.field_78813_p, posX, posY, posZ, width, height));
        return this;
    }
    
    public ModelRenderer func_78786_a(String partName, final float offX, final float offY, final float offZ, final int width, final int height, final int depth) {
        partName = this.field_78802_n + "." + partName;
        final TextureOffset textureoffset = this.model.func_78084_a(partName);
        this.setTextureOffset(textureoffset.field_78783_a, textureoffset.field_78782_b);
        this.field_78804_l.add(new ModelBox((ModelRenderer)this, this.field_78803_o, this.field_78813_p, offX, offY, offZ, width, height, depth, 0.0f).func_78244_a(partName));
        return this;
    }
    
    public ModelRenderer func_78789_a(final float offX, final float offY, final float offZ, final int width, final int height, final int depth) {
        this.field_78804_l.add(new ModelBox((ModelRenderer)this, this.field_78803_o, this.field_78813_p, offX, offY, offZ, width, height, depth, 0.0f));
        return this;
    }
    
    public ModelRenderer func_178769_a(final float offX, final float offY, final float offZ, final int width, final int height, final int depth, final boolean mirrored) {
        this.field_78804_l.add(new ModelBox((ModelRenderer)this, this.field_78803_o, this.field_78813_p, offX, offY, offZ, width, height, depth, 0.0f, mirrored));
        return this;
    }
    
    public void func_78790_a(final float offX, final float offY, final float offZ, final int width, final int height, final int depth, final float scaleFactor) {
        this.field_78804_l.add(new ModelBox((ModelRenderer)this, this.field_78803_o, this.field_78813_p, offX, offY, offZ, width, height, depth, scaleFactor));
    }
    
    public void setShouldScaleChildren(final boolean scaleChildren) {
        this.scaleChildren = scaleChildren;
    }
    
    public void setScale(final float scaleX, final float scaleY, final float scaleZ) {
        this.scaleX = scaleX;
        this.scaleY = scaleY;
        this.scaleZ = scaleZ;
    }
    
    public void setScaleX(final float scaleX) {
        this.scaleX = scaleX;
    }
    
    public void setScaleY(final float scaleY) {
        this.scaleY = scaleY;
    }
    
    public void setScaleZ(final float scaleZ) {
        this.scaleZ = scaleZ;
    }
    
    public void setOpacity(final float opacity) {
        this.opacity = opacity;
    }
    
    public void updateDefaultPose() {
        this.defaultRotationX = this.field_78795_f;
        this.defaultRotationY = this.field_78796_g;
        this.defaultRotationZ = this.field_78808_h;
        this.defaultOffsetX = this.field_82906_o;
        this.defaultOffsetY = this.field_82908_p;
        this.defaultOffsetZ = this.field_82907_q;
        this.defaultPositionX = this.field_78800_c;
        this.defaultPositionY = this.field_78797_d;
        this.defaultPositionZ = this.field_78798_e;
    }
    
    public void resetToDefaultPose() {
        this.field_78795_f = this.defaultRotationX;
        this.field_78796_g = this.defaultRotationY;
        this.field_78808_h = this.defaultRotationZ;
        this.field_82906_o = this.defaultOffsetX;
        this.field_82908_p = this.defaultOffsetY;
        this.field_82907_q = this.defaultOffsetZ;
        this.field_78800_c = this.defaultPositionX;
        this.field_78797_d = this.defaultPositionY;
        this.field_78798_e = this.defaultPositionZ;
    }
    
    public void func_78792_a(final ModelRenderer child) {
        super.func_78792_a(child);
        if (child instanceof AdvancedModelRenderer) {
            final AdvancedModelRenderer advancedChild = (AdvancedModelRenderer)child;
            advancedChild.setParent(this);
        }
    }
    
    public AdvancedModelRenderer getParent() {
        return this.parent;
    }
    
    public void setParent(final AdvancedModelRenderer parent) {
        this.parent = parent;
    }
    
    public void parentedPostRender(final float scale) {
        if (this.parent != null) {
            this.parent.parentedPostRender(scale);
        }
        this.func_78794_c(scale);
    }
    
    public void renderWithParents(final float scale) {
        if (this.parent != null) {
            this.parent.renderWithParents(scale);
        }
        this.func_78785_a(scale);
    }
    
    public void func_78785_a(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            GlStateManager.func_179094_E();
            if (!this.compiled) {
                this.compileDisplayList(scale);
            }
            GlStateManager.func_179109_b(this.field_82906_o, this.field_82908_p, this.field_82907_q);
            GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
            if (this.field_78808_h != 0.0f) {
                GlStateManager.func_179114_b((float)Math.toDegrees(this.field_78808_h), 0.0f, 0.0f, 1.0f);
            }
            if (this.field_78796_g != 0.0f) {
                GlStateManager.func_179114_b((float)Math.toDegrees(this.field_78796_g), 0.0f, 1.0f, 0.0f);
            }
            if (this.field_78795_f != 0.0f) {
                GlStateManager.func_179114_b((float)Math.toDegrees(this.field_78795_f), 1.0f, 0.0f, 0.0f);
            }
            if (this.scaleX != 1.0f || this.scaleY != 1.0f || this.scaleZ != 1.0f) {
                GlStateManager.func_179152_a(this.scaleX, this.scaleY, this.scaleZ);
            }
            if (this.opacity != 1.0f) {
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
            }
            GlStateManager.func_179148_o(this.displayList);
            if (this.opacity != 1.0f) {
                GlStateManager.func_179084_k();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
            if (!this.scaleChildren && (this.scaleX != 1.0f || this.scaleY != 1.0f || this.scaleZ != 1.0f)) {
                GlStateManager.func_179121_F();
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(this.field_82906_o, this.field_82908_p, this.field_82907_q);
                GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                if (this.field_78808_h != 0.0f) {
                    GlStateManager.func_179114_b((float)Math.toDegrees(this.field_78808_h), 0.0f, 0.0f, 1.0f);
                }
                if (this.field_78796_g != 0.0f) {
                    GlStateManager.func_179114_b((float)Math.toDegrees(this.field_78796_g), 0.0f, 1.0f, 0.0f);
                }
                if (this.field_78795_f != 0.0f) {
                    GlStateManager.func_179114_b((float)Math.toDegrees(this.field_78795_f), 1.0f, 0.0f, 0.0f);
                }
            }
            if (this.field_78805_m != null) {
                for (final ModelRenderer childModel : this.field_78805_m) {
                    childModel.func_78785_a(scale);
                }
            }
            GlStateManager.func_179121_F();
        }
    }
    
    private void compileDisplayList(final float scale) {
        GlStateManager.func_187423_f(this.displayList = GLAllocation.func_74526_a(1), 4864);
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        for (final ModelBox box : this.field_78804_l) {
            box.func_178780_a(buffer, scale);
        }
        GlStateManager.func_187415_K();
        this.compiled = true;
    }
    
    public AdvancedModelBase getModel() {
        return this.model;
    }
    
    private float calculateRotation(final float speed, final float degree, final boolean invert, final float offset, final float weight, final float f, final float f1) {
        final float movementScale = this.model.getMovementScale();
        final float rotation = MathHelper.func_76134_b(f * (speed * movementScale) + offset) * (degree * movementScale) * f1 + weight * f1;
        return invert ? (-rotation) : rotation;
    }
    
    public void walk(final float speed, final float degree, final boolean invert, final float offset, final float weight, final float walk, final float walkAmount) {
        this.field_78795_f += this.calculateRotation(speed, degree, invert, offset, weight, walk, walkAmount);
    }
    
    public void flap(final float speed, final float degree, final boolean invert, final float offset, final float weight, final float flap, final float flapAmount) {
        this.field_78808_h += this.calculateRotation(speed, degree, invert, offset, weight, flap, flapAmount);
    }
    
    public void swing(final float speed, final float degree, final boolean invert, final float offset, final float weight, final float swing, final float swingAmount) {
        this.field_78796_g += this.calculateRotation(speed, degree, invert, offset, weight, swing, swingAmount);
    }
    
    public void bob(float speed, float degree, final boolean bounce, final float f, final float f1) {
        final float movementScale = this.model.getMovementScale();
        degree *= movementScale;
        speed *= movementScale;
        float bob = (float)(Math.sin(f * speed) * f1 * degree - f1 * degree);
        if (bounce) {
            bob = (float)(-Math.abs(Math.sin(f * speed) * f1 * degree));
        }
        this.field_78797_d += bob;
    }
    
    public AdvancedModelRenderer setTextureOffset(final int textureOffsetX, final int textureOffsetY) {
        this.field_78803_o = textureOffsetX;
        this.field_78813_p = textureOffsetY;
        return this;
    }
    
    public void transitionTo(final AdvancedModelRenderer to, final float timer, final float maxTime) {
        this.field_78795_f += (to.field_78795_f - this.field_78795_f) / maxTime * timer;
        this.field_78796_g += (to.field_78796_g - this.field_78796_g) / maxTime * timer;
        this.field_78808_h += (to.field_78808_h - this.field_78808_h) / maxTime * timer;
        this.field_78800_c += (to.field_78800_c - this.field_78800_c) / maxTime * timer;
        this.field_78797_d += (to.field_78797_d - this.field_78797_d) / maxTime * timer;
        this.field_78798_e += (to.field_78798_e - this.field_78798_e) / maxTime * timer;
        this.field_82906_o += (to.field_82906_o - this.field_82906_o) / maxTime * timer;
        this.field_82908_p += (to.field_82908_p - this.field_82908_p) / maxTime * timer;
        this.field_82907_q += (to.field_82907_q - this.field_82907_q) / maxTime * timer;
    }
    
    public Vec3d getWorldPos(final Entity entity) {
        final Vec3d modelPos = this.getModelPos(this, new Vec3d((double)(this.field_78800_c / 16.0f), (double)(this.field_78797_d / 16.0f), (double)(this.field_78798_e / 16.0f)));
        final double x = modelPos.field_72450_a;
        final double y = modelPos.field_72448_b + 1.5;
        final double z = modelPos.field_72449_c;
        final Matrix4d entityTranslate = new Matrix4d();
        final Matrix4d entityRotate = new Matrix4d();
        entityTranslate.set(new Vector3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v));
        entityRotate.rotY(-Math.toRadians(entity.field_70177_z));
        final Point3d rendererPos = new Point3d(x, y, z);
        entityRotate.transform(rendererPos);
        entityTranslate.transform(rendererPos);
        return new Vec3d(rendererPos.getX(), rendererPos.getY(), rendererPos.getZ());
    }
    
    public Vec3d getModelPos(final AdvancedModelRenderer modelRenderer, final Vec3d recurseValue) {
        final double x = recurseValue.field_72450_a;
        final double y = recurseValue.field_72448_b;
        final double z = recurseValue.field_72449_c;
        final Point3d rendererPos = new Point3d(x, y, z);
        final AdvancedModelRenderer parent = modelRenderer.getParent();
        if (parent != null) {
            final Matrix4d boxTranslate = new Matrix4d();
            final Matrix4d boxRotateX = new Matrix4d();
            final Matrix4d boxRotateY = new Matrix4d();
            final Matrix4d boxRotateZ = new Matrix4d();
            boxTranslate.set(new Vector3d((double)(parent.field_78800_c / 16.0f), (double)(-parent.field_78797_d / 16.0f), (double)(-parent.field_78798_e / 16.0f)));
            boxRotateX.rotX((double)parent.field_78795_f);
            boxRotateY.rotY((double)(-parent.field_78796_g));
            boxRotateZ.rotZ((double)(-parent.field_78808_h));
            boxRotateX.transform(rendererPos);
            boxRotateY.transform(rendererPos);
            boxRotateZ.transform(rendererPos);
            boxTranslate.transform(rendererPos);
            return this.getModelPos(parent, new Vec3d(rendererPos.getX(), rendererPos.getY(), rendererPos.getZ()));
        }
        return new Vec3d(rendererPos.getX(), rendererPos.getY(), rendererPos.getZ());
    }
}
