// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements.system;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import java.util.List;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsOsMacOSRequirement extends LoadingRequirement
{
    public IsOsMacOSRequirement() {
        super("fancymenu_loading_requirement_is_os_macos");
    }
    
    @Override
    public boolean hasValue() {
        return false;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        return isMacOS();
    }
    
    protected static boolean isMacOS() {
        return Minecraft.field_142025_a;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.osmac", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.osmac.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.editor.loading_requirement.category.system", new String[0]);
    }
    
    @Override
    public String getValueDisplayName() {
        return null;
    }
    
    @Override
    public String getValuePreset() {
        return null;
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
