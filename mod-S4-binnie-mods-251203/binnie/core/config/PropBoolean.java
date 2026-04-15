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
@ConfigProperty.Type(propertyClass = PropertyBoolean.class)
public @interface PropBoolean {
    public static class PropertyBoolean extends PropertyBase<Boolean, PropBoolean>
    {
        public PropertyBoolean(final Field field, final BinnieConfiguration file, final ConfigProperty configProperty, final PropBoolean annotedProperty) throws IllegalArgumentException, IllegalAccessException {
            super(field, file, configProperty, annotedProperty);
        }
        
        @Override
        protected Property getProperty() {
            return this.getFile().get(this.getCategory(), this.getKey(), (boolean)((PropertyBase<Boolean, AnnotationType>)this).getDefaultValue());
        }
        
        @Override
        protected Boolean getConfigValue() {
            return super.getProperty().getBoolean((boolean)((PropertyBase<Boolean, AnnotationType>)this).getDefaultValue());
        }
        
        @Override
        protected void addComments() {
            this.addComment("Default value is " + ((PropertyBase<Object, AnnotationType>)this).getDefaultValue() + '.');
        }
    }
}
