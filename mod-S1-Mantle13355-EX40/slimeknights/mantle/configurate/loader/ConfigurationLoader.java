// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.loader;

import java.io.IOException;
import slimeknights.mantle.configurate.ConfigurationOptions;
import slimeknights.mantle.configurate.ConfigurationNode;

public interface ConfigurationLoader<NodeType extends ConfigurationNode>
{
    ConfigurationOptions getDefaultOptions();
    
    default NodeType load() throws IOException {
        return this.load(this.getDefaultOptions());
    }
    
    NodeType load(final ConfigurationOptions p0) throws IOException;
    
    void save(final ConfigurationNode p0) throws IOException;
    
    default NodeType createEmptyNode() {
        return this.createEmptyNode(this.getDefaultOptions());
    }
    
    NodeType createEmptyNode(final ConfigurationOptions p0);
}
