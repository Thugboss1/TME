// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.util.ArrayList;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsNumberRequirement extends LoadingRequirement
{
    private static final Logger LOGGER;
    
    public IsNumberRequirement() {
        super("fancymenu_visibility_requirement_is_number");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        if (value == null) {
            return false;
        }
        final List<String> secStrings = getSections(value);
        if (secStrings.isEmpty()) {
            return false;
        }
        boolean b = true;
        for (final String s : secStrings) {
            if (!isSectionMet(parseSection(s))) {
                b = false;
            }
        }
        return b;
    }
    
    private static boolean isSectionMet(final List<String> section) {
        if (!section.isEmpty()) {
            final String mode = section.get(0);
            final String number = section.get(1);
            final String compareWith = section.get(2);
            if (MathUtils.isDouble(number) && MathUtils.isDouble(compareWith)) {
                final double num = Double.parseDouble(number);
                final double comp = Double.parseDouble(compareWith);
                if (mode.equals("equals")) {
                    return num == comp;
                }
                if (mode.equals("bigger-than")) {
                    return num > comp;
                }
                if (mode.equals("smaller-than")) {
                    return num < comp;
                }
                if (mode.equals("bigger-than-or-equals")) {
                    return num >= comp;
                }
                if (mode.equals("smaller-than-or-equals")) {
                    return num <= comp;
                }
            }
        }
        return false;
    }
    
    private static List<String> parseSection(final String section) {
        final List<String> l = new ArrayList<String>();
        int currentIndex = 0;
        int currentStartIndex = 0;
        String mode = null;
        String number = null;
        String compareWith = null;
        for (final char c : section.toCharArray()) {
            final String s = String.valueOf(c);
            if (s.equals("\"")) {
                if (currentIndex >= 7 && section.substring(currentIndex - 7).startsWith("\"mode\":\"")) {
                    currentStartIndex = currentIndex + 1;
                }
                if (section.substring(currentIndex).startsWith("\",\"number\":\"")) {
                    mode = section.substring(currentStartIndex, currentIndex);
                }
                if (currentIndex >= 9 && section.substring(currentIndex - 9).startsWith("\"number\":\"")) {
                    currentStartIndex = currentIndex + 1;
                }
                if (section.substring(currentIndex).startsWith("\",\"compare_with\":\"")) {
                    number = section.substring(currentStartIndex, currentIndex);
                }
                if (currentIndex >= 15 && section.substring(currentIndex - 15).startsWith("\"compare_with\":\"")) {
                    currentStartIndex = currentIndex + 1;
                }
                if (section.substring(currentIndex).startsWith("\"]$")) {
                    compareWith = section.substring(currentStartIndex, currentIndex);
                }
            }
            ++currentIndex;
        }
        if (mode != null && number != null && compareWith != null) {
            l.add(mode);
            l.add(number);
            l.add(compareWith);
        }
        return l;
    }
    
    private static List<String> getSections(final String value) {
        final List<String> l = new ArrayList<String>();
        int currentIndex = 0;
        int currentStartIndex = 0;
        for (final char c : value.toCharArray()) {
            final String s = String.valueOf(c);
            if (s.equals("[") && value.substring(currentIndex).startsWith("[\"mode\":\"")) {
                currentStartIndex = currentIndex;
            }
            if (currentIndex >= 1 && s.equals("]") && value.substring(currentIndex - 1).startsWith("\"]$")) {
                l.add(value.substring(currentStartIndex, currentIndex + 2));
            }
            ++currentIndex;
        }
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.is_number", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.is_number.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.is_number.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "[\"mode\":\"...\",\"number\":\"...\",\"compare_with\":\"...\"]$";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
