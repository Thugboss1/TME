// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline.attribute;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.ArrayList;

public abstract class AttributeKey<T>
{
    public final int attributeKeyIndex;
    
    public AttributeKey() {
        this.attributeKeyIndex = registerAttributeKey(this);
    }
    
    public abstract T newArray(final int p0);
    
    public static class AttributeKeyRegistry
    {
        private static ArrayList<AttributeKey<?>> attributeKeys;
        
        private static int registerAttributeKey(final AttributeKey<?> attr) {
            AttributeKeyRegistry.attributeKeys.add(attr);
            return AttributeKeyRegistry.attributeKeys.size() - 1;
        }
        
        public static AttributeKey<?> getAttributeKey(final int index) {
            return AttributeKeyRegistry.attributeKeys.get(index);
        }
        
        public static List<AttributeKey<?>> getRegisteredAttributeKeys() {
            return (List<AttributeKey<?>>)ImmutableList.copyOf((Collection)AttributeKeyRegistry.attributeKeys);
        }
        
        static {
            AttributeKeyRegistry.attributeKeys = new ArrayList<AttributeKey<?>>();
        }
    }
}
