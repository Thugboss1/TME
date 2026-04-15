// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftbquests.block.BlockTaskScreen;
import com.feed_the_beast.ftbquests.tile.ITaskScreen;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTaskScreen extends TileEntitySpecialRenderer<TileTaskScreenCore>
{
    public void render(final TileTaskScreenCore screen, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!ClientQuestFile.exists()) {
            return;
        }
        final TaskData taskData = screen.getTaskData();
        if (taskData == null) {
            return;
        }
        double mx = -1.0;
        double my = -1.0;
        final RayTraceResult ray = Minecraft.func_71410_x().field_71476_x;
        if (!screen.inputOnly && ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK && ray.field_178784_b == screen.getFacing()) {
            final TileEntity tileEntity = screen.func_145831_w().func_175625_s(ray.func_178782_a());
            if (tileEntity == screen || tileEntity instanceof ITaskScreen) {
                final ITaskScreen base = (ITaskScreen)tileEntity;
                if (base.getScreen() == screen) {
                    mx = BlockTaskScreen.getClickX(screen.facing, base.getOffsetX(), base.getOffsetZ(), ray.field_72307_f.field_72450_a - ray.func_178782_a().func_177958_n(), ray.field_72307_f.field_72449_c - ray.func_178782_a().func_177952_p(), screen.size);
                    my = BlockTaskScreen.getClickY(base.getOffsetY(), ray.field_72307_f.field_72448_b % 1.0, screen.size);
                }
            }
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
        GlStateManager.func_179109_b((float)(-screen.size), -screen.size * 2.0f, -0.01f);
        GlStateManager.func_179139_a(screen.size * 2.0 + 1.0, screen.size * 2.0 + 1.0, 1.0);
        String top1 = screen.inputOnly ? "" : taskData.task.quest.getUnformattedTitle();
        String top2 = screen.inputOnly ? "" : taskData.task.getUnformattedTitle();
        if (top1.isEmpty() || top1.equals(top2)) {
            top1 = top2;
            top2 = "";
        }
        if (my >= 0.0 && my <= 0.17 && !screen.indestructible && taskData.task.quest.tasks.size() > 1) {
            top1 = TextFormatting.GOLD + top1;
        }
        this.drawString(font, top1, 0.02, 0.15);
        double iconY = 0.5;
        if (!top2.isEmpty()) {
            this.drawString(font, top2, 0.17, 0.07);
            iconY = 0.54;
        }
        if (!screen.inputOnly && !taskData.task.hideProgressNumbers() && taskData.task.isComplete(taskData.data)) {
            this.drawString(font, TextFormatting.GREEN + taskData.getProgressString() + " / " + taskData.task.getMaxProgressString(), 0.83, 0.15);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (screen.inputOnly) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            final TextureAtlasSprite sprite = FTBQuestsClientEventHandler.inputBlockSprite;
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a((double)sprite.func_94209_e(), (double)sprite.func_94210_h()).func_181675_d();
            buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a((double)sprite.func_94212_f(), (double)sprite.func_94210_h()).func_181675_d();
            buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a((double)sprite.func_94212_f(), (double)sprite.func_94206_g()).func_181675_d();
            buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a((double)sprite.func_94209_e(), (double)sprite.func_94206_g()).func_181675_d();
            tessellator.func_78381_a();
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, iconY, 0.0);
        GlStateManager.func_179139_a(screen.inputOnly ? 0.5 : 0.45, screen.inputOnly ? 0.5 : 0.45, 1.0);
        GlStateManager.func_179091_B();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (screen.inputOnly && !screen.inputModeIcon.func_190926_b()) {
            ItemIcon.drawItem3D(screen.inputModeIcon);
        }
        else {
            taskData.task.drawScreen(taskData);
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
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
}
