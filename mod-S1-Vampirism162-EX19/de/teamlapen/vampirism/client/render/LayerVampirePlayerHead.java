// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import de.teamlapen.lib.lib.client.render.RenderUtil;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerVampirePlayerHead implements LayerRenderer<AbstractClientPlayer>
{
    private final RenderPlayer playerRenderer;
    private final ResourceLocation[] eyeOverlays;
    private final ResourceLocation[] fangOverlays;
    
    public LayerVampirePlayerHead(final RenderPlayer playerRendererIn) {
        this.playerRenderer = playerRendererIn;
        this.eyeOverlays = new ResourceLocation[16];
        for (int i = 0; i < this.eyeOverlays.length; ++i) {
            this.eyeOverlays[i] = new ResourceLocation("vampirism:textures/entity/vanilla/eyes" + i + ".png");
        }
        this.fangOverlays = new ResourceLocation[7];
        for (int i = 0; i < this.fangOverlays.length; ++i) {
            this.fangOverlays[i] = new ResourceLocation("vampirism:textures/entity/vanilla/fangs" + i + ".png");
        }
    }
    
    public void doRenderLayer(final AbstractClientPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (Configs.disable_vampireEyes) {
            return;
        }
        final VampirePlayer vampirePlayer = VampirePlayer.get((EntityPlayer)player);
        if (vampirePlayer.getLevel() > 0 && !vampirePlayer.isDisguised() && !player.func_82150_aj()) {
            final int eyeType = Math.max(0, Math.min(vampirePlayer.getEyeType(), this.eyeOverlays.length - 1));
            final int fangType = Math.max(0, Math.min(vampirePlayer.getFangType(), this.fangOverlays.length - 1));
            GlStateManager.func_179094_E();
            if (player.func_70093_af()) {
                GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            }
            this.playerRenderer.func_110776_a(this.fangOverlays[fangType]);
            this.playerRenderer.func_177087_b().field_78116_c.func_78785_a(scale);
            if (vampirePlayer.getGlowingEyes()) {
                RenderUtil.renderGlowing((net.minecraft.client.renderer.entity.RenderLivingBase<AbstractClientPlayer>)this.playerRenderer, this.playerRenderer.func_177087_b().field_78116_c, this.eyeOverlays[eyeType], 240.0f, player, scale);
            }
            else {
                this.renderNormalEyes(eyeType, scale);
            }
            GlStateManager.func_179121_F();
        }
    }
    
    public boolean func_177142_b() {
        return true;
    }
    
    private void renderNormalEyes(final int eyeType, final float scale) {
        this.playerRenderer.func_110776_a(this.eyeOverlays[eyeType]);
        this.playerRenderer.func_177087_b().field_78116_c.func_78785_a(scale);
    }
}
