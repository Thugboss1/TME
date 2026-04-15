// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.helper;

import java.util.Objects;
import javax.annotation.Nonnull;

public class ComponentSelectorTag
{
    private final String tag;
    
    public ComponentSelectorTag(final String tag) {
        if (tag == null || tag.isEmpty()) {
            throw new IllegalArgumentException("Tried to create tag object will null or empty tag!");
        }
        this.tag = tag;
    }
    
    @Nonnull
    public String getTag() {
        return this.tag;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ComponentSelectorTag that = (ComponentSelectorTag)o;
        return Objects.equals(this.tag, that.tag);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.tag);
    }
}
