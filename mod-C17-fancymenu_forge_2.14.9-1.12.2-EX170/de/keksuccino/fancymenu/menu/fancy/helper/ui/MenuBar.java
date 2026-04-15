// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import net.minecraft.client.gui.GuiScreen;
import java.util.Collection;
import java.util.Iterator;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.AdvancedImageButton;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.awt.Color;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import java.util.List;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class MenuBar extends UIBase
{
    public static final ResourceLocation FM_LOGO_TEXTURE;
    public static final ResourceLocation SHRINK_BTN_TEXTURE;
    public static final ResourceLocation EXPAND_BTN_TEXTURE;
    protected Map<String, AdvancedButton> leftElements;
    protected Map<String, AdvancedButton> rightElements;
    protected List<String> persistentElements;
    protected Map<String, ContextMenu> childs;
    protected int height;
    protected Color barColor;
    protected boolean expanded;
    protected boolean visible;
    public boolean opacityChange;
    public float barOpacity;
    public int elementSpace;
    
    public MenuBar() {
        this.leftElements = new LinkedHashMap<String, AdvancedButton>();
        this.rightElements = new LinkedHashMap<String, AdvancedButton>();
        this.persistentElements = new ArrayList<String>();
        this.childs = new HashMap<String, ContextMenu>();
        this.height = 20;
        this.barColor = new Color(247, 237, 255, 255);
        this.expanded = true;
        this.visible = true;
        this.opacityChange = true;
        this.barOpacity = 0.8f;
        this.elementSpace = -1;
        final AdvancedButton fmBtn = (AdvancedButton)new AdvancedImageButton(0, 0, 0, 0, MenuBar.FM_LOGO_TEXTURE, true, press -> Minecraft.func_71410_x().func_147108_a((GuiScreen)new FMConfigScreen(Minecraft.func_71410_x().field_71462_r))) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                this.field_146120_f = this.field_146121_g;
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        fmBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.menubar.settings", new String[0]), "%n%"));
        this.addElement(fmBtn, "menubar.default.fancymenubtn", ElementAlignment.LEFT, true);
        final AdvancedButton expandBtn = (AdvancedButton)new AdvancedImageButton(0, 0, 0, 0, MenuBar.SHRINK_BTN_TEXTURE, true, press -> {
            this.toggleExpanded();
            if (this.expanded) {
                ((AdvancedImageButton)press).setImage(MenuBar.SHRINK_BTN_TEXTURE);
                ((AdvancedButton)press).setDescription(StringUtils.splitLines(Locals.localize("helper.menubar.shrink", new String[0]), "%n%"));
            }
            else {
                ((AdvancedImageButton)press).setImage(MenuBar.EXPAND_BTN_TEXTURE);
                ((AdvancedButton)press).setDescription(StringUtils.splitLines(Locals.localize("helper.menubar.expand", new String[0]), "%n%"));
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                this.field_146120_f = this.field_146121_g;
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        expandBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.menubar.shrink", new String[0]), "%n%"));
        this.addElement(expandBtn, "menubar.default.extendbtn", ElementAlignment.RIGHT, true);
    }
    
    public void addElement(final AdvancedButton element, final String key, final ElementAlignment alignment, final boolean persistent) {
        if (key != null && element != null) {
            this.removeElement(key);
            if (alignment == ElementAlignment.LEFT) {
                this.leftElements.put(key, element);
            }
            else if (alignment == ElementAlignment.RIGHT) {
                this.rightElements.put(key, element);
            }
            else {
                this.leftElements.put(key, element);
            }
            this.setElementPersistent(key, persistent);
        }
    }
    
    public void addElement(final AdvancedButton element, final String key) {
        this.addElement(element, key, null, false);
    }
    
    public AdvancedButton getElement(final String key) {
        if (this.leftElements.containsKey(key)) {
            return this.leftElements.get(key);
        }
        if (this.rightElements.containsKey(key)) {
            return this.rightElements.get(key);
        }
        return null;
    }
    
    public void setElementPersistent(final String key, final boolean persistent) {
        if (persistent) {
            if (!this.persistentElements.contains(key)) {
                this.persistentElements.add(key);
            }
        }
        else {
            this.persistentElements.remove(key);
        }
    }
    
    public void removeElement(final String key) {
        if (key != null && !this.persistentElements.contains(key)) {
            if (this.leftElements.containsKey(key)) {
                this.leftElements.remove(key);
            }
            if (this.rightElements.containsKey(key)) {
                this.rightElements.remove(key);
            }
        }
    }
    
    public void removeElement(final AdvancedButton element) {
        final List<String> keys = new ArrayList<String>();
        for (final Map.Entry<String, AdvancedButton> m : this.leftElements.entrySet()) {
            if (m.getValue() == element) {
                keys.add(m.getKey());
            }
        }
        for (final Map.Entry<String, AdvancedButton> m : this.rightElements.entrySet()) {
            if (m.getValue() == element) {
                keys.add(m.getKey());
            }
        }
        for (final String s : keys) {
            this.removeElement(s);
        }
    }
    
    public void removeAllElements() {
        for (final String s : this.getElementKeys()) {
            if (!this.persistentElements.contains(s)) {
                this.removeElement(s);
            }
        }
    }
    
    public void addChild(final ContextMenu child, final String key, final ElementAlignment alignment) {
        child.setAutoAlignment(false);
        if (alignment == ElementAlignment.LEFT) {
            child.setAlignment(false, false);
        }
        else if (alignment == ElementAlignment.RIGHT) {
            child.setAlignment(false, true);
        }
        else {
            child.setAlignment(false, false);
        }
        this.childs.put(key, child);
    }
    
    public ContextMenu getChild(final String key) {
        return this.childs.get(key);
    }
    
    public List<String> getElementKeys() {
        final List<String> l = new ArrayList<String>();
        l.addAll(this.leftElements.keySet());
        l.addAll(this.rightElements.keySet());
        return l;
    }
    
    public List<AdvancedButton> getElements() {
        final List<AdvancedButton> l = new ArrayList<AdvancedButton>();
        l.addAll(this.leftElements.values());
        l.addAll(this.rightElements.values());
        return l;
    }
    
    public void removeChild(final String key) {
        if (this.childs.containsKey(key)) {
            this.childs.remove(key);
        }
    }
    
    public void removeChild(final ContextMenu child) {
        final List<String> keys = new ArrayList<String>();
        for (final Map.Entry<String, ContextMenu> m : this.childs.entrySet()) {
            if (m.getValue() == child) {
                keys.add(m.getKey());
            }
        }
        for (final String s : keys) {
            this.removeChild(s);
        }
    }
    
    public void removeAllChilds() {
        this.childs.clear();
    }
    
    public boolean isChildOpen() {
        for (final ContextMenu m : this.childs.values()) {
            if (m.isOpen()) {
                return true;
            }
        }
        return false;
    }
    
    public void render(final GuiScreen screen) {
        if (AnimationHandler.isReady() && screen != null && this.visible) {
            if (this.isChildOpen()) {
                MouseInput.blockVanillaInput("fmcustomizationhelper");
            }
            else {
                MouseInput.unblockVanillaInput("fmcustomizationhelper");
            }
            MouseInput.setRenderScale(this.getScale());
            final Minecraft mc = Minecraft.func_71410_x();
            final int mouseX = MouseInput.getMouseX();
            final int mouseY = MouseInput.getMouseY();
            final int width = screen.field_146294_l;
            final float partialTicks = Minecraft.func_71410_x().func_184121_ak();
            MouseInput.resetRenderScale();
            RenderUtils.setZLevelPre(400);
            GlStateManager.func_179152_a(this.getScale(), this.getScale(), this.getScale());
            GlStateManager.func_179147_l();
            if (this.expanded) {
                this.renderBackground(screen);
                for (final ContextMenu m : this.childs.values()) {
                    m.setButtonHeight(this.height);
                    m.render(mouseX, mouseY);
                }
                int xl = 0;
                for (final AdvancedButton b : this.leftElements.values()) {
                    if (b.field_146125_m) {
                        b.field_146121_g = this.height;
                        if (!(b instanceof AdvancedImageButton)) {
                            final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(b.field_146126_j);
                            b.func_175211_a(i + 12);
                        }
                        b.field_146128_h = xl;
                        b.field_146129_i = 0;
                        UIBase.colorizeButton(b);
                        b.func_191745_a(mc, mouseX, mouseY, partialTicks);
                        xl += b.field_146120_f + this.elementSpace;
                    }
                }
                int xr = (int)(width / this.getScale());
                for (final AdvancedButton b2 : this.rightElements.values()) {
                    if (b2.field_146125_m) {
                        b2.field_146121_g = this.height;
                        if (!(b2 instanceof AdvancedImageButton)) {
                            final int j = Minecraft.func_71410_x().field_71466_p.func_78256_a(b2.field_146126_j);
                            b2.func_175211_a(j + 12);
                        }
                        xr -= b2.field_146120_f;
                        b2.field_146128_h = xr;
                        b2.field_146129_i = 0;
                        UIBase.colorizeButton(b2);
                        b2.func_191745_a(mc, mouseX, mouseY, partialTicks);
                        xr -= this.elementSpace;
                    }
                }
            }
            else {
                final AdvancedButton right = this.rightElements.get("menubar.default.extendbtn");
                if (right != null) {
                    right.field_146121_g = this.height;
                    right.field_146128_h = (int)(width / this.getScale() - right.field_146120_f);
                    right.field_146129_i = 0;
                    UIBase.colorizeButton(right);
                    right.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            }
            RenderUtils.setZLevelPost();
        }
    }
    
    protected void renderBackground(final GuiScreen screen) {
        if (this.expanded && screen != null && this.barColor != null) {
            RenderUtils.fill(0.0f, 0.0f, screen.field_146294_l / this.getScale(), (float)this.height, this.barColor.getRGB(), this.barOpacity);
        }
    }
    
    public boolean isHovered() {
        if (Minecraft.func_71410_x().field_71462_r == null) {
            return false;
        }
        MouseInput.setRenderScale(this.getScale());
        final int width = Minecraft.func_71410_x().field_71462_r.field_146294_l;
        final int mX = MouseInput.getMouseX();
        final int mY = MouseInput.getMouseY();
        MouseInput.resetRenderScale();
        for (final ContextMenu m : this.childs.values()) {
            if (m.isOpen() && m.isHovered()) {
                return true;
            }
        }
        return mX <= width && mX >= 0 && mY <= this.height && mY >= 0;
    }
    
    public float getScale() {
        return UIBase.getUIScale();
    }
    
    public void setHeight(final int height) {
        this.height = height;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    public void setBarColor(final Color color) {
        this.barColor = color;
    }
    
    public void setExtended(final boolean extended) {
        this.expanded = extended;
    }
    
    public void toggleExpanded() {
        this.expanded = !this.expanded;
    }
    
    public boolean isExtended() {
        return this.expanded;
    }
    
    static {
        FM_LOGO_TEXTURE = new ResourceLocation("keksuccino", "fm_pixel_logo.png");
        SHRINK_BTN_TEXTURE = new ResourceLocation("keksuccino", "shrink_btn.png");
        EXPAND_BTN_TEXTURE = new ResourceLocation("keksuccino", "expand_btn.png");
    }
    
    public enum ElementAlignment
    {
        LEFT, 
        RIGHT;
    }
}
