// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript.expand;

import stanhebben.zenscript.annotations.ZenMethod;
import java.util.ArrayList;
import java.util.List;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.CrafttweakerImplementationAPI;
import crafttweaker.api.chat.IChatMessage;
import stanhebben.zenscript.annotations.ZenCaster;
import crafttweaker.api.data.DataString;
import crafttweaker.api.data.IData;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.formatting.IFormattedText;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("string")
@ZenRegister
public class ExpandString
{
    @ZenOperator(OperatorType.ADD)
    public static IFormattedText add(final String str, final IFormattedText formattedText) {
        return CraftTweakerAPI.format.string(str).add(formattedText);
    }
    
    @ZenOperator(OperatorType.CAT)
    public static IFormattedText cat(final String str, final IFormattedText formattedText) {
        return add(str, formattedText);
    }
    
    @ZenCaster
    public static IData asData(final String value) {
        return new DataString(value);
    }
    
    @ZenCaster
    public static IChatMessage asChatMessage(final String value) {
        return CrafttweakerImplementationAPI.platform.getMessage(value);
    }
    
    @ZenCaster
    public static IFormattedText asFormattedText(final String value) {
        return CraftTweakerAPI.format.string(value);
    }
    
    @ZenMethod
    public static List<String> split(final String value, final String separator, @Optional final int maximum) {
        final List<String> result = new ArrayList<String>();
        int minIndex = 0;
        int numSplits = 0;
        while (minIndex + separator.length() <= value.length()) {
            final int index = value.indexOf(separator, minIndex);
            if (index < 0) {
                break;
            }
            result.add(value.substring(minIndex, index));
            minIndex = index + separator.length();
            ++numSplits;
            if (maximum > 0 && numSplits >= maximum) {
                break;
            }
        }
        result.add(value.substring(minIndex));
        return result;
    }
    
    @ZenMethod
    public static int indexOf(final String value, final String needle) {
        return value.indexOf(needle);
    }
    
    @ZenMethod
    public static int indexOf(final String value, final String needle, final int fromIndex) {
        return value.indexOf(needle, fromIndex);
    }
    
    @ZenMethod
    public static int lastIndexOf(final String value, final String needle) {
        return value.lastIndexOf(needle);
    }
    
    @ZenMethod
    public static int lastIndexOf(final String value, final String needle, final int fromIndex) {
        return value.lastIndexOf(value, fromIndex);
    }
}
