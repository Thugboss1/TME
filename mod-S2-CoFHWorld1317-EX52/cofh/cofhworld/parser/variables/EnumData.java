// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import cofh.shade.com.typesafe.config.Config;
import cofh.shade.com.typesafe.config.ConfigObject;
import cofh.cofhworld.CoFHWorld;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.cofhworld.util.random.WeightedEnum;
import java.util.List;
import cofh.shade.com.typesafe.config.ConfigValue;

public class EnumData
{
    public static <T extends Enum<T>> boolean parseEnumList(final ConfigValue enumEntry, final List<WeightedEnum<T>> list, final Class<T> values) {
        if (enumEntry.valueType() == ConfigValueType.LIST) {
            final ConfigList configList = (ConfigList)enumEntry;
            for (int i = 0, e = configList.size(); i < e; ++i) {
                final WeightedEnum<T> entry = parseEnumEntry(configList.get(i), values);
                if (entry == null) {
                    return false;
                }
                list.add(entry);
            }
        }
        else {
            final WeightedEnum<T> entry2 = parseEnumEntry(enumEntry, values);
            if (entry2 == null) {
                return false;
            }
            list.add(entry2);
        }
        return true;
    }
    
    public static <T extends Enum<T>> WeightedEnum<T> parseEnumEntry(final ConfigValue enumEntry, final Class<T> values) {
        int weight = 100;
        String type = null;
        switch (enumEntry.valueType()) {
            case LIST: {
                CoFHWorld.log.warn("Lists are not supported for enum values at line {}.", (Object)enumEntry.origin().lineNumber());
                return null;
            }
            case NULL: {
                CoFHWorld.log.warn("Null enum entry at line {}", (Object)enumEntry.origin().lineNumber());
                return null;
            }
            case OBJECT: {
                final Config enumObject = ((ConfigObject)enumEntry).toConfig();
                if (enumObject.hasPath("name")) {
                    type = enumObject.getString("name");
                }
                else {
                    CoFHWorld.log.warn("Value missing 'name' field at line {}", (Object)enumEntry.origin().lineNumber());
                }
                if (enumObject.hasPath("weight")) {
                    weight = enumObject.getInt("weight");
                    break;
                }
                break;
            }
            case STRING: {
                type = String.valueOf(enumEntry.unwrapped());
                break;
            }
            default: {
                CoFHWorld.log.warn("Invalid type for enum at line {}", (Object)enumEntry.origin().lineNumber());
                return null;
            }
        }
        try {
            final T v = Enum.valueOf(values, type);
            return new WeightedEnum<T>(v, weight);
        }
        catch (final IllegalArgumentException e) {
            CoFHWorld.log.error("Invalid enum entry {} on line {}", (Object)type, (Object)enumEntry.origin().lineNumber());
            return null;
        }
    }
}
