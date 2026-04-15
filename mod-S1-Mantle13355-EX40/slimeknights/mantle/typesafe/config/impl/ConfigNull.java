// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config.impl;

import java.io.ObjectStreamException;
import slimeknights.mantle.typesafe.config.ConfigValue;
import slimeknights.mantle.typesafe.config.ConfigRenderOptions;
import slimeknights.mantle.typesafe.config.ConfigValueType;
import slimeknights.mantle.typesafe.config.ConfigOrigin;
import java.io.Serializable;

final class ConfigNull extends AbstractConfigValue implements Serializable
{
    private static final long serialVersionUID = 2L;
    
    ConfigNull(final ConfigOrigin origin) {
        super(origin);
    }
    
    @Override
    public ConfigValueType valueType() {
        return ConfigValueType.NULL;
    }
    
    @Override
    public Object unwrapped() {
        return null;
    }
    
    @Override
    String transformToString() {
        return "null";
    }
    
    @Override
    protected void render(final StringBuilder sb, final int indent, final boolean atRoot, final ConfigRenderOptions options) {
        sb.append("null");
    }
    
    @Override
    protected ConfigNull newCopy(final ConfigOrigin origin) {
        return new ConfigNull(origin);
    }
    
    private Object writeReplace() throws ObjectStreamException {
        return new SerializedConfigValue(this);
    }
}
