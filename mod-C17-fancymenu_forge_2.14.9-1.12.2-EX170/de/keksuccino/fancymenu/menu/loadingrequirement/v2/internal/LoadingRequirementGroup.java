// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal;

import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class LoadingRequirementGroup
{
    public LoadingRequirementContainer parent;
    public String identifier;
    public GroupMode mode;
    protected final List<LoadingRequirementInstance> instances;
    
    public LoadingRequirementGroup(final String identifier, final GroupMode mode, final LoadingRequirementContainer parent) {
        this.instances = new ArrayList<LoadingRequirementInstance>();
        this.parent = parent;
        this.identifier = identifier;
        this.mode = mode;
    }
    
    public boolean requirementsMet() {
        for (final LoadingRequirementInstance i : this.instances) {
            final boolean met = i.requirementMet();
            if (met && this.mode == GroupMode.OR) {
                return true;
            }
            if (!met && this.mode == GroupMode.AND) {
                return false;
            }
        }
        return this.mode != GroupMode.OR;
    }
    
    public void addInstance(final LoadingRequirementInstance instance) {
        if (!this.instances.contains(instance)) {
            this.instances.add(instance);
        }
        instance.group = this;
    }
    
    public LoadingRequirementInstance removeInstance(final LoadingRequirementInstance instance) {
        instance.group = null;
        return this.instances.remove(instance) ? instance : null;
    }
    
    public List<LoadingRequirementInstance> getInstances() {
        return new ArrayList<LoadingRequirementInstance>(this.instances);
    }
    
    public static PropertiesSection serializeRequirementGroup(final LoadingRequirementGroup group) {
        final PropertiesSection sec = new PropertiesSection("requirement_group");
        final String key = "[loading_requirement_group:" + group.identifier + "]";
        final String value = "[group_mode:" + group.mode.name + "]";
        sec.addEntry(key, value);
        for (final LoadingRequirementInstance i : group.instances) {
            i.group = group;
            final List<String> l = LoadingRequirementInstance.serializeRequirementInstance(i);
            sec.addEntry((String)l.get(0), (String)l.get(1));
        }
        return sec;
    }
    
    public static LoadingRequirementGroup deserializeRequirementGroup(final String key, final String value, final LoadingRequirementContainer parent) {
        if (key.startsWith("[loading_requirement_group:")) {
            final String groupId = key.split("\\[loading_requirement_group:", 2)[1].split("\\]", 2)[0];
            if (value.startsWith("[group_mode:")) {
                final String modeString = value.split("\\[group_mode:", 2)[1].split("\\]", 2)[0];
                final GroupMode mode = GroupMode.getByName(modeString);
                if (mode != null) {
                    return new LoadingRequirementGroup(groupId, mode, parent);
                }
            }
        }
        return null;
    }
    
    public enum GroupMode
    {
        AND("and"), 
        OR("or");
        
        public final String name;
        
        private GroupMode(final String name) {
            this.name = name;
        }
        
        public static GroupMode getByName(final String name) {
            for (final GroupMode m : values()) {
                if (m.name.equals(name)) {
                    return m;
                }
            }
            return null;
        }
    }
}
