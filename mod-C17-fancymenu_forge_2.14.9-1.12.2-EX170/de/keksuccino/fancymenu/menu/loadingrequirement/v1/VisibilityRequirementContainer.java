// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v1;

import java.util.Iterator;
import de.keksuccino.fancymenu.api.visibilityrequirements.VisibilityRequirement;
import de.keksuccino.fancymenu.api.visibilityrequirements.VisibilityRequirementRegistry;
import java.util.LinkedHashMap;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.Map;

@Deprecated
public class VisibilityRequirementContainer
{
    public boolean vrCheckForSingleplayer;
    public boolean vrShowIfSingleplayer;
    public boolean vrCheckForMultiplayer;
    public boolean vrShowIfMultiplayer;
    public boolean vrCheckForWindowWidth;
    public boolean vrShowIfWindowWidth;
    public String vrWindowWidth;
    public boolean vrCheckForWindowHeight;
    public boolean vrShowIfWindowHeight;
    public String vrWindowHeight;
    public boolean vrCheckForWindowWidthBiggerThan;
    public boolean vrShowIfWindowWidthBiggerThan;
    public String vrWindowWidthBiggerThan;
    public boolean vrCheckForWindowHeightBiggerThan;
    public boolean vrShowIfWindowHeightBiggerThan;
    public String vrWindowHeightBiggerThan;
    public boolean vrCheckForButtonHovered;
    public boolean vrShowIfButtonHovered;
    public String vrButtonHovered;
    public boolean vrCheckForWorldLoaded;
    public boolean vrShowIfWorldLoaded;
    public boolean vrCheckForLanguage;
    public boolean vrShowIfLanguage;
    public String vrLanguage;
    public boolean vrCheckForFullscreen;
    public boolean vrShowIfFullscreen;
    public boolean vrCheckForOsWindows;
    public boolean vrShowIfOsWindows;
    public boolean vrCheckForOsMac;
    public boolean vrShowIfOsMac;
    public boolean vrCheckForOsLinux;
    public boolean vrShowIfOsLinux;
    public boolean vrCheckForModLoaded;
    public boolean vrShowIfModLoaded;
    public String vrModLoaded;
    public boolean vrCheckForServerOnline;
    public boolean vrShowIfServerOnline;
    public String vrServerOnline;
    public boolean vrCheckForGuiScale;
    public boolean vrShowIfGuiScale;
    public String vrGuiScale;
    public Map<String, RequirementPackage> customRequirements;
    
    @Deprecated
    public VisibilityRequirementContainer(final PropertiesSection properties) {
        this.vrCheckForSingleplayer = false;
        this.vrShowIfSingleplayer = false;
        this.vrCheckForMultiplayer = false;
        this.vrShowIfMultiplayer = false;
        this.vrCheckForWindowWidth = false;
        this.vrShowIfWindowWidth = false;
        this.vrWindowWidth = null;
        this.vrCheckForWindowHeight = false;
        this.vrShowIfWindowHeight = false;
        this.vrWindowHeight = null;
        this.vrCheckForWindowWidthBiggerThan = false;
        this.vrShowIfWindowWidthBiggerThan = false;
        this.vrWindowWidthBiggerThan = null;
        this.vrCheckForWindowHeightBiggerThan = false;
        this.vrShowIfWindowHeightBiggerThan = false;
        this.vrWindowHeightBiggerThan = null;
        this.vrCheckForButtonHovered = false;
        this.vrShowIfButtonHovered = false;
        this.vrButtonHovered = null;
        this.vrCheckForWorldLoaded = false;
        this.vrShowIfWorldLoaded = false;
        this.vrCheckForLanguage = false;
        this.vrShowIfLanguage = false;
        this.vrLanguage = null;
        this.vrCheckForFullscreen = false;
        this.vrShowIfFullscreen = false;
        this.vrCheckForOsWindows = false;
        this.vrShowIfOsWindows = false;
        this.vrCheckForOsMac = false;
        this.vrShowIfOsMac = false;
        this.vrCheckForOsLinux = false;
        this.vrShowIfOsLinux = false;
        this.vrCheckForModLoaded = false;
        this.vrShowIfModLoaded = false;
        this.vrModLoaded = null;
        this.vrCheckForServerOnline = false;
        this.vrShowIfServerOnline = false;
        this.vrServerOnline = null;
        this.vrCheckForGuiScale = false;
        this.vrShowIfGuiScale = false;
        this.vrGuiScale = null;
        this.customRequirements = new LinkedHashMap<String, RequirementPackage>();
        final String vrStringShowIfSingleplayer = properties.getEntryValue("vr:showif:singleplayer");
        if (vrStringShowIfSingleplayer != null) {
            this.vrCheckForSingleplayer = true;
            if (vrStringShowIfSingleplayer.equalsIgnoreCase("true")) {
                this.vrShowIfSingleplayer = true;
            }
        }
        final String vrStringShowIfMultiplayer = properties.getEntryValue("vr:showif:multiplayer");
        if (vrStringShowIfMultiplayer != null) {
            this.vrCheckForMultiplayer = true;
            if (vrStringShowIfMultiplayer.equalsIgnoreCase("true")) {
                this.vrShowIfMultiplayer = true;
            }
        }
        final String vrStringShowIfWindowWidth = properties.getEntryValue("vr:showif:windowwidth");
        if (vrStringShowIfWindowWidth != null) {
            if (vrStringShowIfWindowWidth.equalsIgnoreCase("true")) {
                this.vrShowIfWindowWidth = true;
            }
            final String windowWidth = properties.getEntryValue("vr:value:windowwidth");
            if (windowWidth != null) {
                this.vrWindowWidth = windowWidth;
                this.vrCheckForWindowWidth = true;
            }
        }
        final String vrStringShowIfWindowHeight = properties.getEntryValue("vr:showif:windowheight");
        if (vrStringShowIfWindowHeight != null) {
            if (vrStringShowIfWindowHeight.equalsIgnoreCase("true")) {
                this.vrShowIfWindowHeight = true;
            }
            final String windowHeight = properties.getEntryValue("vr:value:windowheight");
            if (windowHeight != null) {
                this.vrWindowHeight = windowHeight;
                this.vrCheckForWindowHeight = true;
            }
        }
        final String vrStringShowIfWindowWidthBiggerThan = properties.getEntryValue("vr:showif:windowwidthbiggerthan");
        if (vrStringShowIfWindowWidthBiggerThan != null) {
            if (vrStringShowIfWindowWidthBiggerThan.equalsIgnoreCase("true")) {
                this.vrShowIfWindowWidthBiggerThan = true;
            }
            final String windowWidth2 = properties.getEntryValue("vr:value:windowwidthbiggerthan");
            if (windowWidth2 != null) {
                this.vrCheckForWindowWidthBiggerThan = true;
                this.vrWindowWidthBiggerThan = windowWidth2;
            }
        }
        final String vrStringShowIfWindowHeightBiggerThan = properties.getEntryValue("vr:showif:windowheightbiggerthan");
        if (vrStringShowIfWindowHeightBiggerThan != null) {
            if (vrStringShowIfWindowHeightBiggerThan.equalsIgnoreCase("true")) {
                this.vrShowIfWindowHeightBiggerThan = true;
            }
            final String windowHeight2 = properties.getEntryValue("vr:value:windowheightbiggerthan");
            if (windowHeight2 != null) {
                this.vrCheckForWindowHeightBiggerThan = true;
                this.vrWindowHeightBiggerThan = windowHeight2;
            }
        }
        final String vrStringShowIfButtonHovered = properties.getEntryValue("vr:showif:buttonhovered");
        if (vrStringShowIfButtonHovered != null) {
            if (vrStringShowIfButtonHovered.equalsIgnoreCase("true")) {
                this.vrShowIfButtonHovered = true;
            }
            final String buttonID = properties.getEntryValue("vr:value:buttonhovered");
            if (buttonID != null) {
                this.vrCheckForButtonHovered = true;
                this.vrButtonHovered = buttonID;
            }
        }
        final String vrStringShowIfWorldLoaded = properties.getEntryValue("vr:showif:worldloaded");
        if (vrStringShowIfWorldLoaded != null) {
            this.vrCheckForWorldLoaded = true;
            if (vrStringShowIfWorldLoaded.equalsIgnoreCase("true")) {
                this.vrShowIfWorldLoaded = true;
            }
        }
        final String vrStringShowIfLanguage = properties.getEntryValue("vr:showif:language");
        if (vrStringShowIfLanguage != null) {
            if (vrStringShowIfLanguage.equalsIgnoreCase("true")) {
                this.vrShowIfLanguage = true;
            }
            final String language = properties.getEntryValue("vr:value:language");
            if (language != null) {
                this.vrCheckForLanguage = true;
                this.vrLanguage = language;
            }
        }
        final String vrStringShowIfFullscreen = properties.getEntryValue("vr:showif:fullscreen");
        if (vrStringShowIfFullscreen != null) {
            this.vrCheckForFullscreen = true;
            if (vrStringShowIfFullscreen.equalsIgnoreCase("true")) {
                this.vrShowIfFullscreen = true;
            }
        }
        final String vrStringShowIfOsWindows = properties.getEntryValue("vr:showif:oswindows");
        if (vrStringShowIfOsWindows != null) {
            this.vrCheckForOsWindows = true;
            if (vrStringShowIfOsWindows.equalsIgnoreCase("true")) {
                this.vrShowIfOsWindows = true;
            }
        }
        final String vrStringShowIfOsMac = properties.getEntryValue("vr:showif:osmac");
        if (vrStringShowIfOsMac != null) {
            this.vrCheckForOsMac = true;
            if (vrStringShowIfOsMac.equalsIgnoreCase("true")) {
                this.vrShowIfOsMac = true;
            }
        }
        final String vrStringShowIfOsLinux = properties.getEntryValue("vr:showif:oslinux");
        if (vrStringShowIfOsLinux != null) {
            this.vrCheckForOsLinux = true;
            if (vrStringShowIfOsLinux.equalsIgnoreCase("true")) {
                this.vrShowIfOsLinux = true;
            }
        }
        final String vrStringShowIfModLoaded = properties.getEntryValue("vr:showif:modloaded");
        if (vrStringShowIfModLoaded != null) {
            if (vrStringShowIfModLoaded.equalsIgnoreCase("true")) {
                this.vrShowIfModLoaded = true;
            }
            final String modID = properties.getEntryValue("vr:value:modloaded");
            this.vrModLoaded = modID;
        }
        final String vrStringShowIfServerOnline = properties.getEntryValue("vr:showif:serveronline");
        if (vrStringShowIfServerOnline != null) {
            if (vrStringShowIfServerOnline.equalsIgnoreCase("true")) {
                this.vrShowIfServerOnline = true;
            }
            final String ip = properties.getEntryValue("vr:value:serveronline");
            if (ip != null) {
                this.vrCheckForServerOnline = true;
                this.vrServerOnline = ip;
            }
        }
        final String vrStringShowIfGuiScale = properties.getEntryValue("vr:showif:guiscale");
        if (vrStringShowIfGuiScale != null) {
            if (vrStringShowIfGuiScale.equalsIgnoreCase("true")) {
                this.vrShowIfGuiScale = true;
            }
            final String guiScale = properties.getEntryValue("vr:value:guiscale");
            this.vrGuiScale = guiScale;
        }
        this.customRequirements.clear();
        for (final VisibilityRequirement r : VisibilityRequirementRegistry.getRequirements()) {
            if (r != null && r.getIdentifier() != null) {
                final String stringShowIf = properties.getEntryValue("vr_custom:showif:" + r.getIdentifier());
                if (stringShowIf == null) {
                    continue;
                }
                final RequirementPackage p = new RequirementPackage();
                p.requirement = r;
                if (stringShowIf.equalsIgnoreCase("true")) {
                    p.showIf = true;
                }
                p.value = properties.getEntryValue("vr_custom:value:" + r.getIdentifier());
                p.checkFor = true;
                this.customRequirements.put(r.getIdentifier(), p);
            }
        }
    }
    
    public static class RequirementPackage
    {
        public VisibilityRequirement requirement;
        public boolean showIf;
        public String value;
        public boolean checkFor;
        
        public RequirementPackage() {
            this.showIf = false;
            this.value = null;
            this.checkFor = false;
        }
    }
}
