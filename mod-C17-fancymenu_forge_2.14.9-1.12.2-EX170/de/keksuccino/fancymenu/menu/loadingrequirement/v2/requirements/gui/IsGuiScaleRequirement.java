// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements.gui;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsGuiScaleRequirement extends LoadingRequirement
{
    public IsGuiScaleRequirement() {
        super("fancymenu_loading_requirement_is_gui_scale");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        if (value != null) {
            final List<String> l = this.parseValues(value);
            if (!l.isEmpty()) {
                for (final String s : l) {
                    if (!checkForGuiScale(s)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    protected List<String> parseValues(final String value) {
        final List<String> l1 = new ArrayList<String>();
        if (value.contains(",")) {
            l1.addAll(Arrays.asList(value.replace(" ", "").split(",")));
        }
        else if (value.length() > 0) {
            l1.add(value.replace(" ", ""));
        }
        final List<String> i = new ArrayList<String>();
        for (final String s : l1) {
            if (MathUtils.isDouble(s)) {
                i.add("double:" + s);
            }
            else if (s.startsWith(">")) {
                final String v = s.split(">", 2)[1];
                if (!MathUtils.isDouble(v)) {
                    continue;
                }
                i.add("biggerthan:" + v);
            }
            else {
                if (!s.startsWith("<")) {
                    continue;
                }
                final String v = s.split("<", 2)[1];
                if (!MathUtils.isDouble(v)) {
                    continue;
                }
                i.add("smallerthan:" + v);
            }
        }
        return i;
    }
    
    protected static boolean checkForGuiScale(final String condition) {
        final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
        final double windowScale = res.func_78325_e();
        if (condition.startsWith("double:")) {
            final String value = condition.replace("double:", "");
            final double valueScale = Double.parseDouble(value);
            return windowScale == valueScale;
        }
        if (condition.startsWith("biggerthan:")) {
            final String value = condition.replace("biggerthan:", "");
            final double valueScale = Double.parseDouble(value);
            return windowScale > valueScale;
        }
        if (condition.startsWith("smallerthan:")) {
            final String value = condition.replace("smallerthan:", "");
            final double valueScale = Double.parseDouble(value);
            return windowScale < valueScale;
        }
        return false;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.guiscale", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.guiscale.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.editor.loading_requirement.category.gui", new String[0]);
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.guiscale.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return ">2.0";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
