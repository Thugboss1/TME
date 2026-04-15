// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import java.util.Map;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayer;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutVanillaButton;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayerRegistry;
import de.keksuccino.fancymenu.api.item.CustomizationItemRegistry;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutSplashText;
import de.keksuccino.fancymenu.menu.fancy.item.SplashTextCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutShape;
import de.keksuccino.fancymenu.menu.fancy.item.ShapeCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutSlideshow;
import de.keksuccino.fancymenu.menu.fancy.item.SlideshowCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutPlayerEntity;
import de.keksuccino.fancymenu.menu.fancy.item.playerentity.PlayerEntityCustomizationItem;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.konkrete.sound.SoundHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutButton;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.fancy.item.ButtonCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutAnimation;
import de.keksuccino.fancymenu.menu.fancy.item.AnimationCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutWebTexture;
import de.keksuccino.fancymenu.menu.fancy.item.WebTextureCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutTexture;
import de.keksuccino.fancymenu.menu.fancy.item.TextureCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutWebString;
import de.keksuccino.fancymenu.menu.fancy.item.WebStringCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutString;
import de.keksuccino.fancymenu.menu.fancy.item.StringCustomizationItem;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.api.background.MenuBackgroundTypeRegistry;
import de.keksuccino.konkrete.resources.TextureHandler;
import net.minecraft.client.Minecraft;
import java.io.File;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.fancymenu.menu.panorama.PanoramaHandler;
import de.keksuccino.fancymenu.menu.button.ButtonCache;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.Collection;
import java.util.Arrays;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSet;
import java.util.List;

public class PreloadedLayoutEditorScreen extends LayoutEditorScreen
{
    public String single;
    private boolean audioInit;
    protected List<PropertiesSet> cachedProperties;
    protected boolean isPreLoadedInitialized;
    
    public PreloadedLayoutEditorScreen(final GuiScreen screenToCustomize, final List<PropertiesSet> properties) {
        super(screenToCustomize);
        this.audioInit = false;
        this.cachedProperties = new ArrayList<PropertiesSet>();
        this.isPreLoadedInitialized = false;
        this.cachedProperties = properties;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (!this.isPreLoadedInitialized) {
            this.isPreLoadedInitialized = true;
            this.initPreLoaded();
        }
    }
    
    protected void initPreLoaded() {
        final List<LayoutElement> con = new ArrayList<LayoutElement>();
        if (this.cachedProperties.size() == 1) {
            List<PropertiesSection> l = this.cachedProperties.get(0).getPropertiesOfType("customization-meta");
            if (l.isEmpty()) {
                l = this.cachedProperties.get(0).getPropertiesOfType("type-meta");
            }
            if (!l.isEmpty()) {
                final PropertiesSection meta = l.get(0);
                this.requiredmods = meta.getEntryValue("requiredmods");
                this.minimumFM = meta.getEntryValue("minimumfmversion");
                this.maximumFM = meta.getEntryValue("maximumfmversion");
                this.minimumMC = meta.getEntryValue("minimummcversion");
                this.maximumMC = meta.getEntryValue("maximummcversion");
                this.layoutWideLoadingRequirementContainer = LoadingRequirementContainer.deserializeRequirementContainer(meta);
                final String ulWhitelist = meta.getEntryValue("universal_layout_whitelist");
                if (ulWhitelist != null && ulWhitelist.contains(";")) {
                    this.universalLayoutWhitelist.addAll(Arrays.asList(ulWhitelist.split("[;]")));
                }
                final String ulBlacklist = meta.getEntryValue("universal_layout_blacklist");
                if (ulBlacklist != null && ulBlacklist.contains(";")) {
                    this.universalLayoutBlacklist.addAll(Arrays.asList(ulBlacklist.split("[;]")));
                }
                final String ranMode = meta.getEntryValue("randommode");
                if (ranMode != null && ranMode.equalsIgnoreCase("true")) {
                    this.randomMode = true;
                }
                final String ranModeGroup = meta.getEntryValue("randomgroup");
                if (ranModeGroup != null && MathUtils.isInteger(ranModeGroup)) {
                    this.randomGroup = ranModeGroup;
                }
                final String ranModeFirstTime = meta.getEntryValue("randomonlyfirsttime");
                if (ranModeFirstTime != null && ranModeFirstTime.equalsIgnoreCase("true")) {
                    this.randomOnlyFirstTime = true;
                }
                final String order = meta.getEntryValue("renderorder");
                if (order != null && order.equalsIgnoreCase("background")) {
                    this.renderorder = "background";
                }
                String biggerthanwidth = meta.getEntryValue("biggerthanwidth");
                if (biggerthanwidth != null) {
                    biggerthanwidth = biggerthanwidth.replace(" ", "");
                    if (MathUtils.isInteger(biggerthanwidth)) {
                        final int i = Integer.parseInt(biggerthanwidth);
                        this.biggerThanWidth = i;
                    }
                }
                String biggerthanheight = meta.getEntryValue("biggerthanheight");
                if (biggerthanheight != null) {
                    biggerthanheight = biggerthanheight.replace(" ", "");
                    if (MathUtils.isInteger(biggerthanheight)) {
                        final int j = Integer.parseInt(biggerthanheight);
                        this.biggerThanHeight = j;
                    }
                }
                String smallerthanwidth = meta.getEntryValue("smallerthanwidth");
                if (smallerthanwidth != null) {
                    smallerthanwidth = smallerthanwidth.replace(" ", "");
                    if (MathUtils.isInteger(smallerthanwidth)) {
                        final int k = Integer.parseInt(smallerthanwidth);
                        this.smallerThanWidth = k;
                    }
                }
                String smallerthanheight = meta.getEntryValue("smallerthanheight");
                if (smallerthanheight != null) {
                    smallerthanheight = smallerthanheight.replace(" ", "");
                    if (MathUtils.isInteger(smallerthanheight)) {
                        final int m = Integer.parseInt(smallerthanheight);
                        this.smallerThanHeight = m;
                    }
                }
                final String biggerthan = meta.getEntryValue("biggerthan");
                if (biggerthan != null && biggerthan.toLowerCase().contains("x")) {
                    final String wRaw = biggerthan.replace(" ", "").split("[x]", 2)[0];
                    final String hRaw = biggerthan.replace(" ", "").split("[x]", 2)[1];
                    if (MathUtils.isInteger(wRaw) && MathUtils.isInteger(hRaw)) {
                        this.biggerThanWidth = Integer.parseInt(wRaw);
                        this.biggerThanHeight = Integer.parseInt(hRaw);
                    }
                }
                final String smallerthan = meta.getEntryValue("smallerthan");
                if (smallerthan != null && smallerthan.toLowerCase().contains("x")) {
                    final String wRaw2 = smallerthan.replace(" ", "").split("[x]", 2)[0];
                    final String hRaw2 = smallerthan.replace(" ", "").split("[x]", 2)[1];
                    if (MathUtils.isInteger(wRaw2) && MathUtils.isInteger(hRaw2)) {
                        this.smallerThanWidth = Integer.parseInt(wRaw2);
                        this.smallerThanHeight = Integer.parseInt(hRaw2);
                    }
                }
                final String filePath = meta.getEntryValue("path");
                if (filePath != null) {
                    this.single = filePath;
                }
            }
        }
        final List<PropertiesSection> deepCustomizationSecs = new ArrayList<PropertiesSection>();
        for (final PropertiesSet s : this.cachedProperties) {
            for (final PropertiesSection sec : s.getPropertiesOfType("customization")) {
                final String action = sec.getEntryValue("action");
                if (action != null) {
                    final String identifier = sec.getEntryValue("identifier");
                    ButtonData b = null;
                    if (identifier != null) {
                        if (identifier.contains("%") && identifier.contains("=")) {
                            final String id = identifier.split("[=]", 2)[1].replace("%", "").replace(" ", "");
                            if (MathUtils.isInteger(id)) {
                                b = ButtonCache.getButtonForId(Integer.parseInt(id));
                            }
                            else if (id.startsWith("button_compatibility_id:")) {
                                b = ButtonCache.getButtonForCompatibilityId(id);
                            }
                            else {
                                b = ButtonCache.getButtonForKey(identifier);
                            }
                        }
                        else {
                            b = ButtonCache.getButtonForKey(identifier);
                        }
                    }
                    if (action.equalsIgnoreCase("backgroundoptions")) {
                        final String keepAspect = sec.getEntryValue("keepaspectratio");
                        if (keepAspect != null && keepAspect.equalsIgnoreCase("true")) {
                            this.keepBackgroundAspectRatio = true;
                        }
                    }
                    if (action.equalsIgnoreCase("setbackgroundpanorama")) {
                        final String name = sec.getEntryValue("name");
                        if (name != null && PanoramaHandler.panoramaExists(name)) {
                            this.backgroundPanorama = PanoramaHandler.getPanorama(name);
                        }
                    }
                    if (action.equalsIgnoreCase("setbackgroundslideshow")) {
                        final String name = sec.getEntryValue("name");
                        if (name != null && SlideshowHandler.slideshowExists(name)) {
                            this.backgroundSlideshow = SlideshowHandler.getSlideshow(name);
                        }
                    }
                    if (action.equalsIgnoreCase("texturizebackground")) {
                        String value = sec.getEntryValue("path");
                        String pano = sec.getEntryValue("wideformat");
                        if (pano == null) {
                            pano = sec.getEntryValue("panorama");
                        }
                        if (value != null) {
                            String valueFinal;
                            value = (valueFinal = value.replace("\\", "/"));
                            File f = new File(value);
                            if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                valueFinal = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + value;
                                f = new File(valueFinal);
                            }
                            if (f.exists() && f.isFile() && (f.getName().toLowerCase().endsWith(".jpg") || f.getName().toLowerCase().endsWith(".jpeg") || f.getName().toLowerCase().endsWith(".png"))) {
                                this.backgroundTexture = TextureHandler.getResource(valueFinal);
                                this.backgroundTexturePath = value;
                                if (pano != null && pano.equalsIgnoreCase("true")) {
                                    this.panorama = true;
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
                                        this.customMenuBackgroundInputString = inputString;
                                    }
                                    catch (final Exception ex) {
                                        ex.printStackTrace();
                                    }
                                    if (this.customMenuBackground != null) {
                                        this.customMenuBackground.onOpenMenu();
                                    }
                                }
                                else if (backId != null) {
                                    this.customMenuBackground = type.getBackgroundByIdentifier(backId);
                                    if (this.customMenuBackground != null) {
                                        this.customMenuBackground.onOpenMenu();
                                    }
                                }
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("animatebackground")) {
                        final String value = sec.getEntryValue("name");
                        final String random = sec.getEntryValue("random");
                        final String restartOnLoadString = sec.getEntryValue("restart_on_load");
                        if (restartOnLoadString != null && restartOnLoadString.equalsIgnoreCase("true")) {
                            this.restartAnimationBackgroundOnLoad = true;
                        }
                        if (random != null && random.equalsIgnoreCase("true")) {
                            this.randomBackgroundAnimation = true;
                        }
                        if (value != null) {
                            if (value.contains(",")) {
                                for (final String s2 : value.split("[,]")) {
                                    int i2 = 0;
                                    for (final char c : s2.toCharArray()) {
                                        if (c != " ".charAt(0)) {
                                            break;
                                        }
                                        ++i2;
                                    }
                                    if (i2 <= s2.length()) {
                                        final String temp = new StringBuilder(s2.substring(i2)).reverse().toString();
                                        int i3 = 0;
                                        for (final char c2 : temp.toCharArray()) {
                                            if (c2 != " ".charAt(0)) {
                                                break;
                                            }
                                            ++i3;
                                        }
                                        final String name2 = new StringBuilder(temp.substring(i3)).reverse().toString();
                                        if (AnimationHandler.animationExists(name2)) {
                                            this.backgroundAnimationNames.add(name2);
                                        }
                                    }
                                }
                            }
                            else if (AnimationHandler.animationExists(value)) {
                                this.backgroundAnimationNames.add(value);
                            }
                            if (!this.backgroundAnimationNames.isEmpty()) {
                                this.backgroundAnimation = AnimationHandler.getAnimation(this.backgroundAnimationNames.get(0));
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("hidebutton") && b != null) {
                        final LayoutVanillaButton van = this.getVanillaButton(b);
                        van.customizationContainer.isButtonHidden = true;
                    }
                    if (action.equalsIgnoreCase("renamebutton") || action.equalsIgnoreCase("setbuttonlabel")) {
                        final String value = sec.getEntryValue("value");
                        if (value != null && b != null) {
                            final LayoutVanillaButton van2 = this.getVanillaButton(b);
                            van2.customizationContainer.customButtonLabel = value;
                        }
                    }
                    if (action.equalsIgnoreCase("resizebutton")) {
                        final String width = sec.getEntryValue("width");
                        final String height = sec.getEntryValue("height");
                        if (width != null && height != null && MathUtils.isInteger(width) && MathUtils.isInteger(height) && b != null) {
                            final LayoutVanillaButton van3 = this.getVanillaButton(b);
                            final int w = Integer.parseInt(width);
                            final int h = Integer.parseInt(height);
                            van3.object.setWidth(w);
                            van3.object.setHeight(h);
                            van3.object.advancedWidth = sec.getEntryValue("advanced_width");
                            van3.object.advancedHeight = sec.getEntryValue("advanced_height");
                        }
                    }
                    if (action.equalsIgnoreCase("movebutton")) {
                        final String posX = sec.getEntryValue("x");
                        final String posY = sec.getEntryValue("y");
                        final String orientation = sec.getEntryValue("orientation");
                        if (orientation != null && posX != null && posY != null && MathUtils.isInteger(posX) && MathUtils.isInteger(posY) && b != null) {
                            final LayoutVanillaButton van4 = this.getVanillaButton(b);
                            final int x = Integer.parseInt(posX);
                            final int y = Integer.parseInt(posY);
                            van4.object.orientation = orientation;
                            van4.object.orientationElementIdentifier = sec.getEntryValue("orientation_element");
                            van4.object.posX = x;
                            van4.object.posY = y;
                            van4.object.advancedPosX = sec.getEntryValue("advanced_posx");
                            van4.object.advancedPosY = sec.getEntryValue("advanced_posy");
                        }
                    }
                    if (action.equalsIgnoreCase("setbuttontexture") && b != null) {
                        final LayoutVanillaButton van = this.getVanillaButton(b);
                        final String backNormal = sec.getEntryValue("backgroundnormal");
                        final String backHover = sec.getEntryValue("backgroundhovered");
                        final String backAniNormal = sec.getEntryValue("backgroundanimationnormal");
                        final String backAniHover = sec.getEntryValue("backgroundanimationhovered");
                        final String loopBackAnimations = sec.getEntryValue("loopbackgroundanimations");
                        final String restartBackAnimationsOnHover = sec.getEntryValue("restartbackgroundanimations");
                        if (backNormal != null || backHover != null || backAniNormal != null || backAniHover != null) {
                            if (backNormal != null) {
                                File f2 = new File(backNormal.replace("\\", "/"));
                                if (!f2.exists() || !f2.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                    f2 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + backNormal.replace("\\", "/"));
                                }
                                if (f2.isFile()) {
                                    van.customizationContainer.normalBackground = backNormal;
                                }
                            }
                            else if (backAniNormal != null && AnimationHandler.animationExists(backAniNormal)) {
                                van.customizationContainer.normalBackground = "animation:" + backAniNormal;
                            }
                            if (backHover != null) {
                                File f2 = new File(backHover.replace("\\", "/"));
                                if (!f2.exists() || !f2.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                    f2 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + backHover.replace("\\", "/"));
                                }
                                if (f2.isFile()) {
                                    van.customizationContainer.hoverBackground = backHover;
                                }
                            }
                            else if (backAniHover != null && AnimationHandler.animationExists(backAniHover)) {
                                van.customizationContainer.hoverBackground = "animation:" + backAniHover;
                            }
                        }
                        if (loopBackAnimations != null && loopBackAnimations.equalsIgnoreCase("false")) {
                            van.customizationContainer.loopAnimation = false;
                        }
                        if (restartBackAnimationsOnHover != null && restartBackAnimationsOnHover.equalsIgnoreCase("false")) {
                            van.customizationContainer.restartAnimationOnHover = false;
                        }
                    }
                    if (action.equalsIgnoreCase("addhoversound") && b != null) {
                        final String path = sec.getEntryValue("path");
                        if (path != null) {
                            File f3 = new File(path);
                            if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                f3 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path);
                            }
                            if (f3.isFile() && f3.getName().endsWith(".wav")) {
                                final LayoutVanillaButton van3 = this.getVanillaButton(b);
                                van3.customizationContainer.hoverSound = path;
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("sethoverlabel") && b != null) {
                        final String label = sec.getEntryValue("label");
                        if (label != null) {
                            final LayoutVanillaButton van2 = this.getVanillaButton(b);
                            van2.customizationContainer.hoverLabel = label;
                        }
                    }
                    if (action.equalsIgnoreCase("setbuttonclicksound") && b != null) {
                        final String path = sec.getEntryValue("path");
                        if (path != null) {
                            File f3 = new File(path);
                            if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                f3 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path);
                            }
                            if (f3.exists() && f3.isFile() && f3.getName().endsWith(".wav")) {
                                final LayoutVanillaButton van3 = this.getVanillaButton(b);
                                van3.customizationContainer.clickSound = path;
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("clickbutton") && b != null) {
                        final String clicks = sec.getEntryValue("clicks");
                        if (clicks != null && MathUtils.isInteger(clicks)) {
                            final LayoutVanillaButton van2 = this.getVanillaButton(b);
                            final int j = Integer.parseInt(clicks);
                            van2.customizationContainer.autoButtonClicks = j;
                        }
                    }
                    if (action.equalsIgnoreCase("hidebuttonfor") && b != null) {
                        final String seconds = sec.getEntryValue("seconds");
                        final String firsttime = sec.getEntryValue("onlyfirsttime");
                        final String fade = sec.getEntryValue("fadein");
                        final String fadespeed = sec.getEntryValue("fadeinspeed");
                        if (seconds != null && MathUtils.isFloat(seconds)) {
                            final LayoutVanillaButton van5 = this.getVanillaButton(b);
                            van5.object.delayAppearance = true;
                            final float ds = Float.parseFloat(seconds);
                            van5.object.delayAppearanceSec = ds;
                            this.vanillaDelayAppearance.put(b.getId(), ds);
                            if (firsttime != null && firsttime.equalsIgnoreCase("true")) {
                                van5.object.delayAppearanceEverytime = false;
                                this.vanillaDelayAppearanceFirstTime.put(b.getId(), true);
                            }
                            else {
                                van5.object.delayAppearanceEverytime = true;
                                this.vanillaDelayAppearanceFirstTime.put(b.getId(), false);
                            }
                            if (fade != null && fade.equalsIgnoreCase("true")) {
                                float fs = 1.0f;
                                if (fadespeed != null && MathUtils.isFloat(fadespeed)) {
                                    fs = Float.parseFloat(fadespeed);
                                }
                                van5.object.fadeIn = true;
                                van5.object.fadeInSpeed = fs;
                                this.vanillaFadeIn.put(b.getId(), fs);
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("addtext")) {
                        con.add(new LayoutString(new StringCustomizationItem(sec), this));
                    }
                    if (action.equalsIgnoreCase("addwebtext")) {
                        con.add(new LayoutWebString(new WebStringCustomizationItem(sec), this));
                    }
                    if (action.equalsIgnoreCase("addtexture")) {
                        final LayoutTexture o = new LayoutTexture(new TextureCustomizationItem(sec), this);
                        final int i = isObjectStretched(sec);
                        if (i == 3) {
                            o.setStretchedX(true, false);
                            o.setStretchedY(true, false);
                        }
                        if (i == 2) {
                            o.setStretchedY(true, false);
                        }
                        if (i == 1) {
                            o.setStretchedX(true, false);
                        }
                        con.add(o);
                    }
                    if (action.equalsIgnoreCase("addwebtexture")) {
                        final LayoutWebTexture o2 = new LayoutWebTexture(new WebTextureCustomizationItem(sec), this);
                        final int i = isObjectStretched(sec);
                        if (i == 3) {
                            o2.setStretchedX(true, false);
                            o2.setStretchedY(true, false);
                        }
                        if (i == 2) {
                            o2.setStretchedY(true, false);
                        }
                        if (i == 1) {
                            o2.setStretchedX(true, false);
                        }
                        con.add(o2);
                    }
                    if (action.equalsIgnoreCase("addanimation")) {
                        final LayoutAnimation o3 = new LayoutAnimation(new AnimationCustomizationItem(sec), this);
                        final int i = isObjectStretched(sec);
                        if (i == 3) {
                            o3.setStretchedX(true, false);
                            o3.setStretchedY(true, false);
                        }
                        if (i == 2) {
                            o3.setStretchedY(true, false);
                        }
                        if (i == 1) {
                            o3.setStretchedX(true, false);
                        }
                        con.add(o3);
                    }
                    if (action.equalsIgnoreCase("addbutton")) {
                        final ButtonCustomizationItem bc = new ButtonCustomizationItem(sec);
                        String onlydisplayin = sec.getEntryValue("onlydisplayin");
                        if (onlydisplayin != null) {
                            if (onlydisplayin.equalsIgnoreCase("outgame")) {
                                onlydisplayin = "outgame";
                            }
                            else if (onlydisplayin.equalsIgnoreCase("singleplayer")) {
                                onlydisplayin = "singleplayer";
                            }
                            else if (onlydisplayin.equalsIgnoreCase("multiplayer")) {
                                onlydisplayin = "multiplayer";
                            }
                            else {
                                onlydisplayin = null;
                            }
                        }
                        final LayoutButton lb = new LayoutButton(new MenuHandlerBase.ButtonCustomizationContainer(), bc.getWidth(), bc.getHeight(), bc.value, onlydisplayin, this) {
                            @Override
                            public void init() {
                                this.object.delayAppearance = bc.delayAppearance;
                                this.object.delayAppearanceEverytime = bc.delayAppearanceEverytime;
                                this.object.delayAppearanceSec = bc.delayAppearanceSec;
                                this.object.fadeIn = bc.fadeIn;
                                this.object.fadeInSpeed = bc.fadeInSpeed;
                                this.object.loadingRequirementContainer = bc.loadingRequirementContainer;
                                this.object.setActionId(bc.getActionId());
                                super.init();
                            }
                        };
                        final int k = isObjectStretched(sec);
                        if (k == 3) {
                            lb.setStretchedX(true, false);
                            lb.setStretchedY(true, false);
                        }
                        if (k == 2) {
                            lb.setStretchedY(true, false);
                        }
                        if (k == 1) {
                            lb.setStretchedX(true, false);
                        }
                        lb.actions = bc.actions;
                        final String desc = sec.getEntryValue("description");
                        if (desc != null) {
                            lb.customizationContainer.buttonDescription = desc;
                        }
                        final String backNormal2 = sec.getEntryValue("backgroundnormal");
                        final String backHover2 = sec.getEntryValue("backgroundhovered");
                        final String backAniNormal2 = sec.getEntryValue("backgroundanimationnormal");
                        final String backAniHover2 = sec.getEntryValue("backgroundanimationhovered");
                        final String loopBackAnimations2 = sec.getEntryValue("loopbackgroundanimations");
                        final String restartBackAnimationsOnHover2 = sec.getEntryValue("restartbackgroundanimations");
                        if (backNormal2 != null || backHover2 != null || backAniNormal2 != null || backAniHover2 != null) {
                            if (backNormal2 != null) {
                                File f4 = new File(backNormal2.replace("\\", "/"));
                                if (!f4.exists() || !f4.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                    f4 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + backNormal2.replace("\\", "/"));
                                }
                                if (f4.isFile()) {
                                    lb.customizationContainer.normalBackground = backNormal2;
                                }
                            }
                            else if (backAniNormal2 != null && AnimationHandler.animationExists(backAniNormal2)) {
                                lb.customizationContainer.normalBackground = "animation:" + backAniNormal2;
                            }
                            if (backHover2 != null) {
                                File f4 = new File(backHover2.replace("\\", "/"));
                                if (!f4.exists() || !f4.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                    f4 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + backHover2.replace("\\", "/"));
                                }
                                if (f4.isFile()) {
                                    lb.customizationContainer.hoverBackground = backHover2;
                                }
                            }
                            else if (backAniHover2 != null && AnimationHandler.animationExists(backAniHover2)) {
                                lb.customizationContainer.hoverBackground = "animation:" + backAniHover2;
                            }
                        }
                        if (loopBackAnimations2 != null && loopBackAnimations2.equalsIgnoreCase("false")) {
                            lb.customizationContainer.loopAnimation = false;
                        }
                        if (restartBackAnimationsOnHover2 != null && restartBackAnimationsOnHover2.equalsIgnoreCase("false")) {
                            lb.customizationContainer.restartAnimationOnHover = false;
                        }
                        final String hoverSound = sec.getEntryValue("hoversound");
                        if (hoverSound != null) {
                            lb.customizationContainer.hoverSound = hoverSound.replace("\\", "/");
                        }
                        final String hoverLabel = sec.getEntryValue("hoverlabel");
                        if (hoverLabel != null) {
                            lb.customizationContainer.hoverLabel = hoverLabel;
                        }
                        final String clicksound = sec.getEntryValue("clicksound");
                        if (clicksound != null) {
                            lb.customizationContainer.clickSound = clicksound.replace("\\", "/");
                        }
                        lb.object.orientation = bc.orientation;
                        lb.object.orientationElementIdentifier = bc.orientationElementIdentifier;
                        lb.object.posX = bc.posX;
                        lb.object.posY = bc.posY;
                        lb.object.advancedPosX = bc.advancedPosX;
                        lb.object.advancedPosY = bc.advancedPosY;
                        lb.object.advancedWidth = bc.advancedWidth;
                        lb.object.advancedHeight = bc.advancedHeight;
                        con.add(lb);
                    }
                    if (action.equalsIgnoreCase("addaudio")) {
                        String path = sec.getEntryValue("path");
                        final String loopString = sec.getEntryValue("loop");
                        boolean loop = false;
                        if (loopString != null && loopString.equalsIgnoreCase("true")) {
                            loop = true;
                        }
                        if (path != null) {
                            final File home = Minecraft.func_71410_x().field_71412_D;
                            if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                                path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
                                if (path.startsWith("\\") || path.startsWith("/")) {
                                    path = path.substring(1);
                                }
                            }
                            final File f5 = new File(Minecraft.func_71410_x().field_71412_D, path);
                            if (f5.isFile() && f5.exists() && f5.getName().endsWith(".wav")) {
                                try {
                                    this.addAudio(path);
                                    if (loop) {
                                        SoundHandler.setLooped(path, true);
                                        this.audio.put(path, true);
                                    }
                                }
                                catch (final Exception ex2) {
                                    ex2.printStackTrace();
                                }
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("setscale")) {
                        final String scale = sec.getEntryValue("scale");
                        if (scale != null && (MathUtils.isInteger(scale) || MathUtils.isDouble(scale))) {
                            final int sc = (int)Double.parseDouble(scale);
                            if (sc >= 0) {
                                this.scale = sc;
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("autoscale")) {
                        final String w2 = sec.getEntryValue("basewidth");
                        final String h2 = sec.getEntryValue("baseheight");
                        if (w2 != null && h2 != null && MathUtils.isInteger(w2) && MathUtils.isInteger(h2)) {
                            final int w3 = Integer.parseInt(w2);
                            final int h3 = Integer.parseInt(h2);
                            if (w3 > 0 && h3 > 0) {
                                this.autoScalingWidth = w3;
                                this.autoScalingHeight = h3;
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("setopenaudio")) {
                        final String path = sec.getEntryValue("path");
                        if (path != null) {
                            File f3 = new File(path);
                            if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                f3 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path);
                            }
                            if (f3.exists() && f3.isFile() && f3.getName().toLowerCase().endsWith(".wav")) {
                                this.openAudio = path;
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("setcloseaudio")) {
                        final String path = sec.getEntryValue("path");
                        if (path != null) {
                            File f3 = new File(path);
                            if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                f3 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + path);
                            }
                            if (f3.exists() && f3.isFile() && f3.getName().toLowerCase().endsWith(".wav")) {
                                this.closeAudio = path;
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("setbuttondescription") && b != null) {
                        final String desc2 = sec.getEntryValue("description");
                        if (desc2 != null) {
                            final LayoutVanillaButton van2 = this.getVanillaButton(b);
                            van2.customizationContainer.buttonDescription = desc2;
                        }
                    }
                    if (action.equalsIgnoreCase("vanilla_button_visibility_requirements") && b != null) {
                        final LayoutVanillaButton van = this.getVanillaButton(b);
                        if (van != null) {
                            final CustomizationItemBase cusItem = new CustomizationItemBase(sec) {
                                @Override
                                public void render(final GuiScreen menu) {
                                }
                            };
                            van.object.loadingRequirementContainer = cusItem.loadingRequirementContainer;
                            van.customizationContainer.loadingRequirementContainer = cusItem.loadingRequirementContainer;
                        }
                    }
                    if ((boolean)FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false) && action.equalsIgnoreCase("addentity")) {
                        final LayoutPlayerEntity o4 = new LayoutPlayerEntity(new PlayerEntityCustomizationItem(sec), this);
                        final String playername = sec.getEntryValue("playername");
                        if (playername != null && playername.replace(" ", "").equals("%playername%")) {
                            o4.isCLientPlayerName = true;
                        }
                        final String capePath = sec.getEntryValue("capepath");
                        if (capePath != null) {
                            o4.capePath = capePath;
                        }
                        final String capeUrl = sec.getEntryValue("capeurl");
                        if (capeUrl != null) {
                            o4.capeUrl = capeUrl;
                        }
                        final String skinPath = sec.getEntryValue("skinpath");
                        if (skinPath != null) {
                            o4.skinPath = skinPath;
                        }
                        final String skinUrl = sec.getEntryValue("skinurl");
                        if (skinUrl != null) {
                            o4.skinUrl = skinUrl;
                        }
                        con.add(o4);
                    }
                    if (action.equalsIgnoreCase("addslideshow")) {
                        final String name = sec.getEntryValue("name");
                        if (name != null && SlideshowHandler.slideshowExists(name)) {
                            final LayoutSlideshow ls = new LayoutSlideshow(new SlideshowCustomizationItem(sec), this);
                            final int j = isObjectStretched(sec);
                            if (j == 3) {
                                ls.setStretchedX(true, false);
                                ls.setStretchedY(true, false);
                            }
                            if (j == 2) {
                                ls.setStretchedY(true, false);
                            }
                            if (j == 1) {
                                ls.setStretchedX(true, false);
                            }
                            con.add(ls);
                        }
                    }
                    if (action.equalsIgnoreCase("addshape")) {
                        final String shape = sec.getEntryValue("shape");
                        if (shape != null) {
                            final ShapeCustomizationItem.Shape sh = ShapeCustomizationItem.Shape.byName(shape);
                            if (sh != null) {
                                final LayoutShape ls2 = new LayoutShape(new ShapeCustomizationItem(sec), this);
                                final int k = isObjectStretched(sec);
                                if (k == 3) {
                                    ls2.setStretchedX(true, false);
                                    ls2.setStretchedY(true, false);
                                }
                                if (k == 2) {
                                    ls2.setStretchedY(true, false);
                                }
                                if (k == 1) {
                                    ls2.setStretchedX(true, false);
                                }
                                con.add(ls2);
                            }
                        }
                    }
                    if (action.equalsIgnoreCase("addsplash")) {
                        con.add(new LayoutSplashText(new SplashTextCustomizationItem(sec), this));
                    }
                    if (action.startsWith("deep_customization_element:")) {
                        deepCustomizationSecs.add(sec);
                    }
                    if (!action.startsWith("custom_layout_element:")) {
                        continue;
                    }
                    final String cusId = action.split("[:]", 2)[1];
                    final CustomizationItemContainer cusItem2 = CustomizationItemRegistry.getItem(cusId);
                    if (cusItem2 == null) {
                        continue;
                    }
                    final CustomizationItem cusItemInstance = cusItem2.constructCustomizedItemInstance(sec);
                    con.add(cusItem2.constructEditorElementInstance(cusItemInstance, this));
                }
            }
        }
        final DeepCustomizationLayer layer = DeepCustomizationLayerRegistry.getLayerByMenuIdentifier(this.screen.getClass().getName());
        if (layer != null) {
            final List<DeepCustomizationElement> addedDeeps = new ArrayList<DeepCustomizationElement>();
            for (final PropertiesSection sec : deepCustomizationSecs) {
                final String action = sec.getEntryValue("action");
                final String elementId = action.split(":", 2)[1];
                final DeepCustomizationElement e = layer.getElementByIdentifier(elementId);
                if (e != null) {
                    final DeepCustomizationItem i4 = e.constructCustomizedItemInstance(sec);
                    final DeepCustomizationLayoutEditorElement le = e.constructEditorElementInstance(i4, this);
                    this.content.add(le);
                    addedDeeps.add(e);
                }
            }
            for (final DeepCustomizationElement e2 : layer.getElementsList()) {
                if (!addedDeeps.contains(e2)) {
                    this.content.add(e2.constructEditorElementInstance(e2.constructDefaultItemInstance(), this));
                }
            }
        }
        this.content.addAll(con);
        for (final LayoutElement e3 : this.content) {
            if (e3.object.orientationElementIdentifier != null) {
                final LayoutElement oe = this.getElementByActionId(e3.object.orientationElementIdentifier);
                if (oe == null) {
                    continue;
                }
                e3.object.orientationElement = oe.object;
            }
        }
        this.func_73866_w_();
    }
    
    protected LayoutVanillaButton getVanillaButton(final ButtonData b) {
        final MenuHandlerBase.ButtonCustomizationContainer cc = this.vanillaButtonCustomizationContainers.get(b.getId());
        if (cc != null) {
            for (final LayoutElement e : this.vanillaButtonContent) {
                if (e instanceof LayoutVanillaButton && ((LayoutVanillaButton)e).customizationContainer == cc) {
                    return (LayoutVanillaButton)e;
                }
            }
        }
        System.out.println("[FANCYMENU] ERROR: PRE-LOADED EDITOR: VANILLA BUTTON NOT FOUND!");
        return null;
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.audioInit) {
            this.audioInit = true;
            for (final Map.Entry<String, Boolean> m : this.audio.entrySet()) {
                SoundHandler.playSound((String)m.getKey());
            }
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public static int isObjectStretched(final PropertiesSection sec) {
        final String w = sec.getEntryValue("width");
        final String h = sec.getEntryValue("height");
        final String x = sec.getEntryValue("x");
        final String y = sec.getEntryValue("y");
        boolean stretchX = false;
        if (w != null && x != null && w.equals("%guiwidth%") && x.equals("0")) {
            stretchX = true;
        }
        boolean stretchY = false;
        if (h != null && y != null && h.equals("%guiheight%") && y.equals("0")) {
            stretchY = true;
        }
        if (stretchX && stretchY) {
            return 3;
        }
        if (stretchY) {
            return 2;
        }
        if (stretchX) {
            return 1;
        }
        return 0;
    }
}
