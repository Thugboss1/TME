// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import java.net.HttpURLConnection;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.StringUtils;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.URL;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.properties.PropertiesSection;
import net.minecraft.client.gui.FontRenderer;
import com.google.common.collect.LinkedListMultimap;

public class WebStringCustomizationItem extends CustomizationItemBase
{
    public volatile LinkedListMultimap<String, Float> lines;
    private volatile boolean updating;
    public boolean multiline;
    public boolean shadow;
    public float scale;
    public Alignment alignment;
    public String rawURL;
    protected volatile int unscaledHeight;
    protected volatile int unscaledWidth;
    protected FontRenderer font;
    
    public WebStringCustomizationItem(final PropertiesSection item) {
        super(item);
        this.lines = (LinkedListMultimap<String, Float>)LinkedListMultimap.create();
        this.updating = false;
        this.multiline = false;
        this.shadow = false;
        this.scale = 1.0f;
        this.alignment = Alignment.LEFT;
        this.rawURL = "";
        this.unscaledHeight = 1;
        this.unscaledWidth = 1;
        this.font = Minecraft.func_71410_x().field_71466_p;
        if (this.action != null && this.action.equalsIgnoreCase("addwebtext")) {
            this.value = item.getEntryValue("url");
            if (this.value != null) {
                this.rawURL = this.value;
                this.value = PlaceholderParser.replacePlaceholders(this.value);
            }
            final String multi = item.getEntryValue("multiline");
            if (multi != null && multi.equalsIgnoreCase("true")) {
                this.multiline = true;
            }
            final String sh = item.getEntryValue("shadow");
            if (sh != null && sh.equalsIgnoreCase("true")) {
                this.shadow = true;
            }
            final String sc = item.getEntryValue("scale");
            if (sc != null && MathUtils.isFloat(sc)) {
                this.scale = Float.parseFloat(sc);
            }
            final String al = item.getEntryValue("alignment");
            if (al != null) {
                if (al.equalsIgnoreCase("right")) {
                    this.alignment = Alignment.RIGHT;
                }
                if (al.equalsIgnoreCase("centered")) {
                    this.alignment = Alignment.CENTERED;
                }
            }
            this.updateContent(this.value);
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (!this.shouldRender()) {
            return;
        }
        if (!this.updating) {
            GlStateManager.func_179147_l();
            this.setWidth((int)(this.unscaledWidth * this.scale));
            this.setHeight((int)(this.unscaledHeight * this.scale));
            int i = 0;
            for (final Map.Entry<String, Float> m : this.lines.entries()) {
                final float sc = this.scale * m.getValue();
                int x = (int)(this.getPosX(menu) / sc);
                final int y = (int)(this.getPosY(menu) / sc);
                final int lineWidth = (int)(this.font.func_78256_a((String)m.getKey()) * sc);
                if (this.alignment == Alignment.RIGHT) {
                    x += (int)((this.getWidth() - lineWidth) / sc);
                }
                if (this.alignment == Alignment.CENTERED) {
                    x += (int)((this.getWidth() - lineWidth) / sc / 2.0f);
                }
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(sc, sc, sc);
                if (this.shadow) {
                    this.font.func_175063_a("§f" + m.getKey(), (float)x, y + i / sc, 0x0 | MathHelper.func_76123_f(this.opacity * 255.0f) << 24);
                }
                else {
                    this.font.func_78276_b("§f" + m.getKey(), x, (int)(y + i / sc), 0x0 | MathHelper.func_76123_f(this.opacity * 255.0f) << 24);
                }
                GlStateManager.func_179121_F();
                i += (int)(10.0f * sc);
            }
            GlStateManager.func_179084_k();
        }
    }
    
    @Override
    public int getPosX(final GuiScreen menu) {
        int x = super.getPosX(menu);
        if (this.alignment == Alignment.CENTERED) {
            x -= this.getWidth() / 2;
        }
        else if (this.alignment == Alignment.RIGHT) {
            x -= this.getWidth();
        }
        return x;
    }
    
    @Override
    public boolean shouldRender() {
        return this.lines != null && !this.lines.isEmpty() && super.shouldRender();
    }
    
    public void updateContent(final String url) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                WebStringCustomizationItem.this.updating = true;
                final String old = WebStringCustomizationItem.this.value;
                int w = 1;
                int h = 1;
                WebStringCustomizationItem.this.value = url;
                if (WebStringCustomizationItem.this.isValidUrl()) {
                    if (WebStringCustomizationItem.this.value.toLowerCase().contains("/blob/") && (WebStringCustomizationItem.this.value.toLowerCase().startsWith("http://github.com/") || WebStringCustomizationItem.this.value.toLowerCase().startsWith("https://github.com/") || WebStringCustomizationItem.this.value.toLowerCase().startsWith("http://www.github.com/") || WebStringCustomizationItem.this.value.toLowerCase().startsWith("https://www.github.com/"))) {
                        final String path = WebStringCustomizationItem.this.value.replace("//", "").split("/", 2)[1].replace("/blob/", "/");
                        WebStringCustomizationItem.this.value = "https://raw.githubusercontent.com/" + path;
                    }
                    if (!WebStringCustomizationItem.this.value.toLowerCase().contains("/raw/") && (WebStringCustomizationItem.this.value.toLowerCase().startsWith("http://pastebin.com/") || WebStringCustomizationItem.this.value.toLowerCase().startsWith("https://pastebin.com/") || WebStringCustomizationItem.this.value.toLowerCase().startsWith("http://www.pastebin.com/") || WebStringCustomizationItem.this.value.toLowerCase().startsWith("https://www.pastebin.com/"))) {
                        final String path = WebStringCustomizationItem.this.value.replace("//", "").split("/", 2)[1];
                        WebStringCustomizationItem.this.value = "https://pastebin.com/raw/" + path;
                    }
                    try {
                        WebStringCustomizationItem.this.lines.clear();
                        final URL u = new URL(WebStringCustomizationItem.this.value);
                        final BufferedReader r = new BufferedReader(new InputStreamReader(u.openStream(), StandardCharsets.UTF_8));
                        for (String s = r.readLine(); s != null; s = r.readLine()) {
                            if (CustomizationItemBase.isEditorActive()) {
                                s = StringUtils.convertFormatCodes(s, "&", "§");
                            }
                            else {
                                s = PlaceholderParser.replacePlaceholders(s);
                            }
                            final float sc = WebStringCustomizationItem.getScaleMultiplicator(s);
                            s = WebStringCustomizationItem.getWithoutHeadlineCodes(s);
                            final int i = (int)(WebStringCustomizationItem.this.font.func_78256_a(s) * sc);
                            if (i > w) {
                                w = i;
                            }
                            h += (int)(10.0f * sc);
                            WebStringCustomizationItem.this.lines.put((Object)s, (Object)sc);
                            if (!WebStringCustomizationItem.this.multiline) {
                                break;
                            }
                        }
                        r.close();
                        WebStringCustomizationItem.this.unscaledWidth = w;
                        WebStringCustomizationItem.this.unscaledHeight = h;
                    }
                    catch (final Exception e) {
                        WebStringCustomizationItem.this.lines.clear();
                        String s2 = "";
                        if (CustomizationItemBase.isEditorActive()) {
                            s2 = Locals.localize("customization.items.webstring.unabletoload", new String[0]);
                        }
                        WebStringCustomizationItem.this.lines.put((Object)s2, (Object)1.0f);
                        WebStringCustomizationItem.this.unscaledWidth = WebStringCustomizationItem.this.font.func_78256_a(s2);
                        WebStringCustomizationItem.this.unscaledHeight = 10;
                        e.printStackTrace();
                    }
                }
                else {
                    WebStringCustomizationItem.this.lines.clear();
                    String s3 = "";
                    if (CustomizationItemBase.isEditorActive()) {
                        s3 = Locals.localize("customization.items.webstring.unabletoload", new String[0]);
                    }
                    WebStringCustomizationItem.this.lines.put((Object)s3, (Object)1.0f);
                    WebStringCustomizationItem.this.unscaledWidth = WebStringCustomizationItem.this.font.func_78256_a(s3);
                    WebStringCustomizationItem.this.unscaledHeight = 10;
                    System.out.println("########################## ERROR ##########################");
                    System.out.println("[FM] Cannot load text content from " + WebStringCustomizationItem.this.value + "! Invalid URL!");
                    System.out.println("###########################################################");
                    WebStringCustomizationItem.this.value = old;
                }
                WebStringCustomizationItem.this.updating = false;
            }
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
    
    private boolean isValidUrl() {
        if (this.value == null || (!this.value.startsWith("http://") && !this.value.startsWith("https://"))) {
            return false;
        }
        try {
            final URL url = new URL(this.value);
            final HttpURLConnection c = (HttpURLConnection)url.openConnection();
            c.setRequestMethod("HEAD");
            final int r = c.getResponseCode();
            if (r == 200) {
                return true;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
            System.out.println("Trying alternative method to check for existing url..");
            try {
                final URL url2 = new URL(this.value);
                final HttpURLConnection c2 = (HttpURLConnection)url2.openConnection();
                final int r2 = c2.getResponseCode();
                if (r2 == 200) {
                    return true;
                }
                return false;
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }
}
