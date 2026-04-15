// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.MenuBar;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.KeyboardData;
import java.util.Iterator;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollAreaEntry;
import de.keksuccino.konkrete.input.MouseInput;
import java.util.Locale;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.Instant;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.io.File;
import java.util.function.Consumer;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollArea;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class ChooseSavedSetupPopup extends FMPopup
{
    public Color overlayColor;
    protected ScrollArea scroll;
    protected Consumer<File> callback;
    protected AdvancedButton chooseButton;
    protected AdvancedButton closeButton;
    protected SetupEntry focused;
    protected int lastWidth;
    protected int lastHeight;
    
    public ChooseSavedSetupPopup(final Consumer<File> callback) {
        super(240);
        this.lastWidth = 0;
        this.lastHeight = 0;
        this.overlayColor = new Color(26, 26, 26);
        this.callback = callback;
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
        this.updateScrollList();
        this.addButton(this.chooseButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.choosefile.choose", new String[0]), true, press -> {
            if (this.focused != null) {
                this.close();
            }
        }));
        this.colorizePopupButton(this.chooseButton);
        this.addButton(this.closeButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.yesno.cancel", new String[0]), true, press -> {
            if (this.callback != null) {
                this.callback.accept(null);
            }
            this.setDisplayed(false);
        }));
        this.colorizePopupButton(this.closeButton);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        if (this.lastWidth != renderIn.field_146294_l || this.lastHeight != renderIn.field_146295_m) {
            this.updateScrollList();
            this.focused = null;
        }
        this.lastWidth = renderIn.field_146294_l;
        this.lastHeight = renderIn.field_146295_m;
        this.scroll.height = renderIn.field_146295_m - 100;
        this.scroll.y = 40;
        this.scroll.x = renderIn.field_146294_l / 2 - this.scroll.width / 2;
        this.scroll.render();
        func_73734_a(0, 0, renderIn.field_146294_l, 40, this.overlayColor.getRGB());
        func_73734_a(0, renderIn.field_146295_m - 60, renderIn.field_146294_l, renderIn.field_146295_m, this.overlayColor.getRGB());
        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, "§l" + Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved", new String[0]), renderIn.field_146294_l / 2, 17, Color.WHITE.getRGB());
        this.chooseButton.field_146128_h = renderIn.field_146294_l / 2 - this.chooseButton.field_146120_f - 5;
        this.chooseButton.field_146129_i = renderIn.field_146295_m - 40;
        this.closeButton.field_146128_h = renderIn.field_146294_l / 2 + 5;
        this.closeButton.field_146129_i = renderIn.field_146295_m - 40;
        this.renderButtons(mouseX, mouseY);
        if (this.focused != null && !this.focused.focused) {
            this.focused = null;
        }
        final SetupEntry hoveredEntry = this.getHoveredEntry();
        if (hoveredEntry != null) {
            final File props = new File(hoveredEntry.setupFolder.getPath() + "/setup.properties");
            if (props.isFile()) {
                final SetupSharingEngine.SetupProperties sp = SetupSharingEngine.deserializePropertiesFile(props.getPath());
                if (sp != null) {
                    String modified = "???";
                    try {
                        final LocalDateTime dt = LocalDateTime.ofInstant(Instant.ofEpochMilli(hoveredEntry.setupFolder.lastModified()), ZoneId.systemDefault());
                        final DateTimeFormatter dtf = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
                        dtf.withZone(ZoneId.systemDefault());
                        dtf.withLocale(Locale.getDefault());
                        modified = dt.format(dtf);
                    }
                    catch (final Exception e3) {
                        e3.printStackTrace();
                    }
                    final String[] desc = { Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved.tooltip", new String[0]), " ", Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved.tooltip.datemodified", new String[] { modified }), Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved.tooltip.mcversion", new String[] { sp.mcVersion }), Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved.tooltip.fmversion", new String[] { sp.fmVersion }), Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved.tooltip.modloader", new String[] { sp.modLoader }) };
                    renderDescription(MouseInput.getMouseX(), MouseInput.getMouseY(), desc);
                }
            }
        }
    }
    
    protected SetupEntry getHoveredEntry() {
        for (final ScrollAreaEntry e : this.scroll.getEntries()) {
            if (e.isHovered()) {
                return (SetupEntry)e;
            }
        }
        return null;
    }
    
    public void updateScrollList() {
        this.scroll = new ScrollArea(0, 0, 200, 0);
        this.scroll.backgroundColor = new Color(255, 255, 255, 20);
        final File f = SetupSharingEngine.FM_SETUPS_DIR;
        if (f.isDirectory()) {
            for (final File setupDir : f.listFiles()) {
                if (SetupSharingEngine.isValidSetup(setupDir.getPath())) {
                    this.scroll.addEntry((ScrollAreaEntry)new SetupEntry(this, setupDir));
                }
            }
        }
    }
    
    public void close() {
        this.setDisplayed(false);
        if (this.callback != null) {
            if (this.focused != null) {
                this.callback.accept(this.focused.setupFolder);
            }
            else {
                this.callback.accept(null);
            }
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 256 && this.isDisplayed()) {
            if (this.callback != null) {
                this.callback.accept(null);
            }
            this.setDisplayed(false);
        }
    }
    
    private static void renderDescription(int mouseX, int mouseY, final String... desc) {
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
            GlStateManager.func_179147_l();
            renderDescriptionBackground(mouseX, mouseY, width, height);
            int i2 = 5;
            for (final String s2 : desc) {
                Minecraft.func_71410_x().field_71466_p.func_78276_b(s2, mouseX + 5, mouseY + i2, -1);
                i2 += 10;
            }
        }
    }
    
    private static void renderDescriptionBackground(final int x, final int y, final int width, final int height) {
        final Color borderColor = Color.WHITE;
        final Color backColor = new Color(26, 26, 26, 250);
        func_73734_a(x, y, x + width, y + height, backColor.getRGB());
        func_73734_a(x, y, x + 1, y + height, borderColor.getRGB());
        func_73734_a(x, y, x + width, y + 1, borderColor.getRGB());
        func_73734_a(x + width - 1, y, x + width, y + height, borderColor.getRGB());
        func_73734_a(x, y + height - 1, x + width, y + height, borderColor.getRGB());
    }
    
    public static class SetupEntry extends ScrollAreaEntry
    {
        public ChooseSavedSetupPopup chooser;
        protected File setupFolder;
        protected int clickTick;
        protected boolean clickPre;
        protected boolean click;
        protected boolean focused;
        
        public SetupEntry(final ChooseSavedSetupPopup chooser, final File setupFolder) {
            super(chooser.scroll);
            this.clickTick = 0;
            this.clickPre = false;
            this.click = false;
            this.focused = false;
            this.chooser = chooser;
            this.setupFolder = setupFolder;
        }
        
        public void render() {
            if (this.isHovered() && this.isVisible() && MouseInput.isLeftMouseDown()) {
                this.focused = true;
                this.chooser.focused = this;
                if (!this.click) {
                    this.clickPre = true;
                    this.clickTick = 0;
                }
            }
            if (!this.isHovered() && MouseInput.isLeftMouseDown()) {
                this.focused = false;
            }
            super.render();
        }
        
        public void renderEntry() {
            GlStateManager.func_179147_l();
            Minecraft.func_71410_x().func_110434_K().func_110577_a(MenuBar.FM_LOGO_TEXTURE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            func_146110_a(this.x, this.y, 0.0f, 0.0f, 20, 20, 20.0f, 20.0f);
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            String name = this.setupFolder.getName();
            final int maxNameWidth = this.getWidth() - 30 - 8;
            if (font.func_78256_a(name) > maxNameWidth) {
                name = font.func_78269_a(name, maxNameWidth) + "..";
            }
            font.func_175063_a(name, (float)(this.x + 30), (float)(this.y + 7), -1);
            if (!MouseInput.isLeftMouseDown() && this.clickPre) {
                this.click = true;
                this.clickPre = false;
                this.clickTick = 0;
            }
            if (this.click) {
                if (this.clickTick < 15) {
                    ++this.clickTick;
                }
                else {
                    this.click = false;
                    this.clickTick = 0;
                }
                if (MouseInput.isLeftMouseDown() && this.isHovered()) {
                    this.onClick();
                    this.click = false;
                    this.clickTick = 0;
                }
            }
            if (this.focused) {
                this.renderBorder();
            }
        }
        
        private void renderBorder() {
            func_73734_a(this.x, this.y, this.x + 1, this.y + this.getHeight(), Color.WHITE.getRGB());
            func_73734_a(this.x + this.getWidth() - 1, this.y, this.x + this.getWidth(), this.y + this.getHeight(), Color.WHITE.getRGB());
            func_73734_a(this.x, this.y, this.x + this.getWidth(), this.y + 1, Color.WHITE.getRGB());
            func_73734_a(this.x, this.y + this.getHeight() - 1, this.x + this.getWidth(), this.y + this.getHeight(), Color.WHITE.getRGB());
        }
        
        public void onClick() {
            this.chooser.close();
        }
        
        public int getHeight() {
            return 20;
        }
    }
}
