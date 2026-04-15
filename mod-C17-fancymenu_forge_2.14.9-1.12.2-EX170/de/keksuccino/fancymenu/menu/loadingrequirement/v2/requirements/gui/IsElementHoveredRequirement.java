// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements.gui;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import java.util.List;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerRegistry;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;

public class IsElementHoveredRequirement extends LoadingRequirement
{
    private static final Logger LOGGER;
    
    public IsElementHoveredRequirement() {
        super("fancymenu_visibility_requirement_is_element_hovered");
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public boolean isRequirementMet(final String value) {
        if (value != null) {
            final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
            if (s != null) {
                final MenuHandlerBase handler = MenuHandlerRegistry.getHandlerFor(s);
                if (handler != null) {
                    final CustomizationItemBase i = handler.getItemByActionId(value);
                    if (i != null) {
                        final int mX = MouseInput.getMouseX();
                        final int mY = MouseInput.getMouseY();
                        final int iX = i.getPosX(s);
                        final int iY = i.getPosY(s);
                        final int iW = i.getWidth();
                        final int iH = i.getHeight();
                        if (mX >= iX && mX <= iX + iW && mY >= iY && mY <= iY + iH) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.is_element_hovered", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.is_element_hovered.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.editor.loading_requirement.category.gui", new String[0]);
    }
    
    @Override
    public String getValueDisplayName() {
        return Locals.localize("fancymenu.helper.editor.items.visibilityrequirements.is_element_hovered.valuename", new String[0]);
    }
    
    @Override
    public String getValuePreset() {
        return "some_element_ID";
    }
    
    @Override
    public List<TextEditorFormattingRule> getValueFormattingRules() {
        return null;
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
