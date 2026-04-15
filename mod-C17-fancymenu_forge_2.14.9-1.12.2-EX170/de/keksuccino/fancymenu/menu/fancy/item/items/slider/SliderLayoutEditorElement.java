// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.slider;

import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import java.util.List;
import java.util.ArrayList;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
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

public class SliderLayoutEditorElement extends LayoutEditorElement
{
    public SliderLayoutEditorElement(final SliderCustomizationItemContainer parentContainer, final SliderCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentContainer, customizationItemInstance, true, handler, true);
    }
    
    @Override
    public void init() {
        super.init();
        final SliderCustomizationItem i = (SliderCustomizationItem)this.object;
        final AdvancedButton setVariableButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.set_variable", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.slider.editor.set_variable", new String[0]), null, 240, call -> {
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
        setVariableButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.editor.set_variable.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(setVariableButton);
        final FMContextMenu setTypeMenu = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)setTypeMenu);
        final AdvancedButton setTypeButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.set_type", new String[0]), true, press -> {
            setTypeMenu.setParentButton((AdvancedButton)press);
            setTypeMenu.openMenuAt(0, press.field_146129_i);
        });
        setTypeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.editor.set_type.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(setTypeButton);
        for (final SliderCustomizationItem.SliderType t : SliderCustomizationItem.SliderType.values()) {
            final AdvancedButton typeButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.type." + t.getName(), new String[0]), press -> {
                if (i.type != t) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                }
                i.type = t;
                i.initializeSlider();
                this.rightclickMenu.closeMenu();
                this.init();
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    if (i.type == t) {
                        this.field_146126_j = "§a" + Locals.localize("fancymenu.customization.items.slider.type." + t.getName(), new String[0]);
                    }
                    else {
                        this.field_146126_j = Locals.localize("fancymenu.customization.items.slider.type." + t.getName(), new String[0]);
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            setTypeMenu.addContent(typeButton);
        }
        final AdvancedButton setLabelPrefixButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.set_label_prefix", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.slider.editor.set_label_prefix", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        if (i.labelPrefix == null || !i.labelPrefix.equals(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.labelPrefix = call;
                    }
                    else {
                        if (i.labelPrefix != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.labelPrefix = null;
                    }
                    i.initializeSlider();
                }
                return;
            });
            if (i.labelPrefix != null) {
                p.setText(i.labelPrefix);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        setLabelPrefixButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.editor.set_label_prefix.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(setLabelPrefixButton);
        final AdvancedButton setLabelSuffixButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.set_label_suffix", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.slider.editor.set_label_suffix", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        if (i.labelSuffix == null || !i.labelSuffix.equals(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.labelSuffix = call;
                    }
                    else {
                        if (i.labelSuffix != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.labelSuffix = null;
                    }
                    i.initializeSlider();
                }
                return;
            });
            if (i.labelSuffix != null) {
                p.setText(i.labelSuffix);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        setLabelSuffixButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.editor.set_label_suffix.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(setLabelSuffixButton);
        this.rightclickMenu.addSeparator();
        if (i.type == SliderCustomizationItem.SliderType.RANGE) {
            final AdvancedButton setMinRangeValueButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.range.set_min_range_value", new String[0]), press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.slider.editor.range.set_min_range_value", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                    if (call != null) {
                        if (!call.replace(" ", "").equals("")) {
                            if (MathUtils.isInteger(call)) {
                                final int min = Integer.parseInt(call);
                                if (i.minRangeValue != min) {
                                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                                }
                                i.minRangeValue = min;
                            }
                        }
                        else {
                            if (i.minRangeValue != 1) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.minRangeValue = 1;
                        }
                        i.initializeSlider();
                    }
                    return;
                });
                p.setText("" + i.minRangeValue);
                PopupHandler.displayPopup((Popup)p);
            });
            this.rightclickMenu.addContent(setMinRangeValueButton);
            final AdvancedButton setMaxRangeValueButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.range.set_max_range_value", new String[0]), press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.slider.editor.range.set_max_range_value", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                    if (call != null) {
                        if (!call.replace(" ", "").equals("")) {
                            if (MathUtils.isInteger(call)) {
                                final int min = Integer.parseInt(call);
                                if (i.maxRangeValue != min) {
                                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                                }
                                i.maxRangeValue = min;
                            }
                        }
                        else {
                            if (i.maxRangeValue != 1) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.maxRangeValue = 1;
                        }
                        i.initializeSlider();
                    }
                    return;
                });
                p.setText("" + i.maxRangeValue);
                PopupHandler.displayPopup((Popup)p);
            });
            this.rightclickMenu.addContent(setMaxRangeValueButton);
        }
        if (i.type == SliderCustomizationItem.SliderType.LIST) {
            final AdvancedButton setListValuesButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.slider.editor.list.set_list_values", new String[0]), press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.slider.editor.list.set_list_values", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (!call.replace(" ", "").equals("")) {
                            final List<String> newValues = SliderCustomizationItem.deserializeValuesList(call);
                            if (newValues.size() >= 2) {
                                if (!SliderCustomizationItem.serializeValuesList(i.listValues).equals(call)) {
                                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                                }
                                i.listValues = SliderCustomizationItem.deserializeValuesList(call);
                            }
                            else {
                                new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.editor.list.set_list_values.error.not_enough_values", new String[0]), "%n%"));
                                final FMNotificationPopup fmNotificationPopup;
                                final FMNotificationPopup p2 = fmNotificationPopup;
                                PopupHandler.displayPopup((Popup)p2);
                            }
                        }
                        else {
                            final ArrayList<String> l = new ArrayList<String>();
                            l.add("some_value");
                            l.add("another_value");
                            l.add("yet_another_value");
                            if (!SliderCustomizationItem.serializeValuesList(l).equals(SliderCustomizationItem.serializeValuesList(i.listValues))) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.listValues = l;
                        }
                        i.initializeSlider();
                    }
                    return;
                });
                p.setText(SliderCustomizationItem.serializeValuesList(i.listValues));
                PopupHandler.displayPopup((Popup)p);
            });
            setListValuesButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.editor.list.set_list_values.desc", new String[0]), "%n%"));
            this.rightclickMenu.addContent(setListValuesButton);
        }
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final SliderCustomizationItem i = (SliderCustomizationItem)this.object;
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        if (i.linkedVariable != null) {
            sec.addEntry("linked_variable", i.linkedVariable);
        }
        sec.addEntry("slider_type", i.type.getName());
        if (i.labelPrefix != null) {
            sec.addEntry("label_prefix", i.labelPrefix);
        }
        if (i.labelSuffix != null) {
            sec.addEntry("label_suffix", i.labelSuffix);
        }
        if (i.type == SliderCustomizationItem.SliderType.RANGE) {
            sec.addEntry("min_range_value", "" + i.minRangeValue);
            sec.addEntry("max_range_value", "" + i.maxRangeValue);
        }
        if (i.type == SliderCustomizationItem.SliderType.LIST) {
            sec.addEntry("list_values", "" + SliderCustomizationItem.serializeValuesList(i.listValues));
        }
        return sec;
    }
}
