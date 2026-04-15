// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import java.util.LinkedHashMap;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import org.w3c.dom.Element;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import java.util.Map;

public class DisplayComponentRegistry
{
    public static final Map<String, IDisplayComponentFactory> REGISTRY;
    
    private static void register(final IDisplayComponentFactory factory) {
        DisplayComponentRegistry.REGISTRY.put(factory.getID(), factory);
    }
    
    public static DisplayComponentBase createComponent(final GuiModWiki guiWiki, final String componentID, final Element element, final TreeBranchRoot branch) {
        if (!DisplayComponentRegistry.REGISTRY.containsKey(componentID)) {
            LogHelper.error("Found Unknown Content Type: %s in branch: %s", componentID, branch.branchID);
            return null;
        }
        final DisplayComponentBase displayComponent = DisplayComponentRegistry.REGISTRY.get(componentID).createNewInstance(guiWiki, branch);
        try {
            displayComponent.loadFromXML(element);
        }
        catch (final Exception e) {
            LogHelper.error("An error occurred while loading %s element for branch: %s", componentID, branch.branchID);
            e.printStackTrace();
            return null;
        }
        return displayComponent;
    }
    
    static {
        REGISTRY = new LinkedHashMap<String, IDisplayComponentFactory>();
        register(new DCHeading.Factory());
        register(new DCTextArea.Factory());
        register(new DCImage.Factory());
        register(new DCLink.Factory());
        register(new DCRecipe.Factory());
        register(new DCStack.Factory());
        register(new DCVSpacer.Factory());
        register(new DCSplitContainer.Factory());
    }
}
