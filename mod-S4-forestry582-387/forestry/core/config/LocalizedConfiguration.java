// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.config;

import org.apache.commons.lang3.text.WordUtils;
import java.util.Arrays;
import forestry.core.utils.Translator;
import net.minecraftforge.common.config.Property;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class LocalizedConfiguration extends Configuration
{
    public LocalizedConfiguration(final File file, final String configVersion) {
        super(file, configVersion);
    }
    
    public Configuration setCategoryLanguageKey(final String categoryName) {
        final String categoryKey = "for.config" + categoryName;
        return super.setCategoryLanguageKey(categoryName, categoryKey);
    }
    
    public boolean getBoolean(final String category, final String name, final boolean defaultValue, final String comment) {
        final Property prop = this.get(category, name, defaultValue);
        prop.setComment(comment + " [default: " + defaultValue + "]");
        return prop.getBoolean(defaultValue);
    }
    
    public boolean getBooleanLocalized(final String category, final String name, final boolean defaultValue) {
        return this.getBooleanLocalizedFormatted(category, name, defaultValue, "");
    }
    
    public boolean getBooleanLocalizedFormatted(final String category, final String name, final boolean defaultValue, final Object... args) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        final String comment = Translator.translateToLocalFormatted(commentKey, args);
        return this.getBoolean(name, category, defaultValue, comment, langKey);
    }
    
    public String getStringLocalized(final String category, final String name, final String defaultValue) {
        return this.getStringLocalized(category, name, defaultValue, new String[0]);
    }
    
    public String getStringLocalized(final String category, final String name, final String defaultValue, final String[] validValues) {
        return this.getStringLocalizedFormatted(category, name, defaultValue, validValues, "");
    }
    
    public String getStringLocalizedFormatted(final String category, final String name, final String defaultValue, final String[] validValues, final Object... args) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        final String comment = Translator.translateToLocalFormatted(commentKey, args);
        final Property prop = this.get(category, name, defaultValue);
        prop.setValidValues(validValues);
        prop.setLanguageKey(langKey);
        prop.setComment(comment + this.getValidOptions(prop));
        return prop.getString();
    }
    
    public <T extends Enum<T>> T getEnumLocalized(final String category, final String name, final T defaultValue, final T[] validEnumValues) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        String comment = "";
        if (Translator.canTranslateToLocal(commentKey)) {
            comment = Translator.translateToLocal(commentKey);
        }
        final Property prop = this.get(category, name, defaultValue.name());
        final String[] validValues = new String[validEnumValues.length];
        for (int i = 0; i < validEnumValues.length; ++i) {
            final T enumValue = validEnumValues[i];
            validValues[i] = enumValue.name();
        }
        prop.setValidValues(validValues);
        prop.setLanguageKey(langKey);
        prop.setComment(comment + " [default: " + defaultValue + "] [valid: " + Arrays.toString(prop.getValidValues()) + "]");
        final String stringValue = prop.getString();
        T enumValue = defaultValue;
        for (int j = 0; j < validValues.length; ++j) {
            if (stringValue.equals(validValues[j])) {
                enumValue = validEnumValues[j];
            }
        }
        return enumValue;
    }
    
    public String[] getStringListLocalized(final String category, final String name, final String[] defaultValue) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        String comment = "";
        if (Translator.canTranslateToLocal(commentKey)) {
            comment = Translator.translateToLocal(commentKey);
        }
        return super.getStringList(name, category, defaultValue, comment);
    }
    
    public String[] getStringListLocalized(final String category, final String name, final String[] defaultValue, final String[] validValues) {
        return this.getStringListLocalizedFormatted(category, name, defaultValue, validValues, "");
    }
    
    public String[] getStringListLocalizedFormatted(final String category, final String name, final String[] defaultValue, final String[] validValues, final Object... args) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        final String comment = Translator.translateToLocalFormatted(commentKey, args);
        final Property prop = this.get(category, name, defaultValue);
        prop.setLanguageKey(langKey);
        prop.setValidValues(validValues);
        prop.setComment(comment + this.getValidOptions(prop));
        return prop.getStringList();
    }
    
    private String getValidOptions(final Property prop) {
        final String defautValue = prop.isList() ? Arrays.toString(prop.getDefaults()) : prop.getDefault();
        String ret = " [default: " + defautValue + "]";
        if (prop.getValidValues().length != 0) {
            ret = ret + " [valid: " + Arrays.toString(prop.getValidValues()) + "]";
        }
        return ret;
    }
    
    public float getFloatLocalized(final String category, final String name, final float defaultValue, final float minValue, final float maxValue) {
        return this.getFloatLocalizedFormatted(category, name, defaultValue, minValue, maxValue, "");
    }
    
    public float getFloatLocalizedFormatted(final String category, final String name, final float defaultValue, final float minValue, final float maxValue, final Object... args) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        final String comment = Translator.translateToLocalFormatted(commentKey, args);
        return this.getFloat(name, category, defaultValue, minValue, maxValue, comment, langKey);
    }
    
    public int getIntLocalized(final String category, final String name, final int defaultValue, final int minValue, final int maxValue) {
        return this.getIntLocalizedFormatted(category, name, defaultValue, minValue, maxValue, "");
    }
    
    public int getIntLocalizedFormatted(final String category, final String name, final int defaultValue, final int minValue, final int maxValue, final Object... args) {
        final String langKey = "for.config." + category + '.' + name;
        final String commentKey = langKey + '.' + "comment";
        final String comment = Translator.translateToLocalFormatted(commentKey, args);
        return this.getInt(name, category, defaultValue, minValue, maxValue, comment, langKey);
    }
    
    public void addCategoryCommentLocalized(final String category) {
        final String langKey = "for.config." + category + '.' + "category_comment";
        this.setCategoryComment(category, WordUtils.wrap(Translator.translateToLocal(langKey), 100));
    }
}
