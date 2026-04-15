// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import noppes.npcs.ModelPartConfig;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.constants.EnumParts;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.model.ModelPlayerAlt;
import net.minecraft.client.renderer.entity.RenderLiving;

public class LayerNpcCloak extends LayerInterface
{
    public LayerNpcCloak(final RenderLiving render) {
        super(render);
    }
    
    @Override
    public void render(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        if (this.npc.textureCloakLocation == null) {
            if (this.npc.display.getCapeTexture() == null || this.npc.display.getCapeTexture().isEmpty() || !(this.model instanceof ModelPlayerAlt)) {
                return;
            }
            this.npc.textureCloakLocation = new ResourceLocation(this.npc.display.getCapeTexture());
        }
        GlStateManager.func_179124_c(0.0f, 0.0f, 0.0f);
        this.render.func_110776_a(this.npc.textureCloakLocation);
        GlStateManager.func_179094_E();
        final ModelPartConfig config = this.playerdata.getPartConfig(EnumParts.BODY);
        if (this.npc.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        GlStateManager.func_179109_b(config.transX, config.transY, config.transZ);
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.125f);
        final double d = this.npc.field_20066_r + (this.npc.field_20063_u - this.npc.field_20066_r) * par7 - (this.npc.field_70169_q + (this.npc.field_70165_t - this.npc.field_70169_q) * par7);
        final double d2 = this.npc.field_20065_s + (this.npc.field_20062_v - this.npc.field_20065_s) * par7 - (this.npc.field_70167_r + (this.npc.field_70163_u - this.npc.field_70167_r) * par7);
        final double d3 = this.npc.field_20064_t + (this.npc.field_20061_w - this.npc.field_20064_t) * par7 - (this.npc.field_70166_s + (this.npc.field_70161_v - this.npc.field_70166_s) * par7);
        final float f11 = this.npc.field_70760_ar + (this.npc.field_70761_aq - this.npc.field_70760_ar) * par7;
        final double d4 = MathHelper.func_76126_a(f11 * 3.141593f / 180.0f);
        final double d5 = -MathHelper.func_76134_b(f11 * 3.141593f / 180.0f);
        float f12 = (float)(d * d4 + d3 * d5) * 100.0f;
        final float f13 = (float)(d * d5 - d3 * d4) * 100.0f;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        final float f14 = this.npc.field_70126_B + (this.npc.field_70177_z - this.npc.field_70126_B) * par7;
        float f15 = 5.0f;
        if (this.npc.func_70093_af()) {
            f15 += 25.0f;
        }
        GlStateManager.func_179114_b(6.0f + f12 / 2.0f + f15, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(f13 / 2.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(-f13 / 2.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        ((ModelPlayerAlt)this.model).func_178728_c(0.0625f);
        GlStateManager.func_179121_F();
    }
    
    @Override
    public void rotate(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6) {
    }
}
