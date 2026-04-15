// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.data;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import crafttweaker.api.data.DataList;
import java.util.ArrayList;
import stanhebben.zenscript.parser.Token;
import crafttweaker.api.data.DataFloat;
import crafttweaker.api.data.DataInt;
import crafttweaker.api.data.DataShort;
import crafttweaker.api.data.DataByte;
import crafttweaker.api.data.DataMap;
import java.util.Collections;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.data.DataString;
import crafttweaker.api.data.DataDouble;
import crafttweaker.api.data.DataLong;
import crafttweaker.api.data.DataBool;
import java.io.IOException;
import stanhebben.zenscript.IZenCompileEnvironment;
import stanhebben.zenscript.ZenTokener;
import crafttweaker.api.data.IData;

public class StringIDataParser
{
    public static IData parse(final String expression) {
        try {
            final ZenTokener zenTokener = new ZenTokener(expression, null, "", false);
            return parse(zenTokener);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static IData parse(final ZenTokener tokener) {
        final Token next = tokener.next();
        IData base = null;
        switch (next.getType()) {
            case 5: {
                base = parseMap(tokener);
                break;
            }
            case 7: {
                base = parseList(tokener);
                break;
            }
            case 141: {
                base = new DataBool(true);
                break;
            }
            case 142: {
                base = new DataBool(false);
                break;
            }
            case 2: {
                base = new DataLong(Long.parseLong(next.getValue(), 10));
                break;
            }
            case 3: {
                base = new DataDouble(Double.parseDouble(next.getValue()));
                break;
            }
            case 4: {
                base = new DataString(next.getValue());
                break;
            }
            default: {
                CraftTweakerAPI.logError("Could not completely resolve Data near " + next.toString());
                return new DataMap(Collections.emptyMap(), true);
            }
        }
        if (tokener.optional(120) != null) {
            final Token token = tokener.next();
            switch (token.getType()) {
                case 100: {
                    return new DataBool(base.asBool());
                }
                case 101: {
                    return new DataByte(base.asByte());
                }
                case 102: {
                    return new DataShort(base.asShort());
                }
                case 103: {
                    return new DataInt(base.asInt());
                }
                case 104: {
                    return new DataLong(base.asLong());
                }
                case 105: {
                    return new DataFloat(base.asFloat());
                }
                case 107: {
                    return new DataString(base.asString());
                }
                case 1: {
                    return base;
                }
            }
        }
        return base;
    }
    
    private static IData parseList(final ZenTokener tokener) {
        final List<IData> result = new ArrayList<IData>();
        while (tokener.optional(8) == null) {
            result.add(parse(tokener));
            if (tokener.optional(11) == null) {
                tokener.required(8, "] expected");
                break;
            }
        }
        return new DataList(result, false);
    }
    
    private static IData parseMap(final ZenTokener tokener) {
        final Map<String, IData> result = new HashMap<String, IData>();
        while (tokener.optional(6) == null) {
            final String key = tokener.required(1, "Identifier expected").getValue();
            tokener.required(29, ": expected");
            result.put(key, parse(tokener));
            if (tokener.optional(11) == null) {
                tokener.required(6, "} expected");
                break;
            }
        }
        return new DataMap(result, false);
    }
}
