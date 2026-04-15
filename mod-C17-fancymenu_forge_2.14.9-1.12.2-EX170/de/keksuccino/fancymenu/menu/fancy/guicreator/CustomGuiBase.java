// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.guicreator;

import java.io.IOException;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiScreen;

public class CustomGuiBase extends GuiScreen
{
    private final String identifier;
    private String menutitle;
    public boolean closeOnEsc;
    public String title;
    private GuiScreen overrides;
    public GuiScreen parent;
    
    public CustomGuiBase(final String title, final String identifier, final boolean closeOnEsc, @Nullable final GuiScreen parent, @Nullable final GuiScreen overrides) {
        this.menutitle = title;
        this.identifier = identifier;
        this.closeOnEsc = closeOnEsc;
        this.overrides = overrides;
        this.parent = parent;
        this.title = title;
    }
    
    public void onClose() {
        if (this.parent != null) {
            Minecraft.func_71410_x().func_147108_a(this.parent);
        }
        else {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
        }
    }
    
    public ITextComponent getTitle() {
        return (ITextComponent)new TextComponentString(this.menutitle);
    }
    
    public String getTitleString() {
        return this.menutitle;
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1 && this.closeOnEsc) {
            if (this.parent != null) {
                this.field_146297_k.func_147108_a(this.parent);
            }
            else {
                this.field_146297_k.func_147108_a((GuiScreen)null);
            }
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
    }
    
    public void func_73863_a(final int p_render_1_, final int p_render_2_, final float p_render_3_) {
        this.func_146276_q_();
        if (this.title != null) {
            this.func_73732_a(Minecraft.func_71410_x().field_71466_p, this.menutitle, this.field_146294_l / 2, 8, 16777215);
        }
        super.func_73863_a(p_render_1_, p_render_2_, p_render_3_);
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public GuiScreen getOverriddenScreen() {
        return this.overrides;
    }
}
