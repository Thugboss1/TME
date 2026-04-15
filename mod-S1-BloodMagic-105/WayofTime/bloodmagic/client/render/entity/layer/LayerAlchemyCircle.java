// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity.layer;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;

@SideOnly(Side.CLIENT)
public class LayerAlchemyCircle<T extends EntityCorruptedSheep> implements LayerRenderer<T>
{
    private static final ResourceLocation ARRAY_TEXTURE;
    float rotationspeed;
    
    public LayerAlchemyCircle() {
        this.rotationspeed = 10.0f;
    }
    
    public void doRenderLayer(final EntityCorruptedSheep demon, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (demon.getCastTimer() <= 0) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        final float rot = this.rotationspeed * (partialTicks + demon.field_70173_aa);
        final float secondaryRot = 0.0f;
        final float size = 3.0f;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(LayerAlchemyCircle.ARRAY_TEXTURE);
        GlStateManager.func_179129_p();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179137_b(0.0, 1.5, 0.0);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(rot, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(secondaryRot, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(secondaryRot * 0.45812f, 0.0f, 0.0f, 1.0f);
        final double var31 = 0.0;
        final double var32 = 1.0;
        final double var33 = 0.0;
        final double var34 = 1.0;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        wr.func_181662_b((double)(size / 2.0f), (double)(size / 2.0f), 0.0).func_187315_a(var32, var34).func_181675_d();
        wr.func_181662_b((double)(size / 2.0f), (double)(-size / 2.0f), 0.0).func_187315_a(var32, var33).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), (double)(-size / 2.0f), 0.0).func_187315_a(var31, var33).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), (double)(size / 2.0f), 0.0).func_187315_a(var31, var34).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        ARRAY_TEXTURE = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/FastMinerSigil.png");
    }
}
