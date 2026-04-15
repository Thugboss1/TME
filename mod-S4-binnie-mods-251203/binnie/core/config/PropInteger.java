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
@ConfigProperty.Type(propertyClass = PropertyInteger.class)
public @interface PropInteger {
    public static class PropertyInteger extends PropertyBase<Integer, PropInteger>
    {
        public PropertyInteger(final Field field, final BinnieConfiguration file, final ConfigProperty configProperty, final PropInteger annotedProperty) throws IllegalArgumentException, IllegalAccessException {
            super(field, file, configProperty, annotedProperty);
        }
        
        @Override
        protected Property getProperty() {
            return this.getFile().get(this.getCategory(), this.getKey(), (int)((PropertyBase<Integer, AnnotationType>)this).getDefaultValue());
        }
        
        @Override
        protected Integer getConfigValue() {
            return super.getProperty().getInt((int)((PropertyBase<Integer, AnnotationType>)this).getDefaultValue());
        }
        
        @Override
        protected void addComments() {
            this.addComment("Default value is " + ((PropertyBase<Object, AnnotationType>)this).getDefaultValue() + '.');
        }
    }
}
