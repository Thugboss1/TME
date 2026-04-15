// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.commented;

import java.util.Map;
import java.util.List;
import slimeknights.mantle.configurate.ConfigurationNode;
import java.util.Optional;
import slimeknights.mantle.configurate.ConfigurationOptions;
import java.util.concurrent.atomic.AtomicReference;
import slimeknights.mantle.configurate.SimpleConfigurationNode;

public class SimpleCommentedConfigurationNode extends SimpleConfigurationNode implements CommentedConfigurationNode
{
    private final AtomicReference<String> comment;
    
    public static SimpleCommentedConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    public static SimpleCommentedConfigurationNode root(final ConfigurationOptions options) {
        return new SimpleCommentedConfigurationNode(null, null, options);
    }
    
    protected SimpleCommentedConfigurationNode(final Object path, final SimpleConfigurationNode parent, final ConfigurationOptions options) {
        super(path, parent, options);
        this.comment = new AtomicReference<String>();
    }
    
    @Override
    public Optional<String> getComment() {
        return Optional.ofNullable(this.comment.get());
    }
    
    @Override
    public SimpleCommentedConfigurationNode setComment(final String comment) {
        this.attachIfNecessary();
        this.comment.set(comment);
        return this;
    }
    
    @Override
    public SimpleCommentedConfigurationNode getParent() {
        return (SimpleCommentedConfigurationNode)super.getParent();
    }
    
    @Override
    protected SimpleCommentedConfigurationNode createNode(final Object path) {
        return new SimpleCommentedConfigurationNode(path, this, this.getOptions());
    }
    
    @Override
    public SimpleCommentedConfigurationNode setValue(final Object value) {
        if (value instanceof CommentedConfigurationNode && ((CommentedConfigurationNode)value).getComment().isPresent()) {
            this.setComment(((CommentedConfigurationNode)value).getComment().get());
        }
        return (SimpleCommentedConfigurationNode)super.setValue(value);
    }
    
    @Override
    public SimpleCommentedConfigurationNode mergeValuesFrom(final ConfigurationNode other) {
        if (other instanceof CommentedConfigurationNode) {
            final Optional<String> otherComment = ((CommentedConfigurationNode)other).getComment();
            if (otherComment.isPresent()) {
                this.comment.compareAndSet(null, otherComment.get());
            }
        }
        return (SimpleCommentedConfigurationNode)super.mergeValuesFrom(other);
    }
    
    @Override
    public SimpleCommentedConfigurationNode getNode(final Object... path) {
        return (SimpleCommentedConfigurationNode)super.getNode(path);
    }
    
    @Override
    public List<? extends SimpleCommentedConfigurationNode> getChildrenList() {
        return (List<? extends SimpleCommentedConfigurationNode>)super.getChildrenList();
    }
    
    @Override
    public Map<Object, ? extends SimpleCommentedConfigurationNode> getChildrenMap() {
        return (Map<Object, ? extends SimpleCommentedConfigurationNode>)super.getChildrenMap();
    }
    
    @Override
    public SimpleCommentedConfigurationNode getAppendedNode() {
        return (SimpleCommentedConfigurationNode)super.getAppendedNode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SimpleCommentedConfigurationNode)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final SimpleCommentedConfigurationNode that = (SimpleCommentedConfigurationNode)o;
        return this.comment.equals(that.comment);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.comment.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "SimpleCommentedConfigurationNode{super=" + super.toString() + "comment=" + this.comment + '}';
    }
}
