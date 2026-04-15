// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui;

import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.Arrays;
import java.util.function.Consumer;
import de.keksuccino.konkrete.rendering.RenderUtils;
import java.util.List;
import java.util.Iterator;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollAreaEntry;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollArea;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;

public class ScrollableScreen extends GuiScreen
{
    protected static final Color ENTRY_BACKGROUND_COLOR;
    protected static final Color SCREEN_BACKGROUND_COLOR;
    protected static final Color HEADER_FOOTER_COLOR;
    protected ScrollArea scrollArea;
    protected GuiScreen parent;
    protected String title;
    
    public ScrollableScreen(final GuiScreen parent, final String title) {
        this.parent = parent;
        this.title = title;
        this.scrollArea = new ScrollArea(0, 50, 300, 0);
        this.scrollArea.backgroundColor = ScrollableScreen.ENTRY_BACKGROUND_COLOR;
    }
    
    public void func_73866_w_() {
        this.scrollArea.x = this.field_146294_l / 2 - 150;
        this.scrollArea.height = this.field_146295_m - 100;
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) {
        if (!PopupHandler.isPopupActive() && keyCode == 1) {
            this.closeScreen();
            if (this.field_146297_k.field_71462_r == null) {
                this.field_146297_k.func_71381_h();
            }
        }
    }
    
    public void closeScreen() {
        this.field_146297_k.func_147108_a(this.parent);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        GlStateManager.func_179147_l();
        func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, ScrollableScreen.SCREEN_BACKGROUND_COLOR.getRGB());
        for (final ScrollAreaEntry e : this.scrollArea.getEntries()) {
            if (e instanceof ScrollAreaEntryBase) {
                ((ScrollAreaEntryBase)e).isOverlayButtonHovered = this.isOverlayButtonHovered();
            }
        }
        this.scrollArea.render();
        func_73734_a(0, 0, this.field_146294_l, 50, ScrollableScreen.HEADER_FOOTER_COLOR.getRGB());
        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, this.title, this.field_146294_l / 2, 20, -1);
        func_73734_a(0, this.field_146295_m - 50, this.field_146294_l, this.field_146295_m, ScrollableScreen.HEADER_FOOTER_COLOR.getRGB());
        super.func_73863_a(mouseX, mouseY, partialTicks);
        for (final ScrollAreaEntry e : this.scrollArea.getEntries()) {
            if (e instanceof ScrollAreaEntryBase && ((ScrollAreaEntryBase)e).isOverlayButtonHoveredAndOverlapsArea() && ((ScrollAreaEntryBase)e).description != null) {
                renderDescription(((ScrollAreaEntryBase)e).description, MouseInput.getMouseX(), MouseInput.getMouseY());
                break;
            }
        }
    }
    
    protected static void renderDescription(final List<String> desc, int mouseX, int mouseY) {
        if (desc != null) {
            int width = 10;
            int height = 10;
            for (final String s : desc) {
                final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(s) + 10;
                if (i > width) {
                    width = i;
                }
                height += 10;
            }
            mouseX += 5;
            mouseY += 5;
            if (Minecraft.func_71410_x().field_71462_r.field_146294_l < mouseX + width) {
                mouseX -= width + 10;
            }
            if (Minecraft.func_71410_x().field_71462_r.field_146295_m < mouseY + height) {
                mouseY -= height + 10;
            }
            RenderUtils.setZLevelPre(600);
            renderDescriptionBackground(mouseX, mouseY, width, height);
            GlStateManager.func_179147_l();
            int i2 = 5;
            for (final String s2 : desc) {
                Minecraft.func_71410_x().field_71462_r.func_73731_b(Minecraft.func_71410_x().field_71466_p, s2, mouseX + 5, mouseY + i2, Color.WHITE.getRGB());
                i2 += 10;
            }
            RenderUtils.setZLevelPost();
            GlStateManager.func_179084_k();
        }
    }
    
    protected static void renderDescriptionBackground(final int x, final int y, final int width, final int height) {
        func_73734_a(x, y, x + width, y + height, new Color(26, 26, 26, 250).getRGB());
    }
    
    public boolean isOverlayButtonHovered() {
        return false;
    }
    
    static {
        ENTRY_BACKGROUND_COLOR = new Color(92, 92, 92);
        SCREEN_BACKGROUND_COLOR = new Color(54, 54, 54);
        HEADER_FOOTER_COLOR = new Color(33, 33, 33);
    }
    
    public static class ScrollAreaEntryBase extends ScrollAreaEntry
    {
        protected int entryHeight;
        protected List<String> description;
        protected Consumer<EntryRenderCallback> renderBody;
        protected boolean isOverlayButtonHovered;
        
        public ScrollAreaEntryBase(final ScrollArea parent, final Consumer<EntryRenderCallback> renderBody) {
            super(parent);
            this.entryHeight = 25;
            this.description = null;
            this.isOverlayButtonHovered = false;
            this.renderBody = renderBody;
        }
        
        public void renderEntry() {
            final EntryRenderCallback c = new EntryRenderCallback();
            c.entry = this;
            this.renderBody.accept(c);
        }
        
        public int getHeight() {
            return this.entryHeight;
        }
        
        public void setHeight(final int height) {
            this.entryHeight = height;
        }
        
        public List<String> getDescription() {
            return this.description;
        }
        
        public boolean isOverlayButtonHoveredAndOverlapsArea() {
            return this.isOverlayButtonHovered && this.isHovered();
        }
        
        public void setDescription(final List<String> desc) {
            this.description = desc;
        }
        
        public void setDescription(final String[] desc) {
            this.description = Arrays.asList(desc);
        }
        
        public static class EntryRenderCallback
        {
            public ScrollAreaEntryBase entry;
        }
    }
    
    public static class ButtonEntry extends ScrollAreaEntryBase
    {
        public AdvancedButton button;
        
        public ButtonEntry(final ScrollArea parent, final AdvancedButton button) {
            super(parent, null);
            this.button = button;
            this.renderBody = (render -> {
                final int xCenter = render.entry.x + render.entry.getWidth() / 2;
                UIBase.colorizeButton(this.button);
                if (!this.isOverlayButtonHoveredAndOverlapsArea()) {
                    this.button.field_146124_l = true;
                }
                else {
                    this.button.field_146124_l = false;
                }
                this.button.field_146120_f = 200;
                this.button.field_146121_g = 20;
                this.button.field_146128_h = xCenter - this.button.field_146120_f / 2;
                this.button.field_146129_i = render.entry.y + 2;
                this.button.func_191745_a(Minecraft.func_71410_x(), MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_193989_ak());
                return;
            });
            this.setHeight(24);
        }
    }
    
    public static class TextFieldEntry extends ScrollAreaEntryBase
    {
        public AdvancedTextField textField;
        
        public TextFieldEntry(final ScrollArea parent, final AdvancedTextField textField) {
            super(parent, null);
            (this.textField = textField).func_146203_f(10000);
            this.renderBody = (render -> {
                final int xCenter = render.entry.x + render.entry.getWidth() / 2;
                if (!this.isOverlayButtonHoveredAndOverlapsArea()) {
                    this.textField.func_146184_c(true);
                }
                else {
                    this.textField.func_146184_c(false);
                }
                this.textField.field_146218_h = 200;
                this.textField.field_146219_i = 20;
                this.textField.field_146209_f = xCenter - this.textField.func_146200_o() / 2;
                this.textField.field_146210_g = render.entry.y + 2;
                this.textField.func_146194_f();
                return;
            });
            this.setHeight(24);
        }
    }
    
    public static class TextEntry extends ScrollAreaEntryBase
    {
        public String text;
        public boolean bold;
        
        public TextEntry(final ScrollArea parent, final String text, final boolean bold) {
            super(parent, null);
            this.text = text;
            this.bold = bold;
            this.renderBody = (render -> {
                if (this.text != null) {
                    final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
                    final int xCenter = render.entry.x + render.entry.getWidth() / 2;
                    final int yCenter = render.entry.y + render.entry.getHeight() / 2;
                    String s = this.text;
                    if (this.bold) {
                        s = "§l" + this.text;
                    }
                    this.func_73732_a(font, s, xCenter, yCenter - font.field_78288_b / 2, -1);
                }
                return;
            });
            this.setHeight(18);
        }
    }
    
    public static class EmptySpaceEntry extends ScrollAreaEntryBase
    {
        public EmptySpaceEntry(final ScrollArea parent, final int height) {
            super(parent, null);
            this.renderBody = (render -> {});
            this.setHeight(height);
        }
    }
    
    public static class SeparatorEntry extends ScrollAreaEntryBase
    {
        public SeparatorEntry(final ScrollArea parent, final int height, final Color color) {
            super(parent, null);
            this.renderBody = (render -> func_73734_a(render.entry.x, render.entry.y, render.entry.x + render.entry.getWidth(), render.entry.y + render.entry.getHeight(), color.getRGB()));
            this.setHeight(height);
        }
    }
}
