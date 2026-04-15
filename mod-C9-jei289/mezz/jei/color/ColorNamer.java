// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.color;

import javax.annotation.Nullable;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import java.util.Iterator;
import java.util.Set;
import mezz.jei.util.Translator;
import java.util.LinkedHashSet;
import java.util.Collection;
import java.awt.Color;
import com.google.common.collect.ImmutableMap;

public class ColorNamer
{
    private final ImmutableMap<Color, String> colorNames;
    
    public ColorNamer(final ImmutableMap<Color, String> colorNames) {
        this.colorNames = colorNames;
    }
    
    public Collection<String> getColorNames(final Iterable<Color> colors, final boolean lowercase) {
        final Set<String> allColorNames = new LinkedHashSet<String>();
        for (final Color color : colors) {
            final String colorName = this.getClosestColorName(color);
            if (colorName != null) {
                if (lowercase) {
                    allColorNames.add(Translator.toLowercaseWithLocale(colorName));
                }
                else {
                    allColorNames.add(colorName);
                }
            }
        }
        return allColorNames;
    }
    
    @Nullable
    private String getClosestColorName(final Color color) {
        if (this.colorNames.isEmpty()) {
            return null;
        }
        String closestColorName = null;
        Double closestColorDistance = Double.MAX_VALUE;
        for (final Map.Entry<Color, String> entry : this.colorNames.entrySet()) {
            final Color namedColor = entry.getKey();
            final Double distance = ColorUtil.slowPerceptualColorDistanceSquared(namedColor, color);
            if (distance < closestColorDistance) {
                closestColorDistance = distance;
                closestColorName = entry.getValue();
            }
        }
        return closestColorName;
    }
}
