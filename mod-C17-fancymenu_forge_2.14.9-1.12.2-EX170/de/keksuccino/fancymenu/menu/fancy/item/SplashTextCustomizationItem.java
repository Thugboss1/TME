// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import java.util.HashMap;
import net.minecraft.client.resources.IResource;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.util.Date;
import java.util.Calendar;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.common.collect.Lists;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.file.FileUtils;
import net.minecraft.client.gui.FontRenderer;
import java.io.IOException;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.konkrete.properties.PropertiesSection;
import net.minecraft.client.gui.GuiScreen;
import java.io.File;
import java.awt.Color;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import java.util.Random;

public class SplashTextCustomizationItem extends CustomizationItemBase
{
    private static final Random RANDOM;
    private static final ResourceLocation SPLASH_TEXTS;
    protected static Map<String, String> splashCache;
    protected static boolean init;
    public float scale;
    public boolean shadow;
    public boolean bounce;
    public float rotation;
    public Color basecolor;
    public String basecolorString;
    public boolean refreshOnMenuReload;
    public File splashfile;
    public String text;
    public boolean vanillaLike;
    protected float basescale;
    protected static boolean isNewMenu;
    protected boolean isNewMenuThis;
    protected static GuiScreen lastScreen;
    protected static Map<String, String> vanillaLikeCache;
    
    public SplashTextCustomizationItem(final PropertiesSection item) {
        super(item);
        this.scale = 1.0f;
        this.shadow = true;
        this.bounce = true;
        this.rotation = 20.0f;
        this.basecolor = new Color(255, 255, 0);
        this.basecolorString = "#ffff00";
        this.refreshOnMenuReload = false;
        this.text = null;
        this.vanillaLike = false;
        this.basescale = 1.8f;
        this.isNewMenuThis = false;
        if (!SplashTextCustomizationItem.init) {
            MinecraftForge.EVENT_BUS.register((Object)SplashTextCustomizationItem.class);
            SplashTextCustomizationItem.init = true;
        }
        if (this.action != null && this.action.equalsIgnoreCase("addsplash")) {
            final String vanillaLikeString = item.getEntryValue("vanilla-like");
            if (vanillaLikeString != null && vanillaLikeString.equals("true")) {
                this.vanillaLike = true;
            }
            String filepath = CustomizationItemBase.fixBackslashPath(item.getEntryValue("splashfilepath"));
            if (filepath != null) {
                this.splashfile = new File(filepath);
                if (!this.splashfile.exists() || !this.splashfile.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    filepath = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + filepath;
                    this.splashfile = new File(filepath);
                }
                if (!this.splashfile.exists() || !this.splashfile.getPath().toLowerCase().endsWith(".txt")) {
                    this.splashfile = null;
                }
            }
            if (!this.vanillaLike) {
                this.text = item.getEntryValue("text");
            }
            else if (SplashTextCustomizationItem.vanillaLikeCache.containsKey(this.actionId)) {
                this.text = SplashTextCustomizationItem.vanillaLikeCache.get(this.actionId);
            }
            final String ro = item.getEntryValue("rotation");
            if (ro != null && MathUtils.isFloat(ro)) {
                this.rotation = Float.parseFloat(ro);
            }
            final String re = item.getEntryValue("refresh");
            if (re != null && re.equalsIgnoreCase("true")) {
                this.refreshOnMenuReload = true;
            }
            final String co = item.getEntryValue("basecolor");
            if (co != null) {
                final Color c = RenderUtils.getColorFromHexString(co);
                if (c != null) {
                    this.basecolor = c;
                    this.basecolorString = co;
                }
            }
            final String sh = item.getEntryValue("shadow");
            if (sh != null && sh.equalsIgnoreCase("false")) {
                this.shadow = false;
            }
            final String sc = item.getEntryValue("scale");
            if (sc != null && MathUtils.isFloat(sc)) {
                this.scale = Float.parseFloat(sc);
            }
            final String b = item.getEntryValue("bouncing");
            if (b != null && b.equalsIgnoreCase("false")) {
                this.bounce = false;
            }
            this.value = "splash text";
            this.setWidth((int)(30.0f * this.basescale * this.scale));
            this.setHeight((int)(10.0f * this.basescale * this.scale));
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.isNewMenuThis) {
            SplashTextCustomizationItem.isNewMenu = false;
        }
        this.isNewMenuThis = SplashTextCustomizationItem.isNewMenu;
        this.setWidth((int)(30.0f * this.basescale * this.scale));
        this.setHeight((int)(10.0f * this.basescale * this.scale));
        if (this.shouldRender()) {
            this.renderSplash(Minecraft.func_71410_x().field_71466_p, menu);
        }
    }
    
    protected void renderSplash(final FontRenderer font, final GuiScreen s) {
        String splash = null;
        if (this.vanillaLike && this.text == null) {
            this.text = getVanillaSplash();
            SplashTextCustomizationItem.vanillaLikeCache.put(this.actionId, this.text);
        }
        if (this.splashfile != null && this.text == null) {
            if (SplashTextCustomizationItem.isNewMenu && this.refreshOnMenuReload) {
                SplashTextCustomizationItem.splashCache.remove(this.getActionId());
            }
            if (!SplashTextCustomizationItem.splashCache.containsKey(this.getActionId())) {
                final List<String> l = FileUtils.getFileLines(this.splashfile);
                if (!l.isEmpty()) {
                    final int i = MathUtils.getRandomNumberInRange(0, l.size() - 1);
                    SplashTextCustomizationItem.splashCache.put(this.getActionId(), l.get(i));
                }
            }
            if (SplashTextCustomizationItem.splashCache.containsKey(this.getActionId())) {
                splash = SplashTextCustomizationItem.splashCache.get(this.getActionId());
            }
        }
        if (this.text != null) {
            splash = this.text;
        }
        if (splash != null) {
            if (this.value != null) {
                if (!CustomizationItemBase.isEditorActive()) {
                    splash = PlaceholderParser.replacePlaceholders(splash);
                }
                else {
                    splash = StringUtils.convertFormatCodes(splash, "&", "§");
                }
            }
            this.value = splash;
            float f = this.basescale;
            if (this.bounce) {
                f -= MathHelper.func_76135_e(MathHelper.func_76126_a(System.currentTimeMillis() % 1000L / 1000.0f * 6.2831855f) * 0.1f);
            }
            f = f * 100.0f / (font.func_78256_a(splash) + 32);
            GlStateManager.func_179147_l();
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((this.getPosX(s) + this.getWidth() / 2) / this.scale, this.getPosY(s) / this.scale, 0.0f);
            GlStateManager.func_179114_b(this.rotation, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179152_a(f, f, f);
            int alpha = this.basecolor.getAlpha();
            final int j = MathHelper.func_76123_f(this.opacity * 255.0f);
            if (j < alpha) {
                alpha = j;
            }
            final Color c = new Color(this.basecolor.getRed(), this.basecolor.getGreen(), this.basecolor.getBlue(), alpha);
            if (this.shadow) {
                font.func_175063_a(splash, (float)(-(font.func_78256_a(splash) / 2)), 0.0f, c.getRGB());
            }
            else {
                font.func_78276_b(splash, -(font.func_78256_a(splash) / 2), 0, c.getRGB());
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179121_F();
        }
    }
    
    @SubscribeEvent
    public static void onInitScreenPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null && (SplashTextCustomizationItem.lastScreen == null || !SplashTextCustomizationItem.lastScreen.getClass().getName().equals(s.getClass().getName()))) {
            SplashTextCustomizationItem.isNewMenu = true;
        }
        SplashTextCustomizationItem.lastScreen = s;
    }
    
    @SubscribeEvent
    public static void onMenuReloaded(final MenuReloadedEvent e) {
        SplashTextCustomizationItem.splashCache.clear();
    }
    
    public static String getVanillaSplash() {
        String sp = "missingno";
        IResource iresource = null;
        try {
            final List<String> list = Lists.newArrayList();
            iresource = Minecraft.func_71410_x().func_110442_L().func_110536_a(SplashTextCustomizationItem.SPLASH_TEXTS);
            final BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(iresource.func_110527_b(), StandardCharsets.UTF_8));
            String s;
            while ((s = bufferedreader.readLine()) != null) {
                s = s.trim();
                if (!s.isEmpty()) {
                    list.add(s);
                }
            }
            if (!list.isEmpty()) {
                do {
                    sp = list.get(SplashTextCustomizationItem.RANDOM.nextInt(list.size()));
                } while (sp.hashCode() == 125780783);
            }
            final Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            if (calendar.get(2) + 1 == 12 && calendar.get(5) == 24) {
                sp = "Merry X-mas!";
            }
            else if (calendar.get(2) + 1 == 1 && calendar.get(5) == 1) {
                sp = "Happy new year!";
            }
            else if (calendar.get(2) + 1 == 10 && calendar.get(5) == 31) {
                sp = "OOoooOOOoooo! Spooky!";
            }
        }
        catch (final IOException ex) {}
        finally {
            IOUtils.closeQuietly((Closeable)iresource);
        }
        return sp;
    }
    
    static {
        RANDOM = new Random();
        SPLASH_TEXTS = new ResourceLocation("texts/splashes.txt");
        SplashTextCustomizationItem.splashCache = new HashMap<String, String>();
        SplashTextCustomizationItem.init = false;
        SplashTextCustomizationItem.isNewMenu = false;
        SplashTextCustomizationItem.lastScreen = null;
        SplashTextCustomizationItem.vanillaLikeCache = new HashMap<String, String>();
    }
}
