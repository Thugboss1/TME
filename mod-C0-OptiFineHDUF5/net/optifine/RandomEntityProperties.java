// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.List;
import java.util.ArrayList;
import java.util.Properties;
import net.optifine.config.ConnectedParser;

public class RandomEntityProperties
{
    public String name;
    public String basePath;
    public nf[] resourceLocations;
    public RandomEntityRule[] rules;
    
    public RandomEntityProperties(final String path, final nf[] variants) {
        this.name = null;
        this.basePath = null;
        this.resourceLocations = null;
        this.rules = null;
        final ConnectedParser cp = new ConnectedParser("RandomEntities");
        this.name = cp.parseName(path);
        this.basePath = cp.parseBasePath(path);
        this.resourceLocations = variants;
    }
    
    public RandomEntityProperties(final Properties props, final String path, final nf baseResLoc) {
        this.name = null;
        this.basePath = null;
        this.resourceLocations = null;
        this.rules = null;
        final ConnectedParser cp = new ConnectedParser("RandomEntities");
        this.name = cp.parseName(path);
        this.basePath = cp.parseBasePath(path);
        this.rules = this.parseRules(props, path, baseResLoc, cp);
    }
    
    public nf getTextureLocation(final nf loc, final IRandomEntity randomEntity) {
        if (this.rules != null) {
            for (int i = 0; i < this.rules.length; ++i) {
                final RandomEntityRule rule = this.rules[i];
                if (rule.matches(randomEntity)) {
                    return rule.getTextureLocation(loc, randomEntity.getId());
                }
            }
        }
        if (this.resourceLocations != null) {
            final int randomId = randomEntity.getId();
            final int index = randomId % this.resourceLocations.length;
            return this.resourceLocations[index];
        }
        return loc;
    }
    
    private RandomEntityRule[] parseRules(final Properties props, final String pathProps, final nf baseResLoc, final ConnectedParser cp) {
        final List list = new ArrayList();
        for (int count = props.size(), i = 0; i < count; ++i) {
            final int index = i + 1;
            String valTextures = props.getProperty("textures." + index);
            if (valTextures == null) {
                valTextures = props.getProperty("skins." + index);
            }
            if (valTextures != null) {
                final RandomEntityRule rule = new RandomEntityRule(props, pathProps, baseResLoc, index, valTextures, cp);
                if (rule.isValid(pathProps)) {
                    list.add(rule);
                }
            }
        }
        final RandomEntityRule[] rules = list.toArray(new RandomEntityRule[list.size()]);
        return rules;
    }
    
    public boolean isValid(final String path) {
        if (this.resourceLocations == null && this.rules == null) {
            Config.warn("No skins specified: " + path);
            return false;
        }
        if (this.rules != null) {
            for (int i = 0; i < this.rules.length; ++i) {
                final RandomEntityRule rule = this.rules[i];
                if (!rule.isValid(path)) {
                    return false;
                }
            }
        }
        if (this.resourceLocations != null) {
            for (int i = 0; i < this.resourceLocations.length; ++i) {
                final nf loc = this.resourceLocations[i];
                if (!Config.hasResource(loc)) {
                    Config.warn("Texture not found: " + loc.a());
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean isDefault() {
        return this.rules == null && this.resourceLocations == null;
    }
}
