// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.text;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.TextScrollAreaEntry;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationHelper;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.net.URL;
import de.keksuccino.konkrete.web.WebUtils;
import de.keksuccino.konkrete.file.FileUtils;
import java.io.File;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import java.util.Collection;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import java.util.ArrayList;
import java.io.IOException;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import java.util.Map;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.ScrollAreaEntry;
import de.keksuccino.konkrete.resources.TextureHandler;
import java.awt.Color;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import com.google.common.collect.LinkedListMultimap;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.api.item.CustomizationItem;

public class TextCustomizationItem extends CustomizationItem
{
    public SourceMode sourceMode;
    public String source;
    public boolean shadow;
    public CaseMode caseMode;
    public float scale;
    public Alignment alignment;
    public String baseColorHex;
    public int textBorder;
    public int lineSpacing;
    public String scrollGrabberTextureNormal;
    public String scrollGrabberTextureHover;
    public String scrollGrabberColorHexNormal;
    public String scrollGrabberColorHexHover;
    public boolean enableScrolling;
    protected FontRenderer font;
    public volatile ScrollArea scrollArea;
    public volatile LinkedListMultimap<String, Float> lines;
    public volatile boolean updating;
    public volatile int cachedTextWidth;
    
    public TextCustomizationItem(final CustomizationItemContainer parentContainer, final PropertiesSection item) {
        super(parentContainer, item);
        this.sourceMode = SourceMode.DIRECT;
        this.shadow = true;
        this.caseMode = CaseMode.NORMAL;
        this.scale = 1.0f;
        this.alignment = Alignment.LEFT;
        this.baseColorHex = null;
        this.textBorder = 0;
        this.lineSpacing = 1;
        this.scrollGrabberTextureNormal = null;
        this.scrollGrabberTextureHover = null;
        this.scrollGrabberColorHexNormal = null;
        this.scrollGrabberColorHexHover = null;
        this.enableScrolling = true;
        this.font = Minecraft.func_71410_x().field_71466_p;
        this.lines = (LinkedListMultimap<String, Float>)LinkedListMultimap.create();
        this.updating = false;
        this.cachedTextWidth = 0;
        this.source = item.getEntryValue("source");
        final String sourceModeString = item.getEntryValue("source_mode");
        if (sourceModeString != null) {
            final SourceMode s = SourceMode.getByName(sourceModeString);
            if (s != null) {
                this.sourceMode = s;
            }
        }
        final String shadowString = item.getEntryValue("shadow");
        if (shadowString != null && shadowString.equals("false")) {
            this.shadow = false;
        }
        final String caseModeString = item.getEntryValue("case_mode");
        if (caseModeString != null) {
            final CaseMode c = CaseMode.getByName(caseModeString);
            if (c != null) {
                this.caseMode = c;
            }
        }
        final String scaleString = item.getEntryValue("scale");
        if (scaleString != null && MathUtils.isFloat(scaleString)) {
            this.scale = Float.parseFloat(scaleString);
        }
        final String alignmentString = item.getEntryValue("alignment");
        if (alignmentString != null) {
            final Alignment a = Alignment.getByName(alignmentString);
            if (a != null) {
                this.alignment = a;
            }
        }
        final String baseColorString = item.getEntryValue("base_color");
        if (baseColorString != null) {
            final Color c2 = RenderUtils.getColorFromHexString(baseColorString);
            if (c2 != null) {
                this.baseColorHex = baseColorString;
            }
        }
        final String textBorderString = item.getEntryValue("text_border");
        if (textBorderString != null && MathUtils.isInteger(textBorderString)) {
            this.textBorder = Integer.parseInt(textBorderString);
        }
        final String lineSpacingString = item.getEntryValue("line_spacing");
        if (lineSpacingString != null && MathUtils.isInteger(lineSpacingString)) {
            this.lineSpacing = Integer.parseInt(lineSpacingString);
        }
        this.scrollGrabberColorHexNormal = item.getEntryValue("grabber_color_normal");
        this.scrollGrabberColorHexHover = item.getEntryValue("grabber_color_hover");
        this.scrollGrabberTextureNormal = item.getEntryValue("grabber_texture_normal");
        this.scrollGrabberTextureHover = item.getEntryValue("grabber_texture_hover");
        final String enableScrollingString = item.getEntryValue("enable_scrolling");
        if (enableScrollingString != null && enableScrollingString.equals("false")) {
            this.enableScrolling = false;
        }
        this.updateContent();
    }
    
    public void updateScrollArea() {
        this.scrollArea = new ScrollArea(0, 0, this.getWidth(), this.getHeight()) {
            @Override
            public void render(final int mouseX, final int mouseY, final float partial) {
                super.render(mouseX, mouseY, partial);
                this.verticalScrollBar.active = (this.getTotalEntryHeight() > this.getInnerHeight() && TextCustomizationItem.this.enableScrolling);
            }
            
            @Override
            public void updateScrollArea() {
                super.updateScrollArea();
                if (Minecraft.func_71410_x().field_71462_r != null) {
                    this.verticalScrollBar.scrollAreaEndX = TextCustomizationItem.this.getPosX(Minecraft.func_71410_x().field_71462_r) + TextCustomizationItem.this.getWidth() + 12;
                    this.horizontalScrollBar.scrollAreaEndY = TextCustomizationItem.this.getPosY(Minecraft.func_71410_x().field_71462_r) + TextCustomizationItem.this.getHeight() + 12;
                }
            }
        };
        this.scrollArea.verticalScrollBar.grabberWidth = 10;
        this.scrollArea.verticalScrollBar.grabberHeight = 20;
        this.scrollArea.horizontalScrollBar.grabberWidth = 20;
        this.scrollArea.horizontalScrollBar.grabberHeight = 10;
        this.scrollArea.backgroundColor = new Color(0, 0, 0, 0);
        this.scrollArea.borderColor = new Color(0, 0, 0, 0);
        this.scrollArea.verticalScrollBar.setScrollWheelAllowed(this.enableScrolling);
        this.scrollArea.verticalScrollBar.active = false;
        this.scrollArea.horizontalScrollBar.active = false;
        if (this.scrollGrabberColorHexNormal != null) {
            final Color c = RenderUtils.getColorFromHexString(this.scrollGrabberColorHexNormal);
            if (c != null) {
                this.scrollArea.verticalScrollBar.idleBarColor = c;
                this.scrollArea.horizontalScrollBar.idleBarColor = c;
            }
        }
        if (this.scrollGrabberColorHexHover != null) {
            final Color c = RenderUtils.getColorFromHexString(this.scrollGrabberColorHexHover);
            if (c != null) {
                this.scrollArea.verticalScrollBar.hoverBarColor = c;
                this.scrollArea.horizontalScrollBar.hoverBarColor = c;
            }
        }
        if (this.scrollGrabberTextureNormal != null) {
            final ExternalTextureResourceLocation r = TextureHandler.getResource(this.scrollGrabberTextureNormal);
            if (r != null) {
                this.scrollArea.verticalScrollBar.idleBarTexture = r.getResourceLocation();
                this.scrollArea.horizontalScrollBar.idleBarTexture = r.getResourceLocation();
            }
        }
        if (this.scrollGrabberTextureHover != null) {
            final ExternalTextureResourceLocation r = TextureHandler.getResource(this.scrollGrabberTextureHover);
            if (r != null) {
                this.scrollArea.verticalScrollBar.hoverBarTexture = r.getResourceLocation();
                this.scrollArea.horizontalScrollBar.hoverBarTexture = r.getResourceLocation();
            }
        }
        final LineScrollEntry borderTop = new LineScrollEntry(this.scrollArea, " ", false, 1.0f, this);
        borderTop.setHeight(this.textBorder);
        this.scrollArea.addEntry(borderTop);
        for (final Map.Entry<String, Float> m : this.lines.entries()) {
            this.scrollArea.addEntry(new LineScrollEntry(this.scrollArea, m.getKey(), false, this.scale, this));
        }
        final LineScrollEntry borderBottom = new LineScrollEntry(this.scrollArea, " ", false, 1.0f, this);
        borderBottom.setHeight(this.textBorder);
        this.scrollArea.addEntry(borderBottom);
    }
    
    public Color getBaseColor() {
        if (this.baseColorHex != null) {
            return RenderUtils.getColorFromHexString(this.baseColorHex);
        }
        return null;
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        try {
            if (this.source != null) {
                this.value = this.source;
            }
            if (this.shouldRender()) {
                if (!this.updating) {
                    GlStateManager.func_179147_l();
                    if (this.scrollArea != null) {
                        this.scrollArea.setX(this.getPosX(menu), true);
                        this.scrollArea.setY(this.getPosY(menu), true);
                        this.scrollArea.setWidth(this.getWidth(), true);
                        this.scrollArea.setHeight(this.getHeight(), true);
                        this.scrollArea.render(MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
                    }
                }
                else if (isEditorActive()) {
                    func_73734_a(this.getPosX(menu), this.getPosY(menu), this.getPosX(menu) + this.getWidth(), this.getPosY(menu) + this.getHeight(), Color.MAGENTA.getRGB());
                    this.func_73732_a(this.font, Locals.localize("fancymenu.customization.items.text.status.loading", new String[0]), this.getPosX(menu) + this.getWidth() / 2, this.getPosY(menu) + this.getHeight() / 2 - this.font.field_78288_b / 2, -1);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateContent() {
        if (this.updating) {
            return;
        }
        this.updating = true;
        this.cachedTextWidth = 0;
        new Thread(() -> {
            final ArrayList linesRaw = new ArrayList<String>();
            try {
                if (this.source != null && !this.source.equals("")) {
                    if (this.sourceMode == SourceMode.DIRECT) {
                        if (this.source.replace("\\n", "%n%").replace("\\r", "%n%").contains("%n%")) {
                            linesRaw.addAll(Arrays.asList(StringUtils.splitLines(this.source.replace("\\n", "%n%").replace("\\r", "%n%"), "%n%")));
                        }
                        else {
                            linesRaw.add(this.source);
                        }
                    }
                    else if (this.sourceMode == SourceMode.LOCAL_SOURCE) {
                        File f = new File(PlaceholderParser.replacePlaceholders(this.source));
                        if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                            new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + PlaceholderParser.replacePlaceholders(this.source));
                            final File file;
                            f = file;
                        }
                        if (f.isFile()) {
                            linesRaw.addAll(FileUtils.getFileLines(f));
                        }
                    }
                    else if (this.sourceMode == SourceMode.WEB_SOURCE) {
                        if (WebUtils.isValidUrl(StringUtils.convertFormatCodes(PlaceholderParser.replacePlaceholders(this.source), "§", "&"))) {
                            String fixedSource = StringUtils.convertFormatCodes(PlaceholderParser.replacePlaceholders(this.source), "§", "&");
                            if (fixedSource.toLowerCase().contains("/blob/") && (fixedSource.toLowerCase().startsWith("http://github.com/") || fixedSource.toLowerCase().startsWith("https://github.com/") || fixedSource.toLowerCase().startsWith("http://www.github.com/") || fixedSource.toLowerCase().startsWith("https://www.github.com/"))) {
                                final String path = fixedSource.replace("//", "").split("/", 2)[1].replace("/blob/", "/");
                                fixedSource = "https://raw.githubusercontent.com/" + path;
                            }
                            if (!fixedSource.toLowerCase().contains("/raw/") && (fixedSource.toLowerCase().startsWith("http://pastebin.com/") || fixedSource.toLowerCase().startsWith("https://pastebin.com/") || fixedSource.toLowerCase().startsWith("http://www.pastebin.com/") || fixedSource.toLowerCase().startsWith("https://www.pastebin.com/"))) {
                                final String path2 = fixedSource.replace("//", "").split("/", 2)[1];
                                fixedSource = "https://pastebin.com/raw/" + path2;
                            }
                            BufferedReader r = null;
                            try {
                                final URL url = new URL(fixedSource);
                                new BufferedReader(new InputStreamReader(url.openStream(), StandardCharsets.UTF_8));
                                final BufferedReader bufferedReader;
                                r = bufferedReader;
                                for (String s = r.readLine(); s != null; s = r.readLine()) {
                                    linesRaw.add(s);
                                }
                                r.close();
                            }
                            catch (final Exception e) {
                                if (r != null) {
                                    try {
                                        r.close();
                                    }
                                    catch (final Exception e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                linesRaw.clear();
                            }
                        }
                        else {
                            linesRaw.clear();
                        }
                    }
                }
                else {
                    linesRaw.add(Locals.localize("fancymenu.customization.items.text.placeholder", new String[0]));
                }
            }
            catch (final Exception e3) {
                linesRaw.clear();
            }
            this.lines.clear();
            if (linesRaw.isEmpty()) {
                if (isEditorActive()) {
                    linesRaw.add(Locals.localize("fancymenu.customization.items.text.status.unable_to_load", new String[0]));
                }
                else {
                    linesRaw.add("");
                }
            }
            linesRaw.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String s2 = iterator.next();
                final float sc = getScaleMultiplicator(s2);
                String s3 = getWithoutHeadlineCodes(s2);
                if (this.caseMode == CaseMode.ALL_LOWER) {
                    s3 = s3.toLowerCase();
                }
                if (this.caseMode == CaseMode.ALL_UPPER) {
                    s3 = s3.toUpperCase();
                }
                this.lines.put((Object)s3, (Object)sc);
            }
            CustomizationHelper.runTaskInMainThread(this::updateScrollArea);
            this.updating = false;
        }).start();
    }
    
    protected static float getScaleMultiplicator(final String s) {
        if (s.startsWith("### ")) {
            return 1.1f;
        }
        if (s.startsWith("## ")) {
            return 1.3f;
        }
        if (s.startsWith("# ")) {
            return 1.5f;
        }
        return 1.0f;
    }
    
    protected static String getWithoutHeadlineCodes(final String s) {
        if (s.startsWith("### ")) {
            return s.substring(4);
        }
        if (s.startsWith("## ")) {
            return s.substring(3);
        }
        if (s.startsWith("# ")) {
            return s.substring(2);
        }
        return s;
    }
    
    public enum SourceMode
    {
        DIRECT("direct"), 
        LOCAL_SOURCE("local"), 
        WEB_SOURCE("web");
        
        String name;
        
        private SourceMode(final String name) {
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        public static SourceMode getByName(final String name) {
            for (final SourceMode i : values()) {
                if (i.getName().equals(name)) {
                    return i;
                }
            }
            return null;
        }
    }
    
    public enum CaseMode
    {
        NORMAL("normal"), 
        ALL_LOWER("lower"), 
        ALL_UPPER("upper");
        
        String name;
        
        private CaseMode(final String name) {
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        public static CaseMode getByName(final String name) {
            for (final CaseMode i : values()) {
                if (i.getName().equals(name)) {
                    return i;
                }
            }
            return null;
        }
    }
    
    public static class LineScrollEntry extends TextScrollAreaEntry
    {
        public final String textRaw;
        public final boolean bold;
        public final float scale;
        public final TextCustomizationItem parentItem;
        protected String lastTextToRender;
        
        public LineScrollEntry(final ScrollArea parent, final String textRaw, final boolean bold, final float scale, final TextCustomizationItem parentItem) {
            super(parent, (ITextComponent)Component.literal(""), entry -> {});
            this.textRaw = textRaw;
            this.bold = bold;
            this.scale = scale;
            this.parentItem = parentItem;
            this.focusable = false;
            this.playClickSound = false;
            this.backgroundColorIdle = new Color(0, 0, 0, 0);
            this.backgroundColorHover = new Color(0, 0, 0, 0);
            this.buttonBase.alpha = 0.0f;
            this.setHeight((int)(Minecraft.func_71410_x().field_71466_p.field_78288_b * scale) + parentItem.lineSpacing);
        }
        
        @Override
        public void render(final int mouseX, final int mouseY, final float partial) {
            RenderSystem.func_179147_l();
            String textToRender = CustomizationItemBase.isEditorActive() ? StringUtils.convertFormatCodes(this.textRaw, "&", "§") : PlaceholderParser.replacePlaceholders(this.textRaw);
            if (this.parentItem.caseMode == CaseMode.ALL_LOWER) {
                textToRender = textToRender.toLowerCase();
            }
            else if (this.parentItem.caseMode == CaseMode.ALL_UPPER) {
                textToRender = textToRender.toUpperCase();
            }
            if (this.lastTextToRender == null || !this.lastTextToRender.equals(textToRender)) {
                this.setTextOfLine((ITextComponent)Component.literal(textToRender));
                this.getText().func_150256_b().func_150227_a(Boolean.valueOf(this.bold));
            }
            this.lastTextToRender = textToRender;
            this.updateEntry();
            this.buttonBase.render(mouseX, mouseY, partial);
            int textX = (int)(this.getX() / this.scale);
            if (this.parentItem.alignment == Alignment.LEFT) {
                textX += this.parentItem.textBorder;
            }
            else if (this.parentItem.alignment == Alignment.RIGHT) {
                textX += (int)((this.getWidth() - this.textWidth) / this.scale);
                textX -= this.parentItem.textBorder;
            }
            else if (this.parentItem.alignment == Alignment.CENTERED) {
                textX += (int)((this.getWidth() - this.textWidth) / this.scale / 2.0f);
            }
            final int centerY = (int)(this.getY() / this.scale) + this.getHeight() / 2;
            final int textY = centerY - (int)(this.font.field_78288_b / 2 * this.scale);
            RenderSystem.func_179094_E();
            RenderSystem.func_179152_a(this.scale, this.scale, this.scale);
            final Color c = this.parentItem.getBaseColor();
            int textColor;
            if (c != null) {
                textColor = new Color(Math.max(0, Math.min(255, (int)(this.parentItem.opacity * 255.0f))), c.getRed(), c.getGreen(), c.getBlue()).getRGB();
            }
            else {
                textColor = new Color(Math.max(0, Math.min(255, (int)(this.parentItem.opacity * 255.0f))), 255, 255, 255).getRGB();
            }
            RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
            AbstractGui.drawFormattedString(this.font, this.text, textX, textY, textColor, this.parentItem.shadow);
            RenderSystem.func_179121_F();
        }
        
        public void setTextOfLine(final ITextComponent text) {
            this.text = text;
            this.textWidth = (int)(this.font.func_78256_a(this.text.func_150254_d()) * this.scale);
            this.setWidth(this.parentItem.textBorder + this.textWidth + this.parentItem.textBorder);
        }
    }
}
