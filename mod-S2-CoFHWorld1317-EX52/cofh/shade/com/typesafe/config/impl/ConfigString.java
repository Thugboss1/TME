// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.io.ObjectStreamException;
import cofh.shade.com.typesafe.config.ConfigValue;
import cofh.shade.com.typesafe.config.ConfigRenderOptions;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.shade.com.typesafe.config.ConfigOrigin;
import java.io.Serializable;

final class ConfigString extends AbstractConfigValue implements Serializable
{
    private static final long serialVersionUID = 2L;
    private final String value;
    
    ConfigString(final ConfigOrigin origin, final String value) {
        super(origin);
        this.value = value;
    }
    
    @Override
    public ConfigValueType valueType() {
        return ConfigValueType.STRING;
    }
    
    @Override
    public String unwrapped() {
        return this.value;
    }
    
    @Override
    String transformToString() {
        return this.value;
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final ConfigRenderOptions options) {
        String rendered;
        if (options.getJson()) {
            rendered = ConfigImplUtil.renderJsonString(this.value);
        }
        else {
            rendered = ConfigImplUtil.renderStringUnquotedIfPossible(this.value);
        }
        sb.append(rendered);
    }
    
    @Override
    protected ConfigString newCopy(final ConfigOrigin origin) {
        return new ConfigString(origin, this.value);
    }
    
    private Object writeReplace() throws ObjectStreamException {
        return new SerializedConfigValue(this);
    }
}
