// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.transformation;

import slimeknights.mantle.configurate.ConfigurationNode;

@FunctionalInterface
public interface TransformAction
{
    Object[] visitPath(final ConfigurationTransformation.NodePath p0, final ConfigurationNode p1);
}
