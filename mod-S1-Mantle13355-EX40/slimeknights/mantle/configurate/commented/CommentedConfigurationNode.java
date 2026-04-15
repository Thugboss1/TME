// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.commented;

import java.util.Map;
import java.util.List;
import java.util.Optional;
import slimeknights.mantle.configurate.ConfigurationNode;

public interface CommentedConfigurationNode extends ConfigurationNode
{
    Optional<String> getComment();
    
    CommentedConfigurationNode setComment(final String p0);
    
    CommentedConfigurationNode getParent();
    
    List<? extends CommentedConfigurationNode> getChildrenList();
    
    Map<Object, ? extends CommentedConfigurationNode> getChildrenMap();
    
    CommentedConfigurationNode setValue(final Object p0);
    
    CommentedConfigurationNode mergeValuesFrom(final ConfigurationNode p0);
    
    CommentedConfigurationNode getAppendedNode();
    
    CommentedConfigurationNode getNode(final Object... p0);
}
