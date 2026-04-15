// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import org.lwjgl.opengl.ARBShaderObjects;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import vazkii.botania.client.core.helper.RenderHelper;
import vazkii.botania.api.internal.ShaderCallback;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.awt.Rectangle;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.boss.IBotaniaBoss;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class BossBarHandler
{
    public static final Set<IBotaniaBoss> bosses;
    public static final ResourceLocation defaultBossBar;
    private static final BarCallback barUniformCallback;
    
    private BossBarHandler() {
    }
    
    @SubscribeEvent
    public static void onBarRender(final RenderGameOverlayEvent.BossInfo evt) {
        final UUID infoUuid = evt.getBossInfo().func_186737_d();
        for (final IBotaniaBoss currentBoss : BossBarHandler.bosses) {
            if (currentBoss.getBossInfoUuid().equals(infoUuid)) {
                evt.setCanceled(true);
                final Minecraft mc = Minecraft.func_71410_x();
                final Rectangle bgRect = currentBoss.getBossBarTextureRect();
                final Rectangle fgRect = currentBoss.getBossBarHPTextureRect();
                final String name = evt.getBossInfo().func_186744_e().func_150254_d();
                final int c = evt.getResolution().func_78326_a() / 2;
                final int x = evt.getX();
                final int y = evt.getY();
                final int xf = x + (bgRect.width - fgRect.width) / 2;
                final int yf = y + (bgRect.height - fgRect.height) / 2;
                final int fw = (int)(fgRect.width * (double)evt.getBossInfo().func_186738_f());
                final int tx = c - mc.field_71466_p.func_78256_a(name) / 2;
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                final int auxHeight = currentBoss.bossBarRenderCallback(evt.getResolution(), x, y);
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                mc.field_71446_o.func_110577_a(currentBoss.getBossBarTexture());
                drawBar(currentBoss, x, y, bgRect.x, bgRect.y, bgRect.width, bgRect.height, true);
                drawBar(currentBoss, xf, yf, fgRect.x, fgRect.y, fw, fgRect.height, false);
                mc.field_71466_p.func_175063_a(name, (float)tx, (float)(y - 10), 10617228);
                GlStateManager.func_179147_l();
                evt.setIncrement(Math.max(bgRect.height, fgRect.height) + auxHeight + mc.field_71466_p.field_78288_b);
            }
        }
    }
    
    private static void drawBar(final IBotaniaBoss currentBoss, final int x, final int y, final int u, final int v, final int w, final int h, final boolean bg) {
        final int program = currentBoss.getBossBarShaderProgram(bg);
        final boolean useShader = program > 0;
        if (useShader) {
            final ShaderCallback callback = currentBoss.getBossBarShaderCallback(bg, program);
            BossBarHandler.barUniformCallback.set(u, v, callback);
            ShaderHelper.useShader(program, BossBarHandler.barUniformCallback);
        }
        RenderHelper.drawTexturedModalRect(x, y, 0.0f, u, v, w, h);
        if (useShader) {
            ShaderHelper.releaseShader();
        }
    }
    
    static {
        bosses = Collections.newSetFromMap(new WeakHashMap<IBotaniaBoss, Boolean>());
        defaultBossBar = new ResourceLocation("botania:textures/gui/bossBar.png");
        barUniformCallback = new BarCallback();
    }
    
    private static class BarCallback implements ShaderCallback
    {
        int x;
        int y;
        ShaderCallback callback;
        
        @Override
        public void call(final int shader) {
            final int startXUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"startX");
            final int startYUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"startY");
            ARBShaderObjects.glUniform1iARB(startXUniform, this.x);
            ARBShaderObjects.glUniform1iARB(startYUniform, this.y);
            if (this.callback != null) {
                this.callback.call(shader);
            }
        }
        
        void set(final int x, final int y, final ShaderCallback callback) {
            this.x = x;
            this.y = y;
            this.callback = callback;
        }
    }
}
