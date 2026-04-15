// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl;

import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import com.zeitheron.hammercore.client.HCClientOptions;
import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import com.zeitheron.hammercore.client.utils.texture.gui.TexElement;
import com.zeitheron.hammercore.client.utils.texture.gui.GuiTexBakery;
import com.zeitheron.hammercore.client.utils.texture.gui.DynGuiTex;
import net.minecraft.client.gui.GuiScreen;

public class GuiPersonalisation extends GuiScreen
{
    public int page;
    public DynGuiTex tex;
    
    public void func_73866_w_() {
        final GuiTexBakery b = GuiTexBakery.start();
        b.body(0, 0, 176, 206);
        b.body(-70, 10, 64, 20);
        b.body(-70, 32, 64, 20);
        this.tex = b.bake();
        super.func_73866_w_();
    }
    
    public void func_73863_a(int mouseX, int mouseY, final float partialTicks) {
        this.func_146276_q_();
        final int xSize = 176;
        final int ySize = 206;
        final int guiLeft = (this.field_146294_l - xSize) / 2;
        final int guiTop = (this.field_146295_m - ySize) / 2;
        this.tex.elements.get(2).render(guiLeft, guiTop);
        final List<GuiTheme> ts = GuiTheme.THEMES;
        final int is = this.page * 5;
        final int tp = ts.size() / 5;
        for (int i = is; i < Math.min(is + 5, ts.size()); ++i) {
            final int j = i - is;
            final GuiTheme th = ts.get(i % ts.size());
            final GuiTexBakery b = GuiTexBakery.start();
            b.body(0, 0, 32, 32);
            b.slot(7, 7);
            final DynGuiTex tex = b.bake();
            tex.theme = th;
            tex.render(guiLeft + 8, guiTop + 7 + j * 40);
            this.field_146289_q.func_175065_a(th.name, (float)(guiLeft + 45), (float)(guiTop + 17 + j * 40), th.textShadeColor, false);
            this.field_146289_q.func_175065_a(th.name, (float)(guiLeft + 44), (float)(guiTop + 16 + j * 40), th.textColor, false);
            if (tex.elements.get(0).intersects(mouseX - guiLeft - 8, mouseY - guiTop - 7 - j * 40, 1, 1)) {
                this.func_146279_a("Select '" + th.name + "'", mouseX, mouseY);
                RenderHelper.func_74518_a();
            }
        }
        if (this.page < tp - 1) {
            this.tex.elements.get(1).render(guiLeft, guiTop);
            this.field_146289_q.func_175065_a("Next", (float)(guiLeft - 63 + 12), (float)(guiTop + 17), GuiTheme.CURRENT_THEME.getColor(8), false);
            this.field_146289_q.func_175065_a("Next", (float)(guiLeft - 64 + 12), (float)(guiTop + 16), GuiTheme.CURRENT_THEME.getColor(7), false);
        }
        if (this.page > 0) {
            this.tex.elements.get(0).render(guiLeft, guiTop);
            this.field_146289_q.func_175065_a("Back", (float)(guiLeft - 63 + 12), (float)(guiTop + 17 + 22), GuiTheme.CURRENT_THEME.getColor(8), false);
            this.field_146289_q.func_175065_a("Back", (float)(guiLeft - 64 + 12), (float)(guiTop + 16 + 22), GuiTheme.CURRENT_THEME.getColor(7), false);
        }
        mouseX -= guiLeft;
        mouseY -= guiTop;
        if (mouseX >= -70 && mouseX < -16) {
            if (mouseY >= 10 && mouseY < 30 && this.page < tp - 1) {
                this.func_146279_a("Next", mouseX + guiLeft, mouseY + guiTop);
            }
            if (mouseY >= 32 && mouseY < 52 && this.page > 0) {
                this.func_146279_a("Back", mouseX + guiLeft, mouseY + guiTop);
            }
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    protected void func_73864_a(int mouseX, int mouseY, final int mouseButton) throws IOException {
        final int xSize = 176;
        final int ySize = 206;
        final int guiLeft = (this.field_146294_l - xSize) / 2;
        final int guiTop = (this.field_146295_m - ySize) / 2;
        final List<GuiTheme> ts = GuiTheme.THEMES;
        final int is = this.page * 5;
        final int tp = ts.size() / 5;
        for (int i = is; i < Math.min(is + 5, ts.size()); ++i) {
            final int j = i - is;
            final GuiTheme th = ts.get(i % ts.size());
            final GuiTexBakery b = GuiTexBakery.start();
            b.body(0, 0, 32, 32);
            b.slot(7, 7);
            final DynGuiTex tex = b.bake();
            tex.theme = th;
            if (tex.elements.get(0).intersects(mouseX - guiLeft - 8, mouseY - guiTop - 7 - j * 40, 1, 1)) {
                HCClientOptions.getOptions().setTheme(th.name);
                this.tex.theme = GuiTheme.CURRENT_THEME;
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                break;
            }
        }
        mouseX -= guiLeft;
        mouseY -= guiTop;
        if (mouseX >= -70 && mouseX < -16) {
            if (mouseY >= 32 && mouseY < 52 && this.page > 0) {
                --this.page;
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            }
            if (mouseY >= 10 && mouseY < 30 && this.page < tp - 1) {
                ++this.page;
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            }
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
}
