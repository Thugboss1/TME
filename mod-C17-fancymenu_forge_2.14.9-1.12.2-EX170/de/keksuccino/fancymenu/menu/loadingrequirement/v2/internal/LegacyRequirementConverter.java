// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal;

import java.util.Iterator;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirementRegistry;
import de.keksuccino.fancymenu.menu.loadingrequirement.v1.VisibilityRequirementContainer;
import de.keksuccino.konkrete.properties.PropertiesSection;

public class LegacyRequirementConverter
{
    public static void deserializeLegacyAndAddTo(final PropertiesSection sec, final LoadingRequirementContainer addTo) {
        VisibilityRequirementContainer con = null;
        try {
            con = new VisibilityRequirementContainer(sec);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if (con == null) {
            return;
        }
        if (con.vrCheckForSingleplayer) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_singpleplayer");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfSingleplayer), addTo));
            }
        }
        if (con.vrCheckForMultiplayer) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_multiplayer");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfMultiplayer), addTo));
            }
        }
        if (con.vrCheckForWindowWidth) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_window_width");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrWindowWidth, getMode(con.vrShowIfWindowWidth), addTo));
            }
        }
        if (con.vrCheckForWindowHeight) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_window_height");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrWindowHeight, getMode(con.vrShowIfWindowHeight), addTo));
            }
        }
        if (con.vrCheckForWindowWidthBiggerThan) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_window_width_bigger_than");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrWindowWidthBiggerThan, getMode(con.vrShowIfWindowWidthBiggerThan), addTo));
            }
        }
        if (con.vrCheckForWindowHeightBiggerThan) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_window_height_bigger_than");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrWindowHeightBiggerThan, getMode(con.vrShowIfWindowHeightBiggerThan), addTo));
            }
        }
        if (con.vrCheckForButtonHovered) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_visibility_requirement_is_element_hovered");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrButtonHovered, getMode(con.vrShowIfButtonHovered), addTo));
            }
        }
        if (con.vrCheckForWorldLoaded) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_world_loaded");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfWorldLoaded), addTo));
            }
        }
        if (con.vrCheckForLanguage) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_language");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrLanguage, getMode(con.vrShowIfLanguage), addTo));
            }
        }
        if (con.vrCheckForFullscreen) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_fullscreen");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfFullscreen), addTo));
            }
        }
        if (con.vrCheckForOsWindows) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_os_windows");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfOsWindows), addTo));
            }
        }
        if (con.vrCheckForOsMac) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_os_macos");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfOsMac), addTo));
            }
        }
        if (con.vrCheckForOsLinux) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_os_linux");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, null, getMode(con.vrShowIfOsLinux), addTo));
            }
        }
        if (con.vrCheckForModLoaded) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_mod_loaded");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrModLoaded, getMode(con.vrShowIfModLoaded), addTo));
            }
        }
        if (con.vrCheckForServerOnline) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_server_online");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrServerOnline, getMode(con.vrShowIfServerOnline), addTo));
            }
        }
        if (con.vrCheckForGuiScale) {
            final LoadingRequirement r = LoadingRequirementRegistry.getRequirement("fancymenu_loading_requirement_is_gui_scale");
            if (r != null) {
                addTo.addInstance(new LoadingRequirementInstance(r, con.vrGuiScale, getMode(con.vrShowIfGuiScale), addTo));
            }
        }
        for (final VisibilityRequirementContainer.RequirementPackage p : con.customRequirements.values()) {
            final LoadingRequirement lr = LoadingRequirementRegistry.getRequirement(p.requirement.getIdentifier());
            if (lr != null) {
                addTo.addInstance(new LoadingRequirementInstance(lr, p.value, getMode(p.showIf), addTo));
            }
        }
    }
    
    private static LoadingRequirementInstance.RequirementMode getMode(final boolean b) {
        return b ? LoadingRequirementInstance.RequirementMode.IF : LoadingRequirementInstance.RequirementMode.IF_NOT;
    }
}
