// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal;

import org.apache.logging.log4j.LogManager;
import java.util.Map;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class LoadingRequirementContainer
{
    private static final Logger LOGGER;
    protected final List<LoadingRequirementGroup> groups;
    protected final List<LoadingRequirementInstance> instances;
    public boolean forceRequirementsMet;
    public boolean forceRequirementsNotMet;
    
    public LoadingRequirementContainer() {
        this.groups = new ArrayList<LoadingRequirementGroup>();
        this.instances = new ArrayList<LoadingRequirementInstance>();
        this.forceRequirementsMet = false;
        this.forceRequirementsNotMet = false;
    }
    
    public boolean requirementsMet() {
        if (this.forceRequirementsMet) {
            return true;
        }
        if (this.forceRequirementsNotMet) {
            return false;
        }
        try {
            for (final LoadingRequirementGroup g : this.groups) {
                if (!g.requirementsMet()) {
                    return false;
                }
            }
            for (final LoadingRequirementInstance i : this.instances) {
                if (!i.requirementMet()) {
                    return false;
                }
            }
        }
        catch (final Exception e) {
            LoadingRequirementContainer.LOGGER.error("[FANCYMENU] Error while checking LoadingRequirements of LoadingRequirementContainer!");
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    public LoadingRequirementGroup createAndAddGroup(final String identifier, final LoadingRequirementGroup.GroupMode mode) {
        if (!this.groupExists(identifier)) {
            final LoadingRequirementGroup g = new LoadingRequirementGroup(identifier, mode, this);
            this.groups.add(g);
            return g;
        }
        return null;
    }
    
    public boolean addGroup(final LoadingRequirementGroup group) {
        if (!this.groupExists(group.identifier)) {
            this.groups.add(group);
            return true;
        }
        return false;
    }
    
    public List<LoadingRequirementGroup> getGroups() {
        return new ArrayList<LoadingRequirementGroup>(this.groups);
    }
    
    public LoadingRequirementGroup getGroup(final String identifier) {
        for (final LoadingRequirementGroup g : this.groups) {
            if (g.identifier.equals(identifier)) {
                return g;
            }
        }
        return null;
    }
    
    public boolean groupExists(final String identifier) {
        return this.getGroup(identifier) != null;
    }
    
    public boolean removeGroup(final LoadingRequirementGroup group) {
        return this.groups.remove(group);
    }
    
    public boolean removeGroupByIdentifier(final String identifier) {
        final LoadingRequirementGroup g = this.getGroup(identifier);
        return g != null && this.groups.remove(g);
    }
    
    public boolean addInstance(final LoadingRequirementInstance instance) {
        if (!this.instances.contains(instance)) {
            this.instances.add(instance);
            return true;
        }
        return false;
    }
    
    public boolean removeInstance(final LoadingRequirementInstance instance) {
        return this.instances.remove(instance);
    }
    
    public List<LoadingRequirementInstance> getInstances() {
        return new ArrayList<LoadingRequirementInstance>(this.instances);
    }
    
    public void serializeContainerToExistingPropertiesSection(final PropertiesSection target) {
        final PropertiesSection sec = serializeRequirementContainer(this);
        for (final Map.Entry<String, String> m : sec.getEntries().entrySet()) {
            target.addEntry((String)m.getKey(), (String)m.getValue());
        }
    }
    
    public static PropertiesSection serializeRequirementContainer(final LoadingRequirementContainer container) {
        final PropertiesSection sec = new PropertiesSection("loading_requirement_container");
        for (final LoadingRequirementGroup g : container.groups) {
            final PropertiesSection sg = LoadingRequirementGroup.serializeRequirementGroup(g);
            for (final Map.Entry<String, String> m : sg.getEntries().entrySet()) {
                sec.addEntry((String)m.getKey(), (String)m.getValue());
            }
        }
        for (final LoadingRequirementInstance i : container.instances) {
            final List<String> l = LoadingRequirementInstance.serializeRequirementInstance(i);
            sec.addEntry((String)l.get(0), (String)l.get(1));
        }
        return sec;
    }
    
    public static LoadingRequirementContainer deserializeRequirementContainer(final PropertiesSection sec) {
        final LoadingRequirementContainer c = new LoadingRequirementContainer();
        for (final Map.Entry<String, String> m : sec.getEntries().entrySet()) {
            if (m.getKey().startsWith("[loading_requirement_group:")) {
                final LoadingRequirementGroup g = LoadingRequirementGroup.deserializeRequirementGroup(m.getKey(), m.getValue(), c);
                if (g == null) {
                    continue;
                }
                c.addGroup(g);
            }
        }
        for (final Map.Entry<String, String> m : sec.getEntries().entrySet()) {
            if (m.getKey().startsWith("[loading_requirement:")) {
                final LoadingRequirementInstance i = LoadingRequirementInstance.deserializeRequirementInstance(m.getKey(), m.getValue(), c);
                if (i == null) {
                    continue;
                }
                if (i.group != null) {
                    i.group.addInstance(i);
                }
                else {
                    c.addInstance(i);
                }
            }
        }
        LegacyRequirementConverter.deserializeLegacyAndAddTo(sec, c);
        return c;
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
