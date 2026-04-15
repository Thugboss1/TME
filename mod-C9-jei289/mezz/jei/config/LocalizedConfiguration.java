// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import java.util.Locale;
import java.util.Arrays;
import net.minecraftforge.common.config.Property;
import mezz.jei.util.Translator;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class LocalizedConfiguration extends Configuration
{
    private static final String commentPostfix = ".comment";
    private final String keyPrefix;
    private final String defaultLocalized;
    private final String validLocalized;
    
    public LocalizedConfiguration(final String keyPrefix, final File file, final String configVersion) {
        super(file, configVersion);
        this.keyPrefix = keyPrefix + '.';
        this.defaultLocalized = Translator.translateToLocal(this.keyPrefix + "default");
        this.validLocalized = Translator.translateToLocal(this.keyPrefix + "valid");
    }
    
    public void addCategory(final String categoryName) {
        final String categoryKey = this.keyPrefix + categoryName;
        final String commentKey = categoryKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        this.setCategoryComment(categoryName, comment);
        this.setCategoryLanguageKey(categoryName, categoryKey);
    }
    
    public boolean getBoolean(final String category, final String name, final boolean defaultValue) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        return this.getBoolean(name, category, defaultValue, comment, langKey);
    }
    
    public String getString(final String name, final String category, final String defaultValue) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        return this.getString(name, category, defaultValue, comment, langKey);
    }
    
    public Property getString(final String name, final String category, final String defaultValue, final String[] validValues) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        final Property prop = this.get(category, name, defaultValue);
        prop.setLanguageKey(langKey);
        prop.setComment(comment + " [" + this.defaultLocalized + ": " + defaultValue + "] [" + this.validLocalized + ": " + Arrays.toString(validValues) + ']');
        return prop;
    }
    
    public <T extends Enum<T>> T getEnum(final String name, final String category, final T defaultValue, final T[] validEnumValues) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        final Property prop = this.get(category, name, defaultValue.name());
        final String[] validValues = new String[validEnumValues.length];
        for (int i = 0; i < validEnumValues.length; ++i) {
            final T enumValue = validEnumValues[i];
            validValues[i] = enumValue.name().toLowerCase(Locale.ENGLISH);
        }
        prop.setValidValues(validValues);
        prop.setLanguageKey(langKey);
        prop.setComment(comment + "\n[" + this.defaultLocalized + ": " + defaultValue.name().toLowerCase(Locale.ENGLISH) + "]\n[" + this.validLocalized + ": " + Arrays.toString(prop.getValidValues()) + ']');
        final String stringValue = prop.getString();
        T enumValue = defaultValue;
        for (int j = 0; j < validValues.length; ++j) {
            if (stringValue.equalsIgnoreCase(validValues[j])) {
                enumValue = validEnumValues[j];
            }
        }
        return enumValue;
    }
    
    public <T extends Enum<T>> void setEnum(final String name, final String category, final T value, final T[] validEnumValues) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        final Property prop = this.get(category, name, value.name());
        final String[] validValues = new String[validEnumValues.length];
        for (int i = 0; i < validEnumValues.length; ++i) {
            final T enumValue = validEnumValues[i];
            validValues[i] = enumValue.name().toLowerCase(Locale.ENGLISH);
        }
        prop.setValue(value.name().toLowerCase(Locale.ENGLISH));
        prop.setValidValues(validValues);
        prop.setLanguageKey(langKey);
        prop.setComment(comment + "\n[" + this.defaultLocalized + ": " + value.name().toLowerCase(Locale.ENGLISH) + "]\n[" + this.validLocalized + ": " + Arrays.toString(prop.getValidValues()) + ']');
    }
    
    public String[] getStringList(final String name, final String category, final String[] defaultValue) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        final Property prop = this.get(category, name, defaultValue);
        prop.setLanguageKey(langKey);
        prop.setComment(comment + " [" + this.defaultLocalized + ": " + Arrays.toString(defaultValue) + ']');
        return prop.getStringList();
    }
    
    public String[] getStringList(final String name, final String category, final String[] defaultValue, final String[] validValues) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        final Property prop = this.get(category, name, defaultValue);
        prop.setLanguageKey(langKey);
        prop.setValidValues(validValues);
        prop.setComment(comment + " [" + this.defaultLocalized + ": " + Arrays.toString(defaultValue) + "] [" + this.validLocalized + ": " + Arrays.toString(prop.getValidValues()) + ']');
        return prop.getStringList();
    }
    
    public float getFloat(final String name, final String category, final float defaultValue, final float minValue, final float maxValue) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        return this.getFloat(name, category, defaultValue, minValue, maxValue, comment, langKey);
    }
    
    public int getInt(final String name, final String category, final int defaultValue, final int minValue, final int maxValue) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        return this.getInt(name, category, defaultValue, minValue, maxValue, comment, langKey);
    }
    
    public int setInt(final String name, final String category, final int value, final int minValue, final int maxValue) {
        final String langKey = this.keyPrefix + category + '.' + name;
        final String commentKey = langKey + ".comment";
        final String comment = Translator.translateToLocal(commentKey);
        final Property property = this.get(category, name, value, comment, minValue, maxValue);
        property.setLanguageKey(langKey);
        property.setValue(value);
        return property.getInt();
    }
}
