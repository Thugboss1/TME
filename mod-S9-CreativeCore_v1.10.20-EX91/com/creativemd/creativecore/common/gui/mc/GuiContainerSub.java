// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.mc;

import org.lwjgl.input.Mouse;
import java.io.IOException;
import com.creativemd.creativecore.common.gui.GuiControl;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import com.creativemd.creativecore.common.gui.event.gui.GuiToolTipEvent;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import java.util.List;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.container.SubGui;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiContainerSub extends GuiContainer implements IVanillaGUI
{
    protected ArrayList<SubGui> layers;
    public boolean isOpened;
    
    public GuiContainerSub(final EntityPlayer player, final SubGui gui, final SubContainer container) {
        super((Container)new ContainerSub(player, container));
        this.isOpened = false;
        ((ContainerSub)this.field_147002_h).gui = this;
        Minecraft.func_71410_x().field_71439_g.field_71070_bA = this.field_147002_h;
        this.layers = new ArrayList<SubGui>();
        gui.container = container;
        gui.gui = this;
        container.addListener(gui);
        this.layers.add(gui);
        container.onOpened();
        this.resize();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (!this.isOpened) {
            for (int i = 0; i < this.layers.size(); ++i) {
                this.layers.get(i).onOpened();
            }
            this.isOpened = true;
        }
    }
    
    public ArrayList<SubGui> getLayers() {
        return this.layers;
    }
    
    public void removeLayer(final SubGui layer) {
        this.layers.remove(layer);
        ((ContainerSub)this.field_147002_h).layers.remove(layer.container);
        this.resize();
    }
    
    public void addLayer(final SubGui layer) {
        this.layers.add(layer);
        ((ContainerSub)this.field_147002_h).layers.add(layer.container);
        this.resize();
    }
    
    public void resize() {
        this.field_146999_f = 0;
        this.field_147000_g = 0;
        for (int i = 0; i < this.layers.size(); ++i) {
            if (this.layers.get(i).width > this.field_146999_f) {
                this.field_146999_f = this.layers.get(i).width;
            }
            if (this.layers.get(i).height > this.field_147000_g) {
                this.field_147000_g = this.layers.get(i).height;
            }
        }
    }
    
    public int getWidth() {
        return this.field_146999_f;
    }
    
    public int getHeight() {
        return this.field_147000_g;
    }
    
    public int getMaxScale(final Minecraft mc) {
        int k;
        int scaleFactor;
        for (k = 1000, scaleFactor = 1; scaleFactor < k && this.field_146999_f * (scaleFactor + 1) <= mc.field_71443_c && this.field_147000_g * (scaleFactor + 1) <= mc.field_71440_d; ++scaleFactor) {}
        return scaleFactor;
    }
    
    public boolean hasTopLayer() {
        return this.layers.size() > 0;
    }
    
    public SubGui getTopLayer() {
        if (this.hasTopLayer()) {
            return this.layers.get(this.layers.size() - 1);
        }
        return null;
    }
    
    public boolean isTopLayer(final SubGui gui) {
        return this.getTopLayer() == gui;
    }
    
    public boolean isOpen(final Class<? extends SubGui> clazz) {
        for (int i = 0; i < this.layers.size(); ++i) {
            if (clazz.isInstance(this.layers.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    public <T extends SubGui> T get(final Class<T> clazz) {
        for (int i = 0; i < this.layers.size(); ++i) {
            if (clazz.isInstance(this.layers.get(i))) {
                return (T)this.layers.get(i);
            }
        }
        return null;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
    }
    
    public void func_146276_q_() {
    }
    
    public void onTick() {
        for (int i = 0; i < this.layers.size(); ++i) {
            this.layers.get(i).onTick();
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.layers.isEmpty()) {
            return;
        }
        final int i = this.layers.size() - 1;
        GlStateManager.func_179094_E();
        final int k = this.field_147003_i;
        final int l = this.field_147009_r;
        final int offX = (this.field_146294_l - this.layers.get(i).width) / 2 - k;
        final int offY = (this.field_146295_m - this.layers.get(i).height) / 2 - l;
        GlStateManager.func_179109_b((float)k, (float)l, 0.0f);
        GlStateManager.func_179109_b((float)offX, (float)offY, 0.0f);
        final Vec3d mouse = this.layers.get(i).getMousePos();
        final GuiToolTipEvent event = this.layers.get(i).getToolTipEvent();
        if (event != null && this.layers.get(i).raiseEvent(event)) {
            this.drawHoveringText((List)event.tooltip, (int)mouse.field_72450_a, (int)mouse.field_72448_b, GuiRenderHelper.instance.font);
        }
        GlStateManager.func_179121_F();
        GL11.glClear(1024);
    }
    
    public void func_146979_b(final int par1, final int par2) {
        for (int i = 0; i < this.layers.size(); ++i) {
            GL11.glDisable(2960);
            GL11.glStencilMask(-1);
            GL11.glClear(1024);
            GL11.glStencilFunc(519, 1, 1);
            GL11.glStencilOp(7681, 7681, 7681);
            GlStateManager.func_179094_E();
            final int k = this.field_147003_i;
            final int l = this.field_147009_r;
            GlStateManager.func_179109_b((float)(-k), (float)(-l), 0.0f);
            if (this.layers.get(i).hasGrayBackground()) {
                this.func_73733_a(0, 0, this.field_146294_l, this.field_146295_m, -1072689136, -804253680);
            }
            if (i == this.layers.size() - 1) {
                MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.BackgroundDrawnEvent((GuiScreen)this));
            }
            final int offX = (this.field_146294_l - this.layers.get(i).width) / 2 - k;
            final int offY = (this.field_146295_m - this.layers.get(i).height) / 2 - l;
            GlStateManager.func_179109_b((float)k, (float)l, 0.0f);
            GlStateManager.func_179109_b((float)offX, (float)offY, 0.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.layers.get(i).renderControl(GuiRenderHelper.instance, 1.0f, GuiControl.getScreenRect());
            GlStateManager.func_179121_F();
        }
    }
    
    public void func_146281_b() {
        for (int i = 0; i < this.layers.size(); ++i) {
            this.layers.get(i).onClosed();
        }
    }
    
    public void func_73869_a(final char character, final int key) throws IOException {
        if (this.getTopLayer() != null && !this.getTopLayer().onKeyPressed(character, key)) {
            super.func_73869_a(character, key);
        }
    }
    
    public void func_146269_k() throws IOException {
        if (Mouse.isCreated()) {
            this.handleScrolling();
            final Vec3d mouse = this.getTopLayer().getMousePos();
            this.getTopLayer().mouseMove((int)mouse.field_72450_a, (int)mouse.field_72448_b, 0);
        }
        super.func_146269_k();
    }
    
    public void handleScrolling() {
        final int j = Mouse.getDWheel();
        if (j != 0) {
            final Vec3d mouse = this.getTopLayer().getMousePos();
            this.getTopLayer().mouseScrolled((int)mouse.field_72450_a, (int)mouse.field_72448_b, (j > 0) ? 1 : -1);
        }
    }
    
    public void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        this.getTopLayer().mousePressed(x, y, button);
    }
    
    public void func_146273_a(final int x, final int y, final int button, final long time) {
        super.func_146273_a(x, y, button, time);
        this.getTopLayer().mouseDragged(x, y, button, time);
    }
    
    protected void func_146286_b(final int x, final int y, final int button) {
        super.func_146286_b(x, y, button);
        this.onMouseReleased(x, y, button);
    }
    
    public void onMouseReleased(final int x, final int y, final int button) {
        this.getTopLayer().mouseReleased(x, y, button);
    }
    
    public void onLayerClosed() {
        if (this.layers.isEmpty()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
    }
    
    public void sendChat(final String msg) {
        this.func_175275_f(msg);
    }
}
