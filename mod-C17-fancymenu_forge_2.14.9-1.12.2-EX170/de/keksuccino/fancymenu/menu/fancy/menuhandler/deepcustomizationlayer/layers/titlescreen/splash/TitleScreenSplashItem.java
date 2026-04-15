// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.splash;

import net.minecraft.client.resources.IResource;
import java.util.List;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.util.Date;
import java.util.Calendar;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.common.collect.Lists;
import de.keksuccino.konkrete.file.FileUtils;
import java.io.File;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.FontRenderer;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import java.util.Random;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;

public class TitleScreenSplashItem extends DeepCustomizationItem
{
    private static final Random RANDOM;
    private static final ResourceLocation SPLASH_TEXTS;
    public static String cachedSplashText;
    public String splashTextFilePath;
    public int splashRotation;
    public Color splashColor;
    public String splashColorHEX;
    protected int lastSplashPosX;
    protected int lastSplashPosY;
    
    public TitleScreenSplashItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(parentElement, item);
        this.splashRotation = -20;
        this.splashColor = new Color(255, 255, 0);
        this.splashColorHEX = "#ffff00";
        this.lastSplashPosX = 0;
        this.lastSplashPosY = 0;
        this.splashTextFilePath = item.getEntryValue("splash_file_path");
        final String splashRot = item.getEntryValue("splash_rotation");
        if (splashRot != null && MathUtils.isInteger(splashRot)) {
            this.splashRotation = Integer.parseInt(splashRot);
        }
        final String splashCol = item.getEntryValue("splash_color");
        if (splashCol != null) {
            final Color c = RenderUtils.getColorFromHexString(splashCol);
            if (c != null) {
                this.splashColor = c;
                this.splashColorHEX = splashCol;
            }
        }
    }
    
    @Override
    public int getPosX(final GuiScreen menu) {
        return this.lastSplashPosX - this.getWidth() / 2;
    }
    
    @Override
    public int getPosY(final GuiScreen menu) {
        return this.lastSplashPosY - this.getHeight() / 2;
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        this.setWidth(60);
        this.setHeight(30);
        if (!this.hidden) {
            GlStateManager.func_179147_l();
            this.renderSplash(Minecraft.func_71410_x().field_71466_p, menu);
        }
    }
    
    protected void renderSplash(final FontRenderer font, final GuiScreen s) {
        float finalPosX = (float)(s.field_146294_l / 2 + 90);
        float finalPosY = 70.0f;
        int originX = 0;
        int originY = 0;
        if (this.orientation.equalsIgnoreCase("original")) {
            originX = (int)finalPosX;
            originY = (int)finalPosY;
        }
        else if (!this.orientation.equalsIgnoreCase("top-left")) {
            if (this.orientation.equalsIgnoreCase("mid-left")) {
                originY = s.field_146295_m / 2;
            }
            else if (this.orientation.equalsIgnoreCase("bottom-left")) {
                originY = s.field_146295_m;
            }
            else if (this.orientation.equalsIgnoreCase("top-centered")) {
                originX = s.field_146294_l / 2;
            }
            else if (this.orientation.equalsIgnoreCase("mid-centered")) {
                originX = s.field_146294_l / 2;
                originY = s.field_146295_m / 2;
            }
            else if (this.orientation.equalsIgnoreCase("bottom-centered")) {
                originX = s.field_146294_l / 2;
                originY = s.field_146295_m;
            }
            else if (this.orientation.equalsIgnoreCase("top-right")) {
                originX = s.field_146294_l;
            }
            else if (this.orientation.equalsIgnoreCase("mid-right")) {
                originX = s.field_146294_l;
                originY = s.field_146295_m / 2;
            }
            else if (this.orientation.equalsIgnoreCase("bottom-right")) {
                originX = s.field_146294_l;
                originY = s.field_146295_m;
            }
        }
        finalPosX = (float)(originX + this.posX);
        finalPosY = (float)(originY + this.posY);
        this.lastSplashPosX = (int)finalPosX;
        this.lastSplashPosY = (int)finalPosY;
        if (TitleScreenSplashItem.cachedSplashText == null) {
            TitleScreenSplashItem.cachedSplashText = this.getRandomSplashText();
        }
        if (TitleScreenSplashItem.cachedSplashText == null) {
            TitleScreenSplashItem.cachedSplashText = "§c< ERROR! UNABLE TO GET SPLASH TEXT! >";
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(finalPosX, finalPosY, 0.0f);
        GlStateManager.func_179114_b((float)this.splashRotation, 0.0f, 0.0f, 1.0f);
        float f = 1.8f - MathHelper.func_76135_e(MathHelper.func_76126_a(System.currentTimeMillis() % 1000L / 1000.0f * 6.2831855f) * 0.1f);
        f = f * 100.0f / (font.func_78256_a(TitleScreenSplashItem.cachedSplashText) + 32);
        GlStateManager.func_179152_a(f, f, f);
        this.func_73732_a(font, TitleScreenSplashItem.cachedSplashText, 0, -8, this.splashColor.getRGB());
        GlStateManager.func_179121_F();
    }
    
    public String getRandomSplashText() {
        if (this.splashTextFilePath != null && !this.splashTextFilePath.replace(" ", "").equals("")) {
            final File f = new File(this.splashTextFilePath);
            if (f.exists() && f.isFile() && f.getPath().toLowerCase().endsWith(".txt")) {
                final List<String> l = FileUtils.getFileLines(f);
                if (l != null && !l.isEmpty()) {
                    final int random = MathUtils.getRandomNumberInRange(0, l.size() - 1);
                    return l.get(random);
                }
            }
        }
        String sp = "missingno";
        IResource iresource = null;
        try {
            final List<String> list = Lists.newArrayList();
            iresource = Minecraft.func_71410_x().func_110442_L().func_110536_a(TitleScreenSplashItem.SPLASH_TEXTS);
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
                    sp = list.get(TitleScreenSplashItem.RANDOM.nextInt(list.size()));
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
    }
}
