// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.konkrete.input.KeyboardData;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationHelper;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMYesNoPopup;
import de.keksuccino.konkrete.resources.TextureHandler;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.konkrete.sound.SoundHandler;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutString;
import de.keksuccino.fancymenu.menu.fancy.item.StringCustomizationItem;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutWebString;
import de.keksuccino.fancymenu.menu.fancy.item.WebStringCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutAnimation;
import de.keksuccino.fancymenu.menu.fancy.item.AnimationCustomizationItem;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutPlayerEntity;
import de.keksuccino.fancymenu.menu.fancy.item.playerentity.PlayerEntityCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutSplashText;
import de.keksuccino.fancymenu.menu.fancy.item.SplashTextCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutShape;
import de.keksuccino.fancymenu.menu.fancy.item.ShapeCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutSlideshow;
import de.keksuccino.fancymenu.menu.fancy.item.SlideshowCustomizationItem;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutWebTexture;
import de.keksuccino.fancymenu.menu.fancy.item.WebTextureCustomizationItem;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutTexture;
import de.keksuccino.fancymenu.menu.fancy.item.TextureCustomizationItem;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.io.File;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.ButtonBackgroundPopup;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutButton;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import de.keksuccino.fancymenu.menu.button.ButtonCache;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutVanillaButton;
import java.util.Collection;
import java.io.IOException;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayer;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayerRegistry;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.KeyboardHandler;
import java.util.HashMap;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.api.background.MenuBackground;
import de.keksuccino.fancymenu.menu.slideshow.ExternalTextureSlideshowRenderer;
import de.keksuccino.fancymenu.menu.panorama.ExternalTexturePanoramaRenderer;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import java.util.Map;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.gui.GuiScreen;

public class LayoutEditorScreen extends GuiScreen
{
    private static final Logger LOGGER;
    public static boolean isActive;
    protected static final List<PropertiesSection> COPIED_ELEMENT_CACHE;
    protected static boolean initDone;
    public EditHistory history;
    public List<Runnable> postRenderTasks;
    public final GuiScreen screen;
    protected List<LayoutElement> content;
    protected List<LayoutElement> newContentMove;
    protected List<LayoutElement> newContentPaste;
    public List<LayoutElement> deleteContentQueue;
    protected List<LayoutElement> vanillaButtonContent;
    protected Map<String, Boolean> audio;
    public Map<Long, MenuHandlerBase.ButtonCustomizationContainer> vanillaButtonCustomizationContainers;
    public Map<Long, Float> vanillaDelayAppearance;
    public Map<Long, Boolean> vanillaDelayAppearanceFirstTime;
    public Map<Long, Float> vanillaFadeIn;
    protected List<LayoutElement> focusedObjects;
    protected List<LayoutElement> focusedObjectsCache;
    protected FMContextMenu multiselectRightclickMenu;
    protected LayoutEditorUI.LayoutPropertiesContextMenu propertiesRightclickMenu;
    protected IAnimationRenderer backgroundAnimation;
    public ExternalTextureResourceLocation backgroundTexture;
    public String backgroundTexturePath;
    public ExternalTexturePanoramaRenderer backgroundPanorama;
    public ExternalTextureSlideshowRenderer backgroundSlideshow;
    public MenuBackground customMenuBackground;
    public String customMenuBackgroundInputString;
    public List<String> backgroundAnimationNames;
    public boolean randomBackgroundAnimation;
    public boolean panorama;
    protected int panoTick;
    protected double panoPos;
    protected boolean panoMoveBack;
    protected boolean panoStop;
    protected boolean keepBackgroundAspectRatio;
    protected boolean restartAnimationBackgroundOnLoad;
    protected String openAudio;
    protected String closeAudio;
    protected String renderorder;
    protected String requiredmods;
    protected String minimumMC;
    protected String maximumMC;
    protected String minimumFM;
    protected String maximumFM;
    protected int biggerThanWidth;
    protected int biggerThanHeight;
    protected int smallerThanWidth;
    protected int smallerThanHeight;
    protected boolean randomMode;
    protected String randomGroup;
    protected boolean randomOnlyFirstTime;
    protected int autoScalingWidth;
    protected int autoScalingHeight;
    protected int scale;
    public int oriscale;
    protected boolean multiselectStretchedX;
    protected boolean multiselectStretchedY;
    protected List<ContextMenu> multiselectChilds;
    protected LayoutElement topObject;
    protected List<String> universalLayoutWhitelist;
    protected List<String> universalLayoutBlacklist;
    protected LoadingRequirementContainer layoutWideLoadingRequirementContainer;
    protected FMContextMenu activeElementContextMenu;
    public LayoutEditorUI ui;
    
    public LayoutEditorScreen(final GuiScreen screenToCustomize) {
        this.history = new EditHistory(this);
        this.postRenderTasks = new ArrayList<Runnable>();
        this.content = new ArrayList<LayoutElement>();
        this.newContentPaste = new ArrayList<LayoutElement>();
        this.deleteContentQueue = new ArrayList<LayoutElement>();
        this.vanillaButtonContent = new ArrayList<LayoutElement>();
        this.audio = new HashMap<String, Boolean>();
        this.vanillaButtonCustomizationContainers = new HashMap<Long, MenuHandlerBase.ButtonCustomizationContainer>();
        this.vanillaDelayAppearance = new HashMap<Long, Float>();
        this.vanillaDelayAppearanceFirstTime = new HashMap<Long, Boolean>();
        this.vanillaFadeIn = new HashMap<Long, Float>();
        this.focusedObjects = new ArrayList<LayoutElement>();
        this.focusedObjectsCache = new ArrayList<LayoutElement>();
        this.backgroundAnimationNames = new ArrayList<String>();
        this.randomBackgroundAnimation = false;
        this.panorama = false;
        this.panoTick = 0;
        this.panoPos = 0.0;
        this.panoMoveBack = false;
        this.panoStop = false;
        this.keepBackgroundAspectRatio = false;
        this.restartAnimationBackgroundOnLoad = false;
        this.renderorder = "foreground";
        this.biggerThanWidth = 0;
        this.biggerThanHeight = 0;
        this.smallerThanWidth = 0;
        this.smallerThanHeight = 0;
        this.randomMode = false;
        this.randomGroup = "1";
        this.randomOnlyFirstTime = false;
        this.autoScalingWidth = 0;
        this.autoScalingHeight = 0;
        this.scale = 0;
        this.oriscale = -1;
        this.multiselectStretchedX = false;
        this.multiselectStretchedY = false;
        this.multiselectChilds = new ArrayList<ContextMenu>();
        this.universalLayoutWhitelist = new ArrayList<String>();
        this.universalLayoutBlacklist = new ArrayList<String>();
        this.layoutWideLoadingRequirementContainer = new LoadingRequirementContainer();
        this.activeElementContextMenu = null;
        this.ui = new LayoutEditorUI(this);
        this.screen = screenToCustomize;
        if (!LayoutEditorScreen.initDone) {
            KeyboardHandler.addKeyPressedListener((Consumer)LayoutEditorScreen::onShortcutPressed);
            KeyboardHandler.addKeyPressedListener((Consumer)LayoutEditorScreen::onArrowKeysPressed);
            LayoutEditorScreen.initDone = true;
        }
        if (!(this instanceof PreloadedLayoutEditorScreen)) {
            final DeepCustomizationLayer layer = DeepCustomizationLayerRegistry.getLayerByMenuIdentifier(this.screen.getClass().getName());
            if (layer != null) {
                for (final DeepCustomizationElement e : layer.getElementsList()) {
                    this.content.add(e.constructEditorElementInstance(e.constructDefaultItemInstance(), this));
                }
            }
        }
    }
    
    public void func_73866_w_() {
        Keyboard.enableRepeatEvents(true);
        this.ui.updateUI();
        if (this.multiselectRightclickMenu != null) {
            this.multiselectRightclickMenu.closeMenu();
        }
        (this.multiselectRightclickMenu = new LayoutEditorUI.MultiselectContextMenu(this)).setAutoclose(false);
        this.multiselectRightclickMenu.setAlwaysOnTop(true);
        if (this.propertiesRightclickMenu != null) {
            this.propertiesRightclickMenu.closeMenu();
        }
        (this.propertiesRightclickMenu = new LayoutEditorUI.LayoutPropertiesContextMenu(this, true)).setAutoclose(false);
        this.propertiesRightclickMenu.setAlwaysOnTop(true);
        if (this.scale > 0) {
            if (this.oriscale == -1) {
                this.oriscale = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
            }
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = this.scale;
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
        }
        else if (this.oriscale != -1) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = this.oriscale;
            this.oriscale = -1;
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
        }
        if (this.autoScalingWidth == 0 || this.autoScalingHeight == 0) {
            if (this.scale <= 0) {}
        }
        this.focusedObjects.clear();
        this.updateContent();
        this.resetActiveElementContextMenu();
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
    }
    
    public boolean isLayoutEmpty() {
        return this.getAllProperties().isEmpty();
    }
    
    protected List<PropertiesSection> getAllProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        final PropertiesSection meta = new PropertiesSection("customization-meta");
        meta.addEntry("identifier", this.getScreenToCustomizeIdentifier());
        meta.addEntry("randommode", "" + this.randomMode);
        meta.addEntry("randomgroup", this.randomGroup);
        meta.addEntry("randomonlyfirsttime", "" + this.randomOnlyFirstTime);
        meta.addEntry("renderorder", this.renderorder);
        if (this.requiredmods != null && !this.requiredmods.replace(" ", "").equals("")) {
            meta.addEntry("requiredmods", this.requiredmods);
        }
        if (this.minimumMC != null && !this.minimumMC.replace(" ", "").equals("")) {
            meta.addEntry("minimummcversion", this.minimumMC);
        }
        if (this.maximumMC != null && !this.maximumMC.replace(" ", "").equals("")) {
            meta.addEntry("maximummcversion", this.maximumMC);
        }
        if (this.minimumFM != null && !this.minimumFM.replace(" ", "").equals("")) {
            meta.addEntry("minimumfmversion", this.minimumFM);
        }
        if (this.maximumFM != null && !this.maximumFM.replace(" ", "").equals("")) {
            meta.addEntry("maximumfmversion", this.maximumFM);
        }
        if (this.biggerThanWidth != 0) {
            meta.addEntry("biggerthanwidth", "" + this.biggerThanWidth);
        }
        if (this.biggerThanHeight != 0) {
            meta.addEntry("biggerthanheight", "" + this.biggerThanHeight);
        }
        if (this.smallerThanWidth != 0) {
            meta.addEntry("smallerthanwidth", "" + this.smallerThanWidth);
        }
        if (this.smallerThanHeight != 0) {
            meta.addEntry("smallerthanheight", "" + this.smallerThanHeight);
        }
        if (this.isUniversalLayout() && !this.universalLayoutWhitelist.isEmpty()) {
            String wl = "";
            for (final String s : this.universalLayoutWhitelist) {
                wl = wl + s + ";";
            }
            meta.addEntry("universal_layout_whitelist", wl);
        }
        if (this.isUniversalLayout() && !this.universalLayoutBlacklist.isEmpty()) {
            String bl = "";
            for (final String s : this.universalLayoutBlacklist) {
                bl = bl + s + ";";
            }
            meta.addEntry("universal_layout_blacklist", bl);
        }
        this.layoutWideLoadingRequirementContainer.serializeContainerToExistingPropertiesSection(meta);
        l.add(meta);
        if (!this.backgroundAnimationNames.isEmpty()) {
            String names = this.backgroundAnimationNames.get(0);
            if (this.backgroundAnimationNames.size() > 1) {
                int i = 0;
                for (final String s2 : this.backgroundAnimationNames) {
                    if (i > 0) {
                        names = names + ", " + s2;
                    }
                    ++i;
                }
            }
            final PropertiesSection ps = new PropertiesSection("customization");
            ps.addEntry("action", "animatebackground");
            ps.addEntry("name", names);
            if (this.randomBackgroundAnimation) {
                ps.addEntry("random", "true");
            }
            ps.addEntry("restart_on_load", "" + this.restartAnimationBackgroundOnLoad);
            l.add(ps);
        }
        if (this.backgroundPanorama != null) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "setbackgroundpanorama");
            ps2.addEntry("name", this.backgroundPanorama.getName());
            l.add(ps2);
        }
        if (this.backgroundSlideshow != null) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "setbackgroundslideshow");
            ps2.addEntry("name", this.backgroundSlideshow.getName());
            l.add(ps2);
        }
        if (this.backgroundTexture != null) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "texturizebackground");
            ps2.addEntry("path", this.backgroundTexturePath);
            if (this.panorama) {
                ps2.addEntry("wideformat", "true");
            }
            l.add(ps2);
        }
        if (this.customMenuBackground != null) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "api:custombackground");
            ps2.addEntry("type_identifier", this.customMenuBackground.getType().getIdentifier());
            if (this.customMenuBackground.getType().needsInputString()) {
                ps2.addEntry("input_string", this.customMenuBackgroundInputString);
            }
            else {
                ps2.addEntry("background_identifier", this.customMenuBackground.getIdentifier());
            }
            l.add(ps2);
        }
        if (this.scale > 0) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "setscale");
            ps2.addEntry("scale", "" + this.scale);
            l.add(ps2);
        }
        if (this.autoScalingWidth != 0 && this.autoScalingHeight != 0) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "autoscale");
            ps2.addEntry("basewidth", "" + this.autoScalingWidth);
            ps2.addEntry("baseheight", "" + this.autoScalingHeight);
            l.add(ps2);
        }
        if (this.openAudio != null) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "setopenaudio");
            ps2.addEntry("path", this.openAudio);
            l.add(ps2);
        }
        if (this.closeAudio != null) {
            final PropertiesSection ps2 = new PropertiesSection("customization");
            ps2.addEntry("action", "setcloseaudio");
            ps2.addEntry("path", this.closeAudio);
            l.add(ps2);
        }
        for (final Map.Entry<String, Boolean> m : this.audio.entrySet()) {
            final PropertiesSection s3 = new PropertiesSection("customization");
            s3.addEntry("action", "addaudio");
            s3.addEntry("path", (String)m.getKey());
            s3.addEntry("loop", "" + m.getValue());
            l.add(s3);
        }
        final PropertiesSection s4 = new PropertiesSection("customization");
        s4.addEntry("action", "backgroundoptions");
        s4.addEntry("keepaspectratio", "" + this.keepBackgroundAspectRatio);
        l.add(s4);
        for (final LayoutElement o : this.content) {
            l.addAll(o.getProperties());
        }
        return l;
    }
    
    protected void updateContent() {
        final List<LayoutElement> l = new ArrayList<LayoutElement>();
        for (final LayoutElement o : this.content) {
            if (!(o instanceof LayoutVanillaButton)) {
                l.add(o);
            }
            else {
                if (o.object.orientation.equals("original") && !((LayoutVanillaButton)o).customizationContainer.isButtonHidden) {
                    continue;
                }
                l.add(o);
            }
        }
        ButtonCache.cacheFrom(this.screen, this.field_146294_l, this.field_146295_m);
        this.content.clear();
        for (final ButtonData b : ButtonCache.getButtons()) {
            if (!this.containsVanillaButton(l, b)) {
                if (!this.vanillaButtonCustomizationContainers.containsKey(b.getId())) {
                    final MenuHandlerBase.ButtonCustomizationContainer cc = new MenuHandlerBase.ButtonCustomizationContainer();
                    final PropertiesSection dummySec = new PropertiesSection("customization");
                    cc.loadingRequirementContainer = new LoadingRequirementContainer();
                    this.vanillaButtonCustomizationContainers.put(b.getId(), cc);
                }
                final LayoutVanillaButton v = new LayoutVanillaButton(this.vanillaButtonCustomizationContainers.get(b.getId()), b, this);
                if (this.vanillaDelayAppearance.containsKey(b.getId())) {
                    v.object.delayAppearance = true;
                    v.object.delayAppearanceSec = this.vanillaDelayAppearance.get(b.getId());
                    if (this.vanillaDelayAppearanceFirstTime.containsKey(b.getId())) {
                        v.object.delayAppearanceEverytime = !this.vanillaDelayAppearanceFirstTime.get(b.getId());
                    }
                    if (this.vanillaFadeIn.containsKey(b.getId())) {
                        v.object.fadeIn = true;
                        v.object.fadeInSpeed = this.vanillaFadeIn.get(b.getId());
                    }
                }
                l.add(v);
            }
        }
        this.content.addAll(l);
        this.vanillaButtonContent.clear();
        for (final LayoutElement o : this.content) {
            o.init();
            if (o instanceof LayoutVanillaButton) {
                this.vanillaButtonContent.add(o);
            }
        }
        for (final LayoutElement e : this.vanillaButtonContent) {
            for (final LayoutElement e2 : this.content) {
                e2.onUpdateVanillaButton((LayoutVanillaButton)e);
            }
        }
    }
    
    protected boolean containsVanillaButton(final List<LayoutElement> l, final ButtonData b) {
        for (final LayoutElement o : l) {
            if (o instanceof LayoutVanillaButton && ((LayoutVanillaButton)o).button.getId() == b.getId()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isHidden(final LayoutElement b) {
        return b instanceof LayoutVanillaButton && ((LayoutVanillaButton)b).customizationContainer.isButtonHidden;
    }
    
    public List<LayoutVanillaButton> getHiddenButtons() {
        final List<LayoutVanillaButton> l = new ArrayList<LayoutVanillaButton>();
        for (final LayoutElement e : this.vanillaButtonContent) {
            if (e instanceof LayoutVanillaButton && ((LayoutVanillaButton)e).customizationContainer.isButtonHidden) {
                l.add((LayoutVanillaButton)e);
            }
        }
        return l;
    }
    
    protected void closeMultiselectChildMenus() {
        for (final ContextMenu m : this.multiselectChilds) {
            m.closeMenu();
        }
    }
    
    public void hideVanillaButton(final LayoutVanillaButton b) {
        if (!b.customizationContainer.isButtonHidden && this.content.contains(b)) {
            this.history.saveSnapshot(this.history.createSnapshot());
            this.setObjectFocused(b, false, b.customizationContainer.isButtonHidden = true);
            b.resetObjectStates();
        }
    }
    
    public void showVanillaButton(final LayoutVanillaButton b) {
        if (b.customizationContainer.isButtonHidden) {
            this.history.saveSnapshot(this.history.createSnapshot());
            b.customizationContainer.isButtonHidden = false;
            b.resetObjectStates();
        }
    }
    
    public void addContent(final LayoutElement object) {
        if (!this.content.contains(object)) {
            this.content.add(object);
        }
    }
    
    public void removeContent(final LayoutElement object) {
        if (this.content.contains(object)) {
            if (this.isFocused(object)) {
                this.focusedObjects.remove(object);
            }
            if (!(object instanceof DeepCustomizationLayoutEditorElement)) {
                this.content.remove(object);
            }
            this.updateContent();
        }
        this.resetActiveElementContextMenu();
    }
    
    public List<LayoutElement> getContent() {
        return this.content;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (!MouseInput.isVanillaInputBlocked()) {
            if (!KeyboardHandler.isCtrlPressed() && !this.focusedObjects.isEmpty() && !this.isFocusedHovered() && !this.isFocusedDragged() && !this.isFocusedGrabberPressed() && !this.isFocusedGettingResized() && (MouseInput.isLeftMouseDown() || MouseInput.isRightMouseDown()) && (this.multiselectRightclickMenu == null || !this.multiselectRightclickMenu.isHovered()) && (this.propertiesRightclickMenu == null || !this.propertiesRightclickMenu.isHovered()) && !this.isFocusChangeBlocked() && !this.ui.bar.isHovered() && !this.ui.bar.isChildOpen()) {
                this.focusedObjects.clear();
            }
            LayoutElement ob = null;
            LayoutElement top = null;
            for (final LayoutElement o : this.content) {
                if (o.isHovered()) {
                    top = o;
                    if (!MouseInput.isLeftMouseDown() && !MouseInput.isRightMouseDown()) {
                        continue;
                    }
                    ob = o;
                }
            }
            if ((KeyboardHandler.isCtrlPressed() && !this.isFocused(ob)) || (!this.isObjectFocused() && ob != null)) {
                this.setObjectFocused(ob, true, false);
            }
            this.topObject = top;
        }
        else if (!this.ui.bar.isHovered() && !this.ui.bar.isChildOpen()) {
            this.focusedObjects.clear();
        }
        this.renderCreatorBackground();
        this.drawGrid();
        if (this.renderorder.equalsIgnoreCase("foreground")) {
            this.renderVanillaButtons(mouseX, mouseY);
            for (final LayoutElement l : this.content) {
                if (l instanceof DeepCustomizationLayoutEditorElement) {
                    l.render(mouseX, mouseY);
                }
            }
        }
        for (final LayoutElement l : this.content) {
            if (!(l instanceof LayoutVanillaButton) && !(l instanceof DeepCustomizationLayoutEditorElement) && !this.isFocused(l)) {
                l.render(mouseX, mouseY);
            }
        }
        if (this.renderorder.equalsIgnoreCase("background")) {
            this.renderVanillaButtons(mouseX, mouseY);
            for (final LayoutElement l : this.content) {
                if (l instanceof DeepCustomizationLayoutEditorElement) {
                    l.render(mouseX, mouseY);
                }
            }
        }
        for (final LayoutElement o2 : this.getFocusedObjects()) {
            o2.render(mouseX, mouseY);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.multiselectRightclickMenu != null) {
            if (this.focusedObjects.size() > 1 && this.isFocusedHovered() && MouseInput.isRightMouseDown()) {
                UIBase.openScaledContextMenuAtMouse(this.multiselectRightclickMenu);
            }
            if (!PopupHandler.isPopupActive()) {
                UIBase.renderScaledContextMenu(this.multiselectRightclickMenu);
            }
            else {
                this.multiselectRightclickMenu.closeMenu();
            }
            if (MouseInput.isLeftMouseDown() && !this.multiselectRightclickMenu.isHovered()) {
                this.multiselectRightclickMenu.closeMenu();
            }
        }
        if (this.propertiesRightclickMenu != null) {
            if (!this.isContentHovered() && MouseInput.isRightMouseDown()) {
                UIBase.openScaledContextMenuAtMouse(this.propertiesRightclickMenu);
            }
            if (!PopupHandler.isPopupActive()) {
                UIBase.renderScaledContextMenu(this.propertiesRightclickMenu);
            }
            else {
                this.propertiesRightclickMenu.closeMenu();
            }
            if (MouseInput.isLeftMouseDown() && !this.propertiesRightclickMenu.isHovered()) {
                this.propertiesRightclickMenu.closeMenu();
            }
        }
        this.handleActiveElementContextMenu();
        if (this.activeElementContextMenu != null) {
            UIBase.renderScaledContextMenu(this.activeElementContextMenu);
        }
        this.ui.render(this);
        if (this.newContentMove != null) {
            this.history.saveSnapshot(this.history.createSnapshot());
            this.content = this.newContentMove;
            this.newContentMove = null;
        }
        if (!this.newContentPaste.isEmpty()) {
            this.content.addAll(this.newContentPaste);
            this.newContentPaste.clear();
        }
        if (!this.deleteContentQueue.isEmpty()) {
            this.history.saveSnapshot(this.history.createSnapshot());
            for (final LayoutElement e : this.deleteContentQueue) {
                if (e.isDestroyable()) {
                    this.removeContent(e);
                }
            }
            this.deleteContentQueue.clear();
        }
        for (final Runnable r : this.postRenderTasks) {
            r.run();
        }
        this.postRenderTasks.clear();
    }
    
    protected void drawGrid() {
        if (FancyMenu.config.getOrDefault("showgrid", (Object)false)) {
            final Color cNormal = new Color(255, 255, 255, 100);
            final Color cCenter = new Color(150, 105, 255, 100);
            final int gridSize = (int)FancyMenu.config.getOrDefault("gridsize", (Object)10);
            final int lineThickness = 1;
            func_73734_a(this.field_146294_l / 2 - 1, 0, this.field_146294_l / 2 + 1, this.field_146295_m, cCenter.getRGB());
            for (int linesVerticalToLeftPosX = this.field_146294_l / 2 - gridSize - 1; linesVerticalToLeftPosX > 0; linesVerticalToLeftPosX -= gridSize) {
                final int minY = 0;
                final int maxY = this.field_146295_m;
                final int maxX = linesVerticalToLeftPosX + lineThickness;
                func_73734_a(linesVerticalToLeftPosX, minY, maxX, maxY, cNormal.getRGB());
            }
            for (int linesVerticalToRightPosX = this.field_146294_l / 2 + gridSize; linesVerticalToRightPosX < this.field_146294_l; linesVerticalToRightPosX += gridSize) {
                final int minY2 = 0;
                final int maxY2 = this.field_146295_m;
                final int maxX2 = linesVerticalToRightPosX + lineThickness;
                func_73734_a(linesVerticalToRightPosX, minY2, maxX2, maxY2, cNormal.getRGB());
            }
            func_73734_a(0, this.field_146295_m / 2 - 1, this.field_146294_l, this.field_146295_m / 2 + 1, cCenter.getRGB());
            for (int linesHorizontalToTopPosY = this.field_146295_m / 2 - gridSize - 1; linesHorizontalToTopPosY > 0; linesHorizontalToTopPosY -= gridSize) {
                final int minX = 0;
                final int maxX2 = this.field_146294_l;
                final int maxY3 = linesHorizontalToTopPosY + lineThickness;
                func_73734_a(minX, linesHorizontalToTopPosY, maxX2, maxY3, cNormal.getRGB());
            }
            for (int linesHorizontalToBottomPosY = this.field_146295_m / 2 + gridSize; linesHorizontalToBottomPosY < this.field_146295_m; linesHorizontalToBottomPosY += gridSize) {
                final int minX2 = 0;
                final int maxX3 = this.field_146294_l;
                final int maxY4 = linesHorizontalToBottomPosY + lineThickness;
                func_73734_a(minX2, linesHorizontalToBottomPosY, maxX3, maxY4, cNormal.getRGB());
            }
        }
    }
    
    protected void renderVanillaButtons(final int mouseX, final int mouseY) {
        for (final LayoutElement l : this.vanillaButtonContent) {
            if (!this.isHidden(l) && !this.isFocused(l)) {
                l.render(mouseX, mouseY);
            }
        }
    }
    
    protected void renderCreatorBackground() {
        GlStateManager.func_179147_l();
        func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, new Color(38, 38, 38).getRGB());
        if (this.backgroundTexture != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            Minecraft.func_71410_x().func_110434_K().func_110577_a(this.backgroundTexture.getResourceLocation());
            if (!this.panorama) {
                if (!this.keepBackgroundAspectRatio) {
                    func_146110_a(0, 0, 1.0f, 1.0f, this.field_146294_l + 1, this.field_146295_m + 1, (float)(this.field_146294_l + 1), (float)(this.field_146295_m + 1));
                }
                else {
                    final int w = this.backgroundTexture.getWidth();
                    final int h = this.backgroundTexture.getHeight();
                    final double ratio = w / (double)h;
                    final int wfinal = (int)(this.field_146295_m * ratio);
                    final int screenCenterX = this.field_146294_l / 2;
                    if (wfinal < this.field_146294_l) {
                        func_146110_a(0, 0, 1.0f, 1.0f, this.field_146294_l + 1, this.field_146295_m + 1, (float)(this.field_146294_l + 1), (float)(this.field_146295_m + 1));
                    }
                    else {
                        func_146110_a(screenCenterX - wfinal / 2, 0, 1.0f, 1.0f, wfinal + 1, this.field_146295_m + 1, (float)(wfinal + 1), (float)(this.field_146295_m + 1));
                    }
                }
            }
            else {
                final int w = this.backgroundTexture.getWidth();
                final int h = this.backgroundTexture.getHeight();
                final double ratio = w / (double)h;
                final int wfinal = (int)(this.field_146295_m * ratio);
                if (this.panoPos + (wfinal - this.field_146294_l) <= 0.0) {
                    this.panoMoveBack = true;
                }
                if (this.panoPos >= 0.0) {
                    this.panoMoveBack = false;
                }
                if (this.panoPos + (wfinal - this.field_146294_l) < 0.0) {
                    this.panoPos = 0 - (wfinal - this.field_146294_l);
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
                        if (this.panoPos + (wfinal - this.field_146294_l) == 0.0) {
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
                if (wfinal <= this.field_146294_l) {
                    func_146110_a(0, 0, 1.0f, 1.0f, this.field_146294_l + 1, this.field_146295_m + 1, (float)(this.field_146294_l + 1), (float)(this.field_146295_m + 1));
                }
                else {
                    RenderUtils.doubleBlit(this.panoPos, 0.0, 1.0f, 1.0f, wfinal, this.field_146295_m + 1);
                }
            }
        }
        GlStateManager.func_179084_k();
        if (this.backgroundAnimation != null) {
            final boolean b = this.backgroundAnimation.isStretchedToStreensize();
            final int wOri = this.backgroundAnimation.getWidth();
            final int hOri = this.backgroundAnimation.getHeight();
            final int xOri = this.backgroundAnimation.getPosX();
            final int yOri = this.backgroundAnimation.getPosY();
            if (!this.keepBackgroundAspectRatio) {
                this.backgroundAnimation.setStretchImageToScreensize(true);
            }
            else {
                final double ratio2 = wOri / (double)hOri;
                final int wfinal2 = (int)(this.field_146295_m * ratio2);
                final int screenCenterX2 = this.field_146294_l / 2;
                if (wfinal2 < this.field_146294_l) {
                    this.backgroundAnimation.setStretchImageToScreensize(true);
                }
                else {
                    this.backgroundAnimation.setWidth(wfinal2 + 1);
                    this.backgroundAnimation.setHeight(this.field_146295_m + 1);
                    this.backgroundAnimation.setPosX(screenCenterX2 - wfinal2 / 2);
                    this.backgroundAnimation.setPosY(0);
                }
            }
            this.backgroundAnimation.render();
            this.backgroundAnimation.setWidth(wOri);
            this.backgroundAnimation.setHeight(hOri);
            this.backgroundAnimation.setPosX(xOri);
            this.backgroundAnimation.setPosY(yOri);
            this.backgroundAnimation.setStretchImageToScreensize(b);
        }
        if (this.backgroundPanorama != null) {
            this.backgroundPanorama.render();
        }
        if (this.backgroundSlideshow != null) {
            final int sw = this.backgroundSlideshow.width;
            final int sh = this.backgroundSlideshow.height;
            final int sx = this.backgroundSlideshow.x;
            final int sy = this.backgroundSlideshow.y;
            if (!this.keepBackgroundAspectRatio) {
                this.backgroundSlideshow.width = this.field_146294_l + 1;
                this.backgroundSlideshow.height = this.field_146295_m + 1;
                this.backgroundSlideshow.x = 0;
            }
            else {
                final double ratio3 = sw / (double)sh;
                final int wfinal3 = (int)(this.field_146295_m * ratio3);
                final int screenCenterX3 = this.field_146294_l / 2;
                if (wfinal3 < this.field_146294_l) {
                    this.backgroundSlideshow.width = this.field_146294_l + 1;
                    this.backgroundSlideshow.height = this.field_146295_m + 1;
                    this.backgroundSlideshow.x = 0;
                }
                else {
                    this.backgroundSlideshow.width = wfinal3 + 1;
                    this.backgroundSlideshow.height = this.field_146295_m + 1;
                    this.backgroundSlideshow.x = screenCenterX3 - wfinal3 / 2;
                }
            }
            this.backgroundSlideshow.y = 0;
            this.backgroundSlideshow.render();
            this.backgroundSlideshow.width = sw;
            this.backgroundSlideshow.height = sh;
            this.backgroundSlideshow.x = sx;
            this.backgroundSlideshow.y = sy;
        }
        if (this.customMenuBackground != null) {
            this.customMenuBackground.render(this, this.keepBackgroundAspectRatio);
        }
    }
    
    public boolean isFocused(final LayoutElement object) {
        return !PopupHandler.isPopupActive() && this.focusedObjects.contains(object);
    }
    
    public void setObjectFocused(final LayoutElement object, final boolean focused, final boolean ignoreBlockedFocusChange) {
        if (this.isFocusChangeBlocked() && !ignoreBlockedFocusChange) {
            return;
        }
        if (!this.content.contains(object)) {
            return;
        }
        if (focused) {
            if (!this.focusedObjects.contains(object)) {
                this.focusedObjects.add(object);
            }
        }
        else if (this.focusedObjects.contains(object)) {
            this.focusedObjects.remove(object);
        }
    }
    
    public boolean isObjectFocused() {
        return !this.focusedObjects.isEmpty();
    }
    
    public boolean isFocusedHovered() {
        for (final LayoutElement o : this.focusedObjects) {
            if (o.isHovered()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isFocusedDragged() {
        for (final LayoutElement o : this.focusedObjects) {
            if (o.isDragged()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isFocusedGrabberPressed() {
        for (final LayoutElement o : this.focusedObjects) {
            if (o.isGrabberPressed()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isFocusedGettingResized() {
        for (final LayoutElement o : this.focusedObjects) {
            if (o.isGettingResized()) {
                return true;
            }
        }
        return false;
    }
    
    public List<LayoutElement> getFocusedObjects() {
        final List<LayoutElement> l = new ArrayList<LayoutElement>();
        l.addAll(this.focusedObjects);
        return l;
    }
    
    public void clearFocusedObjects() {
        if (this.multiselectRightclickMenu != null) {
            this.multiselectRightclickMenu.closeMenu();
        }
        this.focusedObjects.clear();
    }
    
    public boolean isContentHovered() {
        for (final LayoutElement o : this.content) {
            if (o.isHovered()) {
                return true;
            }
        }
        return false;
    }
    
    public LayoutElement moveUp(final LayoutElement o) {
        LayoutElement movedAbove = null;
        try {
            if (this.content.contains(o)) {
                final List<LayoutElement> l = new ArrayList<LayoutElement>();
                final int index = this.content.indexOf(o);
                int i = 0;
                if (index < this.content.size() - 1) {
                    for (final LayoutElement o2 : this.content) {
                        if (o2 != o) {
                            l.add(o2);
                            if (i == index + 1) {
                                movedAbove = o2;
                                l.add(o);
                            }
                        }
                        ++i;
                    }
                    this.newContentMove = l;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return movedAbove;
    }
    
    public LayoutElement moveDown(final LayoutElement o) {
        LayoutElement movedBehind = null;
        try {
            if (this.content.contains(o)) {
                final List<LayoutElement> l = new ArrayList<LayoutElement>();
                final int index = this.content.indexOf(o);
                int i = 0;
                if (index > 0) {
                    for (final LayoutElement o2 : this.content) {
                        if (o2 != o) {
                            if (i == index - 1) {
                                l.add(o);
                                movedBehind = o2;
                            }
                            l.add(o2);
                        }
                        ++i;
                    }
                    if (!(movedBehind instanceof LayoutVanillaButton)) {
                        this.newContentMove = l;
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return movedBehind;
    }
    
    protected void setButtonTexturesForFocusedObjects() {
        final MenuHandlerBase.ButtonCustomizationContainer cc = new MenuHandlerBase.ButtonCustomizationContainer();
        final ButtonBackgroundPopup pop = new ButtonBackgroundPopup(this, cc, () -> {
            this.history.saveSnapshot(this.history.createSnapshot());
            this.focusedObjectsCache.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final LayoutElement o = iterator.next();
                if (o instanceof LayoutVanillaButton) {
                    final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                    vb.customizationContainer.normalBackground = cc.normalBackground;
                    vb.customizationContainer.hoverBackground = cc.hoverBackground;
                    vb.customizationContainer.loopAnimation = cc.loopAnimation;
                    vb.customizationContainer.restartAnimationOnHover = cc.restartAnimationOnHover;
                }
                else if (o instanceof LayoutButton) {
                    final LayoutButton lb = (LayoutButton)o;
                    lb.customizationContainer.normalBackground = cc.normalBackground;
                    lb.customizationContainer.hoverBackground = cc.hoverBackground;
                    lb.customizationContainer.loopAnimation = cc.loopAnimation;
                    lb.customizationContainer.restartAnimationOnHover = cc.restartAnimationOnHover;
                }
                else {
                    continue;
                }
            }
            return;
        });
        pop.saveSnapshots = false;
        PopupHandler.displayPopup((Popup)pop);
    }
    
    protected void addTexture(String path) {
        final File home = Minecraft.func_71410_x().field_71412_D;
        if (path == null) {
            return;
        }
        if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
            path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
            if (path.startsWith("\\") || path.startsWith("/")) {
                path = path.substring(1);
            }
        }
        final File f = new File(Minecraft.func_71410_x().field_71412_D, path);
        final String filename = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
        if (f.exists()) {
            if (filename.equals(f.getName())) {
                this.history.saveSnapshot(this.history.createSnapshot());
                final PropertiesSection sec = new PropertiesSection("customization");
                sec.addEntry("action", "addtexture");
                sec.addEntry("path", path);
                sec.addEntry("height", "100");
                sec.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
                final TextureCustomizationItem i = new TextureCustomizationItem(sec);
                this.addContent(new LayoutTexture(i, this));
            }
            else {
                displayNotification(Locals.localize("helper.creator.textures.invalidcharacters", new String[0]), "", "", "", "", "", "");
            }
        }
        else {
            displayNotification("§c§l" + Locals.localize("helper.creator.invalidimage.title", new String[0]), "", Locals.localize("helper.creator.invalidimage.desc", new String[0]), "", "", "", "", "", "");
        }
    }
    
    protected void addWebTexture(final String url) {
        this.history.saveSnapshot(this.history.createSnapshot());
        final PropertiesSection s = new PropertiesSection("customization");
        s.addEntry("action", "addwebtexture");
        s.addEntry("url", url);
        s.addEntry("height", "100");
        s.addEntry("width", "100");
        s.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
        this.addContent(new LayoutWebTexture(new WebTextureCustomizationItem(s), this));
    }
    
    protected void addSlideshow(final String name) {
        if (name == null) {
            return;
        }
        if (SlideshowHandler.slideshowExists(name)) {
            this.history.saveSnapshot(this.history.createSnapshot());
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "addslideshow");
            s.addEntry("name", name);
            s.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
            final SlideshowCustomizationItem i = new SlideshowCustomizationItem(s);
            final int w = SlideshowHandler.getSlideshow(name).width;
            final int h = SlideshowHandler.getSlideshow(name).height;
            final double ratio = w / (double)h;
            i.setHeight(100);
            i.setWidth((int)(i.getHeight() * ratio));
            this.addContent(new LayoutSlideshow(i, this));
        }
        else {
            displayNotification(Locals.localize("helper.creator.slideshownotfound", new String[0]), "", "", "", "");
        }
    }
    
    protected void addShape(final ShapeCustomizationItem.Shape shape) {
        final PropertiesSection s = new PropertiesSection("customization");
        s.addEntry("action", "addshape");
        s.addEntry("shape", shape.name);
        s.addEntry("width", "100");
        s.addEntry("height", "100");
        s.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
        this.history.saveSnapshot(this.history.createSnapshot());
        this.addContent(new LayoutShape(new ShapeCustomizationItem(s), this));
    }
    
    protected void addMultiSplashText(String path) {
        final File home = Minecraft.func_71410_x().field_71412_D;
        if (path == null) {
            return;
        }
        if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
            path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
            if (path.startsWith("\\") || path.startsWith("/")) {
                path = path.substring(1);
            }
        }
        final File f = new File(Minecraft.func_71410_x().field_71412_D, path);
        if (f.exists() && f.getPath().toLowerCase().endsWith(".txt")) {
            this.history.saveSnapshot(this.history.createSnapshot());
            final PropertiesSection sec = new PropertiesSection("customization");
            sec.addEntry("action", "addsplash");
            sec.addEntry("splashfilepath", path);
            sec.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
            final SplashTextCustomizationItem i = new SplashTextCustomizationItem(sec);
            this.addContent(new LayoutSplashText(i, this));
        }
        else {
            displayNotification(Locals.localize("helper.creator.error.invalidfile", new String[0]));
        }
    }
    
    protected void addSingleSplashText(final String content) {
        if (content == null) {
            return;
        }
        if (!content.replace(" ", "").equals("")) {
            this.history.saveSnapshot(this.history.createSnapshot());
            final PropertiesSection sec = new PropertiesSection("customization");
            sec.addEntry("action", "addsplash");
            sec.addEntry("text", content);
            sec.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
            final SplashTextCustomizationItem i = new SplashTextCustomizationItem(sec);
            this.addContent(new LayoutSplashText(i, this));
        }
        else {
            displayNotification("§c§l" + Locals.localize("helper.creator.texttooshort.title", new String[0]), "", Locals.localize("helper.creator.texttooshort.desc", new String[0]), "", "", "", "");
        }
    }
    
    protected void addPlayerEntity() {
        if (FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false)) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "addentity");
            final LayoutPlayerEntity e = new LayoutPlayerEntity(new PlayerEntityCustomizationItem(s), this);
            e.setX(e.getWidth());
            e.setY(e.getHeight());
            this.history.saveSnapshot(this.history.createSnapshot());
            this.addContent(e);
        }
    }
    
    protected void addAnimation(final String name) {
        if (name == null) {
            return;
        }
        if (AnimationHandler.animationExists(name)) {
            this.history.saveSnapshot(this.history.createSnapshot());
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "addanimation");
            s.addEntry("name", name);
            s.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
            final AnimationCustomizationItem i = new AnimationCustomizationItem(s);
            final int w = AnimationHandler.getAnimation(name).getWidth();
            final int h = AnimationHandler.getAnimation(name).getHeight();
            final double ratio = w / (double)h;
            i.setHeight(100);
            i.setWidth((int)(i.getHeight() * ratio));
            AnimationHandler.getAnimation(name).resetAnimation();
            this.addContent(new LayoutAnimation(i, this));
        }
        else {
            displayNotification("§c§l" + Locals.localize("helper.creator.animationnotfound.title", new String[0]), "", Locals.localize("helper.creator.animationnotfound.desc", new String[0]), "", "", "");
        }
    }
    
    protected void addButton(final String label) {
        if (label == null) {
            return;
        }
        this.history.saveSnapshot(this.history.createSnapshot());
        int w = 100;
        if (Minecraft.func_71410_x().field_71466_p.func_78256_a(label) + 10 > w) {
            w = Minecraft.func_71410_x().field_71466_p.func_78256_a(label) + 10;
        }
        final LayoutButton b = new LayoutButton(new MenuHandlerBase.ButtonCustomizationContainer(), w, 20, label, null, this);
        b.object.posY = (int)(this.ui.bar.getHeight() * UIBase.getUIScale());
        this.addContent(b);
    }
    
    protected void addWebText(final String url) {
        this.history.saveSnapshot(this.history.createSnapshot());
        final PropertiesSection s = new PropertiesSection("customization");
        s.addEntry("action", "addwebtext");
        s.addEntry("url", url);
        s.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
        this.addContent(new LayoutWebString(new WebStringCustomizationItem(s), this));
    }
    
    protected void addText(final String text) {
        if (text == null) {
            return;
        }
        if (text.length() > 0) {
            this.history.saveSnapshot(this.history.createSnapshot());
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "addtext");
            s.addEntry("value", StringUtils.convertFormatCodes(text, "&", "§"));
            s.addEntry("y", "" + (int)(this.ui.bar.getHeight() * UIBase.getUIScale()));
            final StringCustomizationItem i = new StringCustomizationItem(s);
            this.addContent(new LayoutString(i, this));
        }
        else {
            displayNotification("§c§l" + Locals.localize("helper.creator.texttooshort.title", new String[0]), "", Locals.localize("helper.creator.texttooshort.desc", new String[0]), "", "", "", "");
        }
    }
    
    protected void addAudio(String path) {
        if (path != null) {
            final File home = Minecraft.func_71410_x().field_71412_D;
            if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
                if (path.startsWith("\\") || path.startsWith("/")) {
                    path = path.substring(1);
                }
            }
            final File f = new File(Minecraft.func_71410_x().field_71412_D, path);
            if (f.exists() && f.isFile() && f.getName().endsWith(".wav")) {
                if (!this.audio.containsKey(path)) {
                    this.history.saveSnapshot(this.history.createSnapshot());
                    MenuCustomization.registerSound(path, path);
                    SoundHandler.playSound(path);
                    this.audio.put(path, false);
                }
                else {
                    displayNotification("§c§l" + Locals.localize("helper.creator.audioalreadyloaded.title", new String[0]), "", Locals.localize("helper.creator.audioalreadyloaded.desc", new String[0]), "", "", "", "", "", "");
                }
            }
            else {
                displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "", "");
            }
        }
    }
    
    public void setBackgroundAnimations(final String... names) {
        if (names != null && names.length > 0) {
            for (final String s : names) {
                if (AnimationHandler.animationExists(s) && !this.backgroundAnimationNames.contains(s)) {
                    this.backgroundAnimationNames.add(s);
                }
            }
            if (!this.backgroundAnimationNames.isEmpty()) {
                this.history.saveSnapshot(this.history.createSnapshot());
                this.backgroundPanorama = null;
                this.backgroundSlideshow = null;
                this.backgroundTexture = null;
                this.customMenuBackground = null;
                if (this.backgroundAnimation != null) {
                    ((AdvancedAnimation)this.backgroundAnimation).stopAudio();
                }
                (this.backgroundAnimation = AnimationHandler.getAnimation(this.backgroundAnimationNames.get(0))).resetAnimation();
            }
        }
        if (names == null) {
            if (this.backgroundAnimation != null) {
                this.history.saveSnapshot(this.history.createSnapshot());
                ((AdvancedAnimation)this.backgroundAnimation).stopAudio();
            }
            this.backgroundAnimation = null;
            this.backgroundAnimationNames.clear();
        }
    }
    
    public void setBackgroundTexture(String path) {
        if (path != null) {
            final File home = Minecraft.func_71410_x().field_71412_D;
            if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
                if (path.startsWith("\\") || path.startsWith("/")) {
                    path = path.substring(1);
                }
            }
            final File f = new File(Minecraft.func_71410_x().field_71412_D, path);
            final String filename = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
            if (f.exists() && f.isFile() && (f.getName().toLowerCase().endsWith(".jpg") || f.getName().toLowerCase().endsWith(".jpeg") || f.getName().toLowerCase().endsWith(".png"))) {
                if (filename.equals(f.getName())) {
                    this.history.saveSnapshot(this.history.createSnapshot());
                    this.backgroundTexture = TextureHandler.getResource(Minecraft.func_71410_x().field_71412_D.getPath() + "/" + path);
                    this.backgroundTexturePath = path;
                    if (this.backgroundAnimation != null) {
                        ((AdvancedAnimation)this.backgroundAnimation).stopAudio();
                    }
                    this.backgroundAnimation = null;
                    this.backgroundAnimationNames.clear();
                    this.backgroundPanorama = null;
                    this.backgroundSlideshow = null;
                    this.customMenuBackground = null;
                }
                else {
                    displayNotification(Locals.localize("helper.creator.textures.invalidcharacters", new String[0]), "", "", "", "", "", "");
                }
            }
            else {
                displayNotification("§c§l" + Locals.localize("helper.creator.invalidimage.title", new String[0]), "", Locals.localize("helper.creator.invalidimage.desc", new String[0]), "", "", "", "", "", "");
            }
        }
    }
    
    protected void deleteFocusedObjects() {
        final List<LayoutElement> l = new ArrayList<LayoutElement>();
        l.addAll(this.focusedObjects);
        if (!l.isEmpty()) {
            if (l.size() == 1) {
                if (l.get(0).isDestroyable()) {
                    l.get(0).destroyObject();
                }
                else {
                    displayNotification("§c§l" + Locals.localize("helper.creator.cannotdelete.title", new String[0]), "", Locals.localize("helper.creator.cannotdelete.desc", new String[0]), "", "", "");
                }
            }
            if (l.size() > 1) {
                if (FancyMenu.config.getOrDefault("editordeleteconfirmation", (Object)true)) {
                    PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                        if (call) {
                            this.deleteContentQueue.addAll(l);
                        }
                    }, new String[] { "§c§l" + Locals.localize("helper.creator.messages.sure", new String[0]), "", Locals.localize("helper.creator.deleteselectedobjects", new String[0]), "", "", "", "", "" }));
                }
                else {
                    this.deleteContentQueue.addAll(l);
                }
            }
        }
    }
    
    public GuiScreen getScreenToCustomize() {
        return this.screen;
    }
    
    public String getScreenToCustomizeIdentifier() {
        if (!(this.screen instanceof CustomGuiBase)) {
            return this.screen.getClass().getName();
        }
        return ((CustomGuiBase)this.screen).getIdentifier();
    }
    
    public boolean isFocusChangeBlocked() {
        return this.activeElementContextMenu != null || (this.propertiesRightclickMenu != null && this.propertiesRightclickMenu.isOpen()) || (this.multiselectRightclickMenu != null && this.multiselectRightclickMenu.isOpen());
    }
    
    public LayoutElement getTopHoverObject() {
        return this.topObject;
    }
    
    public LayoutElement getElementByActionId(final String actionId) {
        for (final LayoutElement e : this.content) {
            if (e instanceof LayoutVanillaButton) {
                final String id = "vanillabtn:" + ((LayoutVanillaButton)e).button.getId();
                String compId = null;
                if (((LayoutVanillaButton)e).button.getCompatibilityId() != null) {
                    compId = "vanillabtn:" + ((LayoutVanillaButton)e).button.getCompatibilityId();
                }
                if (id.equals(actionId) || (compId != null && compId.equals(actionId))) {
                    return e;
                }
                continue;
            }
            else {
                if (e.object.getActionId().equals(actionId)) {
                    return e;
                }
                continue;
            }
        }
        return null;
    }
    
    public void saveLayout() {
        if (this instanceof PreloadedLayoutEditorScreen && ((PreloadedLayoutEditorScreen)this).single != null) {
            if (!CustomizationHelper.saveLayoutTo(this.getAllProperties(), ((PreloadedLayoutEditorScreen)this).single)) {
                this.saveLayoutAs();
            }
            else {
                final EditHistory.Snapshot snap = this.history.createSnapshot();
                final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
                l.add(snap.snapshot);
                final PreloadedLayoutEditorScreen neweditor = new PreloadedLayoutEditorScreen(this.screen, l);
                neweditor.history = this.history;
                neweditor.oriscale = this.oriscale;
                this.history.editor = neweditor;
                neweditor.single = ((PreloadedLayoutEditorScreen)this).single;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)neweditor);
            }
        }
        else {
            this.saveLayoutAs();
        }
    }
    
    public void saveLayoutAs() {
        PopupHandler.displayPopup((Popup)new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("helper.editor.ui.layout.saveas.entername", new String[0]), CharacterFilter.getBasicFilenameCharacterFilter(), 240, call -> {
            try {
                if (call != null && call.length() > 0) {
                    final String file = FancyMenu.getCustomizationPath().getAbsolutePath().replace("\\", "/") + "/" + call + ".txt";
                    final File f = new File(file);
                    if (!f.exists()) {
                        if (!CustomizationHelper.saveLayoutTo(this.getAllProperties(), file)) {
                            new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.editor.ui.layout.saveas.failed", new String[0]) });
                            final FMNotificationPopup fmNotificationPopup;
                            PopupHandler.displayPopup((Popup)fmNotificationPopup);
                        }
                        else {
                            final EditHistory.Snapshot snap = this.history.createSnapshot();
                            final ArrayList<PropertiesSet> l = new ArrayList<PropertiesSet>();
                            l.add(snap.snapshot);
                            final PreloadedLayoutEditorScreen neweditor = new PreloadedLayoutEditorScreen(this.screen, l);
                            neweditor.history = this.history;
                            neweditor.oriscale = this.oriscale;
                            this.history.editor = neweditor;
                            neweditor.single = file;
                            Minecraft.func_71410_x().func_147108_a((GuiScreen)neweditor);
                        }
                    }
                    else {
                        new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.editor.ui.layout.saveas.failed", new String[0]) });
                        final FMNotificationPopup fmNotificationPopup2;
                        PopupHandler.displayPopup((Popup)fmNotificationPopup2);
                    }
                }
                else {
                    new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.editor.ui.layout.saveas.failed", new String[0]) });
                    final FMNotificationPopup fmNotificationPopup3;
                    PopupHandler.displayPopup((Popup)fmNotificationPopup3);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
                new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.editor.ui.layout.saveas.failed", new String[0]) });
                final FMNotificationPopup fmNotificationPopup4;
                PopupHandler.displayPopup((Popup)fmNotificationPopup4);
            }
        }));
    }
    
    public void copySelectedElements() {
        final List<LayoutElement> l = this.getFocusedObjects();
        LayoutEditorScreen.COPIED_ELEMENT_CACHE.clear();
        for (final LayoutElement e : l) {
            LayoutEditorScreen.COPIED_ELEMENT_CACHE.addAll(e.getProperties());
        }
    }
    
    public void pasteElements() {
        if (!LayoutEditorScreen.COPIED_ELEMENT_CACHE.isEmpty()) {
            final PropertiesSet set = new PropertiesSet("menu");
            for (final PropertiesSection s : LayoutEditorScreen.COPIED_ELEMENT_CACHE) {
                set.addProperties(s);
                if (s.hasEntry("actionid") && s.getSectionType().equalsIgnoreCase("customization")) {
                    s.removeEntry("actionid");
                    s.addEntry("actionid", MenuCustomization.generateRandomActionId());
                }
            }
            final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
            l.add(set);
            final PreloadedLayoutEditorScreen pe = new PreloadedLayoutEditorScreen(new CustomGuiBase("", "", false, null, null), l);
            pe.func_73866_w_();
            for (final LayoutElement e : pe.content) {
                e.handler = this;
                final CustomizationItemBase object = e.object;
                ++object.posX;
            }
            this.history.saveSnapshot(this.history.createSnapshot());
            this.newContentPaste.addAll(pe.content);
            this.postRenderTasks.add(new Runnable() {
                @Override
                public void run() {
                    LayoutEditorScreen.this.func_73866_w_();
                    LayoutEditorScreen.this.focusedObjects.clear();
                    LayoutEditorScreen.this.focusedObjectsCache.clear();
                    LayoutEditorScreen.this.focusedObjects.addAll(pe.content);
                }
            });
        }
    }
    
    public boolean isUniversalLayout() {
        return this.screen instanceof CustomGuiBase && ((CustomGuiBase)this.screen).getIdentifier().equals("%fancymenu:universal_layout%");
    }
    
    protected void handleActiveElementContextMenu() {
        if (this.activeElementContextMenu != null) {
            if ((MouseInput.isLeftMouseDown() || MouseInput.isRightMouseDown()) && !this.activeElementContextMenu.isHovered()) {
                this.activeElementContextMenu.closeMenu();
                this.activeElementContextMenu = null;
            }
            if (this.activeElementContextMenu != null && !this.activeElementContextMenu.isOpen()) {
                this.activeElementContextMenu = null;
            }
        }
        if (this.activeElementContextMenu == null && MouseInput.isRightMouseDown()) {
            for (final LayoutElement e : this.content) {
                if (e.rightclickMenu != null && e.isRightClicked() && this.isFocused(e) && this.getFocusedObjects().size() == 1) {
                    this.activeElementContextMenu = e.rightclickMenu;
                    UIBase.openScaledContextMenuAtMouse(e.rightclickMenu);
                    e.hoveredLayers.clear();
                    for (final LayoutElement o : this.content) {
                        if (o.isHovered()) {
                            e.hoveredLayers.add(o);
                        }
                    }
                }
            }
        }
    }
    
    public void resetActiveElementContextMenu() {
        if (this.activeElementContextMenu != null) {
            this.activeElementContextMenu.closeMenu();
            this.activeElementContextMenu = null;
        }
    }
    
    public FMContextMenu getActiveElementContextMenu() {
        return this.activeElementContextMenu;
    }
    
    protected static void onShortcutPressed(final KeyboardData d) {
        final GuiScreen c = Minecraft.func_71410_x().field_71462_r;
        if (c instanceof LayoutEditorScreen) {
            if (d.keycode == 46 && KeyboardHandler.isCtrlPressed() && !PopupHandler.isPopupActive()) {
                ((LayoutEditorScreen)c).copySelectedElements();
            }
            if (d.keycode == 47 && KeyboardHandler.isCtrlPressed() && !PopupHandler.isPopupActive()) {
                ((LayoutEditorScreen)c).pasteElements();
            }
            if (d.keycode == 31 && KeyboardHandler.isCtrlPressed() && !PopupHandler.isPopupActive()) {
                ((LayoutEditorScreen)c).saveLayout();
            }
            if (d.keycode == 44 && KeyboardHandler.isCtrlPressed()) {
                ((LayoutEditorScreen)c).history.stepBack();
            }
            if (d.keycode == 21 && KeyboardHandler.isCtrlPressed()) {
                ((LayoutEditorScreen)c).history.stepForward();
            }
            if (d.keycode == 34 && KeyboardHandler.isCtrlPressed()) {
                try {
                    if (FancyMenu.config.getOrDefault("showgrid", (Object)false)) {
                        FancyMenu.config.setValue("showgrid", Boolean.valueOf(false));
                    }
                    else {
                        FancyMenu.config.setValue("showgrid", Boolean.valueOf(true));
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            if (((LayoutEditorScreen)c).isObjectFocused() && !PopupHandler.isPopupActive() && d.keycode == 211) {
                ((LayoutEditorScreen)c).deleteFocusedObjects();
            }
        }
    }
    
    protected static void onArrowKeysPressed(final KeyboardData d) {
        final GuiScreen c = Minecraft.func_71410_x().field_71462_r;
        if (c instanceof LayoutEditorScreen && ((LayoutEditorScreen)c).isObjectFocused() && !PopupHandler.isPopupActive()) {
            if (d.keycode != 203 && d.keycode != 205 && d.keycode != 200 && d.keycode != 208) {
                return;
            }
            final EditHistory.Snapshot snap = ((LayoutEditorScreen)c).history.createSnapshot();
            boolean saveSnap = false;
            for (final LayoutElement o : ((LayoutEditorScreen)c).focusedObjects) {
                if (o instanceof LayoutVanillaButton && o.object.orientation.equals("original")) {
                    ((LayoutVanillaButton)o).displaySetOrientationNotification();
                }
                else {
                    if (d.keycode == 203) {
                        saveSnap = true;
                        o.setX(o.object.posX - 1);
                    }
                    if (d.keycode == 205) {
                        saveSnap = true;
                        o.setX(o.object.posX + 1);
                    }
                    if (d.keycode == 200) {
                        saveSnap = true;
                        o.setY(o.object.posY - 1);
                    }
                    if (d.keycode != 208) {
                        continue;
                    }
                    saveSnap = true;
                    o.setY(o.object.posY + 1);
                }
            }
            if (saveSnap) {
                ((LayoutEditorScreen)c).history.saveSnapshot(snap);
            }
        }
    }
    
    public static void displayNotification(final String... strings) {
        PopupHandler.displayPopup((Popup)new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, strings));
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/LayoutEditorScreen");
        LayoutEditorScreen.isActive = false;
        COPIED_ELEMENT_CACHE = new ArrayList<PropertiesSection>();
        LayoutEditorScreen.initDone = false;
    }
}
