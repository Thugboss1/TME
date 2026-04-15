// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fml.common.Loader;
import de.keksuccino.konkrete.Konkrete;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsModLoadedRequirement extends LoadingRequirement
{
    public IsModLoadedRequirement() {
        super("fancymenu_loading_requirement_is_mod_loaded");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        if (value != null) {
            final List<String> l = this.parseStrings(value);
            if (!l.isEmpty()) {
                for (final String s : l) {
                    if (s.equalsIgnoreCase("optifine")) {
                        if (!Konkrete.isOptifineLoaded) {
                            return false;
                        }
                        continue;
                    }
                    else {
                        if (!Loader.isModLoaded(s)) {
                            return false;
                        }
                        continue;
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    protected List<String> parseStrings(final String value) {
        final List<String> l = new ArrayList<String>();
        if (value != null) {
            if (value.contains(",")) {
                for (final String s : value.replace(" ", "").split("[,]")) {
                    l.add(s);
                }
            }
            else {
                l.add(value.replace(" ", ""));
            }
        }
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.modloaded", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.modloaded.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.modloaded.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "optifine";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
