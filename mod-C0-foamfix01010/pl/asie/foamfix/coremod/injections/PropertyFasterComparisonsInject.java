// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.IStringSerializable;
import com.google.common.base.Optional;
import java.util.Collection;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyFasterComparisonsInject
{
    public static class Bool extends PropertyHelper<Boolean>
    {
        protected Bool(final String name) {
            super(name, (Class)Boolean.class);
        }
        
        public boolean equals(final Object other) {
            return other == this || (other instanceof PropertyBool && super.equals(other));
        }
        
        public int hashCode() {
            return super.hashCode();
        }
        
        public Collection<Boolean> func_177700_c() {
            return null;
        }
        
        public Optional<Boolean> func_185929_b(final String s) {
            return null;
        }
        
        public String getName(final Boolean aBoolean) {
            return null;
        }
    }
    
    public static class Enum<T extends java.lang.Enum<T> & IStringSerializable> extends PropertyEnum<T>
    {
        protected Enum(final String name, final Class<T> valueClass, final Collection<T> allowedValues) {
            super(name, (Class)valueClass, (Collection)allowedValues);
        }
        
        public boolean equals(final Object p_equals_1_) {
            if (this == p_equals_1_) {
                return true;
            }
            if (p_equals_1_ instanceof PropertyEnum && super.equals(p_equals_1_)) {
                final PropertyEnum<?> propertyenum = (PropertyEnum<?>)p_equals_1_;
                return this.field_177711_a.equals((Object)propertyenum.field_177711_a) && (this.func_177699_b() == propertyenum.func_177699_b() || this.field_177710_b.equals(propertyenum.field_177710_b));
            }
            return false;
        }
    }
}
