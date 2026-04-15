// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config.impl;

import java.util.Collection;

final class ConfigNodeConcatenation extends ConfigNodeComplexValue
{
    ConfigNodeConcatenation(final Collection<AbstractConfigNode> children) {
        super(children);
    }
    
    protected ConfigNodeConcatenation newNode(final Collection<AbstractConfigNode> nodes) {
        return new ConfigNodeConcatenation(nodes);
    }
}
