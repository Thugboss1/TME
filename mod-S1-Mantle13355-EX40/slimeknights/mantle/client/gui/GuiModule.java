// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import java.io.IOException;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import java.awt.Rectangle;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public abstract class GuiModule extends GuiContainer
{
    protected final GuiMultiModule parent;
    protected final boolean right;
    protected final boolean bottom;
    public int yOffset;
    public int xOffset;
    
    public GuiModule(final GuiMultiModule parent, final Container container, final boolean right, final boolean bottom) {
        super(container);
        this.yOffset = 0;
        this.xOffset = 0;
        this.parent = parent;
        this.right = right;
        this.bottom = bottom;
    }
    
    public int guiRight() {
        return this.field_147003_i + this.field_146999_f;
    }
    
    public int guiBottom() {
        return this.field_147009_r + this.field_147000_g;
    }
    
    public Rectangle getArea() {
        return new Rectangle(this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g);
    }
    
    public void func_73866_w_() {
        this.field_147003_i = (this.field_146294_l - this.field_146999_f) / 2;
        this.field_147009_r = (this.field_146295_m - this.field_147000_g) / 2;
    }
    
    public void updatePosition(final int parentX, final int parentY, final int parentSizeX, final int parentSizeY) {
        if (this.right) {
            this.field_147003_i = parentX + parentSizeX;
        }
        else {
            this.field_147003_i = parentX - this.field_146999_f;
        }
        if (this.bottom) {
            this.field_147009_r = parentY + parentSizeY - this.field_147000_g;
        }
        else {
            this.field_147009_r = parentY;
        }
        this.field_147003_i += this.xOffset;
        this.field_147009_r += this.yOffset;
    }
    
    public boolean shouldDrawSlot(final Slot slot) {
        return true;
    }
    
    public boolean isMouseInModule(final int mouseX, final int mouseY) {
        return mouseX >= this.field_147003_i && mouseX < this.guiRight() && mouseY >= this.field_147009_r && mouseY < this.guiBottom();
    }
    
    public boolean isMouseOverFullSlot(final int mouseX, final int mouseY) {
        for (final Slot slot : this.field_147002_h.field_75151_b) {
            if (this.parent.func_146981_a(slot, mouseX, mouseY) && slot.func_75216_d()) {
                return true;
            }
        }
        return false;
    }
    
    public void handleDrawGuiContainerBackgroundLayer(final float partialTicks, final int mouseX, final int mouseY) {
        this.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    public void handleDrawGuiContainerForegroundLayer(final int mouseX, final int mouseY) {
        this.func_146979_b(mouseX, mouseY);
    }
    
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        return false;
    }
    
    public boolean handleMouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        return false;
    }
    
    public boolean handleMouseReleased(final int mouseX, final int mouseY, final int state) {
        return false;
    }
}
