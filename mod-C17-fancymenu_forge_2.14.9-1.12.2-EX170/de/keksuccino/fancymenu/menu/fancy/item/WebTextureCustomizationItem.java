// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import net.minecraft.client.renderer.texture.DynamicTexture;
import de.keksuccino.konkrete.resources.SelfcleaningDynamicTexture;
import java.util.HashMap;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.properties.PropertiesSection;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class WebTextureCustomizationItem extends CustomizationItemBase
{
    public static Map<String, WebTexture> cachedWebImages;
    public volatile ResourceLocation texture;
    public volatile WebTexture webTexture;
    public String rawURL;
    public volatile boolean ready;
    public static volatile Map<String, WebTexture> textureCache;
    
    public WebTextureCustomizationItem(final PropertiesSection item) {
        super(item);
        this.rawURL = "";
        this.ready = false;
        if (this.action != null && this.action.equalsIgnoreCase("addwebtexture")) {
            this.value = item.getEntryValue("url");
            if (this.value != null) {
                this.rawURL = this.value;
                this.value = StringUtils.convertFormatCodes(PlaceholderParser.replacePlaceholders(this.value), "§", "&");
                if (this.getWidth() <= 0 && this.getHeight() <= 0) {
                    this.setWidth(100);
                }
                if (WebTextureCustomizationItem.cachedWebImages.containsKey(this.actionId)) {
                    this.webTexture = WebTextureCustomizationItem.cachedWebImages.get(this.actionId);
                    if (this.webTexture.getLocation() != null && this.webTexture.textureURL.equals(this.value)) {
                        this.calculateAspectRatio();
                        this.ready = true;
                    }
                    else {
                        this.webTexture = null;
                        this.texture = null;
                    }
                }
                if (this.webTexture == null) {
                    new Thread(() -> {
                        try {
                            if (isValidUrl(this.value)) {
                                this.webTexture = getWebTexture(this.value);
                                WebTextureCustomizationItem.cachedWebImages.put(this.actionId, this.webTexture);
                                this.calculateAspectRatio();
                            }
                            this.ready = true;
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                    }).start();
                }
            }
        }
    }
    
    protected void calculateAspectRatio() {
        if (this.webTexture == null) {
            if (this.getWidth() <= 0) {
                this.setWidth(100);
            }
            if (this.getHeight() <= 0) {
                this.setHeight(100);
            }
            this.ready = true;
            return;
        }
        final int w = this.webTexture.width;
        final int h = this.webTexture.height;
        final double ratio = w / (double)h;
        if (this.getWidth() < 0 && this.getHeight() >= 0) {
            this.setWidth((int)(this.getHeight() * ratio));
        }
        if (this.getHeight() < 0 && this.getWidth() >= 0) {
            this.setHeight((int)(this.getWidth() / ratio));
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.shouldRender() || CustomizationItemBase.isEditorActive()) {
            final int x = this.getPosX(menu);
            final int y = this.getPosY(menu);
            if (this.webTexture != null) {
                this.texture = this.webTexture.getLocation();
            }
            if (this.isTextureReady()) {
                RenderUtils.bindTexture(this.texture);
                GlStateManager.func_179147_l();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
                func_146110_a(x, y, 0.0f, 0.0f, this.getWidth(), this.getHeight(), (float)this.getWidth(), (float)this.getHeight());
                GlStateManager.func_179084_k();
            }
            else if (isEditorActive()) {
                func_73734_a(this.getPosX(menu), this.getPosY(menu), this.getPosX(menu) + this.getWidth(), this.getPosY(menu) + this.getHeight(), Color.MAGENTA.getRGB());
                if (this.ready) {
                    this.func_73732_a(Minecraft.func_71410_x().field_71466_p, "§lMISSING", this.getPosX(menu) + this.getWidth() / 2, this.getPosY(menu) + this.getHeight() / 2 - Minecraft.func_71410_x().field_71466_p.field_78288_b / 2, -1);
                }
            }
            if (!this.ready && CustomizationItemBase.isEditorActive()) {
                this.func_73732_a(Minecraft.func_71410_x().field_71466_p, "§lLOADING TEXTURE..", this.getPosX(menu) + this.getWidth() / 2, this.getPosY(menu) + this.getHeight() / 2 - Minecraft.func_71410_x().field_71466_p.field_78288_b / 2, -1);
            }
        }
    }
    
    public boolean isTextureReady() {
        return this.texture != null && this.ready;
    }
    
    @Override
    public boolean shouldRender() {
        return this.getWidth() >= 0 && this.getHeight() >= 0 && super.shouldRender();
    }
    
    public static boolean isValidUrl(final String url) {
        if (url != null) {
            if (!url.startsWith("http://")) {
                if (!url.startsWith("https://")) {
                    return false;
                }
            }
            try {
                final URL u = new URL(url);
                final HttpURLConnection c = (HttpURLConnection)u.openConnection();
                c.addRequestProperty("User-Agent", "Mozilla/4.0");
                c.setRequestMethod("HEAD");
                final int r = c.getResponseCode();
                if (r == 200) {
                    return true;
                }
            }
            catch (final Exception e1) {
                try {
                    final URL u2 = new URL(url);
                    final HttpURLConnection c2 = (HttpURLConnection)u2.openConnection();
                    c2.addRequestProperty("User-Agent", "Mozilla/4.0");
                    final int r2 = c2.getResponseCode();
                    if (r2 == 200) {
                        return true;
                    }
                    return false;
                }
                catch (final Exception ex) {}
            }
            return false;
        }
        return false;
    }
    
    public static WebTexture getWebTexture(final String url) {
        WebTexture wt = null;
        try {
            if (!WebTextureCustomizationItem.textureCache.containsKey(url)) {
                final URL u = new URL(url);
                final HttpURLConnection httpcon = (HttpURLConnection)u.openConnection();
                httpcon.addRequestProperty("User-Agent", "Mozilla/4.0");
                final InputStream s = httpcon.getInputStream();
                if (s != null) {
                    final BufferedImage i = ImageIO.read(s);
                    wt = new WebTexture(i, url);
                    WebTextureCustomizationItem.textureCache.put(url, wt);
                    s.close();
                }
            }
            else {
                wt = WebTextureCustomizationItem.textureCache.get(url);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return wt;
    }
    
    static {
        WebTextureCustomizationItem.cachedWebImages = new HashMap<String, WebTexture>();
        WebTextureCustomizationItem.textureCache = new HashMap<String, WebTexture>();
    }
    
    public static class WebTexture
    {
        public int width;
        public int height;
        public ResourceLocation location;
        public BufferedImage image;
        public String textureURL;
        
        public WebTexture(final BufferedImage image, final String url) {
            this.location = null;
            this.image = image;
            if (image != null) {
                this.width = image.getWidth();
                this.height = image.getHeight();
            }
            this.textureURL = url;
        }
        
        public ResourceLocation getLocation() {
            try {
                if (this.location == null && this.image != null) {
                    this.location = Minecraft.func_71410_x().func_110434_K().func_110578_a("webtexture", (DynamicTexture)new SelfcleaningDynamicTexture(this.image));
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            this.image = null;
            return this.location;
        }
    }
}
