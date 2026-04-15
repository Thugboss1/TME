// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.placeholder;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;

public abstract class PlaceholderTextContainer
{
    private final String placeholderIdentifier;
    
    public PlaceholderTextContainer(@Nonnull final String uniquePlaceholderIdentifier) {
        this.placeholderIdentifier = uniquePlaceholderIdentifier;
    }
    
    public abstract String replacePlaceholders(final String p0);
    
    public abstract String getPlaceholder();
    
    public abstract String getCategory();
    
    public abstract String getDisplayName();
    
    public abstract String[] getDescription();
    
    public String getIdentifier() {
        return this.placeholderIdentifier;
    }
    
    public static List<String> getPlaceholdersWithValue(final String in, final String placeholderBase) {
        final List<String> l = new ArrayList<String>();
        try {
            if (in.contains(placeholderBase)) {
                int index = -1;
                for (int i = 0; i < in.length(); ++i) {
                    final String s = "" + in.charAt(i);
                    if (s.equals("%")) {
                        if (index == -1) {
                            index = i;
                        }
                        else {
                            final String sub = in.substring(index, i + 1);
                            if (sub.startsWith(placeholderBase) && sub.endsWith("%")) {
                                l.add(sub);
                            }
                            index = -1;
                        }
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return l;
    }
    
    public static String getPlaceholderWithoutPercentPrefixSuffix(final String placeholderWithPrefixSuffix) {
        return placeholderWithPrefixSuffix.substring(1, placeholderWithPrefixSuffix.length() - 1);
    }
}
