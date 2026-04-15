// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import java.lang.reflect.Field;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@ConfigProperty.Type(propertyClass = PropertyDouble.class)
public @interface PropDouble {
    public static class PropertyDouble extends PropertyBase<Double, PropDouble>
    {
        public PropertyDouble(final Field field, final BinnieConfiguration file, final ConfigProperty configProperty, final PropDouble annotedProperty) throws IllegalArgumentException, IllegalAccessException {
            super(field, file, configProperty, annotedProperty);
        }
        
        @Override
        protected Property getProperty() {
            return this.getFile().get(this.getCategory(), this.getKey(), (double)((PropertyBase<Double, AnnotationType>)this).getDefaultValue());
        }
        
        @Override
        protected Double getConfigValue() {
            return super.getProperty().getDouble((double)((PropertyBase<Double, AnnotationType>)this).getDefaultValue());
        }
        
        @Override
        protected void addComments() {
            this.addComment("Default value is " + ((PropertyBase<Object, AnnotationType>)this).getDefaultValue() + '.');
        }
    }
}
