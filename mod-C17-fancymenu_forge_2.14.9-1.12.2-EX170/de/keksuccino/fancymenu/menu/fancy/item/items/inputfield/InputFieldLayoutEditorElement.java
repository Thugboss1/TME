// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.inputfield;

import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;

public class InputFieldLayoutEditorElement extends LayoutEditorElement
{
    public InputFieldLayoutEditorElement(final InputFieldCustomizationItemContainer parentContainer, final InputFieldCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentContainer, customizationItemInstance, true, handler, true);
    }
    
    @Override
    public void init() {
        super.init();
        final InputFieldCustomizationItem i = (InputFieldCustomizationItem)this.object;
        final AdvancedButton setVariableButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.input_field.editor.set_variable", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.input_field.editor.set_variable", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        if (i.linkedVariable == null || !i.linkedVariable.equals(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.linkedVariable = call;
                    }
                    else {
                        if (i.linkedVariable != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.linkedVariable = null;
                    }
                }
                return;
            });
            if (i.linkedVariable != null) {
                p.setText(i.linkedVariable);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        setVariableButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.input_field.editor.set_variable.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(setVariableButton);
        final AdvancedButton setMaxLengthButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.input_field.editor.set_max_length", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.input_field.editor.set_max_length", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        if (MathUtils.isInteger(call)) {
                            final int ml = Integer.parseInt(call);
                            if (ml != i.maxTextLength) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.maxTextLength = ml;
                        }
                    }
                    else {
                        if (i.maxTextLength != 10000) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.maxTextLength = 10000;
                    }
                }
                return;
            });
            p.setText("" + i.maxTextLength);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(setMaxLengthButton);
        final FMContextMenu setTypeMenu = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)setTypeMenu);
        final AdvancedButton setTypeButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.input_field.editor.set_type", new String[0]), true, press -> {
            setTypeMenu.setParentButton((AdvancedButton)press);
            setTypeMenu.openMenuAt(0, press.field_146129_i);
        });
        setTypeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.input_field.editor.set_type.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(setTypeButton);
        for (final InputFieldCustomizationItem.InputFieldType t : InputFieldCustomizationItem.InputFieldType.values()) {
            final AdvancedButton typeButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.input_field.type." + t.getName(), new String[0]), press -> {
                if (i.type != t) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                }
                i.type = t;
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    if (i.type == t) {
                        this.field_146126_j = "§a" + Locals.localize("fancymenu.customization.items.input_field.type." + t.getName(), new String[0]);
                    }
                    else {
                        this.field_146126_j = Locals.localize("fancymenu.customization.items.input_field.type." + t.getName(), new String[0]);
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            setTypeMenu.addContent(typeButton);
        }
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final InputFieldCustomizationItem i = (InputFieldCustomizationItem)this.object;
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        if (i.linkedVariable != null) {
            sec.addEntry("linked_variable", i.linkedVariable);
        }
        sec.addEntry("input_field_type", i.type.getName());
        sec.addEntry("max_text_length", "" + i.maxTextLength);
        return sec;
    }
}
