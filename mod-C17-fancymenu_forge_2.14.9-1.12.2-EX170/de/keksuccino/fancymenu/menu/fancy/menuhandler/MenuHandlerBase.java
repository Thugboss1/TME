// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler;

import javax.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.gui.GuiScreenServerList;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.gui.ScreenChatOptions;
import net.minecraft.client.gui.GuiSnooper;
import net.minecraft.client.gui.GuiScreenOptionsSounds;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiCustomizeSkin;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.resources.I18n;
import de.keksuccino.fancymenu.events.RenderGuiListBackgroundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.GuiButtonLanguage;
import net.minecraft.client.gui.GuiButtonImage;
import de.keksuccino.fancymenu.events.RenderWidgetBackgroundEvent;
import de.keksuccino.fancymenu.events.PlayWidgetClickSoundEvent;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import net.minecraft.client.gui.Gui;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import java.util.Collection;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import java.lang.reflect.Method;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;
import de.keksuccino.fancymenu.api.item.CustomizationItemRegistry;
import de.keksuccino.fancymenu.menu.fancy.item.SplashTextCustomizationItem;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import java.nio.file.Files;
import de.keksuccino.fancymenu.menu.fancy.item.playerentity.PlayerEntityCustomizationItem;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.fancy.item.SlideshowCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.ShapeCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.AnimationCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.WebTextureCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.TextureCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.WebStringCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.StringCustomizationItem;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.api.background.MenuBackgroundTypeRegistry;
import de.keksuccino.konkrete.resources.TextureHandler;
import java.io.File;
import de.keksuccino.fancymenu.menu.panorama.PanoramaHandler;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.fancymenu.menu.fancy.item.ButtonCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.VanillaButtonCustomizationItem;
import de.keksuccino.konkrete.sound.SoundHandler;
import de.keksuccino.fancymenu.menu.button.VanillaButtonDescriptionHandler;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.fancymenu.menu.button.ButtonCachedEvent;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import de.keksuccino.fancymenu.mainwindow.MainWindowHandler;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomizationProperties;
import de.keksuccino.fancymenu.menu.button.ButtonCache;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.gameintro.GameIntroHandler;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiScreenEvent;
import de.keksuccino.fancymenu.events.RenderWidgetEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import de.keksuccino.fancymenu.events.SoftMenuReloadEvent;
import java.util.HashMap;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import de.keksuccino.fancymenu.api.background.MenuBackground;
import de.keksuccino.fancymenu.menu.slideshow.ExternalTextureSlideshowRenderer;
import de.keksuccino.fancymenu.menu.panorama.ExternalTexturePanoramaRenderer;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import java.util.Map;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import java.util.List;

public class MenuHandlerBase
{
    public List<CustomizationItemBase> frontRenderItems;
    public List<CustomizationItemBase> backgroundRenderItems;
    protected Map<String, Boolean> audio;
    protected IAnimationRenderer backgroundAnimation;
    protected IAnimationRenderer lastBackgroundAnimation;
    protected List<IAnimationRenderer> backgroundAnimations;
    protected int backgroundAnimationId;
    protected ExternalTextureResourceLocation backgroundTexture;
    protected String identifier;
    protected boolean backgroundDrawable;
    protected boolean panoramaback;
    protected int panoTick;
    protected double panoPos;
    protected boolean panoMoveBack;
    protected boolean panoStop;
    protected boolean keepBackgroundAspectRatio;
    protected ExternalTexturePanoramaRenderer panoramacube;
    protected ExternalTextureSlideshowRenderer slideshow;
    protected MenuBackground customMenuBackground;
    public float backgroundOpacity;
    protected List<ButtonData> hidden;
    protected Map<GuiButton, ButtonCustomizationContainer> vanillaButtonCustomizations;
    protected Map<GuiButton, LoadingRequirementContainer> vanillaButtonLoadingRequirementContainers;
    protected Map<ButtonData, Float> delayAppearanceVanilla;
    protected Map<ButtonData, Float> fadeInVanilla;
    protected List<String> delayAppearanceFirstTime;
    protected List<Long> delayAppearanceFirstTimeVanilla;
    protected List<ThreadCaller> delayThreads;
    protected volatile Map<GuiButton, Float> buttonAlphas;
    protected boolean preinit;
    protected Map<String, RandomLayoutContainer> randomLayoutGroups;
    protected List<PropertiesSet> normalLayouts;
    protected SharedLayoutProperties sharedLayoutProps;
    protected String closeAudio;
    protected String openAudio;
    protected Map<LoadingRequirementContainer, Boolean> cachedLayoutWideLoadingRequirements;
    protected static int oriscale;
    protected static GuiScreen scaleChangedIn;
    
    public MenuHandlerBase(@Nonnull final String identifier) {
        this.frontRenderItems = new ArrayList<CustomizationItemBase>();
        this.backgroundRenderItems = new ArrayList<CustomizationItemBase>();
        this.audio = new HashMap<String, Boolean>();
        this.backgroundAnimation = null;
        this.lastBackgroundAnimation = null;
        this.backgroundAnimations = new ArrayList<IAnimationRenderer>();
        this.backgroundAnimationId = 0;
        this.backgroundTexture = null;
        this.panoramaback = false;
        this.panoTick = 0;
        this.panoPos = 0.0;
        this.panoMoveBack = false;
        this.panoStop = false;
        this.keepBackgroundAspectRatio = false;
        this.customMenuBackground = null;
        this.backgroundOpacity = 1.0f;
        this.hidden = new ArrayList<ButtonData>();
        this.vanillaButtonCustomizations = new HashMap<GuiButton, ButtonCustomizationContainer>();
        this.vanillaButtonLoadingRequirementContainers = new HashMap<GuiButton, LoadingRequirementContainer>();
        this.delayAppearanceVanilla = new HashMap<ButtonData, Float>();
        this.fadeInVanilla = new HashMap<ButtonData, Float>();
        this.delayAppearanceFirstTime = new ArrayList<String>();
        this.delayAppearanceFirstTimeVanilla = new ArrayList<Long>();
        this.delayThreads = new ArrayList<ThreadCaller>();
        this.buttonAlphas = new HashMap<GuiButton, Float>();
        this.preinit = false;
        this.randomLayoutGroups = new HashMap<String, RandomLayoutContainer>();
        this.normalLayouts = new ArrayList<PropertiesSet>();
        this.sharedLayoutProps = new SharedLayoutProperties();
        this.cachedLayoutWideLoadingRequirements = new HashMap<LoadingRequirementContainer, Boolean>();
        this.identifier = identifier;
    }
    
    public String getMenuIdentifier() {
        return this.identifier;
    }
    
    @SubscribeEvent
    public void onSoftReload(final SoftMenuReloadEvent e) {
        if (this.shouldCustomize(e.screen)) {
            this.delayAppearanceFirstTimeVanilla.clear();
            this.delayAppearanceFirstTime.clear();
            this.delayAppearanceVanilla.clear();
            this.fadeInVanilla.clear();
            for (final RandomLayoutContainer c : this.randomLayoutGroups.values()) {
                c.lastLayoutPath = null;
            }
            if (this.lastBackgroundAnimation != null) {
                this.lastBackgroundAnimation.resetAnimation();
            }
        }
    }
    
    @SubscribeEvent
    public void onMenuReloaded(final MenuReloadedEvent e) {
        this.delayAppearanceFirstTimeVanilla.clear();
        this.delayAppearanceFirstTime.clear();
        this.delayAppearanceVanilla.clear();
        this.fadeInVanilla.clear();
        for (final RandomLayoutContainer c : this.randomLayoutGroups.values()) {
            c.lastLayoutPath = null;
        }
        if (this.lastBackgroundAnimation != null) {
            this.lastBackgroundAnimation.resetAnimation();
        }
    }
    
    @SubscribeEvent
    public void onRenderButton(final RenderWidgetEvent.Pre e) {
        if (this.buttonAlphas.containsKey(e.getWidget())) {
            e.setAlpha(this.buttonAlphas.get(e.getWidget()));
        }
    }
    
    @SubscribeEvent
    public void onInitPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        for (final ThreadCaller t : this.delayThreads) {
            t.running.set(false);
        }
        this.delayThreads.clear();
        if (MenuHandlerBase.scaleChangedIn != null && MenuHandlerBase.scaleChangedIn != e.getGui()) {
            MenuHandlerBase.scaleChangedIn = null;
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = MenuHandlerBase.oriscale;
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            e.getGui().field_146294_l = res.func_78326_a();
            e.getGui().field_146295_m = res.func_78328_b();
        }
        if (e.getGui() != Minecraft.func_71410_x().field_71462_r) {
            return;
        }
        if (!MenuCustomization.isValidScreen(e.getGui())) {
            return;
        }
        if (!this.shouldCustomize(e.getGui())) {
            return;
        }
        if (!AnimationHandler.isReady()) {
            return;
        }
        if (!GameIntroHandler.introDisplayed) {
            return;
        }
        if (LayoutEditorScreen.isActive) {
            return;
        }
        if (ButtonCache.isCaching()) {
            return;
        }
        if (!MenuCustomization.isMenuCustomizable(e.getGui())) {
            return;
        }
        this.preinit = true;
        final List<PropertiesSet> rawLayouts = MenuCustomizationProperties.getPropertiesWithIdentifier(this.getMenuIdentifier());
        final String defaultGroup = "-100397";
        this.normalLayouts.clear();
        for (final RandomLayoutContainer c : this.randomLayoutGroups.values()) {
            c.onlyFirstTime = false;
            c.clearLayouts();
        }
        this.sharedLayoutProps = new SharedLayoutProperties();
        this.cachedLayoutWideLoadingRequirements.clear();
        for (final PropertiesSet s : rawLayouts) {
            List<PropertiesSection> metas = s.getPropertiesOfType("customization-meta");
            if (metas.isEmpty()) {
                metas = s.getPropertiesOfType("type-meta");
            }
            if (metas.isEmpty()) {
                continue;
            }
            final LoadingRequirementContainer layoutWideRequirementContainer = LoadingRequirementContainer.deserializeRequirementContainer(metas.get(0));
            this.cachedLayoutWideLoadingRequirements.put(layoutWideRequirementContainer, layoutWideRequirementContainer.requirementsMet());
            if (!layoutWideRequirementContainer.requirementsMet()) {
                continue;
            }
            String biggerthanwidth = metas.get(0).getEntryValue("biggerthanwidth");
            if (biggerthanwidth != null) {
                biggerthanwidth = biggerthanwidth.replace(" ", "");
                if (MathUtils.isInteger(biggerthanwidth)) {
                    final int i = Integer.parseInt(biggerthanwidth);
                    if (MainWindowHandler.getWindowGuiWidth() < i) {
                        continue;
                    }
                }
            }
            String biggerthanheight = metas.get(0).getEntryValue("biggerthanheight");
            if (biggerthanheight != null) {
                biggerthanheight = biggerthanheight.replace(" ", "");
                if (MathUtils.isInteger(biggerthanheight)) {
                    final int j = Integer.parseInt(biggerthanheight);
                    if (MainWindowHandler.getWindowGuiHeight() < j) {
                        continue;
                    }
                }
            }
            String smallerthanwidth = metas.get(0).getEntryValue("smallerthanwidth");
            if (smallerthanwidth != null) {
                smallerthanwidth = smallerthanwidth.replace(" ", "");
                if (MathUtils.isInteger(smallerthanwidth)) {
                    final int k = Integer.parseInt(smallerthanwidth);
                    if (MainWindowHandler.getWindowGuiWidth() > k) {
                        continue;
                    }
                }
            }
            String smallerthanheight = metas.get(0).getEntryValue("smallerthanheight");
            if (smallerthanheight != null) {
                smallerthanheight = smallerthanheight.replace(" ", "");
                if (MathUtils.isInteger(smallerthanheight)) {
                    final int l = Integer.parseInt(smallerthanheight);
                    if (MainWindowHandler.getWindowGuiHeight() > l) {
                        continue;
                    }
                }
            }
            final String randomMode = metas.get(0).getEntryValue("randommode");
            if (randomMode != null && randomMode.equalsIgnoreCase("true")) {
                String group = metas.get(0).getEntryValue("randomgroup");
                if (group == null) {
                    group = defaultGroup;
                }
                if (!this.randomLayoutGroups.containsKey(group)) {
                    this.randomLayoutGroups.put(group, new RandomLayoutContainer(group, this));
                }
                final RandomLayoutContainer c2 = this.randomLayoutGroups.get(group);
                if (c2 == null) {
                    continue;
                }
                final String randomOnlyFirstTime = metas.get(0).getEntryValue("randomonlyfirsttime");
                if (randomOnlyFirstTime != null && randomOnlyFirstTime.equalsIgnoreCase("true")) {
                    c2.setOnlyFirstTime(true);
                }
                c2.addLayout(s);
            }
            else {
                this.normalLayouts.add(s);
            }
        }
        final List<String> trashLayoutGroups = new ArrayList<String>();
        for (final Map.Entry<String, RandomLayoutContainer> m : this.randomLayoutGroups.entrySet()) {
            if (m.getValue().getLayouts().isEmpty()) {
                trashLayoutGroups.add(m.getKey());
            }
        }
        for (final String s2 : trashLayoutGroups) {
            this.randomLayoutGroups.remove(s2);
        }
        for (final PropertiesSet s3 : this.normalLayouts) {
            for (final PropertiesSection sec : s3.getPropertiesOfType("customization")) {
                this.applyLayoutPre(sec, e);
            }
        }
        for (final RandomLayoutContainer c3 : this.randomLayoutGroups.values()) {
            final PropertiesSet s4 = c3.getRandomLayout();
            if (s4 != null) {
                for (final PropertiesSection sec2 : s4.getPropertiesOfType("customization")) {
                    this.applyLayoutPre(sec2, e);
                }
            }
        }
        if (!this.sharedLayoutProps.scaled && MenuHandlerBase.scaleChangedIn != null) {
            MenuHandlerBase.scaleChangedIn = null;
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = MenuHandlerBase.oriscale;
            final ScaledResolution res2 = new ScaledResolution(Minecraft.func_71410_x());
            e.getGui().field_146294_l = res2.func_78326_a();
            e.getGui().field_146295_m = res2.func_78328_b();
        }
        if (this.sharedLayoutProps.autoScaleBaseWidth == 0 || this.sharedLayoutProps.autoScaleBaseHeight != 0) {}
    }
    
    protected void applyLayoutPre(final PropertiesSection sec, final GuiScreenEvent.InitGuiEvent.Pre e) {
        final String action = sec.getEntryValue("action");
        if (action != null) {
            final String identifier = sec.getEntryValue("identifier");
            if (action.equalsIgnoreCase("overridemenu") && identifier != null && CustomGuiLoader.guiExists(identifier)) {
                final CustomGuiBase cus = CustomGuiLoader.getGui(identifier, null, e.getGui(), onClose -> e.getGui().func_146281_b());
                Minecraft.func_71410_x().func_147108_a((GuiScreen)cus);
                return;
            }
            if (action.contentEquals("setscale") && isForcescalingAllowed(e.getGui())) {
                final String scale = sec.getEntryValue("scale");
                if (scale != null && (MathUtils.isInteger(scale.replace(" ", "")) || MathUtils.isDouble(scale.replace(" ", "")))) {
                    if (MenuHandlerBase.scaleChangedIn == null) {
                        MenuHandlerBase.oriscale = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
                    }
                    MenuHandlerBase.scaleChangedIn = e.getGui();
                    int newscale = (int)Double.parseDouble(scale.replace(" ", ""));
                    if (newscale <= 0) {
                        newscale = 1;
                    }
                    Minecraft.func_71410_x().field_71474_y.field_74335_Z = newscale;
                    final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
                    e.getGui().field_146294_l = res.func_78326_a();
                    e.getGui().field_146295_m = res.func_78328_b();
                    this.sharedLayoutProps.scaled = true;
                }
            }
            if (action.equalsIgnoreCase("autoscale")) {
                final String baseWidth = sec.getEntryValue("basewidth");
                if (MathUtils.isInteger(baseWidth)) {
                    this.sharedLayoutProps.autoScaleBaseWidth = Integer.parseInt(baseWidth);
                }
                final String baseHeight = sec.getEntryValue("baseheight");
                if (MathUtils.isInteger(baseHeight)) {
                    this.sharedLayoutProps.autoScaleBaseHeight = Integer.parseInt(baseHeight);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onButtonsCached(final ButtonCachedEvent e) {
        if (e.getGui() != Minecraft.func_71410_x().field_71462_r) {
            return;
        }
        if (!MenuCustomization.isValidScreen(e.getGui())) {
            return;
        }
        if (!this.shouldCustomize(e.getGui())) {
            return;
        }
        if (!AnimationHandler.isReady()) {
            return;
        }
        if (!GameIntroHandler.introDisplayed) {
            return;
        }
        if (LayoutEditorScreen.isActive) {
            return;
        }
        if (ButtonCache.isCaching()) {
            return;
        }
        if (!MenuCustomization.isMenuCustomizable(e.getGui())) {
            return;
        }
        if (!this.preinit) {
            System.out.println("################ WARNING [FANCYMENU] ################");
            System.out.println("MenuHandler pre-init skipped! Trying to re-initialize menu!");
            System.out.println("Menu Type: " + e.getGui().getClass().getName());
            System.out.println("Menu Handler: " + this.getClass().getName());
            System.out.println("This probably happened because a mod has overridden a menu with this one.");
            System.out.println("#####################################################");
            e.getGui().func_146280_a(Minecraft.func_71410_x(), e.getGui().field_146294_l, e.getGui().field_146295_m);
            return;
        }
        this.hidden.clear();
        this.buttonAlphas.clear();
        this.delayAppearanceVanilla.clear();
        this.fadeInVanilla.clear();
        this.vanillaButtonCustomizations.clear();
        this.vanillaButtonLoadingRequirementContainers.clear();
        this.audio.clear();
        this.frontRenderItems.clear();
        this.backgroundRenderItems.clear();
        this.panoramacube = null;
        this.slideshow = null;
        this.customMenuBackground = null;
        this.backgroundOpacity = 1.0f;
        this.backgroundAnimation = null;
        this.backgroundAnimations.clear();
        if (this.backgroundAnimation != null && this.backgroundAnimation instanceof AdvancedAnimation) {
            ((AdvancedAnimation)this.backgroundAnimation).stopAudio();
        }
        this.backgroundDrawable = false;
        for (final PropertiesSet s : this.normalLayouts) {
            List<PropertiesSection> metas = s.getPropertiesOfType("customization-meta");
            if (metas.isEmpty()) {
                metas = s.getPropertiesOfType("type-meta");
            }
            final String renderOrder = metas.get(0).getEntryValue("renderorder");
            for (final PropertiesSection sec : s.getPropertiesOfType("customization")) {
                this.applyLayout(sec, renderOrder, e);
            }
        }
        for (final RandomLayoutContainer c : this.randomLayoutGroups.values()) {
            final PropertiesSet s2 = c.getRandomLayout();
            if (s2 != null) {
                List<PropertiesSection> metas2 = s2.getPropertiesOfType("customization-meta");
                if (metas2.isEmpty()) {
                    metas2 = s2.getPropertiesOfType("type-meta");
                }
                final String renderOrder2 = metas2.get(0).getEntryValue("renderorder");
                for (final PropertiesSection sec2 : s2.getPropertiesOfType("customization")) {
                    this.applyLayout(sec2, renderOrder2, e);
                }
            }
        }
        MenuHandlerRegistry.setActiveHandler(this.getMenuIdentifier());
        for (final Map.Entry<ButtonData, String> m : this.sharedLayoutProps.descriptions.entrySet()) {
            final GuiButton w = m.getKey().getButton();
            if (w != null) {
                VanillaButtonDescriptionHandler.setDescriptionFor(w, m.getValue());
            }
        }
        for (final String s3 : MenuCustomization.getSounds()) {
            if (!this.audio.containsKey(s3) && !s3.equals(this.openAudio) && !s3.equals(this.closeAudio)) {
                SoundHandler.stopSound(s3);
                SoundHandler.resetSound(s3);
            }
        }
        if (!this.sharedLayoutProps.closeAudioSet && this.closeAudio != null) {
            MenuCustomization.unregisterSound(this.closeAudio);
            this.closeAudio = null;
        }
        if (!this.sharedLayoutProps.openAudioSet && this.openAudio != null) {
            MenuCustomization.unregisterSound(this.openAudio);
            this.openAudio = null;
        }
        for (final Map.Entry<String, Boolean> i : this.audio.entrySet()) {
            SoundHandler.playSound((String)i.getKey());
            if (i.getValue()) {
                SoundHandler.setLooped((String)i.getKey(), true);
            }
        }
        if (!this.sharedLayoutProps.backgroundTextureSet) {
            this.backgroundTexture = null;
        }
        for (final ButtonData d : this.hidden) {
            d.getButton().field_146125_m = false;
        }
        for (final CustomizationItemBase j : this.frontRenderItems) {
            if (MenuCustomization.isNewMenu()) {
                this.handleAppearanceDelayFor(j);
            }
            if (j.orientation.equals("element") && j.orientationElementIdentifier != null) {
                j.orientationElement = this.getItemByActionId(j.orientationElementIdentifier);
            }
        }
        for (final CustomizationItemBase j : this.backgroundRenderItems) {
            if (MenuCustomization.isNewMenu()) {
                this.handleAppearanceDelayFor(j);
            }
            if (j.orientation.equals("element") && j.orientationElementIdentifier != null) {
                j.orientationElement = this.getItemByActionId(j.orientationElementIdentifier);
            }
        }
        for (final Map.Entry<GuiButton, LoadingRequirementContainer> k : this.vanillaButtonLoadingRequirementContainers.entrySet()) {
            boolean isBtnHidden = false;
            for (final ButtonData d2 : this.hidden) {
                if (d2.getButton() == k.getKey()) {
                    isBtnHidden = true;
                    break;
                }
            }
            if (!isBtnHidden) {
                final PropertiesSection dummySec = new PropertiesSection("customization");
                dummySec.addEntry("action", "vanilla_button_visibility_requirements");
                ButtonData btn = null;
                for (final ButtonData d3 : ButtonCache.getButtons()) {
                    if (d3.getButton() == k.getKey()) {
                        btn = d3;
                        break;
                    }
                }
                if (btn == null) {
                    continue;
                }
                final VanillaButtonCustomizationItem l = new VanillaButtonCustomizationItem(dummySec, btn, this);
                l.loadingRequirements = k.getValue();
                this.backgroundRenderItems.add(l);
            }
        }
        for (final Map.Entry<ButtonData, Float> m2 : this.delayAppearanceVanilla.entrySet()) {
            if (!this.hidden.contains(m2.getKey()) && this.vanillaButtonLoadingRequirementsMet(m2.getKey().getButton())) {
                this.handleVanillaAppearanceDelayFor(m2.getKey());
            }
        }
        ButtonCache.clearCustomButtonCache();
        for (final CustomizationItemBase c2 : this.backgroundRenderItems) {
            if (c2 instanceof ButtonCustomizationItem) {
                ButtonCache.cacheCustomButton(c2.getActionId(), (GuiButton)((ButtonCustomizationItem)c2).button);
            }
        }
        for (final CustomizationItemBase c2 : this.frontRenderItems) {
            if (c2 instanceof ButtonCustomizationItem) {
                ButtonCache.cacheCustomButton(c2.getActionId(), (GuiButton)((ButtonCustomizationItem)c2).button);
            }
        }
    }
    
    protected void applyLayout(final PropertiesSection sec, final String renderOrder, final ButtonCachedEvent e) {
        final String action = sec.getEntryValue("action");
        if (action != null) {
            final String identifier = sec.getEntryValue("identifier");
            GuiButton b = null;
            ButtonData bd = null;
            if (identifier != null) {
                bd = getButton(identifier);
                if (bd != null) {
                    b = bd.getButton();
                }
            }
            if (action.equalsIgnoreCase("backgroundoptions")) {
                final String keepAspect = sec.getEntryValue("keepaspectratio");
                if (keepAspect != null && keepAspect.equalsIgnoreCase("true")) {
                    this.keepBackgroundAspectRatio = true;
                }
            }
            if (action.equalsIgnoreCase("setbackgroundslideshow")) {
                final String name = sec.getEntryValue("name");
                if (name != null && SlideshowHandler.slideshowExists(name)) {
                    this.slideshow = SlideshowHandler.getSlideshow(name);
                }
            }
            if (action.equalsIgnoreCase("setbackgroundpanorama")) {
                final String name = sec.getEntryValue("name");
                if (name != null && PanoramaHandler.panoramaExists(name)) {
                    this.panoramacube = PanoramaHandler.getPanorama(name);
                }
            }
            if (action.equalsIgnoreCase("texturizebackground")) {
                String value = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("path"));
                String pano = sec.getEntryValue("wideformat");
                if (pano == null) {
                    pano = sec.getEntryValue("panorama");
                }
                if (value != null) {
                    File f = new File(value.replace("\\", "/"));
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        value = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + value.replace("\\", "/");
                        f = new File(value);
                    }
                    if (f.exists() && f.isFile() && (f.getName().toLowerCase().endsWith(".jpg") || f.getName().toLowerCase().endsWith(".jpeg") || f.getName().toLowerCase().endsWith(".png"))) {
                        if (this.backgroundTexture == null || !this.backgroundTexture.getPath().equals(value)) {
                            this.backgroundTexture = TextureHandler.getResource(value);
                        }
                        if (pano != null && pano.equalsIgnoreCase("true")) {
                            this.panoramaback = true;
                        }
                        else {
                            this.panoramaback = false;
                        }
                        this.sharedLayoutProps.backgroundTextureSet = true;
                    }
                }
            }
            if (action.equalsIgnoreCase("animatebackground")) {
                final String value = sec.getEntryValue("name");
                final String random = sec.getEntryValue("random");
                boolean ran = false;
                if (random != null && random.equalsIgnoreCase("true")) {
                    ran = true;
                }
                boolean restartOnLoad = false;
                final String restartOnLoadString = sec.getEntryValue("restart_on_load");
                if (restartOnLoadString != null && restartOnLoadString.equalsIgnoreCase("true")) {
                    restartOnLoad = true;
                }
                if (value != null) {
                    if (value.contains(",")) {
                        for (final String s2 : value.split("[,]")) {
                            int i = 0;
                            for (final char c : s2.toCharArray()) {
                                if (c != " ".charAt(0)) {
                                    break;
                                }
                                ++i;
                            }
                            if (i <= s2.length()) {
                                final String temp = new StringBuilder(s2.substring(i)).reverse().toString();
                                int i2 = 0;
                                for (final char c2 : temp.toCharArray()) {
                                    if (c2 != " ".charAt(0)) {
                                        break;
                                    }
                                    ++i2;
                                }
                                final String name2 = new StringBuilder(temp.substring(i2)).reverse().toString();
                                if (AnimationHandler.animationExists(name2)) {
                                    this.backgroundAnimations.add(AnimationHandler.getAnimation(name2));
                                }
                            }
                        }
                    }
                    else if (AnimationHandler.animationExists(value)) {
                        this.backgroundAnimations.add(AnimationHandler.getAnimation(value));
                    }
                    if (!this.backgroundAnimations.isEmpty()) {
                        if (restartOnLoad && MenuCustomization.isNewMenu()) {
                            for (final IAnimationRenderer r : this.backgroundAnimations) {
                                r.resetAnimation();
                            }
                        }
                        if (ran) {
                            if (MenuCustomization.isNewMenu()) {
                                this.backgroundAnimationId = MathUtils.getRandomNumberInRange(0, this.backgroundAnimations.size() - 1);
                            }
                            this.backgroundAnimation = this.backgroundAnimations.get(this.backgroundAnimationId);
                        }
                        else {
                            if (this.lastBackgroundAnimation != null && this.backgroundAnimations.contains(this.lastBackgroundAnimation)) {
                                this.backgroundAnimation = this.lastBackgroundAnimation;
                            }
                            else {
                                this.backgroundAnimationId = 0;
                                this.backgroundAnimation = this.backgroundAnimations.get(0);
                            }
                            this.lastBackgroundAnimation = this.backgroundAnimation;
                        }
                    }
                }
            }
            if (action.equalsIgnoreCase("api:custombackground")) {
                final String typeId = sec.getEntryValue("type_identifier");
                final String backId = sec.getEntryValue("background_identifier");
                final String inputString = sec.getEntryValue("input_string");
                if (typeId != null) {
                    final MenuBackgroundType type = MenuBackgroundTypeRegistry.getBackgroundTypeByIdentifier(typeId);
                    if (type != null) {
                        if (type.needsInputString() && inputString != null) {
                            try {
                                this.customMenuBackground = type.createInstanceFromInputString(inputString);
                            }
                            catch (final Exception ex) {
                                ex.printStackTrace();
                            }
                            if (this.customMenuBackground != null && MenuCustomization.isNewMenu()) {
                                this.customMenuBackground.onOpenMenu();
                            }
                        }
                        else if (backId != null) {
                            this.customMenuBackground = type.getBackgroundByIdentifier(backId);
                            if (this.customMenuBackground != null && MenuCustomization.isNewMenu()) {
                                this.customMenuBackground.onOpenMenu();
                            }
                        }
                    }
                }
            }
            if (action.equalsIgnoreCase("hidebuttonfor")) {
                final String time = sec.getEntryValue("seconds");
                final String onlyfirsttime = sec.getEntryValue("onlyfirsttime");
                final String fadein = sec.getEntryValue("fadein");
                final String fadeinspeed = sec.getEntryValue("fadeinspeed");
                if (b != null && MenuCustomization.isNewMenu()) {
                    boolean ft = false;
                    if (onlyfirsttime != null && onlyfirsttime.equalsIgnoreCase("true")) {
                        ft = true;
                    }
                    if (time != null && MathUtils.isFloat(time) && (!ft || !this.delayAppearanceFirstTimeVanilla.contains(bd.getId()))) {
                        this.delayAppearanceVanilla.put(bd, Float.parseFloat(time));
                    }
                    if (ft && !this.delayAppearanceFirstTimeVanilla.contains(bd.getId())) {
                        this.delayAppearanceFirstTimeVanilla.add(bd.getId());
                    }
                    if (fadein != null && fadein.equalsIgnoreCase("true")) {
                        float speed = 1.0f;
                        if (fadeinspeed != null && MathUtils.isFloat(fadeinspeed)) {
                            speed = Float.parseFloat(fadeinspeed);
                        }
                        this.fadeInVanilla.put(bd, speed);
                    }
                }
            }
            if (action.equalsIgnoreCase("hidebutton") && b != null) {
                this.hidden.add(bd);
            }
            if ((action.equalsIgnoreCase("renamebutton") || action.equalsIgnoreCase("setbuttonlabel")) && b != null) {
                this.backgroundRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
            }
            if (action.equalsIgnoreCase("resizebutton") && b != null) {
                this.backgroundRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
            }
            if (action.equalsIgnoreCase("movebutton") && b != null) {
                this.backgroundRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
            }
            if (action.equalsIgnoreCase("setbuttontexture") && b != null) {
                final String loopBackAnimations = sec.getEntryValue("loopbackgroundanimations");
                if (loopBackAnimations != null && loopBackAnimations.equalsIgnoreCase("false")) {
                    this.getContainerForVanillaButton(b).loopAnimation = false;
                }
                final String restartBackAnimationsOnHover = sec.getEntryValue("restartbackgroundanimations");
                if (restartBackAnimationsOnHover != null && restartBackAnimationsOnHover.equalsIgnoreCase("false")) {
                    this.getContainerForVanillaButton(b).restartAnimationOnHover = false;
                }
                final String backNormal = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("backgroundnormal"));
                final String backHover = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("backgroundhovered"));
                if (backNormal != null) {
                    this.getContainerForVanillaButton(b).normalBackground = backNormal;
                }
                else {
                    final String backAniNormal = sec.getEntryValue("backgroundanimationnormal");
                    if (backAniNormal != null) {
                        this.getContainerForVanillaButton(b).normalBackground = "animation:" + backAniNormal;
                    }
                }
                if (backHover != null) {
                    this.getContainerForVanillaButton(b).hoverBackground = backHover;
                }
                else {
                    final String backAniHover = sec.getEntryValue("backgroundanimationhovered");
                    if (backAniHover != null) {
                        this.getContainerForVanillaButton(b).hoverBackground = "animation:" + backAniHover;
                    }
                }
            }
            if (action.equalsIgnoreCase("setbuttonclicksound") && b != null) {
                final String path = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("path"));
                if (path != null) {
                    this.getContainerForVanillaButton(b).clickSound = path;
                }
            }
            if (action.equalsIgnoreCase("vanilla_button_visibility_requirements") && b != null) {
                this.vanillaButtonLoadingRequirementContainers.put(b, LoadingRequirementContainer.deserializeRequirementContainer(sec));
            }
            if (action.equalsIgnoreCase("addhoversound") && b != null) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
                }
                else {
                    this.frontRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
                }
            }
            if (action.equalsIgnoreCase("sethoverlabel") && b != null) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
                }
                else {
                    this.frontRenderItems.add(new VanillaButtonCustomizationItem(sec, bd, this));
                }
            }
            if (action.equalsIgnoreCase("clickbutton") && b != null) {
                final String clicks = sec.getEntryValue("clicks");
                if (clicks != null && MathUtils.isInteger(clicks)) {
                    for (int j = 0; j < Integer.parseInt(clicks); ++j) {
                        b.func_146116_c(Minecraft.func_71410_x(), MouseInput.getMouseX(), MouseInput.getMouseY());
                        try {
                            final Method m = ObfuscationReflectionHelper.findMethod((Class)GuiScreen.class, "func_146284_a", (Class)Void.class, new Class[] { GuiButton.class });
                            m.invoke(Minecraft.func_71410_x().field_71462_r, b);
                        }
                        catch (final Exception ex2) {
                            ex2.printStackTrace();
                        }
                    }
                }
            }
            if (action.equalsIgnoreCase("addtext")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new StringCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new StringCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addwebtext")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new WebStringCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new WebStringCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addtexture")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new TextureCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new TextureCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addwebtexture")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new WebTextureCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new WebTextureCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addanimation")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new AnimationCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new AnimationCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addshape")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new ShapeCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new ShapeCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addslideshow")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new SlideshowCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new SlideshowCustomizationItem(sec));
                }
            }
            if ((boolean)FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false) && action.equalsIgnoreCase("addentity")) {
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(new PlayerEntityCustomizationItem(sec));
                }
                else {
                    this.frontRenderItems.add(new PlayerEntityCustomizationItem(sec));
                }
            }
            if (action.equalsIgnoreCase("addbutton")) {
                final ButtonCustomizationItem k = new ButtonCustomizationItem(sec);
                if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                    this.backgroundRenderItems.add(k);
                }
                else {
                    this.frontRenderItems.add(k);
                }
            }
            if (action.equalsIgnoreCase("addaudio") && (boolean)FancyMenu.config.getOrDefault("playbackgroundsounds", (Object)true) && (Minecraft.func_71410_x().field_71441_e == null || (boolean)FancyMenu.config.getOrDefault("playbackgroundsoundsinworld", (Object)false))) {
                String path = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("path"));
                final String loopString = sec.getEntryValue("loop");
                boolean loop = false;
                if (loopString != null && loopString.equalsIgnoreCase("true")) {
                    loop = true;
                }
                if (path != null) {
                    File f2 = new File(path);
                    if (!f2.exists() || !f2.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        path = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path;
                        f2 = new File(path);
                    }
                    if (f2.isFile() && f2.exists() && f2.getName().endsWith(".wav")) {
                        try {
                            final String name3 = path + Files.size(f2.toPath());
                            MenuCustomization.registerSound(name3, path);
                            this.audio.put(name3, loop);
                        }
                        catch (final Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }
            }
            if (action.equalsIgnoreCase("setcloseaudio")) {
                String path = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("path"));
                if (path != null) {
                    File f3 = new File(path);
                    if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        path = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path;
                        f3 = new File(path);
                    }
                    if (f3.isFile() && f3.exists() && f3.getName().endsWith(".wav")) {
                        try {
                            final String name4 = "closesound_" + path + Files.size(f3.toPath());
                            MenuCustomization.registerSound(name4, path);
                            this.closeAudio = name4;
                            this.sharedLayoutProps.closeAudioSet = true;
                        }
                        catch (final Exception ex2) {
                            ex2.printStackTrace();
                        }
                    }
                }
            }
            if (action.equalsIgnoreCase("setopenaudio") && MenuCustomization.isNewMenu()) {
                String path = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("path"));
                if (path != null) {
                    File f3 = new File(path);
                    if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        path = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path;
                        f3 = new File(path);
                    }
                    if (f3.isFile() && f3.exists() && f3.getName().endsWith(".wav")) {
                        try {
                            final String name4 = "opensound_" + path + Files.size(f3.toPath());
                            MenuCustomization.registerSound(name4, path);
                            SoundHandler.resetSound(name4);
                            SoundHandler.playSound(name4);
                            this.openAudio = name4;
                            this.sharedLayoutProps.openAudioSet = true;
                        }
                        catch (final Exception ex2) {
                            ex2.printStackTrace();
                        }
                    }
                }
            }
            if (action.equalsIgnoreCase("setbuttondescription") && b != null) {
                final String desc = sec.getEntryValue("description");
                if (desc != null) {
                    this.sharedLayoutProps.descriptions.put(bd, PlaceholderParser.replacePlaceholders(desc));
                }
            }
            if (action.equalsIgnoreCase("addsplash")) {
                final String file = CustomizationItemBase.fixBackslashPath(sec.getEntryValue("splashfilepath"));
                final String text = sec.getEntryValue("text");
                if (file != null || text != null) {
                    final SplashTextCustomizationItem l = new SplashTextCustomizationItem(sec);
                    if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                        this.backgroundRenderItems.add(l);
                    }
                    else {
                        this.frontRenderItems.add(l);
                    }
                }
            }
            if (action.startsWith("custom_layout_element:")) {
                final String cusId = action.split("[:]", 2)[1];
                final CustomizationItemContainer cusItem = CustomizationItemRegistry.getItem(cusId);
                if (cusItem != null) {
                    final CustomizationItem cusItemInstance = cusItem.constructCustomizedItemInstance(sec);
                    if (renderOrder != null && renderOrder.equalsIgnoreCase("background")) {
                        this.backgroundRenderItems.add(cusItemInstance);
                    }
                    else {
                        this.frontRenderItems.add(cusItemInstance);
                    }
                }
            }
        }
    }
    
    protected void handleAppearanceDelayFor(final CustomizationItemBase i) {
        if (!(i instanceof VanillaButtonCustomizationItem) && i.delayAppearance) {
            if (i.getActionId() == null) {
                return;
            }
            if (!i.delayAppearanceEverytime && this.delayAppearanceFirstTime.contains(i.getActionId())) {
                return;
            }
            if (!i.delayAppearanceEverytime && !this.delayAppearanceFirstTime.contains(i.getActionId())) {
                this.delayAppearanceFirstTime.add(i.getActionId());
            }
            i.visible = false;
            if (i.fadeIn) {
                i.opacity = 0.1f;
            }
            final ThreadCaller c = new ThreadCaller();
            this.delayThreads.add(c);
            final Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    final long start = System.currentTimeMillis();
                    final float delay = (float)(1000.0 * i.delayAppearanceSec);
                    boolean fade = false;
                    while (c.running.get()) {
                        try {
                            final long now = System.currentTimeMillis();
                            if (!fade) {
                                if (now >= start + (int)delay) {
                                    i.visible = true;
                                    if (!i.fadeIn) {
                                        return;
                                    }
                                    fade = true;
                                }
                            }
                            else {
                                float o = i.opacity + 0.03f * i.fadeInSpeed;
                                if (o > 1.0f) {
                                    o = 1.0f;
                                }
                                if (i.opacity >= 1.0f) {
                                    return;
                                }
                                i.opacity = o;
                            }
                            Thread.sleep(50L);
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
            t.start();
        }
    }
    
    protected void handleVanillaAppearanceDelayFor(final ButtonData d) {
        if (this.delayAppearanceVanilla.containsKey(d)) {
            final boolean fadein = this.fadeInVanilla.containsKey(d);
            final float delaysec = this.delayAppearanceVanilla.get(d);
            final LoadingRequirementContainer reqs = this.vanillaButtonLoadingRequirementContainers.get(d.getButton());
            d.getButton().field_146125_m = false;
            if (reqs != null) {
                reqs.forceRequirementsNotMet = true;
            }
            if (fadein) {
                this.buttonAlphas.put(d.getButton(), 0.1f);
            }
            final ThreadCaller c = new ThreadCaller();
            this.delayThreads.add(c);
            final Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    float fadespeed = 1.0f;
                    if (fadein && MenuHandlerBase.this.fadeInVanilla.containsKey(d)) {
                        fadespeed = MenuHandlerBase.this.fadeInVanilla.get(d);
                    }
                    float opacity = 0.1f;
                    final long start = System.currentTimeMillis();
                    final float delay = (float)(1000.0 * delaysec);
                    boolean fade = false;
                    while (c.running.get()) {
                        try {
                            final long now = System.currentTimeMillis();
                            if (!fade) {
                                if (now >= start + (int)delay) {
                                    d.getButton().field_146125_m = true;
                                    if (reqs != null) {
                                        reqs.forceRequirementsNotMet = false;
                                    }
                                    if (!fadein) {
                                        return;
                                    }
                                    fade = true;
                                }
                            }
                            else {
                                float o = opacity + 0.03f * fadespeed;
                                if (o > 1.0f) {
                                    o = 1.0f;
                                }
                                if (opacity >= 1.0f) {
                                    return;
                                }
                                opacity = o;
                                MenuHandlerBase.this.buttonAlphas.put(d.getButton(), opacity);
                            }
                            Thread.sleep(50L);
                        }
                        catch (final Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
            t.start();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onRenderPre(final GuiScreenEvent.DrawScreenEvent.Pre e) {
        if (PopupHandler.isPopupActive()) {
            return;
        }
        if (!this.shouldCustomize(e.getGui())) {
            return;
        }
        if (!MenuCustomization.isMenuCustomizable(e.getGui())) {
            return;
        }
        for (final Map.Entry<LoadingRequirementContainer, Boolean> m : this.cachedLayoutWideLoadingRequirements.entrySet()) {
            if (m.getKey().requirementsMet() != m.getValue()) {
                e.getGui().func_146280_a(Minecraft.func_71410_x(), e.getGui().field_146294_l, e.getGui().field_146295_m);
                break;
            }
        }
    }
    
    @SubscribeEvent
    public void onRenderPost(final GuiScreenEvent.DrawScreenEvent.Post e) {
        if (PopupHandler.isPopupActive()) {
            return;
        }
        if (!this.shouldCustomize(e.getGui())) {
            return;
        }
        if (!MenuCustomization.isMenuCustomizable(e.getGui())) {
            return;
        }
        if (!this.backgroundDrawable) {
            final List<CustomizationItemBase> backItems = new ArrayList<CustomizationItemBase>();
            backItems.addAll(this.backgroundRenderItems);
            for (final CustomizationItemBase i : backItems) {
                try {
                    i.render(e.getGui());
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        final List<CustomizationItemBase> frontItems = new ArrayList<CustomizationItemBase>();
        frontItems.addAll(this.frontRenderItems);
        for (final CustomizationItemBase i : frontItems) {
            try {
                i.render(e.getGui());
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    @SubscribeEvent
    public void drawToBackground(final GuiScreenEvent.BackgroundDrawnEvent e) {
        if (!MenuCustomization.isCurrentMenuScrollable()) {
            this.renderBackground(e.getGui());
        }
    }
    
    protected void renderBackground(final GuiScreen s) {
        if (this.shouldCustomize(s)) {
            if (!MenuCustomization.isMenuCustomizable(s)) {
                return;
            }
            if (this.canRenderBackground()) {
                if (this.backgroundAnimation != null && this.backgroundAnimation.isReady()) {
                    final boolean b = this.backgroundAnimation.isStretchedToStreensize();
                    final int wOri = this.backgroundAnimation.getWidth();
                    final int hOri = this.backgroundAnimation.getHeight();
                    final int xOri = this.backgroundAnimation.getPosX();
                    final int yOri = this.backgroundAnimation.getPosY();
                    if (!this.keepBackgroundAspectRatio) {
                        this.backgroundAnimation.setStretchImageToScreensize(true);
                    }
                    else {
                        final double ratio = wOri / (double)hOri;
                        final int wfinal = (int)(s.field_146295_m * ratio);
                        final int screenCenterX = s.field_146294_l / 2;
                        if (wfinal < s.field_146294_l) {
                            this.backgroundAnimation.setStretchImageToScreensize(true);
                        }
                        else {
                            this.backgroundAnimation.setWidth(wfinal + 1);
                            this.backgroundAnimation.setHeight(s.field_146295_m + 1);
                            this.backgroundAnimation.setPosX(screenCenterX - wfinal / 2);
                            this.backgroundAnimation.setPosY(0);
                        }
                    }
                    this.backgroundAnimation.setOpacity(this.backgroundOpacity);
                    this.backgroundAnimation.render();
                    this.backgroundAnimation.setWidth(wOri);
                    this.backgroundAnimation.setHeight(hOri);
                    this.backgroundAnimation.setPosX(xOri);
                    this.backgroundAnimation.setPosY(yOri);
                    this.backgroundAnimation.setStretchImageToScreensize(b);
                    this.backgroundAnimation.setOpacity(1.0f);
                }
                else if (this.backgroundTexture != null) {
                    GlStateManager.func_179147_l();
                    Minecraft.func_71410_x().func_110434_K().func_110577_a(this.backgroundTexture.getResourceLocation());
                    RenderSystem.color4f(1.0f, 1.0f, 1.0f, this.backgroundOpacity);
                    if (!this.panoramaback) {
                        if (!this.keepBackgroundAspectRatio) {
                            Gui.func_146110_a(0, 0, 1.0f, 1.0f, s.field_146294_l + 1, s.field_146295_m + 1, (float)(s.field_146294_l + 1), (float)(s.field_146295_m + 1));
                        }
                        else {
                            final int w = this.backgroundTexture.getWidth();
                            final int h = this.backgroundTexture.getHeight();
                            final double ratio2 = w / (double)h;
                            final int wfinal2 = (int)(s.field_146295_m * ratio2);
                            final int screenCenterX2 = s.field_146294_l / 2;
                            if (wfinal2 < s.field_146294_l) {
                                Gui.func_146110_a(0, 0, 1.0f, 1.0f, s.field_146294_l + 1, s.field_146295_m + 1, (float)(s.field_146294_l + 1), (float)(s.field_146295_m + 1));
                            }
                            else {
                                Gui.func_146110_a(screenCenterX2 - wfinal2 / 2, 0, 1.0f, 1.0f, wfinal2 + 1, s.field_146295_m + 1, (float)(wfinal2 + 1), (float)(s.field_146295_m + 1));
                            }
                        }
                    }
                    else {
                        final int w = this.backgroundTexture.getWidth();
                        final int h = this.backgroundTexture.getHeight();
                        final double ratio2 = w / (double)h;
                        final int wfinal2 = (int)(s.field_146295_m * ratio2);
                        if (this.panoPos + (wfinal2 - s.field_146294_l) <= 0.0) {
                            this.panoMoveBack = true;
                        }
                        if (this.panoPos >= 0.0) {
                            this.panoMoveBack = false;
                        }
                        if (this.panoPos + (wfinal2 - s.field_146294_l) < 0.0) {
                            this.panoPos = 0 - (wfinal2 - s.field_146294_l);
                        }
                        if (this.panoPos > 0.0) {
                            this.panoPos = 0.0;
                        }
                        if (!this.panoStop) {
                            if (this.panoTick >= 1) {
                                this.panoTick = 0;
                                if (this.panoMoveBack) {
                                    this.panoPos += 0.5;
                                }
                                else {
                                    this.panoPos -= 0.5;
                                }
                                if (this.panoPos + (wfinal2 - s.field_146294_l) == 0.0) {
                                    this.panoStop = true;
                                }
                                if (this.panoPos == 0.0) {
                                    this.panoStop = true;
                                }
                            }
                            else {
                                ++this.panoTick;
                            }
                        }
                        else if (this.panoTick >= 300) {
                            this.panoStop = false;
                            this.panoTick = 0;
                        }
                        else {
                            ++this.panoTick;
                        }
                        if (wfinal2 <= s.field_146294_l) {
                            AbstractGui.blit(0, 0, 1.0f, 1.0f, s.field_146294_l + 1, s.field_146295_m + 1, (float)(s.field_146294_l + 1), (float)(s.field_146295_m + 1));
                        }
                        else {
                            RenderUtils.doubleBlit(this.panoPos, 0.0, 1.0f, 1.0f, wfinal2, s.field_146295_m + 1);
                        }
                    }
                    GlStateManager.func_179084_k();
                    RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
                }
                else if (this.panoramacube != null) {
                    final float opacity = this.panoramacube.opacity;
                    this.panoramacube.opacity = this.backgroundOpacity;
                    this.panoramacube.render();
                    this.panoramacube.opacity = opacity;
                }
                else if (this.slideshow != null) {
                    final int sw = this.slideshow.width;
                    final int sh = this.slideshow.height;
                    final int sx = this.slideshow.x;
                    final int sy = this.slideshow.y;
                    final float opacity2 = this.slideshow.slideshowOpacity;
                    if (!this.keepBackgroundAspectRatio) {
                        this.slideshow.width = s.field_146294_l + 1;
                        this.slideshow.height = s.field_146295_m + 1;
                        this.slideshow.x = 0;
                    }
                    else {
                        final double ratio = sw / (double)sh;
                        final int wfinal = (int)(s.field_146295_m * ratio);
                        final int screenCenterX = s.field_146294_l / 2;
                        if (wfinal < s.field_146294_l) {
                            this.slideshow.width = s.field_146294_l + 1;
                            this.slideshow.height = s.field_146295_m + 1;
                            this.slideshow.x = 0;
                        }
                        else {
                            this.slideshow.width = wfinal + 1;
                            this.slideshow.height = s.field_146295_m + 1;
                            this.slideshow.x = screenCenterX - wfinal / 2;
                        }
                    }
                    this.slideshow.y = 0;
                    this.slideshow.slideshowOpacity = this.backgroundOpacity;
                    this.slideshow.render();
                    this.slideshow.width = sw;
                    this.slideshow.height = sh;
                    this.slideshow.x = sx;
                    this.slideshow.y = sy;
                    this.slideshow.slideshowOpacity = opacity2;
                }
                else if (this.customMenuBackground != null) {
                    this.customMenuBackground.opacity = this.backgroundOpacity;
                    this.customMenuBackground.render(s, this.keepBackgroundAspectRatio);
                    this.customMenuBackground.opacity = 1.0f;
                }
            }
            if (PopupHandler.isPopupActive()) {
                return;
            }
            final List<CustomizationItemBase> backItems = new ArrayList<CustomizationItemBase>();
            backItems.addAll(this.backgroundRenderItems);
            for (final CustomizationItemBase i : backItems) {
                try {
                    i.render(s);
                }
                catch (final IOException e1) {
                    e1.printStackTrace();
                }
            }
            this.backgroundDrawable = true;
        }
    }
    
    @SubscribeEvent
    public void onButtonClickSound(final PlayWidgetClickSoundEvent.Pre e) {
        if (this.shouldCustomize(Minecraft.func_71410_x().field_71462_r) && MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
            final ButtonCustomizationContainer c = this.vanillaButtonCustomizations.get(e.getWidget());
            if (c != null && c.clickSound != null) {
                File f = new File(c.clickSound);
                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    c.clickSound = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + c.clickSound;
                    f = new File(c.clickSound);
                }
                if (f.exists() && f.isFile() && f.getPath().toLowerCase().endsWith(".wav")) {
                    SoundHandler.registerSound(f.getPath(), f.getPath());
                    SoundHandler.resetSound(f.getPath());
                    SoundHandler.playSound(f.getPath());
                    e.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onButtonRenderBackground(final RenderWidgetBackgroundEvent.Pre e) {
        if (this.shouldCustomize(Minecraft.func_71410_x().field_71462_r) && MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
            final GuiButton w = e.getWidget();
            final ButtonCustomizationContainer c = this.vanillaButtonCustomizations.get(w);
            if (c != null) {
                final String normalBack = c.normalBackground;
                final String hoverBack = c.hoverBackground;
                boolean hasCustomBackground = false;
                boolean restart = false;
                if (c.lastHoverState != w.func_146115_a() && w.func_146115_a() && c.restartAnimationOnHover) {
                    restart = true;
                }
                c.lastHoverState = w.func_146115_a();
                if (!w.func_146115_a() && normalBack != null && this.renderCustomButtomBackground(e, normalBack, restart)) {
                    hasCustomBackground = true;
                }
                if (w.func_146115_a()) {
                    if (w.field_146124_l) {
                        if (hoverBack != null && this.renderCustomButtomBackground(e, hoverBack, restart)) {
                            hasCustomBackground = true;
                        }
                    }
                    else if (normalBack != null && this.renderCustomButtomBackground(e, normalBack, restart)) {
                        hasCustomBackground = true;
                    }
                }
                if (hasCustomBackground) {
                    if (w instanceof GuiButtonImage || w instanceof GuiButtonLanguage) {
                        final String msg = w.field_146126_j;
                        if (msg != null) {
                            int j = 14737632;
                            if (w.packedFGColour != 0) {
                                j = w.packedFGColour;
                            }
                            else if (!w.field_146124_l) {
                                j = 10526880;
                            }
                            else if (w.func_146115_a()) {
                                j = 16777120;
                            }
                            w.func_73732_a(Minecraft.func_71410_x().field_71466_p, msg, w.field_146128_h + w.field_146120_f / 2, w.field_146129_i + (w.field_146121_g - 8) / 2, j | MathHelper.func_76123_f(e.getAlpha() * 255.0f) << 24);
                        }
                    }
                    e.setCanceled(true);
                }
            }
        }
    }
    
    protected boolean renderCustomButtomBackground(final RenderWidgetBackgroundEvent e, String background, final boolean restartAnimationBackground) {
        final GuiButton w = e.getWidget();
        final ButtonCustomizationContainer c = this.vanillaButtonCustomizations.get(w);
        if (c != null && w != null && background != null) {
            if (background.startsWith("animation:")) {
                final String aniName = background.split("[:]", 2)[1];
                if (AnimationHandler.animationExists(aniName)) {
                    final IAnimationRenderer a = AnimationHandler.getAnimation(aniName);
                    if (restartAnimationBackground) {
                        a.resetAnimation();
                    }
                    this.renderBackgroundAnimation(e, a);
                    if (!c.cachedAnimations.contains(a)) {
                        c.cachedAnimations.add(a);
                    }
                    return true;
                }
            }
            else {
                File f = new File(background);
                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    background = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + background;
                    f = new File(background);
                }
                if (f.isFile()) {
                    if (f.getPath().toLowerCase().endsWith(".gif")) {
                        final IAnimationRenderer a = (IAnimationRenderer)TextureHandler.getGifResource(f.getPath());
                        if (restartAnimationBackground) {
                            a.resetAnimation();
                        }
                        this.renderBackgroundAnimation(e, a);
                        if (!c.cachedAnimations.contains(a)) {
                            c.cachedAnimations.add(a);
                        }
                        return true;
                    }
                    if (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png")) {
                        final ExternalTextureResourceLocation back = TextureHandler.getResource(f.getPath());
                        if (back != null) {
                            RenderUtils.bindTexture(back.getResourceLocation());
                            GlStateManager.func_179147_l();
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, e.getAlpha());
                            Gui.func_146110_a(w.field_146128_h, w.field_146129_i, 0.0f, 0.0f, w.field_146120_f, w.field_146121_g, (float)w.field_146120_f, (float)w.field_146121_g);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    protected void renderBackgroundAnimation(final RenderWidgetBackgroundEvent e, final IAnimationRenderer ani) {
        final GuiButton w = e.getWidget();
        final ButtonCustomizationContainer c = this.vanillaButtonCustomizations.get(w);
        if (c != null && ani != null) {
            if (!ani.isReady()) {
                ani.prepareAnimation();
            }
            final int aniX = ani.getPosX();
            final int aniY = ani.getPosY();
            final int aniWidth = ani.getWidth();
            final int aniHeight = ani.getHeight();
            final boolean aniLoop = ani.isGettingLooped();
            ani.setPosX(w.field_146128_h);
            ani.setPosY(w.field_146129_i);
            ani.setWidth(w.field_146120_f);
            ani.setHeight(w.field_146121_g);
            ani.setLooped(c.loopAnimation);
            ani.setOpacity(e.getAlpha());
            if (ani instanceof AdvancedAnimation) {
                ((AdvancedAnimation)ani).setMuteAudio(true);
            }
            ani.render();
            ani.setPosX(aniX);
            ani.setPosY(aniY);
            ani.setWidth(aniWidth);
            ani.setHeight(aniHeight);
            ani.setLooped(aniLoop);
            ani.setOpacity(1.0f);
            if (ani instanceof AdvancedAnimation) {
                ((AdvancedAnimation)ani).setMuteAudio(false);
            }
        }
    }
    
    protected ButtonCustomizationContainer getContainerForVanillaButton(final GuiButton w) {
        if (!this.vanillaButtonCustomizations.containsKey(w)) {
            final ButtonCustomizationContainer c = new ButtonCustomizationContainer();
            this.vanillaButtonCustomizations.put(w, c);
            return c;
        }
        return this.vanillaButtonCustomizations.get(w);
    }
    
    public CustomizationItemBase getItemByActionId(final String actionId) {
        for (final CustomizationItemBase c : this.backgroundRenderItems) {
            if (c instanceof VanillaButtonCustomizationItem) {
                final String id = "vanillabtn:" + ((VanillaButtonCustomizationItem)c).getButtonId();
                if (id.equals(actionId)) {
                    return c;
                }
                continue;
            }
            else {
                if (c.getActionId().equals(actionId)) {
                    return c;
                }
                continue;
            }
        }
        for (final CustomizationItemBase c : this.frontRenderItems) {
            if (c instanceof VanillaButtonCustomizationItem) {
                final String id = "vanillabtn:" + ((VanillaButtonCustomizationItem)c).getButtonId();
                if (id.equals(actionId)) {
                    return c;
                }
                continue;
            }
            else {
                if (c.getActionId().equals(actionId)) {
                    return c;
                }
                continue;
            }
        }
        if (actionId.startsWith("vanillabtn:")) {
            final String idRaw = actionId.split("[:]", 2)[1];
            ButtonData d;
            if (MathUtils.isLong(idRaw)) {
                d = ButtonCache.getButtonForId(Long.parseLong(idRaw));
            }
            else {
                d = ButtonCache.getButtonForCompatibilityId(idRaw);
            }
            if (d != null && d.getButton() != null) {
                final VanillaButtonCustomizationItem vb = new VanillaButtonCustomizationItem(new PropertiesSection("customization"), d, this);
                vb.orientation = "top-left";
                vb.posX = d.getButton().field_146128_h;
                vb.posY = d.getButton().field_146129_i;
                vb.width = d.getButton().field_146120_f;
                vb.height = d.getButton().field_146121_g;
                return vb;
            }
        }
        return null;
    }
    
    protected boolean vanillaButtonLoadingRequirementsMet(final GuiButton b) {
        final LoadingRequirementContainer c = this.vanillaButtonLoadingRequirementContainers.get(b);
        return c == null || c.requirementsMet();
    }
    
    @SubscribeEvent
    public void onRenderListBackground(final RenderGuiListBackgroundEvent.Post e) {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (this.shouldCustomize(s) && MenuCustomization.isMenuCustomizable(s) && Minecraft.func_71410_x().field_71462_r != null) {
            this.renderBackground(s);
        }
    }
    
    private static ButtonData getButton(final String identifier) {
        if (!identifier.startsWith("%id=")) {
            ButtonData b;
            if (I18n.func_188566_a(identifier)) {
                b = ButtonCache.getButtonForKey(identifier);
            }
            else {
                b = ButtonCache.getButtonForName(identifier);
            }
            return b;
        }
        final String p = identifier.split("[=]")[1].replace("%", "");
        if (MathUtils.isLong(p)) {
            return ButtonCache.getButtonForId(Long.parseLong(p));
        }
        if (p.startsWith("button_compatibility_id:")) {
            return ButtonCache.getButtonForCompatibilityId(p);
        }
        return null;
    }
    
    protected boolean shouldCustomize(final GuiScreen menu) {
        return menu != null && (this.getMenuIdentifier() == null || this.getMenuIdentifier().equals(menu.getClass().getName()));
    }
    
    public boolean canRenderBackground() {
        return this.backgroundAnimation != null || this.backgroundTexture != null || this.panoramacube != null || this.slideshow != null || this.customMenuBackground != null;
    }
    
    public boolean setBackgroundAnimation(final int id) {
        if (id < this.backgroundAnimations.size()) {
            this.backgroundAnimationId = id;
            this.backgroundAnimation = this.backgroundAnimations.get(id);
            this.lastBackgroundAnimation = this.backgroundAnimation;
            return true;
        }
        return false;
    }
    
    public int getCurrentBackgroundAnimationId() {
        return this.backgroundAnimationId;
    }
    
    public List<IAnimationRenderer> backgroundAnimations() {
        return this.backgroundAnimations;
    }
    
    private static boolean isForcescalingAllowed(final GuiScreen screen) {
        return !(screen instanceof GuiVideoSettings) && !(screen instanceof GuiControls) && !(screen instanceof GuiCustomizeSkin) && !(screen instanceof GuiLanguage) && !(screen instanceof GuiOptions) && !(screen instanceof GuiScreenOptionsSounds) && !(screen instanceof GuiSnooper) && !(screen instanceof ScreenChatOptions) && !(screen instanceof GuiScreenResourcePacks) && !(screen instanceof GuiScreenServerList);
    }
    
    public boolean isVanillaButtonHidden(final GuiButton w) {
        for (final ButtonData d : this.hidden) {
            if (d.getButton() == w) {
                return true;
            }
        }
        return false;
    }
    
    static {
        MenuHandlerBase.oriscale = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
        MenuHandlerBase.scaleChangedIn = null;
    }
    
    private static class ThreadCaller
    {
        AtomicBoolean running;
        
        private ThreadCaller() {
            this.running = new AtomicBoolean(true);
        }
    }
    
    public static class RandomLayoutContainer
    {
        public final String id;
        protected List<PropertiesSet> layouts;
        protected boolean onlyFirstTime;
        protected String lastLayoutPath;
        public MenuHandlerBase parent;
        
        public RandomLayoutContainer(final String id, final MenuHandlerBase parent) {
            this.layouts = new ArrayList<PropertiesSet>();
            this.onlyFirstTime = false;
            this.lastLayoutPath = null;
            this.id = id;
            this.parent = parent;
        }
        
        public List<PropertiesSet> getLayouts() {
            return this.layouts;
        }
        
        public void addLayout(final PropertiesSet layout) {
            this.layouts.add(layout);
        }
        
        public void addLayouts(final List<PropertiesSet> layouts) {
            this.layouts.addAll(layouts);
        }
        
        public void clearLayouts() {
            this.layouts.clear();
        }
        
        public void setOnlyFirstTime(final boolean b) {
            this.onlyFirstTime = b;
        }
        
        public boolean isOnlyFirstTime() {
            return this.onlyFirstTime;
        }
        
        public void resetLastLayout() {
            this.lastLayoutPath = null;
        }
        
        @Nullable
        public PropertiesSet getRandomLayout() {
            if (!this.layouts.isEmpty()) {
                if ((this.onlyFirstTime || !MenuCustomization.isNewMenu()) && this.lastLayoutPath != null) {
                    File f = new File(this.lastLayoutPath);
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        this.lastLayoutPath = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + this.lastLayoutPath;
                        f = new File(this.lastLayoutPath);
                    }
                    if (f.exists()) {
                        for (final PropertiesSet s : this.layouts) {
                            List<PropertiesSection> metas = s.getPropertiesOfType("customization-meta");
                            if (metas.isEmpty()) {
                                metas = s.getPropertiesOfType("type-meta");
                            }
                            if (metas.isEmpty()) {
                                continue;
                            }
                            final String path = metas.get(0).getEntryValue("path");
                            if (path != null && path.equals(this.lastLayoutPath)) {
                                return s;
                            }
                        }
                    }
                    else {
                        MenuCustomization.stopSounds();
                        MenuCustomization.resetSounds();
                        AnimationHandler.resetAnimations();
                        AnimationHandler.resetAnimationSounds();
                        AnimationHandler.stopAnimationSounds();
                    }
                }
                final int i = MathUtils.getRandomNumberInRange(0, this.layouts.size() - 1);
                final PropertiesSet s2 = this.layouts.get(i);
                List<PropertiesSection> metas2 = s2.getPropertiesOfType("customization-meta");
                if (metas2.isEmpty()) {
                    metas2 = s2.getPropertiesOfType("type-meta");
                }
                if (!metas2.isEmpty()) {
                    final String path2 = metas2.get(0).getEntryValue("path");
                    if (path2 != null) {
                        this.lastLayoutPath = path2;
                        return s2;
                    }
                }
            }
            return null;
        }
    }
    
    public static class SharedLayoutProperties
    {
        public boolean scaled;
        public int autoScaleBaseWidth;
        public int autoScaleBaseHeight;
        public boolean backgroundTextureSet;
        public boolean openAudioSet;
        public boolean closeAudioSet;
        public Map<ButtonData, String> descriptions;
        
        public SharedLayoutProperties() {
            this.scaled = false;
            this.autoScaleBaseWidth = 0;
            this.autoScaleBaseHeight = 0;
            this.backgroundTextureSet = false;
            this.openAudioSet = false;
            this.closeAudioSet = false;
            this.descriptions = new HashMap<ButtonData, String>();
        }
    }
    
    public static class ButtonCustomizationContainer
    {
        public String normalBackground;
        public String hoverBackground;
        public boolean loopAnimation;
        public boolean restartAnimationOnHover;
        public String clickSound;
        public String hoverSound;
        public String hoverLabel;
        public int autoButtonClicks;
        public String customButtonLabel;
        public String buttonDescription;
        public boolean isButtonHidden;
        public LoadingRequirementContainer loadingRequirementContainer;
        public List<IAnimationRenderer> cachedAnimations;
        public boolean lastHoverState;
        
        public ButtonCustomizationContainer() {
            this.normalBackground = null;
            this.hoverBackground = null;
            this.loopAnimation = true;
            this.restartAnimationOnHover = true;
            this.clickSound = null;
            this.hoverSound = null;
            this.hoverLabel = null;
            this.autoButtonClicks = 0;
            this.customButtonLabel = null;
            this.buttonDescription = null;
            this.isButtonHidden = false;
            this.loadingRequirementContainer = null;
            this.cachedAnimations = new ArrayList<IAnimationRenderer>();
            this.lastHoverState = false;
        }
    }
}
