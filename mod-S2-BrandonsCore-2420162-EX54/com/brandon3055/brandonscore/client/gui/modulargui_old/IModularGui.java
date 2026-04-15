// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

@Deprecated
public interface IModularGui<T extends GuiScreen>
{
    T getScreen();
    
    int xSize();
    
    int ySize();
    
    int guiLeft();
    
    int guiTop();
    
    int screenWidth();
    
    int screenHeight();
    
    Minecraft getMinecraft();
    
    ModuleManager getManager();
    
    void setZLevel(final int p0);
    
    int getZLevel();
}
