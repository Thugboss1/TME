// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.fx;

import com.zeitheron.hammercore.utils.color.ColorHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import java.util.List;
import com.zeitheron.hammercore.client.particle.api.SimpleParticle;

public class FXShadowBeam extends SimpleParticle
{
    public final List<Vec3d> positions;
    
    public FXShadowBeam(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final List<Vec3d> positions) {
        super(worldIn, posXIn, posYIn, posZIn);
        this.positions = positions;
        this.field_70547_e = 20;
    }
    
    public void doRenderParticle(final double x, final double y, final double z, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float age = Math.min(this.field_70546_d + partialTicks, (float)this.field_70547_e);
        if (age <= 5.0f) {
            this.field_70544_f = age / 5.0f;
        }
        if (this.field_70547_e - age <= 5.0f) {
            this.field_70544_f = (this.field_70547_e - age) / 5.0f;
        }
        GlStateManager.func_179094_E();
        final float w = GL11.glGetFloat(2849);
        GL11.glLineWidth(8.0f * Math.max(0.001f, this.field_70544_f));
        GlStateManager.func_179147_l();
        ColorHelper.glColor1ia(1997725695);
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        for (int i = 0; i < this.positions.size() - 1; ++i) {
            final Vec3d pos = this.positions.get(i);
            final Vec3d pos2 = this.positions.get(i + 1);
            GL11.glBegin(1);
            GL11.glVertex3d(pos.field_72450_a - this.field_187126_f, pos.field_72448_b - this.field_187127_g, pos.field_72449_c - this.field_187128_h);
            GL11.glVertex3d(pos2.field_72450_a - this.field_187126_f, pos2.field_72448_b - this.field_187127_g, pos2.field_72449_c - this.field_187128_h);
            GL11.glEnd();
        }
        GL11.glLineWidth(w);
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
        GlStateManager.func_179121_F();
    }
}
