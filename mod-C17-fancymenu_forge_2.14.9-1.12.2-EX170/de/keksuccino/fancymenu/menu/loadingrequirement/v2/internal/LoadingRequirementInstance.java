// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal;

import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirementRegistry;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class LoadingRequirementInstance
{
    public LoadingRequirementContainer parent;
    public LoadingRequirement requirement;
    public String value;
    public LoadingRequirementGroup group;
    public RequirementMode mode;
    public String requirementId;
    
    public LoadingRequirementInstance(final LoadingRequirement requirement, final String value, final RequirementMode mode, final LoadingRequirementContainer parent) {
        this.requirementId = MenuCustomization.generateRandomActionId();
        this.parent = parent;
        this.requirement = requirement;
        this.value = value;
        this.mode = mode;
    }
    
    public boolean requirementMet() {
        final boolean met = this.requirement.isRequirementMet((this.value != null) ? PlaceholderParser.replacePlaceholders(this.value) : null);
        if (this.mode == RequirementMode.IF_NOT) {
            return !met;
        }
        return met;
    }
    
    public static List<String> serializeRequirementInstance(final LoadingRequirementInstance instance) {
        final List<String> l = new ArrayList<String>();
        String key = "[loading_requirement:" + instance.requirement.getIdentifier() + "][requirement_mode:" + instance.mode.name + "]";
        if (instance.group != null) {
            key = key + "[group:" + instance.group.identifier + "]";
        }
        key = key + "[req_id:" + instance.requirementId + "]";
        l.add(key);
        if (instance.requirement.hasValue() && instance.value != null) {
            l.add(instance.value);
        }
        else {
            l.add("");
        }
        return l;
    }
    
    public static LoadingRequirementInstance deserializeRequirementInstance(final String key, final String value, final LoadingRequirementContainer parent) {
        if (key.startsWith("[loading_requirement:")) {
            final String reqId = key.split(":", 2)[1].split("\\]", 2)[0];
            final LoadingRequirement req = LoadingRequirementRegistry.getRequirement(reqId);
            if (req != null && key.contains("[requirement_mode:")) {
                final String modeName = key.split("\\[requirement_mode:", 2)[1].split("\\]", 2)[0];
                final RequirementMode mode = RequirementMode.getByName(modeName);
                if (mode != null) {
                    LoadingRequirementGroup group = null;
                    if (key.contains("[group:")) {
                        final String groupId = key.split("\\[group:", 2)[1].split("\\]", 2)[0];
                        if (!parent.groupExists(groupId)) {
                            parent.createAndAddGroup(groupId, LoadingRequirementGroup.GroupMode.AND);
                        }
                        group = parent.getGroup(groupId);
                    }
                    if (key.contains("[req_id:")) {
                        final String id = key.split("\\[req_id:", 2)[1].split("\\]", 2)[0];
                        final LoadingRequirementInstance instance = new LoadingRequirementInstance(req, value, mode, parent);
                        instance.requirementId = id;
                        instance.group = group;
                        return instance;
                    }
                }
            }
        }
        return null;
    }
    
    public enum RequirementMode
    {
        IF("if"), 
        IF_NOT("if_not");
        
        public final String name;
        
        private RequirementMode(final String name) {
            this.name = name;
        }
        
        public static RequirementMode getByName(final String name) {
            for (final RequirementMode m : values()) {
                if (m.name.equals(name)) {
                    return m;
                }
            }
            return null;
        }
    }
}
