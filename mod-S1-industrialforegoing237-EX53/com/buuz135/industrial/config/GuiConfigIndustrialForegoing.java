// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.config;

import net.minecraft.client.gui.GuiButton;
import java.util.Arrays;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiConfigIndustrialForegoing extends GuiConfig
{
    public GuiConfigIndustrialForegoing(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "industrialforegoing", false, false, "Industrial Foregoing Config");
    }
    
    public static List<IConfigElement> getConfigElements() {
        return Arrays.asList((IConfigElement)new ConfigElement(CustomConfiguration.config.getCategory("client")), (IConfigElement)new ConfigElement(CustomConfiguration.config.getCategory("general")), (IConfigElement)new ConfigElement(CustomConfiguration.config.getCategory("machines")));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    protected void func_146284_a(final GuiButton button) {
        super.func_146284_a(button);
        if (CustomConfiguration.config.hasChanged()) {
            CustomConfiguration.config.save();
        }
        CustomConfiguration.sync();
    }
}
