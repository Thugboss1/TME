// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.client.renderer;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.draconicevolution.client.render.effect.EffectTrackerFusionCrafting;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import thelm.packagedauto.client.RenderTimer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.ResourceLocation;
import thelm.packageddraconic.tile.TileFusionCrafter;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RendererFusionCrafter extends TileEntitySpecialRenderer<TileFusionCrafter>
{
    public static final ResourceLocation PARTICLE;
    
    public void render(final TileFusionCrafter te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (MinecraftForgeClient.getRenderPass() == 0) {
            final ItemStack stack = te.getStackInCore(1).func_190926_b() ? te.getStackInCore(0) : te.getStackInCore(1);
            if (!stack.func_190926_b()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
                GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
                GlStateManager.func_179114_b((RenderTimer.INSTANCE.getTicks() + partialTicks) * 0.8f, 0.0f, -1.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
                GlStateManager.func_179121_F();
            }
        }
        else {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            if (player != null && te.effects != null) {
                EffectTrackerFusionCrafting.interpPosX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
                EffectTrackerFusionCrafting.interpPosY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
                EffectTrackerFusionCrafting.interpPosZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
                Minecraft.func_71410_x().func_110434_K().func_110577_a(RendererFusionCrafter.PARTICLE);
                final Tessellator tessellator = Tessellator.func_178181_a();
                GlStateManager.func_179147_l();
                GlStateManager.func_179140_f();
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179092_a(516, 0.0f);
                for (final EffectTrackerFusionCrafting effect : te.effects) {
                    effect.renderEffect(tessellator, partialTicks);
                }
                GlStateManager.func_179084_k();
                GlStateManager.func_179145_e();
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179092_a(516, 0.1f);
            }
        }
    }
    
    static {
        PARTICLE = new ResourceLocation("draconicevolution:textures/blocks/fusion_crafting/fusion_particle.png");
    }
}
