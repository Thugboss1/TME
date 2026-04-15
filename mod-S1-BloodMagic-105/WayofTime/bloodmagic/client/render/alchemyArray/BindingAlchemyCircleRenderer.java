// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.alchemyArray;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;

public class BindingAlchemyCircleRenderer extends AlchemyCircleRenderer
{
    public static final int numberOfSweeps = 5;
    public static final int startTime = 50;
    public static final int sweepTime = 40;
    public static final int inwardRotationTime = 50;
    public static final float arcLength;
    public static final float theta2 = 0.31415927f;
    public static final int endTime = 300;
    public final ResourceLocation[] arraysResources;
    public float offsetFromFace;
    
    public BindingAlchemyCircleRenderer() {
        super(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BindingArray.png"));
        this.offsetFromFace = -0.9f;
        (this.arraysResources = new ResourceLocation[5])[0] = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BindingLightningArray.png");
        this.arraysResources[1] = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BindingLightningArray.png");
        this.arraysResources[2] = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BindingLightningArray.png");
        this.arraysResources[3] = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BindingLightningArray.png");
        this.arraysResources[4] = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/BindingLightningArray.png");
    }
    
    public float getRotation(final int circle, final float craftTime) {
        final float offset = 2.0f;
        if (circle == -1) {
            return craftTime * 360.0f * 2.0f / 5.0f / 40.0f;
        }
        if (craftTime >= offset) {
            final float modifier = (float)Math.pow(craftTime - offset, 1.5);
            return modifier * 0.5f;
        }
        return 0.0f;
    }
    
    public float getSecondaryRotation(final int circle, final float craftTime) {
        final float offset = 50.0f;
        if (craftTime >= offset) {
            final float modifier = (float)Math.pow(craftTime - offset, 1.7);
            return modifier * 0.5f;
        }
        return 0.0f;
    }
    
    public float getVerticalOffset(final int circle, final float craftTime) {
        if (circle >= 0 && circle <= 4) {
            if (craftTime < 5.0f) {
                return 0.0f;
            }
            if (craftTime <= 40.0f) {
                return (float)(-0.4 * Math.pow((craftTime - 5.0f) / 35.0f, 3.0));
            }
            return -0.4f;
        }
        else {
            if (craftTime < 5.0f) {
                return 0.0f;
            }
            if (craftTime <= 40.0f) {
                return (float)(-0.4 * Math.pow((craftTime - 5.0f) / 35.0f, 3.0));
            }
            return -0.4f;
        }
    }
    
    public float getInwardRotation(final int circle, final float craftTime) {
        final float offset = 250.0f;
        if (craftTime < offset) {
            return 0.0f;
        }
        if (craftTime <= offset + 50.0f) {
            return 1.8f * (craftTime - offset);
        }
        return 90.0f;
    }
    
    @Override
    public void renderAt(final TileEntity tile, final double x, final double y, final double z, final float craftTime) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        final float rot = this.getRotation(-1, craftTime);
        final float size = 3.0f;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.arrayResource);
        GlStateManager.func_179129_p();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179137_b(x, y, z);
        final EnumFacing sideHit = EnumFacing.UP;
        GlStateManager.func_179109_b(sideHit.func_82601_c() * this.offsetFromFace, sideHit.func_96559_d() * this.offsetFromFace, sideHit.func_82599_e() * this.offsetFromFace);
        switch (sideHit) {
            case DOWN: {
                GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
            }
            case SOUTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
                break;
            }
            case UP: {
                GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 0.5f, this.getVerticalOffset(craftTime));
        final double var31 = 0.0;
        final double var32 = 1.0;
        final double var33 = 0.0;
        final double var34 = 1.0;
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(rot, 0.0f, 0.0f, 1.0f);
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        wr.func_181662_b((double)(size / 2.0f), (double)(size / 2.0f), 0.0).func_187315_a(var32, var34).func_181675_d();
        wr.func_181662_b((double)(size / 2.0f), (double)(-size / 2.0f), 0.0).func_187315_a(var32, var33).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), (double)(-size / 2.0f), 0.0).func_187315_a(var31, var33).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), (double)(size / 2.0f), 0.0).func_187315_a(var31, var34).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        for (int i = 0; i < 5; ++i) {
            GlStateManager.func_179094_E();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.arraysResources[i]);
            final float newSize = 1.0f;
            final float distance = getDistanceOfCircle(i, craftTime);
            final float angle = getAngleOfCircle(i, craftTime);
            final float rotation = this.getRotation(i, craftTime);
            GlStateManager.func_179137_b(distance * Math.sin(angle), -distance * Math.cos(angle), (double)this.getVerticalOffset(i, craftTime));
            GlStateManager.func_179114_b((float)(i * 360 / 5), 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(this.getInwardRotation(i, craftTime), 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(rotation, 0.0f, 0.0f, 1.0f);
            wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            wr.func_181662_b((double)(newSize / 2.0f), (double)(newSize / 2.0f), 0.0).func_187315_a(var32, var34).func_181675_d();
            wr.func_181662_b((double)(newSize / 2.0f), (double)(-newSize / 2.0f), 0.0).func_187315_a(var32, var33).func_181675_d();
            wr.func_181662_b((double)(-newSize / 2.0f), (double)(-newSize / 2.0f), 0.0).func_187315_a(var31, var33).func_181675_d();
            wr.func_181662_b((double)(-newSize / 2.0f), (double)(newSize / 2.0f), 0.0).func_187315_a(var31, var34).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
    }
    
    public static float getAngleOfCircle(final int circle, final float craftTime) {
        if (circle >= 0 && circle <= 4) {
            float originalAngle = (float)(circle * 2 * 3.141592653589793 / 5.0);
            final double sweep = (craftTime - 50.0f) / 40.0f;
            if (sweep >= 0.0 && sweep < 5.0) {
                final float offset = (float)((int)sweep * 40 + 50);
                originalAngle += (float)(2.5132741228718345 * (int)sweep + getAngle(craftTime - offset, (int)sweep));
            }
            else if (sweep >= 5.0) {
                originalAngle += (float)(12.566370614359172 + (craftTime - 200.0f - 50.0f) * 2.0f * 3.141592653589793 * 2.0 / 5.0 / 40.0);
            }
            return originalAngle;
        }
        return 0.0f;
    }
    
    public static float getAngle(final float craftTime, final int sweep) {
        final float rDP = craftTime / 40.0f * BindingAlchemyCircleRenderer.arcLength;
        final float rEnd = (float)Math.sqrt(rDP * rDP + 4.0f - 2.0f * rDP * 2.0f * Math.cos(0.3141592741012573));
        return (float)Math.acos((4.0f + rEnd * rEnd - rDP * rDP) / (2.0f * rEnd * 2.0f));
    }
    
    public static float getDistanceOfCircle(final int circle, final float craftTime) {
        final double sweep = (craftTime - 50.0f) / 40.0f;
        if (sweep >= 0.0 && sweep < 5.0) {
            final float offset = (float)((int)sweep * 40 + 50);
            final float angle = getAngle(craftTime - offset, (int)sweep);
            final float thetaPrime = (float)(2.827433379488536 - angle);
            return (float)(2.0 * Math.sin(0.3141592741012573) / Math.sin(thetaPrime));
        }
        if (sweep >= 5.0 && craftTime < 300.0f) {
            return 2.0f - 2.0f * (craftTime - 50.0f - 200.0f) / 50.0f;
        }
        if (craftTime >= 300.0f) {
            return 0.0f;
        }
        return 2.0f;
    }
    
    static {
        arcLength = (float)Math.sqrt(8.0 - 8.0 * Math.cos(2.5132741228718345));
    }
}
