// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.config;

import net.ilexiconn.llibrary.client.gui.element.Element;

public abstract class ConfigProperty
{
    public final String name;
    public final String description;
    
    public ConfigProperty(final String name) {
        this(name, "");
    }
    
    public ConfigProperty(final String name, final String description) {
        this.name = name;
        this.description = description;
    }
    
    public abstract Element<ConfigGUI> provideElement(final ConfigGUI p0, final float p1, final float p2);
}
