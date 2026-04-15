// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.util.ResourceLocation;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class TextInfoPiece extends BasicRenderedGuiPiece
{
    private IHasDisplayString string;
    private int id;
    
    public TextInfoPiece(final IHasDisplayString string, final int id, final int left, final int top) {
        super(left, top, 0, 0, (ResourceLocation)null, 0, 0);
        this.string = string;
        this.id = id;
    }
    
    @SideOnly(Side.CLIENT)
    public void drawBackgroundLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, partialTicks, mouseX, mouseY);
        final FontRenderer renderer = Minecraft.func_71410_x().field_71466_p;
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
        renderer.func_78276_b(this.string.getString(this.id), this.getLeft() + guiX, this.getTop() + guiY, 16777215);
        GlStateManager.func_179121_F();
    }
}
