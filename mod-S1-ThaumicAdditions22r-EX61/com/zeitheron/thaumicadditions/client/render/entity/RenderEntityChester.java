// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.util.function.BiConsumer;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.client.models.ModelChester;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderEntityChester extends RenderLiving<EntityChester>
{
    private final ModelChester trunkModel;
    public static final ResourceLocation CHESTER_TEXTURE;
    public static boolean visualsEnabled;
    public static BiConsumer<EntityChester, TwoTuple<Vec3d, Vec2f>> visualsRenderer;
    
    public RenderEntityChester(final RenderManager renderManager) {
        this(renderManager, new ModelChester());
    }
    
    protected RenderEntityChester(final RenderManager renderManager, final ModelChester model) {
        super(renderManager, (ModelBase)model, 0.01f);
        this.trunkModel = model;
    }
    
    protected void adjustTrunk(final EntityChester entity, final float f) {
        final int i = 2;
        float f2 = (entity.field_767_b + (entity.field_768_a - entity.field_767_b) * f) / (i * 0.5f + 1.0f);
        float f3 = 1.0f / (f2 + 1.0f);
        float f4 = (float)i;
        f2 /= 1.5f;
        f3 /= 1.4f;
        f4 /= 1.5f;
        GL11.glScalef(f3 * f4, 0.5f / f3 * f4, f3 * f4);
        GL11.glTranslatef(-0.45f, 0.45f, -0.45f);
        f2 = 1.0f - entity.getCurrentLidRotation(f);
        f2 = 0.0f;
        f2 = 1.0f - f2 * f2 * f2;
        this.trunkModel.chestLid.field_78795_f = -f2 * 3.1415927f / 2.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityChester entity) {
        return RenderEntityChester.CHESTER_TEXTURE;
    }
    
    protected void preRenderCallback(final EntityChester entity, final float partialTickTime) {
        final int i = 2;
        float f1 = (entity.field_767_b + (entity.field_768_a - entity.field_767_b) * partialTickTime) / (i * 0.5f + 1.0f);
        float f2 = 1.0f / (f1 + 1.0f);
        float f3 = (float)i;
        f1 /= 1.5f;
        f2 /= 1.4f;
        f3 /= 1.5f;
        final float lid = entity.getCurrentLidRotation(partialTickTime);
        GL11.glScalef(f2 * f3, 0.5f / f2 * f3, f2 * f3);
        GL11.glTranslatef(-0.45f, 0.45f, -0.45f);
        f1 = 1.0f - lid;
        f1 = 1.0f - f1 * f1 * f1;
        this.trunkModel.chestLid.field_78795_f = -f1 * 3.1415927f / 2.0f;
    }
    
    public void doRender(final EntityChester entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
        if (RenderEntityChester.visualsRenderer != null) {
            RenderEntityChester.visualsRenderer.accept(entity, (TwoTuple<Vec3d, Vec2f>)new TwoTuple((Object)new Vec3d(x, y, z), (Object)new Vec2f(entityYaw, partialTicks)));
        }
    }
    
    static {
        CHESTER_TEXTURE = new ResourceLocation("thaumadditions", "textures/models/chester.png");
        RenderEntityChester.visualsEnabled = false;
        RenderEntityChester.visualsRenderer = null;
    }
}
