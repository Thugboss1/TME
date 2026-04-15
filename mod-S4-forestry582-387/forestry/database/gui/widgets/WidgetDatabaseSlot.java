// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.gui.widgets;

import javax.annotation.Nullable;
import java.util.List;
import forestry.core.utils.ItemTooltipUtil;
import forestry.core.gui.tooltips.ToolTip;
import forestry.database.network.packets.PacketInsertItem;
import forestry.database.DatabaseItem;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.database.network.packets.PacketExtractItem;
import net.minecraft.client.gui.GuiScreen;
import forestry.database.gui.GuiDatabase;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.item.ItemStack;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.gui.widgets.WidgetManager;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import forestry.core.gui.widgets.Widget;

public class WidgetDatabaseSlot extends Widget
{
    public static final ResourceLocation TEXTURE_LOCATION;
    public static final Drawable SLOT;
    public static final Drawable SLOT_SELECTED;
    private int xPos;
    private int yPos;
    private boolean isEmpty;
    private int databaseIndex;
    private boolean ignoreMouseUp;
    private boolean mouseOver;
    
    public WidgetDatabaseSlot(final WidgetManager manager) {
        super(manager, 0, 0);
        this.ignoreMouseUp = false;
        this.databaseIndex = -1;
        this.isEmpty = false;
    }
    
    public void update(final int xPos, final int yPos, final int databaseIndex, final boolean isEmpty) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.databaseIndex = databaseIndex;
        this.isEmpty = isEmpty;
    }
    
    public int getDatabaseIndex() {
        return this.databaseIndex;
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return mouseX >= this.xPos && mouseX <= this.xPos + this.width && mouseY >= this.yPos && mouseY <= this.yPos + this.height;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.manager.minecraft.field_71446_o.func_110577_a(WidgetDatabaseSlot.TEXTURE_LOCATION);
        Drawable texture = WidgetDatabaseSlot.SLOT;
        if (this.isSelected()) {
            texture = WidgetDatabaseSlot.SLOT_SELECTED;
        }
        texture.draw(startX + this.xPos - 3, startY + this.yPos - 3);
        final ItemStack itemStack = this.getItemStack();
        if (!itemStack.func_190926_b()) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final TextureManager textureManager = minecraft.func_110434_K();
            textureManager.func_110577_a(TextureMap.field_110575_b);
            RenderHelper.func_74520_c();
            GuiUtil.drawItemStack(this.manager.gui, itemStack, startX + this.xPos, startY + this.yPos);
            RenderHelper.func_74518_a();
        }
        if (this.mouseOver) {
            this.drawMouseOver();
        }
    }
    
    private void drawMouseOver() {
        GlStateManager.func_179097_i();
        GlStateManager.func_179135_a(true, true, true, false);
        this.manager.gui.func_73733_a(this.xPos, this.yPos, this.xPos + this.width, this.yPos + this.height, -2130706433, -2130706433);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179126_j();
    }
    
    @Override
    public void update(final int mouseX, final int mouseY) {
        this.mouseOver = this.isMouseOver(mouseX, mouseY);
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        if ((mouseButton != 0 && mouseButton != 1 && mouseButton != 2) || !this.manager.minecraft.field_71439_g.field_71071_by.func_70445_o().func_190926_b()) {
            return;
        }
        final GuiDatabase gui = (GuiDatabase)this.manager.gui;
        final DatabaseItem item = gui.getItem(this.databaseIndex);
        if (item == null) {
            return;
        }
        if (GuiScreen.func_146271_m() && mouseButton == 0) {
            gui.analyzer.setSelectedSlot(this.databaseIndex);
            return;
        }
        this.ignoreMouseUp = true;
        byte flags = 0;
        if (GuiScreen.func_146272_n()) {
            flags |= 0x2;
        }
        if (mouseButton == 1) {
            flags |= 0x1;
        }
        else if (mouseButton == 2 && this.manager.minecraft.field_71439_g.field_71075_bZ.field_75098_d) {
            flags |= 0x4;
        }
        NetworkUtil.sendToServer(new PacketExtractItem(item.invIndex, flags));
    }
    
    @Override
    public boolean handleMouseRelease(final int mouseX, final int mouseY, final int eventType) {
        if (!this.isMouseOver(mouseX, mouseY) || this.ignoreMouseUp || (eventType != 0 && eventType != 1) || this.manager.minecraft.field_71439_g.field_71071_by.func_70445_o().func_190926_b()) {
            return this.ignoreMouseUp = false;
        }
        final GuiDatabase gui = (GuiDatabase)this.manager.gui;
        final DatabaseItem item = gui.getItem(this.databaseIndex);
        if (item == null) {
            return false;
        }
        NetworkUtil.sendToServer(new PacketInsertItem(eventType == 1));
        return true;
    }
    
    @Nullable
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final ItemStack itemStack = this.getItemStack();
        final ToolTip tip = new ToolTip();
        if (!itemStack.func_190926_b()) {
            tip.add(ItemTooltipUtil.getInformation(itemStack));
        }
        return tip;
    }
    
    public boolean isSelected() {
        if (!this.isEmpty) {
            return false;
        }
        final DatabaseItem slotItem = ((GuiDatabase)this.manager.gui).getItem(this.databaseIndex);
        final DatabaseItem selectedItem = ((GuiDatabase)this.manager.gui).getSelectedItem();
        return slotItem != null && slotItem.equals(selectedItem);
    }
    
    public ItemStack getItemStack() {
        if (!this.isEmpty) {
            return ItemStack.field_190927_a;
        }
        final DatabaseItem item = ((GuiDatabase)this.manager.gui).getItem(this.databaseIndex);
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        return item.itemStack;
    }
    
    static {
        TEXTURE_LOCATION = new ResourceLocation("forestry", "textures/gui/database_inventory.png");
        SLOT = new Drawable(WidgetDatabaseSlot.TEXTURE_LOCATION, 218, 0, 22, 22);
        SLOT_SELECTED = new Drawable(WidgetDatabaseSlot.TEXTURE_LOCATION, 218, 22, 22, 22);
    }
}
