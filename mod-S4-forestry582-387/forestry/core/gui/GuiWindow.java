// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import org.lwjgl.input.Mouse;
import java.io.IOException;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.events.GuiElementEvent;
import forestry.api.gui.events.GuiEventDestination;
import forestry.api.gui.events.GuiEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Collection;
import forestry.core.gui.elements.Window;
import net.minecraft.client.gui.GuiScreen;

public class GuiWindow extends GuiScreen implements IGuiSizable
{
    protected final Window window;
    protected final int xSize;
    protected final int ySize;
    protected int guiLeft;
    protected int guiTop;
    
    public GuiWindow(final int xSize, final int ySize) {
        this.xSize = xSize;
        this.ySize = ySize;
        this.window = new Window(xSize, ySize, (G)this);
        this.addElements();
    }
    
    protected void addElements() {
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73876_c() {
        this.window.updateClient();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.window.setMousePosition(mouseX, mouseY);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.window.draw(mouseX, mouseY);
    }
    
    protected void drawTooltips(final int mouseX, final int mouseY) {
        final InventoryPlayer playerInv = this.field_146297_k.field_71439_g.field_71071_by;
        if (playerInv.func_70445_o().func_190926_b()) {
            GuiUtil.drawToolTips(this, this.field_146292_n, mouseX, mouseY);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.guiLeft, (float)this.guiTop, 0.0f);
            this.window.drawTooltip(mouseX, mouseY);
            GlStateManager.func_179121_F();
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.window.init(this.guiLeft, this.guiTop);
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        this.window.setSize(width, height);
        super.func_146280_a(mc, width, height);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) {
        if (keyCode == 1) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
        final IGuiElement origin = (this.window.getFocusedElement() == null) ? this.window : this.window.getFocusedElement();
        this.window.postEvent((GuiElementEvent)new GuiEvent.KeyEvent(origin, typedChar, keyCode), GuiEventDestination.ALL);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        final IGuiElement origin = (this.window.getMousedOverElement() == null) ? this.window : this.window.getMousedOverElement();
        this.window.postEvent((GuiElementEvent)new GuiEvent.DownEvent(origin, mouseX, mouseY, mouseButton), GuiEventDestination.ALL);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        final IGuiElement origin = (this.window.getMousedOverElement() == null) ? this.window : this.window.getMousedOverElement();
        this.window.postEvent((GuiElementEvent)new GuiEvent.UpEvent(origin, mouseX, mouseY, state), GuiEventDestination.ALL);
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int dWheel = Mouse.getDWheel();
        if (dWheel != 0) {
            this.window.postEvent((GuiElementEvent)new GuiEvent.WheelEvent(this.window, dWheel), GuiEventDestination.ALL);
        }
    }
    
    public int getGuiLeft() {
        return this.guiLeft;
    }
    
    public int getGuiTop() {
        return this.guiTop;
    }
    
    public int getSizeX() {
        return this.xSize;
    }
    
    public int getSizeY() {
        return this.ySize;
    }
    
    public Minecraft getMC() {
        return this.field_146297_k;
    }
}
