// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import appeng.core.localization.GuiText;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import appeng.container.interfaces.IProgressProvider;
import net.minecraft.client.gui.GuiButton;

public class GuiProgressBar extends GuiButton implements ITooltip
{
    private final IProgressProvider source;
    private final ResourceLocation texture;
    private final int fill_u;
    private final int fill_v;
    private final Direction layout;
    private final String titleName;
    private String fullMsg;
    
    public GuiProgressBar(final IProgressProvider source, final String texture, final int posX, final int posY, final int u, final int y, final int width, final int height, final Direction dir) {
        this(source, texture, posX, posY, u, y, width, height, dir, null);
    }
    
    public GuiProgressBar(final IProgressProvider source, final String texture, final int posX, final int posY, final int u, final int y, final int width, final int height, final Direction dir, final String title) {
        super(posX, posY, width, "");
        this.source = source;
        this.field_146128_h = posX;
        this.field_146129_i = posY;
        this.texture = new ResourceLocation("appliedenergistics2", "textures/" + texture);
        this.field_146120_f = width;
        this.field_146121_g = height;
        this.fill_u = u;
        this.fill_v = y;
        this.layout = dir;
        this.titleName = title;
    }
    
    public void func_191745_a(final Minecraft par1Minecraft, final int par2, final int par3, final float partial) {
        if (this.field_146125_m) {
            par1Minecraft.func_110434_K().func_110577_a(this.texture);
            final int max = this.source.getMaxProgress();
            final int current = this.source.getCurrentProgress();
            if (this.layout == Direction.VERTICAL) {
                final int diff = this.field_146121_g - ((max > 0) ? (this.field_146121_g * current / max) : 0);
                this.func_73729_b(this.field_146128_h, this.field_146129_i + diff, this.fill_u, this.fill_v + diff, this.field_146120_f, this.field_146121_g - diff);
            }
            else {
                final int diff = this.field_146120_f - ((max > 0) ? (this.field_146120_f * current / max) : 0);
                this.func_73729_b(this.field_146128_h, this.field_146129_i, this.fill_u + diff, this.fill_v, this.field_146120_f - diff, this.field_146121_g);
            }
            this.func_146119_b(par1Minecraft, par2, par3);
        }
    }
    
    public void setFullMsg(final String msg) {
        this.fullMsg = msg;
    }
    
    public String getMessage() {
        if (this.fullMsg != null) {
            return this.fullMsg;
        }
        return ((this.titleName != null) ? this.titleName : "") + '\n' + this.source.getCurrentProgress() + ' ' + GuiText.Of.getLocal() + ' ' + this.source.getMaxProgress();
    }
    
    public int xPos() {
        return this.field_146128_h - 2;
    }
    
    public int yPos() {
        return this.field_146129_i - 2;
    }
    
    public int getWidth() {
        return this.field_146120_f + 4;
    }
    
    public int getHeight() {
        return this.field_146121_g + 4;
    }
    
    public boolean isVisible() {
        return true;
    }
    
    public enum Direction
    {
        HORIZONTAL, 
        VERTICAL;
    }
}
