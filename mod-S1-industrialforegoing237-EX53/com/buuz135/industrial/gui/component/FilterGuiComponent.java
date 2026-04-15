// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.component;

import javax.annotation.Nullable;
import java.util.List;
import com.buuz135.industrial.proxy.block.filter.IFilter;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.api.conveyor.gui.PositionedGuiComponent;

public abstract class FilterGuiComponent extends PositionedGuiComponent
{
    public static final ResourceLocation BG_TEXTURE;
    
    public FilterGuiComponent(final int x, final int y, final int xSize, final int ySize) {
        super(x, y, xSize, ySize);
    }
    
    @Override
    public void handleClick(final GuiConveyor conveyor, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        int pos = 0;
        for (int i = 0; i < this.getYSize(); ++i) {
            for (int x = 0; x < this.getXSize(); ++x) {
                final int posX = guiX + this.getXPos() + x * 18;
                final int posY = guiY + this.getXPos() + i * 18;
                if (mouseX > posX + 1 && mouseX < posX + 1 + 16 && mouseY > posY + 1 && mouseY < posY + 1 + 16) {
                    conveyor.sendMessage(pos, Minecraft.func_71410_x().field_71439_g.field_71071_by.func_70445_o().serializeNBT());
                    return;
                }
                ++pos;
            }
        }
    }
    
    @Override
    public void drawGuiBackgroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        int pos = 0;
        for (int i = 0; i < this.getYSize(); ++i) {
            for (int x = 0; x < this.getXSize(); ++x) {
                final int posX = guiX + this.getXPos() + x * 18;
                final int posY = guiY + this.getXPos() + i * 18;
                Minecraft.func_71410_x().func_110434_K().func_110577_a(FilterGuiComponent.BG_TEXTURE);
                Minecraft.func_71410_x().field_71462_r.func_73729_b(posX, posY, 176, 0, 18, 18);
                if (!this.getFilter().getFilter()[pos].getStack().func_190926_b()) {
                    RenderHelper.func_74520_c();
                    Minecraft.func_71410_x().func_175599_af().func_175042_a(this.getFilter().getFilter()[pos].getStack(), posX + 1, posY + 1);
                }
                ++pos;
            }
        }
    }
    
    @Override
    public void drawGuiForegroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; i < this.getYSize(); ++i) {
            for (int x = 0; x < this.getXSize(); ++x) {
                final int posX = guiX + this.getXPos() + x * 18;
                final int posY = guiY + this.getXPos() + i * 18;
                if (mouseX > posX + 1 && mouseX < posX + 1 + 16 && mouseY > posY + 1 && mouseY < posY + 1 + 16) {
                    GlStateManager.func_179140_f();
                    GlStateManager.func_179097_i();
                    final GuiScreen field_71462_r = Minecraft.func_71410_x().field_71462_r;
                    GuiScreen.func_73734_a(posX + 1 - guiX, posY + 1 - guiY, posX + 17 - guiX, posY + 17 - guiY, -2130706433);
                    GlStateManager.func_179145_e();
                    GlStateManager.func_179097_i();
                    return;
                }
            }
        }
    }
    
    @Override
    public boolean isInside(final int mouseX, final int mouseY) {
        return mouseX > this.getXPos() && mouseX < this.getXPos() + this.getXSize() * 18 && mouseY > this.getYPos() && mouseY < this.getYPos() + this.getYSize() * 18;
    }
    
    public abstract IFilter getFilter();
    
    @Nullable
    @Override
    public List<String> getTooltip(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        int pos = 0;
        for (int i = 0; i < this.getYSize(); ++i) {
            for (int x = 0; x < this.getXSize(); ++x) {
                final int posX = guiX + this.getXPos() + x * 18;
                final int posY = guiY + this.getXPos() + i * 18;
                if (mouseX > posX + 1 && mouseX < posX + 1 + 16 && mouseY > posY + 1 && mouseY < posY + 1 + 16 && !this.getFilter().getFilter()[pos].getStack().func_190926_b()) {
                    return Minecraft.func_71410_x().field_71462_r.func_191927_a(this.getFilter().getFilter()[pos].getStack());
                }
                ++pos;
            }
        }
        return null;
    }
    
    static {
        BG_TEXTURE = new ResourceLocation("industrialforegoing", "textures/gui/conveyor.png");
    }
}
