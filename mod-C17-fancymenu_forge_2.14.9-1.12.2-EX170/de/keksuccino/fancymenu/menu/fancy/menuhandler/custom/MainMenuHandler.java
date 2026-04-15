// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.custom;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.util.glu.Project;
import net.minecraft.client.renderer.Tessellator;
import java.util.ArrayList;
import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.ForgeVersion;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import net.minecraft.client.gui.GuiWinGame;
import com.google.common.util.concurrent.Runnables;
import net.minecraft.client.gui.Gui;
import java.awt.Color;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.fancymenu.FancyMenu;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayer;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.splash.TitleScreenSplashElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayerRegistry;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.button.ButtonCachedEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraft.client.gui.GuiMainMenu;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.splash.TitleScreenSplashItem;
import java.util.Random;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;

public class MainMenuHandler extends MenuHandlerBase
{
    private static final ResourceLocation[] PANORAMA_RESOURCES;
    private DynamicTexture viewport;
    private ResourceLocation background;
    private float panoramaTimer;
    private static final ResourceLocation MINECRAFT_TITLE_TEXTURES;
    private static final ResourceLocation MINECRAFT_TITLE_EDITION;
    private static final Random RANDOM;
    protected boolean showLogo;
    protected boolean showBranding;
    protected boolean showForgeNotificationCopyright;
    protected boolean showForgeNotificationTop;
    protected boolean showRealmsNotification;
    protected TitleScreenSplashItem splashItem;
    
    public MainMenuHandler() {
        super(GuiMainMenu.class.getName());
        this.viewport = new DynamicTexture(256, 256);
        this.showLogo = true;
        this.showBranding = true;
        this.showForgeNotificationCopyright = true;
        this.showForgeNotificationTop = true;
        this.showRealmsNotification = true;
        this.splashItem = null;
    }
    
    @Override
    public void onMenuReloaded(final MenuReloadedEvent e) {
        super.onMenuReloaded(e);
        TitleScreenSplashItem.cachedSplashText = null;
    }
    
    @Override
    public void onButtonsCached(final ButtonCachedEvent e) {
        if (this.shouldCustomize(e.getGui()) && MenuCustomization.isMenuCustomizable(e.getGui())) {
            this.background = Minecraft.func_71410_x().func_110434_K().func_110578_a("background", this.viewport);
            this.setWidthCopyrightRest(Integer.MAX_VALUE);
            this.showLogo = true;
            this.showBranding = true;
            this.showForgeNotificationCopyright = true;
            this.showForgeNotificationTop = true;
            this.showRealmsNotification = true;
            final DeepCustomizationLayer layer = DeepCustomizationLayerRegistry.getLayerByMenuIdentifier(this.getMenuIdentifier());
            if (layer != null) {
                final TitleScreenSplashElement element = (TitleScreenSplashElement)layer.getElementByIdentifier("title_screen_splash");
                if (element != null) {
                    this.splashItem = (TitleScreenSplashItem)element.constructDefaultItemInstance();
                }
            }
        }
        super.onButtonsCached(e);
    }
    
    @Override
    protected void applyLayout(final PropertiesSection sec, final String renderOrder, final ButtonCachedEvent e) {
        super.applyLayout(sec, renderOrder, e);
        final DeepCustomizationLayer layer = DeepCustomizationLayerRegistry.getLayerByMenuIdentifier(this.getMenuIdentifier());
        if (layer != null) {
            final String action = sec.getEntryValue("action");
            if (action != null && action.startsWith("deep_customization_element:")) {
                final String elementId = action.split("[:]", 2)[1];
                final DeepCustomizationElement element = layer.getElementByIdentifier(elementId);
                if (element != null) {
                    final DeepCustomizationItem i = element.constructCustomizedItemInstance(sec);
                    if (i != null) {
                        if (elementId.equals("title_screen_branding") && this.showBranding) {
                            this.showBranding = !i.hidden;
                        }
                        if (elementId.equals("title_screen_logo") && this.showLogo) {
                            this.showLogo = !i.hidden;
                        }
                        if (elementId.equals("title_screen_splash") && (this.splashItem == null || !this.splashItem.hidden)) {
                            this.splashItem = (TitleScreenSplashItem)i;
                        }
                        if (elementId.equals("title_screen_realms_notification") && this.showRealmsNotification) {
                            this.showRealmsNotification = !i.hidden;
                        }
                        if (elementId.equals("title_screen_forge_copyright") && this.showForgeNotificationCopyright) {
                            this.showForgeNotificationCopyright = !i.hidden;
                        }
                        if (elementId.equals("title_screen_forge_top") && this.showForgeNotificationTop) {
                            this.showForgeNotificationTop = !i.hidden;
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onRender(final GuiScreenEvent.DrawScreenEvent.Pre e) {
        if (this.shouldCustomize(e.getGui()) && MenuCustomization.isMenuCustomizable(e.getGui())) {
            e.setCanceled(true);
            e.getGui().func_146276_q_();
        }
    }
    
    @Override
    public void drawToBackground(final GuiScreenEvent.BackgroundDrawnEvent e) {
        if (this.shouldCustomize(e.getGui())) {
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            final int width = e.getGui().field_146294_l;
            final int height = e.getGui().field_146295_m;
            final int j = width / 2 - 137;
            final float minecraftLogoSpelling = MainMenuHandler.RANDOM.nextFloat();
            final int mouseX = MouseInput.getMouseX();
            final int mouseY = MouseInput.getMouseY();
            if (!this.canRenderBackground()) {
                this.panoramaTimer += Minecraft.func_71410_x().func_184121_ak();
                this.renderSkybox(mouseX, mouseY, Minecraft.func_71410_x().func_184121_ak(), e.getGui());
            }
            super.drawToBackground(e);
            if (this.showLogo) {
                GlStateManager.func_179147_l();
                Minecraft.func_71410_x().func_110434_K().func_110577_a(MainMenuHandler.MINECRAFT_TITLE_TEXTURES);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                if (minecraftLogoSpelling < 1.0E-4) {
                    e.getGui().func_73729_b(j + 0, 30, 0, 0, 99, 44);
                    e.getGui().func_73729_b(j + 99, 30, 129, 0, 27, 44);
                    e.getGui().func_73729_b(j + 99 + 26, 30, 126, 0, 3, 44);
                    e.getGui().func_73729_b(j + 99 + 26 + 3, 30, 99, 0, 26, 44);
                    e.getGui().func_73729_b(j + 155, 30, 0, 45, 155, 44);
                }
                else {
                    e.getGui().func_73729_b(j + 0, 30, 0, 0, 155, 44);
                    e.getGui().func_73729_b(j + 155, 30, 0, 45, 155, 44);
                }
                final String version = "1.12.2";
                if (version.equals("1.12.2")) {
                    Minecraft.func_71410_x().func_110434_K().func_110577_a(MainMenuHandler.MINECRAFT_TITLE_EDITION);
                    GuiScreen.func_146110_a(j + 88, 67, 0.0f, 0.0f, 98, 14, 128.0f, 16.0f);
                }
                GlStateManager.func_179084_k();
            }
            if (this.showBranding) {
                final List<String> brandings = Lists.reverse(FMLCommonHandler.instance().getBrandings(true));
                for (int brdline = 0; brdline < brandings.size(); ++brdline) {
                    final String brd = brandings.get(brdline);
                    if (!Strings.isNullOrEmpty(brd)) {
                        e.getGui().func_73731_b(Minecraft.func_71410_x().field_71466_p, brd, 2, e.getGui().field_146295_m - (10 + brdline * (Minecraft.func_71410_x().field_71466_p.field_78288_b + 1)), 16777215);
                    }
                }
            }
            this.renderForgeNotifications((GuiMainMenu)e.getGui(), font, e.getGui().field_146294_l, e.getGui().field_146295_m);
            final String c = "Copyright Mojang AB. Do not distribute!";
            final String cPos = (String)FancyMenu.config.getOrDefault("copyrightposition", (Object)"bottom-right");
            int cX = 0;
            int cY = 0;
            final int cW = Minecraft.func_71410_x().field_71466_p.func_78256_a(c);
            final int cH = 10;
            if (cPos.equalsIgnoreCase("top-left")) {
                cX = 2;
                cY = 2;
            }
            else if (cPos.equalsIgnoreCase("top-centered")) {
                cX = width / 2 - cW / 2;
                cY = 2;
            }
            else if (cPos.equalsIgnoreCase("top-right")) {
                cX = width - cW - 2;
                cY = 2;
            }
            else if (cPos.equalsIgnoreCase("bottom-left")) {
                cX = 2;
                cY = height - cH - 2;
            }
            else if (cPos.equalsIgnoreCase("bottom-centered")) {
                cX = width / 2 - cW / 2;
                cY = height - cH - 2;
            }
            else {
                cX = width - cW - 2;
                cY = height - cH - 2;
            }
            Color copyrightcolor = RenderUtils.getColorFromHexString((String)FancyMenu.config.getOrDefault("copyrightcolor", (Object)"#ffffff"));
            if (copyrightcolor == null) {
                copyrightcolor = new Color(255, 255, 255);
            }
            e.getGui().func_73731_b(font, c, cX, cY, copyrightcolor.getRGB() | 0xFF000000);
            if (mouseX >= cX && mouseX <= cX + cW && mouseY >= cY && mouseY <= cY + cH) {
                Gui.func_73734_a(cX, cY + cH - 1, cX + cW, cY + cH, -1);
                if (MouseInput.isLeftMouseDown()) {
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiWinGame(false, Runnables.doNothing()));
                }
            }
            if (!PopupHandler.isPopupActive()) {
                this.renderButtonsAndLabels(e, mouseX, mouseY);
            }
            if (this.showRealmsNotification) {
                this.drawRealmsNotification(e.getGui());
            }
            this.renderSplash(e.getGui());
        }
    }
    
    public void renderForgeNotifications(final GuiMainMenu gui, final FontRenderer font, final int width, final int height) {
        final ForgeVersion.Status status = ForgeVersion.getStatus();
        if ((status == ForgeVersion.Status.BETA || status == ForgeVersion.Status.BETA_OUTDATED) && this.showForgeNotificationTop) {
            String line = I18n.func_135052_a("forge.update.beta.1", new Object[] { TextFormatting.RED, TextFormatting.RESET });
            gui.func_73731_b(font, line, (width - font.func_78256_a(line)) / 2, 4 + 0 * (font.field_78288_b + 1), -1);
            line = I18n.func_135052_a("forge.update.beta.2", new Object[0]);
            gui.func_73731_b(font, line, (width - font.func_78256_a(line)) / 2, 4 + 1 * (font.field_78288_b + 1), -1);
        }
        String line = null;
        switch (status) {
            case OUTDATED:
            case BETA_OUTDATED: {
                line = I18n.func_135052_a("forge.update.newversion", new Object[] { ForgeVersion.getTarget() });
                break;
            }
        }
        if (line != null && this.showForgeNotificationCopyright) {
            gui.func_73731_b(font, line, width - font.func_78256_a(line) - 2, height - 2 * (font.field_78288_b + 1), -1);
        }
    }
    
    protected void renderSplash(final GuiScreen s) {
        try {
            if (this.splashItem != null) {
                this.splashItem.render(s);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private void renderButtonsAndLabels(final GuiScreenEvent.BackgroundDrawnEvent e, final int mouseX, final int mouseY) {
        final List<GuiButton> buttons = this.getButtonList(e.getGui());
        final List<GuiLabel> labels = this.getLabelList(e.getGui());
        final float partial = Minecraft.func_71410_x().func_184121_ak();
        if (buttons != null) {
            for (int i = 0; i < buttons.size(); ++i) {
                buttons.get(i).func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, partial);
            }
        }
        if (labels != null) {
            for (int j = 0; j < labels.size(); ++j) {
                System.out.println(labels.get(j).toString());
                labels.get(j).func_146159_a(Minecraft.func_71410_x(), mouseX, mouseY);
            }
        }
    }
    
    private void drawRealmsNotification(final GuiScreen gui) {
        if (Minecraft.func_71410_x().field_71474_y.func_74308_b(GameSettings.Options.REALMS_NOTIFICATIONS)) {
            final Field f = ObfuscationReflectionHelper.findField((Class)GuiMainMenu.class, "field_183503_M");
            GuiScreen realms = null;
            try {
                realms = (GuiScreen)f.get(gui);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            if (realms != null) {
                realms.func_73863_a(MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
            }
        }
    }
    
    private List<GuiButton> getButtonList(final GuiScreen gui) {
        final Field f = ObfuscationReflectionHelper.findField((Class)GuiScreen.class, "field_146292_n");
        List<GuiButton> buttons = new ArrayList<GuiButton>();
        try {
            buttons = (List)f.get(gui);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return buttons;
    }
    
    private List<GuiLabel> getLabelList(final GuiScreen gui) {
        final Field f = ObfuscationReflectionHelper.findField((Class)GuiScreen.class, "field_146293_o");
        List<GuiLabel> labels = new ArrayList<GuiLabel>();
        try {
            labels = (List)f.get(gui);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return labels;
    }
    
    private void setWidthCopyrightRest(final int i) {
        try {
            if (Minecraft.func_71410_x().field_71462_r instanceof GuiMainMenu) {
                final Field f = ObfuscationReflectionHelper.findField((Class)GuiMainMenu.class, "field_193979_N");
                f.set(Minecraft.func_71410_x().field_71462_r, i);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private void drawPanorama(final int mouseX, final int mouseY, final float partialTicks) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        Project.gluPerspective(120.0f, 1.0f, 0.05f, 10.0f);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179094_E();
        GlStateManager.func_179096_D();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179129_p();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        for (int j = 0; j < 64; ++j) {
            GlStateManager.func_179094_E();
            final float f = (j % 8 / 8.0f - 0.5f) / 64.0f;
            final float f2 = (j / 8 / 8.0f - 0.5f) / 64.0f;
            GlStateManager.func_179109_b(f, f2, 0.0f);
            GlStateManager.func_179114_b(MathHelper.func_76126_a(this.panoramaTimer / 400.0f) * 25.0f + 20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-this.panoramaTimer * 0.1f, 0.0f, 1.0f, 0.0f);
            for (int k = 0; k < 6; ++k) {
                GlStateManager.func_179094_E();
                if (k == 1) {
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (k == 2) {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                if (k == 3) {
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (k == 4) {
                    GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                }
                if (k == 5) {
                    GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                }
                Minecraft.func_71410_x().func_110434_K().func_110577_a(MainMenuHandler.PANORAMA_RESOURCES[k]);
                bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                final int l = 255 / (j + 1);
                bufferbuilder.func_181662_b(-1.0, -1.0, 1.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                bufferbuilder.func_181662_b(1.0, -1.0, 1.0).func_187315_a(1.0, 0.0).func_181669_b(255, 255, 255, l).func_181675_d();
                bufferbuilder.func_181662_b(1.0, 1.0, 1.0).func_187315_a(1.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                bufferbuilder.func_181662_b(-1.0, 1.0, 1.0).func_187315_a(0.0, 1.0).func_181669_b(255, 255, 255, l).func_181675_d();
                tessellator.func_78381_a();
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179135_a(true, true, true, false);
        }
        bufferbuilder.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179121_F();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179089_o();
        GlStateManager.func_179126_j();
    }
    
    private void rotateAndBlurSkybox(final GuiScreen gui) {
        if (Minecraft.func_71410_x().func_110434_K() != null && this.background != null) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(this.background);
            GlStateManager.func_187421_b(3553, 10241, 9729);
            GlStateManager.func_187421_b(3553, 10240, 9729);
            GlStateManager.func_187443_a(3553, 0, 0, 0, 0, 0, 256, 256);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_179135_a(true, true, true, false);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder bufferbuilder = tessellator.func_178180_c();
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            GlStateManager.func_179118_c();
            final float zLevel = getZlevel((Gui)gui);
            for (int j = 0; j < 3; ++j) {
                final float f = 1.0f / (j + 1);
                final int k = gui.field_146294_l;
                final int l = gui.field_146295_m;
                final float f2 = (j - 1) / 256.0f;
                bufferbuilder.func_181662_b((double)k, (double)l, (double)zLevel).func_187315_a((double)(0.0f + f2), 1.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
                bufferbuilder.func_181662_b((double)k, 0.0, (double)zLevel).func_187315_a((double)(1.0f + f2), 1.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
                bufferbuilder.func_181662_b(0.0, 0.0, (double)zLevel).func_187315_a((double)(1.0f + f2), 0.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
                bufferbuilder.func_181662_b(0.0, (double)l, (double)zLevel).func_187315_a((double)(0.0f + f2), 0.0).func_181666_a(1.0f, 1.0f, 1.0f, f).func_181675_d();
            }
            tessellator.func_78381_a();
            GlStateManager.func_179141_d();
            GlStateManager.func_179135_a(true, true, true, true);
        }
    }
    
    private void renderSkybox(final int mouseX, final int mouseY, final float partialTicks, final GuiScreen gui) {
        Minecraft.func_71410_x().func_147110_a().func_147609_e();
        GlStateManager.func_179083_b(0, 0, 256, 256);
        this.drawPanorama(mouseX, mouseY, partialTicks);
        this.rotateAndBlurSkybox(gui);
        this.rotateAndBlurSkybox(gui);
        this.rotateAndBlurSkybox(gui);
        this.rotateAndBlurSkybox(gui);
        this.rotateAndBlurSkybox(gui);
        this.rotateAndBlurSkybox(gui);
        this.rotateAndBlurSkybox(gui);
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        GlStateManager.func_179083_b(0, 0, Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
        final float f = 120.0f / ((gui.field_146294_l > gui.field_146295_m) ? gui.field_146294_l : gui.field_146295_m);
        final float f2 = gui.field_146295_m * f / 256.0f;
        final float f3 = gui.field_146294_l * f / 256.0f;
        final int i = gui.field_146294_l;
        final int j = gui.field_146295_m;
        final float zLevel = getZlevel((Gui)gui);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferbuilder.func_181662_b(0.0, (double)j, (double)zLevel).func_187315_a((double)(0.5f - f2), (double)(0.5f + f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b((double)i, (double)j, (double)zLevel).func_187315_a((double)(0.5f - f2), (double)(0.5f - f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b((double)i, 0.0, (double)zLevel).func_187315_a((double)(0.5f + f2), (double)(0.5f - f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        bufferbuilder.func_181662_b(0.0, 0.0, (double)zLevel).func_187315_a((double)(0.5f + f2), (double)(0.5f + f3)).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        tessellator.func_78381_a();
    }
    
    private static float getZlevel(final Gui gui) {
        final Field f = ObfuscationReflectionHelper.findField((Class)Gui.class, "field_73735_i");
        try {
            return f.getFloat(gui);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return -1.0f;
        }
    }
    
    static {
        PANORAMA_RESOURCES = new ResourceLocation[] { new ResourceLocation("textures/gui/title/background/panorama_0.png"), new ResourceLocation("textures/gui/title/background/panorama_1.png"), new ResourceLocation("textures/gui/title/background/panorama_2.png"), new ResourceLocation("textures/gui/title/background/panorama_3.png"), new ResourceLocation("textures/gui/title/background/panorama_4.png"), new ResourceLocation("textures/gui/title/background/panorama_5.png") };
        MINECRAFT_TITLE_TEXTURES = new ResourceLocation("textures/gui/title/minecraft.png");
        MINECRAFT_TITLE_EDITION = new ResourceLocation("textures/gui/title/edition.png");
        RANDOM = new Random();
    }
}
