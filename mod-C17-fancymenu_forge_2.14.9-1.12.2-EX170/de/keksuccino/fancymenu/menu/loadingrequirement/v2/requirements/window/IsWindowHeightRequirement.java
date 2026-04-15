// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements.window;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsWindowHeightRequirement extends LoadingRequirement
{
    public IsWindowHeightRequirement() {
        super("fancymenu_loading_requirement_is_window_height");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        if (value != null) {
            final List<Integer> l = this.parseIntegers(value);
            if (!l.isEmpty()) {
                return l.contains(Minecraft.func_71410_x().field_71440_d);
            }
        }
        return false;
    }
    
    protected List<Integer> parseIntegers(final String value) {
        final List<Integer> l = new ArrayList<Integer>();
        if (value != null) {
            if (value.contains(",")) {
                for (final String s : value.replace(" ", "").split("[,]")) {
                    if (MathUtils.isDouble(s)) {
                        l.add((int)Double.parseDouble(s));
                    }
                }
            }
            else if (MathUtils.isInteger(value.replace(" ", ""))) {
                l.add((int)Double.parseDouble(value.replace(" ", "")));
            }
        }
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.windowheight", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.windowheight.desc", new String[] { "" + Minecraft.func_71410_x().field_71443_c, "" + Minecraft.func_71410_x().field_71440_d }), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.editor.loading_requirement.category.window", new String[0]);
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.windowheight.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "1080";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
