// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2;

import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import org.apache.logging.log4j.Logger;

public class LoadingRequirementRegistry
{
    private static final Logger LOGGER;
    private static final LinkedHashMap<String, LoadingRequirement> REQUIREMENTS;
    
    public static void registerRequirement(final LoadingRequirement requirement) {
        if (requirement != null) {
            if (requirement.getIdentifier() != null) {
                if (LoadingRequirementRegistry.REQUIREMENTS.containsKey(requirement.getIdentifier())) {
                    LoadingRequirementRegistry.LOGGER.warn("[FANCYMENU] A LoadingRequirement with the identifier '" + requirement.getIdentifier() + "' is already registered! Overriding requirement!");
                }
                LoadingRequirementRegistry.REQUIREMENTS.put(requirement.getIdentifier(), requirement);
            }
            else {
                LoadingRequirementRegistry.LOGGER.error("[FANCYMENU] LoadingRequirement identifier cannot be NULL!");
            }
        }
    }
    
    public static LoadingRequirement unregisterRequirement(final String requirementIdentifier) {
        return LoadingRequirementRegistry.REQUIREMENTS.remove(requirementIdentifier);
    }
    
    public static List<LoadingRequirement> getRequirements() {
        final List<LoadingRequirement> l = new ArrayList<LoadingRequirement>();
        LoadingRequirementRegistry.REQUIREMENTS.forEach((key, value) -> l.add(value));
        return l;
    }
    
    public static LoadingRequirement getRequirement(final String requirementIdentifier) {
        return LoadingRequirementRegistry.REQUIREMENTS.get(requirementIdentifier);
    }
    
    public static LinkedHashMap<String, List<LoadingRequirement>> getRequirementsOrderedByCategories() {
        final LinkedHashMap<String, List<LoadingRequirement>> m = new LinkedHashMap<String, List<LoadingRequirement>>();
        for (final LoadingRequirement r : getRequirements()) {
            if (r.getCategory() != null) {
                if (!m.containsKey(r.getCategory())) {
                    m.put(r.getCategory(), new ArrayList<LoadingRequirement>());
                }
                m.get(r.getCategory()).add(r);
            }
        }
        return m;
    }
    
    public static List<LoadingRequirement> getRequirementsWithoutCategory() {
        final List<LoadingRequirement> l = new ArrayList<LoadingRequirement>();
        for (final LoadingRequirement r : getRequirements()) {
            if (r.getCategory() == null) {
                l.add(r);
            }
        }
        return l;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        REQUIREMENTS = new LinkedHashMap<String, LoadingRequirement>();
    }
}
