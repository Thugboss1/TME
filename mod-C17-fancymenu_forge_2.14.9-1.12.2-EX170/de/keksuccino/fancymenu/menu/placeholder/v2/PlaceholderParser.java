// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2;

import org.apache.logging.log4j.LogManager;
import java.util.List;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import java.util.HashMap;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v1.DynamicValueHelper;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class PlaceholderParser
{
    private static final Logger LOGGER;
    private static Map<String, Long> logCooldown;
    
    public static String replacePlaceholders(String in) {
        if (in == null) {
            in = "";
        }
        updateLogHandler();
        in = DynamicValueHelper.convertFromRaw(in);
        String original;
        in = (original = StringUtils.convertFormatCodes(in, "&", "§"));
        String replaced = null;
        while (replaced == null || !replaced.equals(original)) {
            if (replaced != null) {
                original = replaced;
            }
            replaced = innerReplacePlaceholders(original);
            if (replaced == null) {
                break;
            }
        }
        if (replaced != null) {
            replaced = StringUtils.convertFormatCodes(replaced, "&", "§");
            return replaced.replace("\\\"", "\"").replace("\\{", "{").replace("\\}", "}");
        }
        return in;
    }
    
    @Nullable
    private static String innerReplacePlaceholders(final String in) {
        try {
            String out = in;
            int skipToIndex = 0;
            int currentIndex = 0;
            for (final char c : in.toCharArray()) {
                if (currentIndex >= skipToIndex) {
                    final String s = String.valueOf(c);
                    if (s.equals("{") && in.substring(currentIndex).startsWith("{\"placeholder\":")) {
                        final int endIndex = findEndIndex(in, currentIndex);
                        if (endIndex <= currentIndex) {
                            logError("[FANCYMENU] Unable to replace placeholder! EndIndex <= CurrentIndex: " + in);
                            return null;
                        }
                        skipToIndex = endIndex;
                        final String ps = in.substring(currentIndex, endIndex);
                        final String placeholderIdentifier = getPlaceholderIdentifier(ps);
                        if (placeholderIdentifier == null) {
                            logError("[FANCYMENU] Unable to parse placeholder identifier: " + in);
                            return null;
                        }
                        final Placeholder p = PlaceholderRegistry.getPlaceholderForIdentifier(placeholderIdentifier);
                        if (p != null) {
                            final int valueStartIndex = findValueStartIndex(ps);
                            if (valueStartIndex != -1) {
                                final int valueEndIndex = findEndIndex(ps, valueStartIndex + 10);
                                if (valueEndIndex <= valueStartIndex) {
                                    logError("[FANCYMENU] Unable to replace placeholder! ValueEndIndex <= ValueStartIndex: " + ps);
                                    return null;
                                }
                                final String valueString = ps.substring(valueStartIndex + 10 + 1, valueEndIndex - 1);
                                final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
                                dps.values = getPlaceholderValues(p, valueString);
                                dps.placeholder = p.id;
                                dps.originalString = ps;
                                final Map<String, String> finalValues = new LinkedHashMap<String, String>();
                                for (final Map.Entry<String, String> m : dps.values.entrySet()) {
                                    final String inner = innerReplacePlaceholders(m.getValue());
                                    finalValues.put(m.getKey(), inner);
                                }
                                dps.values = finalValues;
                                final String actualTextOfPs = p.getReplacementFor(dps);
                                if (actualTextOfPs != null) {
                                    out = out.replace(dps.originalString, actualTextOfPs);
                                }
                            }
                            else {
                                final DeserializedPlaceholderString dps2 = new DeserializedPlaceholderString();
                                dps2.placeholder = placeholderIdentifier;
                                dps2.originalString = ps;
                                final String actualTextOfPs2 = p.getReplacementFor(dps2);
                                if (actualTextOfPs2 != null) {
                                    out = out.replace(dps2.originalString, actualTextOfPs2);
                                }
                            }
                        }
                        else {
                            logError("[FANCYMENU] Unknown placeholder: " + ps);
                        }
                    }
                }
                ++currentIndex;
            }
            return out;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Nullable
    private static String getPlaceholderIdentifier(final String placeholderString) {
        if (placeholderString != null && placeholderString.startsWith("{\"placeholder\":\"")) {
            return placeholderString.split("[\"]")[3];
        }
        return null;
    }
    
    @Nonnull
    private static Map<String, String> getPlaceholderValues(final Placeholder placeholder, final String valueString) {
        if (placeholder == null || valueString == null || placeholder.getValueNames() == null || placeholder.getValueNames().isEmpty()) {
            return new HashMap<String, String>();
        }
        final Map<String, String> m = new LinkedHashMap<String, String>();
        try {
            int currentIndex = 0;
            int inValueDepth = 0;
            String currentValueName = null;
            int currentValueStartIndex = 0;
            for (final char c : valueString.toCharArray()) {
                if (currentIndex >= currentValueStartIndex) {
                    final String s = String.valueOf(c);
                    if (s.equals("\"")) {
                        if (currentValueName != null) {
                            if (inValueDepth == 0 && !valueString.substring(currentIndex - 1).startsWith("\\") && isEndOfValueContent(placeholder, valueString, currentIndex)) {
                                final String valueContent = valueString.substring(currentValueStartIndex, currentIndex);
                                m.put(currentValueName, valueContent);
                                currentValueName = null;
                                currentValueStartIndex = 0;
                            }
                        }
                        else {
                            currentValueName = getValueNameIfStartingWithValue(placeholder, valueString.substring(currentIndex));
                            if (currentValueName != null) {
                                currentValueStartIndex = currentIndex + currentValueName.length() + 4;
                                inValueDepth = 0;
                            }
                        }
                    }
                    if (s.equals("{") && currentValueName != null && !valueString.substring(currentIndex - 1).startsWith("\\")) {
                        ++inValueDepth;
                    }
                    if (s.equals("}") && currentValueName != null && !valueString.substring(currentIndex - 1).startsWith("\\") && inValueDepth > 0) {
                        --inValueDepth;
                    }
                }
                ++currentIndex;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return m;
    }
    
    private static boolean isEndOfValueContent(final Placeholder placeholder, final String valueString, final int currentIndex) {
        if (valueString.length() == currentIndex + 1) {
            return true;
        }
        final String s1 = valueString.substring(currentIndex - 2);
        if (s1.startsWith("\"}\"")) {
            return true;
        }
        final String s2 = valueString.substring(currentIndex);
        if (s2.startsWith("\",\"")) {
            final String s3 = valueString.substring(currentIndex + 2);
            final String nextValue = getValueNameIfStartingWithValue(placeholder, s3);
            if (nextValue != null) {
                return true;
            }
        }
        return false;
    }
    
    private static String getValueNameIfStartingWithValue(final Placeholder placeholder, final String s) {
        if (placeholder.getValueNames() == null) {
            return null;
        }
        for (final String name : placeholder.getValueNames()) {
            if (s.startsWith("\"" + name + "\":\"")) {
                return name;
            }
        }
        return null;
    }
    
    private static int findValueStartIndex(final String placeholderString) {
        int currentIndex = 1;
        for (final char c : placeholderString.substring(1).toCharArray()) {
            if (String.valueOf(c).startsWith(",") && placeholderString.substring(currentIndex).startsWith(",\"values\":")) {
                return currentIndex;
            }
            ++currentIndex;
        }
        return -1;
    }
    
    private static int findEndIndex(final String in, final int startIndex) {
        if (in.substring(startIndex).startsWith("{") && (startIndex == 0 || !in.substring(startIndex - 1).startsWith("\\"))) {
            int currentIndex = startIndex + 1;
            int depth = 0;
            for (final char c : in.substring(startIndex + 1).toCharArray()) {
                if (String.valueOf(c).equals("{") && !in.substring(currentIndex - 1).startsWith("\\")) {
                    ++depth;
                }
                else if (String.valueOf(c).equals("}") && !in.substring(currentIndex - 1).startsWith("\\")) {
                    if (depth <= 0) {
                        return currentIndex + 1;
                    }
                    --depth;
                }
                ++currentIndex;
            }
        }
        return -1;
    }
    
    private static void logError(final String error) {
        if (!PlaceholderParser.logCooldown.containsKey(error)) {
            PlaceholderParser.LOGGER.error(error);
            PlaceholderParser.logCooldown.put(error, System.currentTimeMillis());
        }
    }
    
    private static void updateLogHandler() {
        final long now = System.currentTimeMillis();
        final List<String> remove = new ArrayList<String>();
        for (final Map.Entry<String, Long> m : PlaceholderParser.logCooldown.entrySet()) {
            if (m.getValue() + 10000L <= now) {
                remove.add(m.getKey());
            }
        }
        for (final String s : remove) {
            PlaceholderParser.logCooldown.remove(s);
        }
    }
    
    static {
        LOGGER = LogManager.getLogger();
        PlaceholderParser.logCooldown = new HashMap<String, Long>();
    }
}
