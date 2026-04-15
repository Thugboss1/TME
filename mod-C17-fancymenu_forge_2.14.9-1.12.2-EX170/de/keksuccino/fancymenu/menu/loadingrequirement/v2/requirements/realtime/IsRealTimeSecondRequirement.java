// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements.realtime;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.util.List;
import java.util.Calendar;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsRealTimeSecondRequirement extends LoadingRequirement
{
    public IsRealTimeSecondRequirement() {
        super("fancymenu_visibility_requirement_is_realtime_second");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        final List<Integer> l = new ArrayList<Integer>();
        if (value != null) {
            if (value.contains(",")) {
                for (final String s : value.replace(" ", "").split("[,]")) {
                    if (MathUtils.isInteger(s)) {
                        l.add(Integer.parseInt(s));
                    }
                }
            }
            else if (MathUtils.isInteger(value.replace(" ", ""))) {
                l.add(Integer.parseInt(value.replace(" ", "")));
            }
        }
        if (!l.isEmpty()) {
            final Calendar c = Calendar.getInstance();
            if (c != null) {
                return l.contains(c.get(13));
            }
        }
        return false;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.realtimesecond", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.realtimesecond.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.editor.loading_requirement.category.realtime", new String[0]);
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.realtimesecond.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "58";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
