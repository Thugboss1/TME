// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiOptions;

public class MyOptions extends GuiOptions
{
    private GuiSettings settingsScreen;
    private String buttonName;
    Minecraft field_146297_k;
    
    public MyOptions(final String buttonName, final GuiSettings settingsScreen, final GuiScreen par1GuiScreen, final GameSettings par2GameSettings) {
        super(par1GuiScreen, par2GameSettings);
        this.field_146297_k = Minecraft.func_71410_x();
        this.buttonName = buttonName;
        this.settingsScreen = settingsScreen;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.add(new GuiButton(300, this.field_146294_l / 2 - 100, this.field_146295_m / 6 + 10, I18n.func_135052_a(this.buttonName, new Object[0])));
    }
    
    protected void func_146284_a(final GuiButton par1GuiButton) throws IOException {
        super.func_146284_a(par1GuiButton);
        if (par1GuiButton.field_146124_l && par1GuiButton.field_146127_k == 300) {
            this.field_146297_k.field_71474_y.func_74303_b();
            this.field_146297_k.func_147108_a((GuiScreen)this.settingsScreen);
        }
    }
}
