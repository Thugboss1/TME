// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.GuiParent;

@SideOnly(Side.CLIENT)
public class GuiConfigSubControl extends GuiParent
{
    public GuiConfigSubControl(final String name, final int x, final int y, final int width, final int height) {
        super(name, x, y, width, height);
        final int n = 0;
        this.marginWidth = n;
        this.borderWidth = n;
    }
    
    @Override
    public boolean hasBorder() {
        return false;
    }
    
    @Override
    public boolean hasBackground() {
        return false;
    }
    
    @Override
    public boolean hasMouseOverEffect() {
        return false;
    }
}
