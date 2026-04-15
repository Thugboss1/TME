// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import java.util.Iterator;
import java.util.Map;
import slimeknights.mantle.configurate.ConfigurationNode;
import java.util.SortedMap;

class VersionedTransformation extends ConfigurationTransformation
{
    private final Object[] versionPath;
    private final SortedMap<Integer, ConfigurationTransformation> versionTransformations;
    
    VersionedTransformation(final Object[] versionPath, final SortedMap<Integer, ConfigurationTransformation> versionTransformations) {
        this.versionPath = versionPath;
        this.versionTransformations = versionTransformations;
    }
    
    @Override
    public void apply(final ConfigurationNode node) {
        final ConfigurationNode versionNode = node.getNode(this.versionPath);
        int currentVersion = versionNode.getInt(-1);
        for (final Map.Entry<Integer, ConfigurationTransformation> entry : this.versionTransformations.entrySet()) {
            if (entry.getKey() <= currentVersion) {
                continue;
            }
            entry.getValue().apply(node);
            currentVersion = entry.getKey();
        }
        versionNode.setValue(currentVersion);
    }
}
