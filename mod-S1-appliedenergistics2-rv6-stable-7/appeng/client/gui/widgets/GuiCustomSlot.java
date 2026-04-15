// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.Gui;

public abstract class GuiCustomSlot extends Gui implements ITooltip
{
    private final int x;
    private final int y;
    private final int id;
    
    public GuiCustomSlot(final int id, final int x, final int y) {
        this.x = x;
        this.y = y;
        this.id = id;
    }
    
    public int getId() {
        return this.id;
    }
    
    public boolean canClick(final EntityPlayer player) {
        return true;
    }
    
    public void slotClicked(final ItemStack clickStack, final int mouseButton) {
    }
    
    public abstract void drawContent(final Minecraft p0, final int p1, final int p2, final float p3);
    
    public void drawBackground(final int guileft, final int guitop) {
    }
    
    public String getMessage() {
        return null;
    }
    
    public int xPos() {
        return this.x;
    }
    
    public int yPos() {
        return this.y;
    }
    
    public int getWidth() {
        return 16;
    }
    
    public int getHeight() {
        return 16;
    }
    
    public boolean isVisible() {
        return false;
    }
    
    public boolean isSlotEnabled() {
        return true;
    }
}
