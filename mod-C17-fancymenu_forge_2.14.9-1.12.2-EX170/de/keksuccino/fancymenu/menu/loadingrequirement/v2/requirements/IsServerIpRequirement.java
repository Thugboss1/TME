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

public class IsServerIpRequirement extends LoadingRequirement
{
    public IsServerIpRequirement() {
        super("fancymenu_visibility_requirement_is_server_ip");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        if (value == null || Minecraft.func_71410_x().field_71441_e == null || Minecraft.func_71410_x().func_147104_D() == null) {
            return false;
        }
        if (value.contains(":")) {
            return Minecraft.func_71410_x().func_147104_D().field_78845_b.equals(value);
        }
        String curIp = Minecraft.func_71410_x().func_147104_D().field_78845_b;
        if (curIp.contains(":")) {
            curIp = curIp.split("[:]", 2)[0];
        }
        return curIp.equals(value);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.visibilityrequirement.is_server_ip", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.visibilityrequirement.is_server_ip.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.visibilityrequirement.is_server_ip.value.desc", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "mc.mycoolserver.com";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
}
