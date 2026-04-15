// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import java.util.List;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsLanguageRequirement extends LoadingRequirement
{
    public IsLanguageRequirement() {
        super("fancymenu_loading_requirement_is_language");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        return value != null && Minecraft.func_71410_x().field_71474_y.field_74363_ab.equals(value);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.language", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.language.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.language.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "en_us";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
