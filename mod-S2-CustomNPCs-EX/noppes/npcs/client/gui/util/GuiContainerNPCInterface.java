// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.containers.ContainerEmpty;
import org.lwjgl.input.Mouse;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import java.io.IOException;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import java.util.HashMap;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;

public abstract class GuiContainerNPCInterface extends GuiContainer
{
    public boolean drawDefaultBackground;
    public int field_147003_i;
    public int field_147009_r;
    public EntityPlayerSP player;
    public EntityNPCInterface npc;
    private HashMap<Integer, GuiNpcButton> buttons;
    private HashMap<Integer, GuiMenuTopButton> topbuttons;
    private HashMap<Integer, GuiNpcTextField> textfields;
    private HashMap<Integer, GuiNpcLabel> labels;
    private HashMap<Integer, GuiCustomScroll> scrolls;
    private HashMap<Integer, GuiNpcSlider> sliders;
    public String title;
    public boolean closeOnEsc;
    private SubGuiInterface subgui;
    public int mouseX;
    public int mouseY;
    
    public GuiContainerNPCInterface(final EntityNPCInterface npc, final Container cont) {
        super(cont);
        this.drawDefaultBackground = false;
        this.buttons = new HashMap<Integer, GuiNpcButton>();
        this.topbuttons = new HashMap<Integer, GuiMenuTopButton>();
        this.textfields = new HashMap<Integer, GuiNpcTextField>();
        this.labels = new HashMap<Integer, GuiNpcLabel>();
        this.scrolls = new HashMap<Integer, GuiCustomScroll>();
        this.sliders = new HashMap<Integer, GuiNpcSlider>();
        this.closeOnEsc = false;
        this.player = Minecraft.func_71410_x().field_71439_g;
        this.npc = npc;
        this.title = "Npc Mainmenu";
        this.field_146297_k = Minecraft.func_71410_x();
        this.field_146296_j = this.field_146297_k.func_175599_af();
        this.field_146289_q = this.field_146297_k.field_71466_p;
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        super.func_146280_a(mc, width, height);
        this.initPacket();
    }
    
    public void initPacket() {
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        GuiNpcTextField.unfocus();
        this.field_146292_n.clear();
        this.buttons.clear();
        this.topbuttons.clear();
        this.scrolls.clear();
        this.sliders.clear();
        this.labels.clear();
        this.textfields.clear();
        Keyboard.enableRepeatEvents(true);
        if (this.subgui != null) {
            this.subgui.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
            this.subgui.func_73866_w_();
        }
        this.field_146292_n.clear();
        this.field_147003_i = (this.field_146294_l - this.field_146999_f) / 2;
        this.field_147009_r = (this.field_146295_m - this.field_147000_g) / 2;
    }
    
    public ResourceLocation getResource(final String texture) {
        return new ResourceLocation("customnpcs", "textures/gui/" + texture);
    }
    
    public void func_73876_c() {
        for (final GuiNpcTextField tf : new ArrayList(this.textfields.values())) {
            if (tf.enabled) {
                tf.func_146178_a();
            }
        }
        super.func_73876_c();
    }
    
    protected void func_73864_a(final int i, final int j, final int k) throws IOException {
        if (this.subgui != null) {
            this.subgui.func_73864_a(i, j, k);
        }
        else {
            for (final GuiNpcTextField tf : this.textfields.values()) {
                if (tf.enabled) {
                    tf.func_146192_a(i, j, k);
                }
            }
            if (k == 0) {
                for (final GuiCustomScroll scroll : this.scrolls.values()) {
                    scroll.func_73864_a(i, j, k);
                }
            }
            this.mouseEvent(i, j, k);
            super.func_73864_a(i, j, k);
        }
    }
    
    public void mouseEvent(final int i, final int j, final int k) {
    }
    
    protected void func_73869_a(final char c, final int i) {
        if (this.subgui != null) {
            this.subgui.func_73869_a(c, i);
        }
        else {
            for (final GuiNpcTextField tf : new ArrayList(this.textfields.values())) {
                tf.func_146201_a(c, i);
            }
            if (this.closeOnEsc && (i == 1 || (i == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i() && !GuiNpcTextField.isActive()))) {
                this.close();
            }
        }
    }
    
    protected void func_146284_a(final GuiButton guibutton) {
        if (this.subgui != null) {
            this.subgui.buttonEvent(guibutton);
        }
        else {
            this.buttonEvent(guibutton);
        }
    }
    
    public void buttonEvent(final GuiButton guibutton) {
    }
    
    public void close() {
        GuiNpcTextField.unfocus();
        this.save();
        this.player.func_71053_j();
        this.displayGuiScreen(null);
        this.field_146297_k.func_71381_h();
    }
    
    public void addButton(final GuiNpcButton button) {
        this.buttons.put(button.field_146127_k, button);
        this.field_146292_n.add(button);
    }
    
    public void addTopButton(final GuiMenuTopButton button) {
        this.topbuttons.put(button.field_146127_k, button);
        this.field_146292_n.add(button);
    }
    
    public GuiNpcButton getButton(final int i) {
        return this.buttons.get(i);
    }
    
    public void addTextField(final GuiNpcTextField tf) {
        this.textfields.put(tf.func_175206_d(), tf);
    }
    
    public GuiNpcTextField getTextField(final int i) {
        return this.textfields.get(i);
    }
    
    public void addLabel(final GuiNpcLabel label) {
        this.labels.put(label.id, label);
    }
    
    public GuiNpcLabel getLabel(final int i) {
        return this.labels.get(i);
    }
    
    public GuiMenuTopButton getTopButton(final int i) {
        return this.topbuttons.get(i);
    }
    
    public void addSlider(final GuiNpcSlider slider) {
        this.sliders.put(slider.field_146127_k, slider);
        this.field_146292_n.add(slider);
    }
    
    public GuiNpcSlider getSlider(final int i) {
        return this.sliders.get(i);
    }
    
    public void addScroll(final GuiCustomScroll scroll) {
        scroll.func_146280_a(this.field_146297_k, 350, 250);
        this.scrolls.put(scroll.id, scroll);
    }
    
    public GuiCustomScroll getScroll(final int id) {
        return this.scrolls.get(id);
    }
    
    protected void func_146979_b(final int par1, final int par2) {
    }
    
    protected void func_146976_a(final float f, final int i, final int j) {
        this.drawGuElements(f, i, j);
    }
    
    protected void drawGuElements(final float partialTicks, final int mouseX, final int mouseY) {
        this.func_73732_a(this.field_146289_q, I18n.func_74838_a(this.title), this.field_146294_l / 2, this.field_147009_r - 8, 16777215);
        for (final GuiNpcLabel label : this.labels.values()) {
            label.drawLabel((GuiScreen)this, this.field_146289_q);
        }
        for (final GuiNpcTextField tf : this.textfields.values()) {
            tf.drawTextBox(mouseX, mouseY);
        }
        for (final GuiCustomScroll scroll : this.scrolls.values()) {
            scroll.drawScreen(mouseX, mouseY, partialTicks, this.hasSubGui() ? 0 : Mouse.getDWheel());
        }
    }
    
    public abstract void save();
    
    public void func_73863_a(final int i, final int j, final float f) {
        this.mouseX = i;
        this.mouseY = j;
        final Container container = this.field_147002_h;
        if (this.subgui != null) {
            this.field_147002_h = new ContainerEmpty();
        }
        super.func_73863_a(i, j, f);
        this.field_73735_i = 0.0f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.subgui != null) {
            this.field_147002_h = container;
            RenderHelper.func_74518_a();
            this.subgui.func_73863_a(i, j, f);
        }
        else {
            this.func_191948_b(this.mouseX, this.mouseY);
        }
    }
    
    public void func_146276_q_() {
        if (this.drawDefaultBackground && this.subgui == null) {
            super.func_146276_q_();
        }
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    public void closeSubGui(final SubGuiInterface gui) {
        this.subgui = null;
    }
    
    public boolean hasSubGui() {
        return this.subgui != null;
    }
    
    public SubGuiInterface getSubGui() {
        return (this.hasSubGui() && this.subgui.hasSubGui()) ? this.subgui.getSubGui() : this.subgui;
    }
    
    public void displayGuiScreen(final GuiScreen gui) {
        this.field_146297_k.func_147108_a(gui);
    }
    
    public void setSubGui(final SubGuiInterface gui) {
        (this.subgui = gui).func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        ((GuiContainerNPCInterface)(this.subgui.parent = (GuiScreen)this)).func_73866_w_();
    }
    
    public void drawNpc(final int x, final int y) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.field_147003_i + x), (float)(this.field_147009_r + y), 50.0f);
        float scale = 1.0f;
        if (this.npc.field_70131_O > 2.4) {
            scale = 2.0f / this.npc.field_70131_O;
        }
        GlStateManager.func_179152_a(-30.0f * scale, 30.0f * scale, 30.0f * scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final float f2 = this.npc.field_70761_aq;
        final float f3 = this.npc.field_70177_z;
        final float f4 = this.npc.field_70125_A;
        final float f5 = this.npc.field_70759_as;
        final float f6 = this.field_147003_i + x - (float)this.mouseX;
        final float f7 = this.field_147009_r + y - 50 - (float)this.mouseY;
        int orientation = 0;
        if (this.npc != null) {
            orientation = this.npc.ais.orientation;
            this.npc.ais.orientation = 0;
        }
        GlStateManager.func_179114_b(135.0f, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-(float)Math.atan(f7 / 40.0f) * 20.0f, 1.0f, 0.0f, 0.0f);
        this.npc.field_70761_aq = (float)Math.atan(f6 / 40.0f) * 20.0f;
        this.npc.field_70177_z = (float)Math.atan(f6 / 40.0f) * 40.0f;
        this.npc.field_70125_A = -(float)Math.atan(f7 / 40.0f) * 20.0f;
        this.npc.field_70759_as = this.npc.field_70177_z;
        this.field_146297_k.func_175598_ae().field_78735_i = 180.0f;
        this.field_146297_k.func_175598_ae().func_188391_a((Entity)this.npc, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
        this.npc.field_70761_aq = f2;
        this.npc.field_70177_z = f3;
        this.npc.field_70125_A = f4;
        this.npc.field_70759_as = f5;
        if (this.npc != null) {
            this.npc.ais.orientation = orientation;
        }
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
