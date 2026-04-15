// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import cofh.shade.com.typesafe.config.Config;
import cofh.shade.com.typesafe.config.ConfigObject;
import cofh.cofhworld.CoFHWorld;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.cofhworld.util.random.WeightedString;
import java.util.List;
import cofh.shade.com.typesafe.config.ConfigValue;

public class StringData
{
    public static boolean parseStringList(final ConfigValue stringEntry, final List<WeightedString> list) {
        if (stringEntry.valueType() == ConfigValueType.LIST) {
            final ConfigList configList = (ConfigList)stringEntry;
            for (int i = 0, e = configList.size(); i < e; ++i) {
                final WeightedString entry = parseStringEntry(configList.get(i));
                if (entry == null) {
                    return false;
                }
                list.add(entry);
            }
        }
        else {
            final WeightedString entry2 = parseStringEntry(stringEntry);
            if (entry2 == null) {
                return false;
            }
            list.add(entry2);
        }
        return true;
    }
    
    public static WeightedString parseStringEntry(final ConfigValue stringEntry) {
        int weight = 100;
        String value = null;
        switch (stringEntry.valueType()) {
            case LIST: {
                CoFHWorld.log.warn("Lists are not supported for string values at line {}.", (Object)stringEntry.origin().lineNumber());
                return null;
            }
            case NULL: {
                CoFHWorld.log.warn("Null string entry at line {}", (Object)stringEntry.origin().lineNumber());
                return null;
            }
            case OBJECT: {
                final Config stringObject = ((ConfigObject)stringEntry).toConfig();
                if (stringObject.hasPath("name")) {
                    value = stringObject.getString("name");
                }
                else {
                    CoFHWorld.log.warn("Value missing 'name' field at line {}", (Object)stringEntry.origin().lineNumber());
                }
                if (stringObject.hasPath("weight")) {
                    weight = stringObject.getInt("weight");
                    break;
                }
                break;
            }
            case BOOLEAN:
            case NUMBER:
            case STRING: {
                value = String.valueOf(stringEntry.unwrapped());
                break;
            }
        }
        return new WeightedString(value, weight);
    }
}
