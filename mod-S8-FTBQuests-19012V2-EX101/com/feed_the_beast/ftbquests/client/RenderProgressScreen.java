// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenCore;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderProgressScreen extends TileEntitySpecialRenderer<TileProgressScreenCore>
{
    public static final Color4I COLOR_NOT_STARTED;
    public static final Color4I COLOR_IN_PROGRESS;
    public static final Color4I COLOR_COMPLETED;
    
    public void render(final TileProgressScreenCore screen, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!ClientQuestFile.exists()) {
            return;
        }
        final Chapter chapter = ClientQuestFile.INSTANCE.getChapter(screen.chapter);
        if (chapter == null) {
            return;
        }
        final QuestData team = ClientQuestFile.INSTANCE.getData(screen.team);
        if (team == null) {
            return;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_187432_a(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(screen.getFacing().func_185119_l() + 180.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        this.func_190053_a(true);
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179141_d();
        final FontRenderer font = this.func_147498_b();
        final boolean flag = font.func_82883_a();
        font.func_78264_a(true);
        final int size = Math.min(screen.width * 2, screen.height);
        GlStateManager.func_179109_b(-size / 2.0f, (float)(-size), -0.001f);
        GlStateManager.func_179152_a(size + 1.0f, size + 1.0f, 1.0f);
        if (!screen.fullscreen) {
            this.drawString(font, chapter.getYellowDisplayName() + TextFormatting.RESET + " | " + team.getDisplayName().func_150254_d(), 0.02, 0.12);
            this.drawString(font, chapter.getRelativeProgress(team) + "%", 0.86, 0.12);
        }
        if (!chapter.quests.isEmpty()) {
            double minX = Double.POSITIVE_INFINITY;
            double minY = Double.POSITIVE_INFINITY;
            double maxX = Double.NEGATIVE_INFINITY;
            double maxY = Double.NEGATIVE_INFINITY;
            for (final Quest quest : chapter.quests) {
                minX = Math.min(minX, quest.x - quest.size / 2.0);
                minY = Math.min(minY, quest.y - quest.size / 2.0);
                maxX = Math.max(maxX, quest.x + quest.size / 2.0);
                maxY = Math.max(maxY, quest.y + quest.size / 2.0);
            }
            final double sizeX = maxX - minX;
            final double sizeY = maxY - minY;
            if (!screen.fullscreen) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.15f, 0.15f, 0.0f);
                GlStateManager.func_179152_a(0.7f, 0.7f, 1.0f);
            }
            GlStateManager.func_179090_x();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            final int a = 255;
            for (final Quest quest2 : chapter.quests) {
                final int p = quest2.getRelativeProgress(team);
                int r;
                int g;
                int b;
                if (p == 0) {
                    r = RenderProgressScreen.COLOR_NOT_STARTED.redi();
                    g = RenderProgressScreen.COLOR_NOT_STARTED.greeni();
                    b = RenderProgressScreen.COLOR_NOT_STARTED.bluei();
                }
                else if (p == 100) {
                    r = RenderProgressScreen.COLOR_COMPLETED.redi();
                    g = RenderProgressScreen.COLOR_COMPLETED.greeni();
                    b = RenderProgressScreen.COLOR_COMPLETED.bluei();
                }
                else {
                    r = RenderProgressScreen.COLOR_IN_PROGRESS.redi();
                    g = RenderProgressScreen.COLOR_IN_PROGRESS.greeni();
                    b = RenderProgressScreen.COLOR_IN_PROGRESS.bluei();
                }
                final double rw = (1.0 / sizeX - 0.005) * quest2.size;
                final double rh = (1.0 / sizeY - 0.005) * quest2.size;
                final double rx = (quest2.x - minX) / sizeX + 0.0025 - rw / 2.0;
                final double ry = (quest2.y - minY) / sizeY + 0.0025 - rh / 2.0;
                buffer.func_181662_b(rx, ry, 0.0).func_181669_b(r, g, b, a).func_181675_d();
                buffer.func_181662_b(rx, ry + rh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
                buffer.func_181662_b(rx + rw, ry + rh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
                buffer.func_181662_b(rx + rw, ry, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            }
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
            final double d = 3.0 * (size + 1.0);
            if (!screen.hideIcons && Minecraft.func_71410_x().field_71439_g.func_70092_e(screen.func_174877_v().func_177958_n() + 0.5, screen.func_174877_v().func_177956_o() + 0.5 + screen.height / 2.0, screen.func_174877_v().func_177952_p() + 0.5) <= d * d) {
                for (final Quest quest3 : chapter.quests) {
                    final double s = Math.max(sizeX, sizeY);
                    final double rw2 = 0.75 / s * quest3.size;
                    final double rh2 = 0.75 / s * quest3.size;
                    final double rx2 = (quest3.x - minX) / sizeX;
                    final double ry2 = (quest3.y - minY) / sizeY;
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(rx2, ry2, -0.008999999612569809);
                    GlStateManager.func_179139_a(rw2, rh2, 1.0);
                    quest3.getIcon().draw3D();
                    GlStateManager.func_179121_F();
                }
            }
            if (!screen.fullscreen) {
                GlStateManager.func_179121_F();
            }
        }
        font.func_78264_a(flag);
        this.func_190053_a(false);
        GlStateManager.func_179145_e();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    private void drawString(final FontRenderer font, final String string, final double y, final double size) {
        if (string.isEmpty()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, y, 0.0);
        final int len = font.func_78256_a(string);
        double scale = size / 9.0;
        double w = len * scale;
        if (w > 1.0) {
            scale /= w;
            w = 1.0;
        }
        if (w > 0.9) {
            scale *= 0.9;
        }
        GlStateManager.func_179139_a(scale, scale, 1.0);
        font.func_78276_b(string, -len / 2, 0, -2565928);
        GlStateManager.func_179121_F();
    }
    
    static {
        COLOR_NOT_STARTED = Color4I.rgb(16729927);
        COLOR_IN_PROGRESS = Color4I.rgb(16768834);
        COLOR_COMPLETED = Color4I.rgb(6869825);
    }
}
