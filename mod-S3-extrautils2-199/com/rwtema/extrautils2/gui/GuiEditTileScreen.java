// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui;

import com.rwtema.extrautils2.blocks.BlockScreen;
import net.minecraft.util.text.TextFormatting;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ChatAllowedCharacters;
import java.io.IOException;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.GuiButton;
import com.rwtema.extrautils2.tile.TileScreen;
import net.minecraft.client.gui.GuiScreen;

public class GuiEditTileScreen extends GuiScreen
{
    private final TileScreen screen;
    String text;
    int timer;
    private GuiButton doneBtn;
    
    public GuiEditTileScreen(final TileScreen screen) {
        this.timer = 0;
        this.screen = screen;
        this.text = screen.id;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        ++this.timer;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        Keyboard.enableRepeatEvents(true);
        this.field_146292_n.add(this.doneBtn = new GuiButton(0, this.field_146294_l / 2 - 100, this.field_146295_m / 4 + 120, I18n.func_135052_a("gui.done", new Object[0])));
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button.field_146124_l && button.field_146127_k == 0) {
            NetworkHandler.sendPacketToServer(new TileScreen.PacketEditScreen(this.screen.func_174877_v(), this.text));
            this.field_146297_k.func_147108_a((GuiScreen)null);
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
        }
        else if (keyCode == 28) {
            this.func_146284_a(this.doneBtn);
        }
        if (!GuiScreen.func_175279_e(keyCode)) {
            String s = this.text;
            if (keyCode == 14 && s.length() > 0) {
                s = s.substring(0, s.length() - 1);
            }
            if (!TileScreen.illegalPatternControlCode.matcher("" + typedChar).find() && ChatAllowedCharacters.func_71566_a(typedChar) && s.length() <= 12) {
                s += typedChar;
            }
            this.text = s;
            return;
        }
        String string = GuiScreen.func_146277_j();
        string = string.replace("http:", "");
        string = string.replace("https:", "");
        string = string.replace("www.", "");
        string = string.replace("i.imgur.com", "");
        string = string.replace("imgur.com", "");
        string = string.replace("gallery/", "");
        string = string.replace(".png", "");
        string = string.replace("/a/", "");
        string = string.replace("/", "");
        final int i = string.lastIndexOf(46);
        if (i != -1) {
            string = string.substring(0, i);
        }
        string = string.replace(".", "");
        if (string.length() > 10 || TileScreen.illegalPatternControlCode.matcher(string).find()) {
            return;
        }
        this.text = string;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73732_a(this.field_146289_q, Lang.translate("Select Screen Display Image"), this.field_146294_l / 2, 40, 16777215);
        this.func_73732_a(this.field_146289_q, "i.imgur.com/" + TextFormatting.BOLD + this.text + TextFormatting.RESET + ".png", this.field_146294_l / 2, 80, 16777215);
        if (BlockScreen.maxSize > 0) {
            this.func_73732_a(this.field_146289_q, Lang.translateArgs("Max file size is %s kb", BlockScreen.maxSize >> 10), this.field_146294_l / 2, 120, 16777215);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
}
