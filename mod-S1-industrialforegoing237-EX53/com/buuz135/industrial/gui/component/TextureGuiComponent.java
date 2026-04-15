// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.component;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.api.conveyor.gui.PositionedGuiComponent;

public class TextureGuiComponent extends PositionedGuiComponent
{
    private final ResourceLocation resourceLocation;
    private final int textureX;
    private final int textureY;
    private final List<String> tooltip;
    
    public TextureGuiComponent(final int x, final int y, final int xSize, final int ySize, final ResourceLocation resourceLocation, final int textureX, final int textureY, final String... tooltip) {
        super(x, y, xSize, ySize);
        this.resourceLocation = resourceLocation;
        this.textureX = textureX;
        this.textureY = textureY;
        this.tooltip = new ArrayList<String>();
        if (tooltip != null) {
            for (int i = 0; i < tooltip.length; ++i) {
                this.tooltip.add(new TextComponentTranslation("conveyor.upgrade.industrialforegoing.tooltip." + tooltip[i], new Object[0]).func_150254_d());
            }
        }
    }
    
    @Override
    public void handleClick(final GuiConveyor conveyor, final int guiX, final int guiY, final int mouseX, final int mouseY) {
    }
    
    @Override
    public void drawGuiBackgroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.resourceLocation);
        Minecraft.func_71410_x().field_71462_r.func_73729_b(guiX + this.getXPos(), guiY + this.getYPos(), this.textureX, this.textureY, this.getXSize(), this.getYSize());
    }
    
    @Override
    public void drawGuiForegroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
    }
    
    @Nullable
    @Override
    public List<String> getTooltip(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        return this.tooltip;
    }
}
