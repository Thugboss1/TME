// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.visibilityrequirements;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirementRegistry;
import java.util.LinkedHashMap;
import org.apache.logging.log4j.Logger;

@Deprecated
public class VisibilityRequirementRegistry
{
    private static final Logger LOGGER;
    protected static LinkedHashMap<String, VisibilityRequirement> requirements;
    
    @Deprecated
    public static void registerRequirement(final VisibilityRequirement requirement) {
        if (requirement != null) {
            if (requirement.getIdentifier() != null) {
                VisibilityRequirementRegistry.LOGGER.warn("[FANCYMENU] Registering VisibilityRequirement to deprecated registry! Use LoadingRequirementRegistry instead! (" + requirement.getIdentifier() + ")");
                if (VisibilityRequirementRegistry.requirements.containsKey(requirement.getIdentifier())) {
                    VisibilityRequirementRegistry.LOGGER.warn("[FANCYMENU] A VisibilityRequirement with the identifier '" + requirement.getIdentifier() + "' is already registered! Overriding requirement!");
                }
                VisibilityRequirementRegistry.requirements.put(requirement.getIdentifier(), requirement);
            }
            else {
                VisibilityRequirementRegistry.LOGGER.error("[FANCYMENU] VisibilityRequirement identifier cannot be NULL!");
            }
            LoadingRequirementRegistry.registerRequirement(convertToLoadingRequirement(requirement));
        }
    }
    
    @Deprecated
    public static void unregisterRequirement(final String requirementIdentifier) {
        VisibilityRequirementRegistry.requirements.remove(requirementIdentifier);
        LoadingRequirementRegistry.unregisterRequirement(requirementIdentifier);
    }
    
    @Deprecated
    public static List<VisibilityRequirement> getRequirements() {
        final List<VisibilityRequirement> l = new ArrayList<VisibilityRequirement>();
        VisibilityRequirementRegistry.requirements.forEach((key, value) -> l.add(value));
        return l;
    }
    
    @Deprecated
    public static VisibilityRequirement getRequirement(final String requirementIdentifier) {
        return VisibilityRequirementRegistry.requirements.get(requirementIdentifier);
    }
    
    private static LoadingRequirement convertToLoadingRequirement(final VisibilityRequirement visReq) {
        return new LoadingRequirement(visReq.getIdentifier()) {
            @Override
            public boolean hasValue() {
                return visReq.hasValue();
            }
            
            @Override
            public boolean isRequirementMet(final String value) {
                return visReq.isRequirementMet(value);
            }
            
            @Override
            public String getDisplayName() {
                return visReq.getDisplayName();
            }
            
            @Override
            public List<String> getDescription() {
                return visReq.getDescription();
            }
            
            @Override
            public String getCategory() {
                return null;
            }
            
            @Override
            public String getValueDisplayName() {
                return visReq.getValueDisplayName();
            }
            
            @Override
            public String getValuePreset() {
                return visReq.getValuePreset();
            }
            
            @Override
            public List<TextEditorFormattingRule> getValueFormattingRules() {
                return null;
            }
        };
    }
    
    static {
        LOGGER = LogManager.getLogger();
        VisibilityRequirementRegistry.requirements = new LinkedHashMap<String, VisibilityRequirement>();
    }
}
