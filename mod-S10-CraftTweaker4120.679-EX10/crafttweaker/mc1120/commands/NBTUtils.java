// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import crafttweaker.CraftTweakerAPI;

public class NBTUtils
{
    public static String getAppealingString(final String string) {
        CraftTweakerAPI.logInfo("Compact NBT:");
        CraftTweakerAPI.logInfo(string);
        final StringBuilder stringBuilder = new StringBuilder();
        final StringBuilder stringBuilderNonColor = new StringBuilder();
        int currentIndent = 0;
        boolean inQuotes = false;
        boolean isInValue = false;
        stringBuilder.append("§e\u251c");
        stringBuilderNonColor.append("\n\u251c");
        for (int i = 0; i < string.length(); ++i) {
            final char[] cArray = { '\0' };
            string.getChars(i, i + 1, cArray, 0);
            final char c = cArray[0];
            switch (c) {
                case '\"': {
                    inQuotes = !inQuotes;
                    stringBuilder.append("§3\"");
                    stringBuilderNonColor.append(c);
                    break;
                }
                case '[':
                case '{': {
                    if (!inQuotes) {
                        ++currentIndent;
                        isInValue = false;
                        stringBuilder.append("§2").append(c);
                        addNewLine(stringBuilder, currentIndent);
                        stringBuilderNonColor.append(c);
                        addNewLineNoColor(stringBuilderNonColor, currentIndent);
                        break;
                    }
                    stringBuilder.append("§b").append(c);
                    stringBuilderNonColor.append(c);
                    break;
                }
                case ']':
                case '}': {
                    if (!inQuotes) {
                        --currentIndent;
                        isInValue = false;
                        addNewLine(stringBuilder, currentIndent);
                        stringBuilder.append("§2").append(c);
                        addNewLineNoColor(stringBuilderNonColor, currentIndent);
                        stringBuilderNonColor.append(c);
                        break;
                    }
                    stringBuilder.append("§b").append(c);
                    stringBuilderNonColor.append(c);
                    break;
                }
                case ',': {
                    if (!inQuotes) {
                        isInValue = false;
                        stringBuilder.append("§2,");
                        addNewLine(stringBuilder, currentIndent);
                        stringBuilderNonColor.append(c);
                        addNewLineNoColor(stringBuilderNonColor, currentIndent);
                        break;
                    }
                    stringBuilder.append("§b,");
                    stringBuilderNonColor.append(c);
                    break;
                }
                case ':': {
                    if (!inQuotes) {
                        isInValue = true;
                        stringBuilder.append("§2").append(c);
                        stringBuilderNonColor.append(c);
                        break;
                    }
                    stringBuilder.append("§b").append(c);
                    stringBuilderNonColor.append(c);
                    break;
                }
                default: {
                    if (inQuotes) {
                        stringBuilder.append("§b").append(c);
                        stringBuilderNonColor.append(c);
                        break;
                    }
                    if (isInValue) {
                        stringBuilder.append("§b").append(c);
                        stringBuilderNonColor.append(c);
                        break;
                    }
                    stringBuilder.append(c);
                    stringBuilderNonColor.append(c);
                    break;
                }
            }
        }
        CraftTweakerAPI.logInfo("Fancy NBT:");
        CraftTweakerAPI.logInfo(stringBuilderNonColor.toString());
        return stringBuilder.toString();
    }
    
    private static void addNewLine(final StringBuilder s, final int indent) {
        s.append("\n§e\u251c");
        for (int j = 0; j < indent; ++j) {
            s.append("§e    ");
        }
    }
    
    private static void addNewLineNoColor(final StringBuilder s, final int indent) {
        s.append("\n\u251c");
        for (int j = 0; j < indent; ++j) {
            s.append("    ");
        }
    }
}
