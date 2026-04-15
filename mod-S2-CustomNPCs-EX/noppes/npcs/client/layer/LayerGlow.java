// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.renderer.RenderCustomNpc;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerGlow implements LayerRenderer<EntityNPCInterface>
{
    private final RenderCustomNpc renderer;
    
    public LayerGlow(final RenderCustomNpc npcRenderer) {
        this.renderer = npcRenderer;
    }
    
    public void doRenderLayer(final EntityNPCInterface npc, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (npc.display.getOverlayTexture().isEmpty()) {
            return;
        }
        if (npc.textureGlowLocation == null) {
            npc.textureGlowLocation = new ResourceLocation(npc.display.getOverlayTexture());
        }
        this.renderer.func_110776_a(npc.textureGlowLocation);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(1, 1);
        GlStateManager.func_179140_f();
        GlStateManager.func_179143_c(514);
        final char c0 = '\uf0f0';
        final int i = c0 % 65536;
        final int j = c0 / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, i / 1.0f, j / 1.0f);
        GlStateManager.func_179145_e();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.renderer.func_177087_b().func_78088_a((Entity)npc, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        this.renderer.func_177105_a((EntityLiving)npc);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179143_c(515);
    }
    
    public boolean func_177142_b() {
        return true;
    }
}
