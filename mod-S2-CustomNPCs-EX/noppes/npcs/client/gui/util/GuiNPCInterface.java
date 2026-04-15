// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import java.net.URI;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.GuiScreenEvent;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import java.util.Map;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;

public abstract class GuiNPCInterface extends GuiScreen
{
    public EntityPlayerSP player;
    public boolean drawDefaultBackground;
    public EntityNPCInterface npc;
    private Map<Integer, GuiNpcButton> buttons;
    private Map<Integer, GuiMenuTopButton> topbuttons;
    private Map<Integer, GuiMenuSideButton> sidebuttons;
    private Map<Integer, GuiNpcTextField> textfields;
    private Map<Integer, GuiNpcLabel> labels;
    private Map<Integer, GuiCustomScroll> scrolls;
    private Map<Integer, GuiNpcSlider> sliders;
    private Map<Integer, GuiScreen> extra;
    private List<IGui> components;
    public String title;
    public ResourceLocation background;
    public boolean closeOnEsc;
    public int guiLeft;
    public int guiTop;
    public int xSize;
    public int ySize;
    private SubGuiInterface subgui;
    public int mouseX;
    public int mouseY;
    public float bgScale;
    private GuiButton selectedButton;
    
    public GuiNPCInterface(final EntityNPCInterface npc) {
        this.drawDefaultBackground = true;
        this.buttons = new ConcurrentHashMap<Integer, GuiNpcButton>();
        this.topbuttons = new ConcurrentHashMap<Integer, GuiMenuTopButton>();
        this.sidebuttons = new ConcurrentHashMap<Integer, GuiMenuSideButton>();
        this.textfields = new ConcurrentHashMap<Integer, GuiNpcTextField>();
        this.labels = new ConcurrentHashMap<Integer, GuiNpcLabel>();
        this.scrolls = new ConcurrentHashMap<Integer, GuiCustomScroll>();
        this.sliders = new ConcurrentHashMap<Integer, GuiNpcSlider>();
        this.extra = new ConcurrentHashMap<Integer, GuiScreen>();
        this.components = new ArrayList<IGui>();
        this.background = null;
        this.closeOnEsc = false;
        this.bgScale = 1.0f;
        this.player = Minecraft.func_71410_x().field_71439_g;
        this.npc = npc;
        this.title = "";
        this.xSize = 200;
        this.ySize = 222;
        this.drawDefaultBackground = false;
        this.field_146297_k = Minecraft.func_71410_x();
        this.field_146296_j = this.field_146297_k.func_175599_af();
        this.field_146289_q = this.field_146297_k.field_71466_p;
    }
    
    public GuiNPCInterface() {
        this(null);
    }
    
    public void setBackground(final String texture) {
        this.background = new ResourceLocation("customnpcs", "textures/gui/" + texture);
    }
    
    public ResourceLocation getResource(final String texture) {
        return new ResourceLocation("customnpcs", "textures/gui/" + texture);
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
        if (this.subgui != null) {
            this.subgui.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
            this.subgui.func_73866_w_();
        }
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.field_146292_n = Lists.newArrayList();
        this.buttons = new ConcurrentHashMap<Integer, GuiNpcButton>();
        this.topbuttons = new ConcurrentHashMap<Integer, GuiMenuTopButton>();
        this.sidebuttons = new ConcurrentHashMap<Integer, GuiMenuSideButton>();
        this.textfields = new ConcurrentHashMap<Integer, GuiNpcTextField>();
        this.labels = new ConcurrentHashMap<Integer, GuiNpcLabel>();
        this.scrolls = new ConcurrentHashMap<Integer, GuiCustomScroll>();
        this.sliders = new ConcurrentHashMap<Integer, GuiNpcSlider>();
        this.extra = new ConcurrentHashMap<Integer, GuiScreen>();
        this.components = new ArrayList<IGui>();
    }
    
    public void func_73876_c() {
        if (this.subgui != null) {
            this.subgui.func_73876_c();
        }
        else {
            for (final GuiNpcTextField tf : new ArrayList(this.textfields.values())) {
                if (tf.enabled) {
                    tf.func_146178_a();
                }
            }
            for (final IGui comp : new ArrayList(this.components)) {
                comp.updateScreen();
            }
            super.func_73876_c();
        }
    }
    
    public void addExtra(final GuiHoverText gui) {
        gui.func_146280_a(this.field_146297_k, 350, 250);
        this.extra.put(gui.id, gui);
    }
    
    public void func_73864_a(final int i, final int j, final int k) {
        if (this.subgui != null) {
            this.subgui.func_73864_a(i, j, k);
        }
        else {
            for (final GuiNpcTextField tf : new ArrayList(this.textfields.values())) {
                if (tf.enabled) {
                    tf.func_146192_a(i, j, k);
                }
            }
            for (final IGui comp : new ArrayList(this.components)) {
                if (comp instanceof IMouseListener) {
                    ((IMouseListener)comp).mouseClicked(i, j, k);
                }
            }
            this.mouseEvent(i, j, k);
            if (k == 0) {
                for (final GuiCustomScroll scroll : this.scrolls.values()) {
                    scroll.func_73864_a(i, j, k);
                }
                for (GuiButton guibutton : this.field_146292_n) {
                    if (guibutton.func_146116_c(this.field_146297_k, this.mouseX, this.mouseY)) {
                        final GuiScreenEvent.ActionPerformedEvent.Pre event = new GuiScreenEvent.ActionPerformedEvent.Pre((GuiScreen)this, guibutton, this.field_146292_n);
                        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                            break;
                        }
                        guibutton = event.getButton();
                        (this.selectedButton = guibutton).func_146113_a(this.field_146297_k.func_147118_V());
                        this.func_146284_a(guibutton);
                        if (this.equals(this.field_146297_k.field_71462_r)) {
                            MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.ActionPerformedEvent.Post((GuiScreen)this, event.getButton(), this.field_146292_n));
                            break;
                        }
                        break;
                    }
                }
            }
        }
    }
    
    public void func_146286_b(final int mouseX, final int mouseY, final int state) {
        if (this.selectedButton != null && state == 0) {
            this.selectedButton.func_146118_a(mouseX, mouseY);
            this.selectedButton = null;
        }
    }
    
    public void mouseEvent(final int i, final int j, final int k) {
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
    
    public void func_73869_a(final char c, final int i) {
        if (this.subgui != null) {
            this.subgui.func_73869_a(c, i);
        }
        else {
            boolean active = false;
            for (final IGui comp : this.components) {
                if (comp.isActive()) {
                    active = true;
                    break;
                }
            }
            active = (active || GuiNpcTextField.isActive());
            if (!this.closeOnEsc || (i != 1 && (active || !this.isInventoryKey(i)))) {
                for (final GuiNpcTextField tf : this.textfields.values()) {
                    tf.func_146201_a(c, i);
                }
                for (final IGui comp : this.components) {
                    if (comp instanceof IKeyListener) {
                        ((IKeyListener)comp).keyTyped(c, i);
                    }
                }
            }
            else {
                this.close();
            }
        }
    }
    
    public void func_146281_b() {
        GuiNpcTextField.unfocus();
    }
    
    public void close() {
        this.displayGuiScreen(null);
        this.field_146297_k.func_71381_h();
        this.save();
    }
    
    public void addButton(final GuiNpcButton button) {
        this.buttons.put(button.field_146127_k, button);
        this.field_146292_n.add(button);
    }
    
    public void addTopButton(final GuiMenuTopButton button) {
        this.topbuttons.put(button.field_146127_k, button);
        this.field_146292_n.add(button);
    }
    
    public void addSideButton(final GuiMenuSideButton button) {
        this.sidebuttons.put(button.field_146127_k, button);
        this.field_146292_n.add(button);
    }
    
    public GuiNpcButton getButton(final int i) {
        return this.buttons.get(i);
    }
    
    public GuiMenuSideButton getSideButton(final int i) {
        return this.sidebuttons.get(i);
    }
    
    public GuiMenuTopButton getTopButton(final int i) {
        return this.topbuttons.get(i);
    }
    
    public void addTextField(final GuiNpcTextField tf) {
        this.textfields.put(tf.func_175206_d(), tf);
    }
    
    public GuiNpcTextField getTextField(final int i) {
        return this.textfields.get(i);
    }
    
    public void add(final IGui gui) {
        this.components.add(gui);
    }
    
    public IGui get(final int id) {
        for (final IGui comp : this.components) {
            if (comp.getID() == id) {
                return comp;
            }
        }
        return null;
    }
    
    public void addLabel(final GuiNpcLabel label) {
        this.labels.put(label.id, label);
    }
    
    public GuiNpcLabel getLabel(final int i) {
        return this.labels.get(i);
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
    
    public abstract void save();
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        int x = mouseX;
        int y = mouseY;
        if (this.subgui != null) {
            y = 0;
            x = 0;
        }
        if (this.drawDefaultBackground && this.subgui == null) {
            this.func_146276_q_();
        }
        if (this.background != null && this.field_146297_k.field_71446_o != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.guiLeft, (float)this.guiTop, 0.0f);
            GlStateManager.func_179152_a(this.bgScale, this.bgScale, this.bgScale);
            this.field_146297_k.field_71446_o.func_110577_a(this.background);
            if (this.xSize > 256) {
                this.func_73729_b(0, 0, 0, 0, 250, this.ySize);
                this.func_73729_b(250, 0, 256 - (this.xSize - 250), 0, this.xSize - 250, this.ySize);
            }
            else {
                this.func_73729_b(0, 0, 0, 0, this.xSize, this.ySize);
            }
            GlStateManager.func_179121_F();
        }
        this.func_73732_a(this.field_146289_q, this.title, this.field_146294_l / 2, 8, 16777215);
        for (final GuiNpcLabel label : new ArrayList(this.labels.values())) {
            label.drawLabel(this, this.field_146289_q);
        }
        for (final GuiNpcTextField tf : new ArrayList(this.textfields.values())) {
            tf.drawTextBox(x, y);
        }
        for (final IGui comp : new ArrayList(this.components)) {
            comp.drawScreen(x, y);
        }
        for (final GuiCustomScroll scroll : new ArrayList(this.scrolls.values())) {
            scroll.drawScreen(x, y, partialTicks, (!this.hasSubGui() && scroll.isMouseOver(x, y)) ? Mouse.getDWheel() : 0);
        }
        for (final GuiScreen gui : new ArrayList(this.extra.values())) {
            gui.func_73863_a(x, y, partialTicks);
        }
        super.func_73863_a(x, y, partialTicks);
        if (this.subgui != null) {
            this.subgui.func_73863_a(mouseX, mouseY, partialTicks);
        }
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    public void elementClicked() {
        if (this.subgui != null) {
            this.subgui.elementClicked();
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void doubleClicked() {
    }
    
    public boolean isInventoryKey(final int i) {
        return i == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i();
    }
    
    public void func_146276_q_() {
        super.func_146276_q_();
    }
    
    public void displayGuiScreen(final GuiScreen gui) {
        this.field_146297_k.func_147108_a(gui);
    }
    
    public void setSubGui(final SubGuiInterface gui) {
        this.subgui = gui;
        this.subgui.npc = this.npc;
        this.subgui.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        ((GuiNPCInterface)(this.subgui.parent = this)).func_73866_w_();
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
    
    public void drawNpc(final int x, final int y) {
        this.drawNpc((EntityLivingBase)this.npc, x, y, 1.0f, 0);
    }
    
    public void drawNpc(final EntityLivingBase entity, final int x, final int y, final float zoomed, final int rotation) {
        EntityNPCInterface npc = null;
        if (entity instanceof EntityNPCInterface) {
            npc = (EntityNPCInterface)entity;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.guiLeft + x), (float)(this.guiTop + y), 50.0f);
        float scale = 1.0f;
        if (entity.field_70131_O > 2.4) {
            scale = 2.0f / entity.field_70131_O;
        }
        GlStateManager.func_179152_a(-30.0f * scale * zoomed, 30.0f * scale * zoomed, 30.0f * scale * zoomed);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        RenderHelper.func_74519_b();
        final float f2 = entity.field_70761_aq;
        final float f3 = entity.field_70177_z;
        final float f4 = entity.field_70125_A;
        final float f5 = entity.field_70759_as;
        final float f6 = this.guiLeft + x - (float)this.mouseX;
        final float f7 = this.guiTop + y - 50.0f * scale * zoomed - this.mouseY;
        int orientation = 0;
        if (npc != null) {
            orientation = npc.ais.orientation;
            npc.ais.orientation = rotation;
        }
        GlStateManager.func_179114_b(135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-(float)Math.atan(f7 / 40.0f) * 20.0f, 1.0f, 0.0f, 0.0f);
        entity.field_70761_aq = (float)rotation;
        entity.field_70177_z = (float)Math.atan(f6 / 80.0f) * 40.0f + rotation;
        entity.field_70125_A = -(float)Math.atan(f7 / 40.0f) * 20.0f;
        entity.field_70759_as = entity.field_70177_z;
        this.field_146297_k.func_175598_ae().field_78735_i = 180.0f;
        this.field_146297_k.func_175598_ae().func_188391_a((Entity)entity, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
        final float n = f2;
        entity.field_70761_aq = n;
        entity.field_70760_ar = n;
        final float n2 = f3;
        entity.field_70177_z = n2;
        entity.field_70126_B = n2;
        final float n3 = f4;
        entity.field_70125_A = n3;
        entity.field_70127_C = n3;
        final float n4 = f5;
        entity.field_70759_as = n4;
        entity.field_70758_at = n4;
        if (npc != null) {
            npc.ais.orientation = orientation;
        }
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    public void openLink(final String link) {
        try {
            final Class oclass = Class.forName("java.awt.Desktop");
            final Object object = oclass.getMethod("getDesktop", (Class[])new Class[0]).invoke(null, new Object[0]);
            oclass.getMethod("browse", URI.class).invoke(object, new URI(link));
        }
        catch (final Throwable t) {}
    }
}
