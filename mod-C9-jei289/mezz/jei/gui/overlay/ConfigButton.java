// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay;

import net.minecraft.client.gui.GuiScreen;
import mezz.jei.config.JEIModConfigGui;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.Minecraft;
import mezz.jei.config.KeyBindings;
import net.minecraft.util.text.TextFormatting;
import mezz.jei.config.Config;
import mezz.jei.util.Translator;
import java.util.List;
import mezz.jei.gui.GuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.Internal;
import mezz.jei.gui.elements.GuiIconToggleButton;

public class ConfigButton extends GuiIconToggleButton
{
    private final IngredientListOverlay parent;
    
    public static ConfigButton create(final IngredientListOverlay parent) {
        final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
        return new ConfigButton(guiHelper.getConfigButtonIcon(), guiHelper.getConfigButtonCheatIcon(), parent);
    }
    
    private ConfigButton(final IDrawable disabledIcon, final IDrawable enabledIcon, final IngredientListOverlay parent) {
        super(disabledIcon, enabledIcon);
        this.parent = parent;
    }
    
    @Override
    protected void getTooltips(final List<String> tooltip) {
        tooltip.add(Translator.translateToLocal("jei.tooltip.config"));
        if (!Config.isOverlayEnabled()) {
            tooltip.add(TextFormatting.GOLD + Translator.translateToLocal("jei.tooltip.ingredient.list.disabled"));
            tooltip.add(TextFormatting.GOLD + Translator.translateToLocalFormatted("jei.tooltip.ingredient.list.disabled.how.to.fix", KeyBindings.toggleOverlay.getDisplayName()));
        }
        else if (!this.parent.isListDisplayed()) {
            tooltip.add(TextFormatting.GOLD + Translator.translateToLocal("jei.tooltip.not.enough.space"));
        }
        if (Config.isCheatItemsEnabled()) {
            tooltip.add(TextFormatting.RED + Translator.translateToLocal("jei.tooltip.cheat.mode.button.enabled"));
            final KeyBinding toggleCheatMode = KeyBindings.toggleCheatMode;
            if (toggleCheatMode.func_151463_i() != 0) {
                tooltip.add(TextFormatting.RED + Translator.translateToLocalFormatted("jei.tooltip.cheat.mode.how.to.disable.hotkey", toggleCheatMode.getDisplayName()));
            }
            else {
                final String controlKeyLocalization = Translator.translateToLocal(Minecraft.field_142025_a ? "key.jei.ctrl.mac" : "key.jei.ctrl");
                tooltip.add(TextFormatting.RED + Translator.translateToLocalFormatted("jei.tooltip.cheat.mode.how.to.disable.no.hotkey", controlKeyLocalization));
            }
        }
    }
    
    @Override
    protected boolean isIconToggledOn() {
        return Config.isCheatItemsEnabled();
    }
    
    @Override
    protected boolean onMouseClicked(final int mouseX, final int mouseY) {
        if (Config.isOverlayEnabled()) {
            if (Keyboard.getEventKeyState() && (Keyboard.getEventKey() == 29 || Keyboard.getEventKey() == 157)) {
                Config.toggleCheatItemsEnabled();
            }
            else {
                final Minecraft minecraft = Minecraft.func_71410_x();
                if (minecraft.field_71462_r != null) {
                    final GuiScreen configScreen = (GuiScreen)new JEIModConfigGui(minecraft.field_71462_r);
                    this.parent.updateScreen(configScreen, false);
                    minecraft.func_147108_a(configScreen);
                }
            }
            return true;
        }
        return false;
    }
}
