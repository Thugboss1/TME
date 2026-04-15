// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.text;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import java.io.File;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.rendering.RenderUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import java.util.List;
import java.util.ArrayList;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;

public class TextLayoutEditorElement extends LayoutEditorElement
{
    public TextLayoutEditorElement(final TextCustomizationItemContainer parentContainer, final TextCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentContainer, customizationItemInstance, true, handler, true);
    }
    
    @Override
    public void init() {
        super.init();
        final TextCustomizationItem i = (TextCustomizationItem)this.object;
        final AdvancedButton toggleSourceModeButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            if (i.sourceMode == TextCustomizationItem.SourceMode.LOCAL_SOURCE) {
                i.sourceMode = TextCustomizationItem.SourceMode.WEB_SOURCE;
            }
            else if (i.sourceMode == TextCustomizationItem.SourceMode.WEB_SOURCE) {
                i.sourceMode = TextCustomizationItem.SourceMode.DIRECT;
            }
            else if (i.sourceMode == TextCustomizationItem.SourceMode.DIRECT) {
                i.sourceMode = TextCustomizationItem.SourceMode.LOCAL_SOURCE;
            }
            i.source = null;
            i.updateContent();
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.sourceMode == TextCustomizationItem.SourceMode.LOCAL_SOURCE) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.source_mode.mode.local", new String[0]);
                }
                if (i.sourceMode == TextCustomizationItem.SourceMode.WEB_SOURCE) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.source_mode.mode.web", new String[0]);
                }
                if (i.sourceMode == TextCustomizationItem.SourceMode.DIRECT) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.source_mode.mode.direct", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        toggleSourceModeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.source_mode.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(toggleSourceModeButton);
        final AdvancedButton setSourceButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.sourceMode == TextCustomizationItem.SourceMode.LOCAL_SOURCE) {
                final ChooseFilePopup p = new ChooseFilePopup(call -> {
                    if (call != null) {
                        if (call.length() == 0) {
                            if (i.source != null) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.source = null;
                        }
                        else {
                            if (i.source == null || !i.source.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.source = call;
                        }
                        i.updateContent();
                    }
                    return;
                }, new String[] { "txt" });
                if (i.source != null) {
                    File f = new File(i.source);
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        f = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + i.source);
                    }
                    if (f.isFile()) {
                        p.setText(i.source);
                    }
                }
                PopupHandler.displayPopup((Popup)p);
            }
            if (i.sourceMode == TextCustomizationItem.SourceMode.DIRECT || i.sourceMode == TextCustomizationItem.SourceMode.WEB_SOURCE) {
                final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(press.field_146126_j), this.handler, null, call -> {
                    if (call != null) {
                        call = call.replace("\n", "%n%");
                        if (call.length() == 0) {
                            if (i.source != null) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.source = null;
                        }
                        else {
                            if (i.source == null || !i.source.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.source = call;
                        }
                        i.updateContent();
                    }
                    return;
                });
                if (i.sourceMode != TextCustomizationItem.SourceMode.DIRECT) {
                    s.multilineMode = false;
                }
                if (i.source != null) {
                    if (i.sourceMode == TextCustomizationItem.SourceMode.DIRECT) {
                        s.setText(i.source.replace("%n%", "\n").replace("\\n", "\n"));
                    }
                    else {
                        s.setText(i.source);
                    }
                }
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.sourceMode == TextCustomizationItem.SourceMode.LOCAL_SOURCE) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.set_source.local", new String[0]);
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.set_source.local.desc", new String[0]), "%n%"));
                }
                if (i.sourceMode == TextCustomizationItem.SourceMode.WEB_SOURCE) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.set_source.web", new String[0]);
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.set_source.web.desc", new String[0]), "%n%"));
                }
                if (i.sourceMode == TextCustomizationItem.SourceMode.DIRECT) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.set_source.direct", new String[0]);
                    final List<String> l = new ArrayList<String>();
                    for (final String s : StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.set_source.direct.desc", new String[0]), "%n%")) {
                        l.add(s.replace("<line_break_code>", "%n%"));
                    }
                    this.setDescription((String[])l.toArray(new String[0]));
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        this.rightclickMenu.addContent(setSourceButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton caseModeButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.caseMode == TextCustomizationItem.CaseMode.NORMAL) {
                i.caseMode = TextCustomizationItem.CaseMode.ALL_LOWER;
            }
            else if (i.caseMode == TextCustomizationItem.CaseMode.ALL_LOWER) {
                i.caseMode = TextCustomizationItem.CaseMode.ALL_UPPER;
            }
            else if (i.caseMode == TextCustomizationItem.CaseMode.ALL_UPPER) {
                i.caseMode = TextCustomizationItem.CaseMode.NORMAL;
            }
            i.updateContent();
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.caseMode == TextCustomizationItem.CaseMode.NORMAL) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.case_mode.normal", new String[0]);
                }
                if (i.caseMode == TextCustomizationItem.CaseMode.ALL_LOWER) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.case_mode.lower", new String[0]);
                }
                if (i.caseMode == TextCustomizationItem.CaseMode.ALL_UPPER) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.case_mode.upper", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        this.rightclickMenu.addContent(caseModeButton);
        final AdvancedButton scaleButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scale", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.text.scale", new String[0]), CharacterFilter.getDoubleCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (MathUtils.isFloat(call)) {
                        float s = Float.parseFloat(call);
                        if (s < 0.2f) {
                            s = 0.2f;
                        }
                        if (i.scale != s) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scale = s;
                    }
                    else {
                        if (i.scale != 1.0f) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scale = 1.0f;
                    }
                    i.updateContent();
                }
                return;
            });
            p.setText("" + i.scale);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(scaleButton);
        final AdvancedButton shadowButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.shadow) {
                i.shadow = false;
            }
            else {
                i.shadow = true;
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.shadow) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.shadow.on", new String[0]);
                }
                else {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.shadow.off", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        this.rightclickMenu.addContent(shadowButton);
        final AdvancedButton alignmentButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.alignment == CustomizationItemBase.Alignment.LEFT) {
                i.alignment = CustomizationItemBase.Alignment.CENTERED;
            }
            else if (i.alignment == CustomizationItemBase.Alignment.CENTERED) {
                i.alignment = CustomizationItemBase.Alignment.RIGHT;
            }
            else if (i.alignment == CustomizationItemBase.Alignment.RIGHT) {
                i.alignment = CustomizationItemBase.Alignment.LEFT;
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.alignment == CustomizationItemBase.Alignment.LEFT) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.alignment.left", new String[0]);
                }
                if (i.alignment == CustomizationItemBase.Alignment.CENTERED) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.alignment.center", new String[0]);
                }
                if (i.alignment == CustomizationItemBase.Alignment.RIGHT) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.alignment.right", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        this.rightclickMenu.addContent(alignmentButton);
        final AdvancedButton baseColorButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.base_color", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.text.base_color", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (call.replace(" ", "").equals("")) {
                        if (i.baseColorHex != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.baseColorHex = null;
                    }
                    else {
                        final Color c = RenderUtils.getColorFromHexString(call);
                        if (c != null) {
                            if (i.baseColorHex == null || !i.baseColorHex.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.baseColorHex = call;
                        }
                        else {
                            if (i.baseColorHex != null) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.baseColorHex = null;
                        }
                    }
                    i.updateContent();
                }
                return;
            });
            if (i.baseColorHex != null) {
                p.setText(i.baseColorHex);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        baseColorButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.base_color.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(baseColorButton);
        final AdvancedButton textBorderButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.text_border", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.text.text_border", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (MathUtils.isInteger(call)) {
                        int border = Integer.parseInt(call);
                        if (border < 0) {
                            border = 0;
                        }
                        if (i.textBorder != border) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.textBorder = border;
                    }
                    else {
                        if (i.textBorder != 10) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.textBorder = 10;
                    }
                    i.updateContent();
                }
                return;
            });
            p.setText("" + i.textBorder);
            PopupHandler.displayPopup((Popup)p);
        });
        textBorderButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.text_border.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(textBorderButton);
        final AdvancedButton lineSpacingButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.line_spacing", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.text.line_spacing", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (MathUtils.isInteger(call)) {
                        int spacing = Integer.parseInt(call);
                        if (spacing < 0) {
                            spacing = 0;
                        }
                        if (i.lineSpacing != spacing) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.lineSpacing = spacing;
                    }
                    else {
                        if (i.lineSpacing != 10) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.lineSpacing = 10;
                    }
                    i.updateContent();
                }
                return;
            });
            p.setText("" + i.lineSpacing);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(lineSpacingButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton scrollingButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.enableScrolling) {
                i.enableScrolling = false;
            }
            else {
                i.enableScrolling = true;
            }
            i.updateContent();
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.enableScrolling) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.scrolling.on", new String[0]);
                }
                else {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.text.scrolling.off", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        scrollingButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.scrolling.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(scrollingButton);
        final FMContextMenu grabberTextureMenu = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)grabberTextureMenu);
        final AdvancedButton grabberTextureButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scroll_grabber_texture", new String[0]), true, press -> {
            grabberTextureMenu.setParentButton((AdvancedButton)press);
            grabberTextureMenu.openMenuAt(0, press.field_146129_i);
        });
        this.rightclickMenu.addContent(grabberTextureButton);
        final AdvancedButton grabberNormalTextureButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scroll_grabber_texture.normal", new String[0]), press -> {
            final ChooseFilePopup p = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (call.length() == 0) {
                        if (i.scrollGrabberTextureNormal != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scrollGrabberTextureNormal = null;
                    }
                    else {
                        if (i.scrollGrabberTextureNormal == null || !i.scrollGrabberTextureNormal.equals(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scrollGrabberTextureNormal = call;
                    }
                    i.updateContent();
                }
                return;
            }, new String[] { "png", "jpg", "jpeg" });
            if (i.scrollGrabberTextureNormal != null) {
                p.setText(i.scrollGrabberTextureNormal);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        grabberTextureMenu.addContent(grabberNormalTextureButton);
        final AdvancedButton grabberHoverTextureButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scroll_grabber_texture.hover", new String[0]), press -> {
            final ChooseFilePopup p = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (call.length() == 0) {
                        if (i.scrollGrabberTextureHover != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scrollGrabberTextureHover = null;
                    }
                    else {
                        if (i.scrollGrabberTextureHover == null || !i.scrollGrabberTextureHover.equals(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scrollGrabberTextureHover = call;
                    }
                    i.updateContent();
                }
                return;
            }, new String[] { "png", "jpg", "jpeg" });
            if (i.scrollGrabberTextureHover != null) {
                p.setText(i.scrollGrabberTextureHover);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        grabberTextureMenu.addContent(grabberHoverTextureButton);
        final FMContextMenu grabberColorMenu = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)grabberColorMenu);
        final AdvancedButton grabberColorButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scroll_grabber_color", new String[0]), true, press -> {
            grabberColorMenu.setParentButton((AdvancedButton)press);
            grabberColorMenu.openMenuAt(0, press.field_146129_i);
        });
        grabberColorButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.scroll_grabber_color.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(grabberColorButton);
        final AdvancedButton grabberColorNormalButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scroll_grabber_color.normal", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.text.scroll_grabber_color.normal", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (call.replace(" ", "").equals("")) {
                        if (i.scrollGrabberColorHexNormal != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scrollGrabberColorHexNormal = null;
                    }
                    else {
                        final Color c = RenderUtils.getColorFromHexString(call);
                        if (c != null) {
                            if (i.scrollGrabberColorHexNormal == null || !i.scrollGrabberColorHexNormal.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.scrollGrabberColorHexNormal = call;
                        }
                        else {
                            if (i.scrollGrabberColorHexNormal != null) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.scrollGrabberColorHexNormal = null;
                        }
                    }
                    i.updateContent();
                }
                return;
            });
            if (i.scrollGrabberColorHexNormal != null) {
                p.setText(i.scrollGrabberColorHexNormal);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        grabberColorMenu.addContent(grabberColorNormalButton);
        final AdvancedButton grabberColorHoverButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.text.scroll_grabber_color.hover", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.customization.items.text.scroll_grabber_color.hover", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (call.replace(" ", "").equals("")) {
                        if (i.scrollGrabberColorHexHover != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.scrollGrabberColorHexHover = null;
                    }
                    else {
                        final Color c = RenderUtils.getColorFromHexString(call);
                        if (c != null) {
                            if (i.scrollGrabberColorHexHover == null || !i.scrollGrabberColorHexHover.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.scrollGrabberColorHexHover = call;
                        }
                        else {
                            if (i.scrollGrabberColorHexHover != null) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            i.scrollGrabberColorHexHover = null;
                        }
                    }
                    i.updateContent();
                }
                return;
            });
            if (i.scrollGrabberColorHexHover != null) {
                p.setText(i.scrollGrabberColorHexHover);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        grabberColorMenu.addContent(grabberColorHoverButton);
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final TextCustomizationItem i = (TextCustomizationItem)this.object;
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        if (i.source != null) {
            sec.addEntry("source", i.source);
        }
        if (i.sourceMode != null) {
            sec.addEntry("source_mode", i.sourceMode.name);
        }
        sec.addEntry("shadow", "" + i.shadow);
        if (i.caseMode != null) {
            sec.addEntry("case_mode", i.caseMode.name);
        }
        sec.addEntry("scale", "" + i.scale);
        if (i.alignment != null) {
            sec.addEntry("alignment", i.alignment.key);
        }
        if (i.baseColorHex != null) {
            sec.addEntry("base_color", i.baseColorHex);
        }
        sec.addEntry("text_border", "" + i.textBorder);
        sec.addEntry("line_spacing", "" + i.lineSpacing);
        if (i.scrollGrabberColorHexNormal != null) {
            sec.addEntry("grabber_color_normal", i.scrollGrabberColorHexNormal);
        }
        if (i.scrollGrabberColorHexHover != null) {
            sec.addEntry("grabber_color_hover", i.scrollGrabberColorHexHover);
        }
        if (i.scrollGrabberTextureNormal != null) {
            sec.addEntry("grabber_texture_normal", i.scrollGrabberTextureNormal);
        }
        if (i.scrollGrabberTextureHover != null) {
            sec.addEntry("grabber_texture_hover", i.scrollGrabberTextureHover);
        }
        sec.addEntry("enable_scrolling", "" + i.enableScrolling);
        return sec;
    }
}
