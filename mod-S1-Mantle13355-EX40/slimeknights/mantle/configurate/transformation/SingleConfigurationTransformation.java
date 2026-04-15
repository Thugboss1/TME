// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import slimeknights.mantle.configurate.ConfigurationNode;
import java.util.Map;

class SingleConfigurationTransformation extends ConfigurationTransformation
{
    private final MoveStrategy strategy;
    private final Map<Object[], TransformAction> actions;
    private final ThreadLocal<NodePath> sharedPath;
    
    protected SingleConfigurationTransformation(final Map<Object[], TransformAction> actions, final MoveStrategy strategy) {
        this.sharedPath = new ThreadLocal<NodePath>() {
            @Override
            protected NodePath initialValue() {
                return new NodePath();
            }
        };
        this.actions = actions;
        this.strategy = strategy;
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    @Override
    public void apply(final ConfigurationNode node) {
        for (final Map.Entry<Object[], TransformAction> ent : this.actions.entrySet()) {
            this.applySingleAction(node, ent.getKey(), 0, node, ent.getValue());
        }
    }
    
    protected void applySingleAction(final ConfigurationNode start, final Object[] path, final int startIdx, ConfigurationNode node, final TransformAction action) {
        for (int i = startIdx; i < path.length; ++i) {
            if (path[i] == SingleConfigurationTransformation.WILDCARD_OBJECT) {
                if (node.hasListChildren()) {
                    final List<? extends ConfigurationNode> children = node.getChildrenList();
                    for (int cI = 0; cI < children.size(); ++cI) {
                        path[i] = cI;
                        this.applySingleAction(start, path, i + 1, (ConfigurationNode)children.get(cI), action);
                    }
                    path[i] = SingleConfigurationTransformation.WILDCARD_OBJECT;
                }
                else {
                    if (!node.hasMapChildren()) {
                        return;
                    }
                    for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.getChildrenMap().entrySet()) {
                        path[i] = ent.getKey();
                        this.applySingleAction(start, path, i + 1, (ConfigurationNode)ent.getValue(), action);
                    }
                    path[i] = SingleConfigurationTransformation.WILDCARD_OBJECT;
                }
                return;
            }
            node = node.getNode(path[i]);
            if (node.isVirtual()) {
                return;
            }
        }
        final NodePath immutablePath = this.sharedPath.get();
        immutablePath.arr = path;
        final Object[] transformedPath = action.visitPath(immutablePath, node);
        if (transformedPath != null && !Arrays.equals(path, transformedPath)) {
            this.strategy.move(node, start.getNode(transformedPath));
            node.setValue(null);
        }
    }
}
