// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.loadingrequirement.ManageRequirementsScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMYesNoPopup;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.rendering.RenderUtils;
import java.awt.Color;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.MouseInput;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutVanillaButton;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.input.KeyboardData;
import java.util.function.Consumer;
import java.util.UUID;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.EditHistory;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import net.minecraft.client.gui.Gui;

public abstract class LayoutElement extends Gui
{
    public CustomizationItemBase object;
    public LayoutEditorScreen handler;
    protected boolean hovered;
    protected boolean dragging;
    protected boolean resizing;
    protected int activeGrabber;
    protected int lastGrabber;
    protected int startDiffX;
    protected int startDiffY;
    protected int startX;
    protected int startY;
    protected int startWidth;
    protected int startHeight;
    protected int orientationDiffX;
    protected int orientationDiffY;
    protected boolean stretchable;
    protected boolean stretchX;
    protected boolean stretchY;
    protected boolean orderable;
    protected boolean copyable;
    protected boolean delayable;
    protected boolean fadeable;
    protected boolean resizeable;
    protected boolean supportsAdvancedPositioning;
    protected boolean supportsAdvancedSizing;
    protected boolean resizeableX;
    protected boolean resizeableY;
    protected boolean dragable;
    protected boolean orientationCanBeChanged;
    protected boolean enableElementIdCopyButton;
    protected boolean allowOrientationByElement;
    public List<LayoutElement> hoveredLayers;
    public FMContextMenu rightclickMenu;
    protected AdvancedButton stretchXButton;
    protected AdvancedButton stretchYButton;
    protected AdvancedButton oElement;
    protected AdvancedButton o1;
    protected AdvancedButton o2;
    protected AdvancedButton o3;
    protected AdvancedButton o4;
    protected AdvancedButton o5;
    protected AdvancedButton o6;
    protected AdvancedButton o7;
    protected AdvancedButton o8;
    protected AdvancedButton o9;
    protected static boolean isShiftPressed;
    private static boolean shiftListener;
    private final boolean destroyable;
    public boolean enableVisibilityRequirements;
    public final String objectId;
    private EditHistory.Snapshot cachedSnapshot;
    private boolean moving;
    
    public LayoutElement(@Nonnull final CustomizationItemBase object, final boolean destroyable, @Nonnull final LayoutEditorScreen handler, final boolean doInit) {
        this.hovered = false;
        this.dragging = false;
        this.resizing = false;
        this.activeGrabber = -1;
        this.orientationDiffX = 0;
        this.orientationDiffY = 0;
        this.stretchable = false;
        this.stretchX = false;
        this.stretchY = false;
        this.orderable = true;
        this.copyable = true;
        this.delayable = true;
        this.fadeable = true;
        this.resizeable = true;
        this.supportsAdvancedPositioning = true;
        this.supportsAdvancedSizing = true;
        this.resizeableX = true;
        this.resizeableY = true;
        this.dragable = true;
        this.orientationCanBeChanged = true;
        this.enableElementIdCopyButton = true;
        this.allowOrientationByElement = true;
        this.hoveredLayers = new ArrayList<LayoutElement>();
        this.enableVisibilityRequirements = true;
        this.objectId = UUID.randomUUID().toString();
        this.moving = false;
        this.handler = handler;
        this.object = object;
        this.destroyable = destroyable;
        if (!LayoutElement.shiftListener) {
            KeyboardHandler.addKeyPressedListener((Consumer)new Consumer<KeyboardData>() {
                @Override
                public void accept(final KeyboardData t) {
                    if (t.keycode == 42 || t.keycode == 54) {
                        LayoutElement.isShiftPressed = true;
                    }
                }
            });
            KeyboardHandler.addKeyReleasedListener((Consumer)new Consumer<KeyboardData>() {
                @Override
                public void accept(final KeyboardData t) {
                    if (t.keycode == 42 || t.keycode == 54) {
                        LayoutElement.isShiftPressed = false;
                    }
                }
            });
            LayoutElement.shiftListener = true;
        }
        if (doInit) {
            this.init();
        }
    }
    
    public LayoutElement(@Nonnull final CustomizationItemBase object, final boolean destroyable, @Nonnull final LayoutEditorScreen handler) {
        this(object, destroyable, handler, true);
    }
    
    public void init() {
        (this.rightclickMenu = new FMContextMenu()).setAlwaysOnTop(true);
        if (this.enableElementIdCopyButton) {
            final AdvancedButton copyIdButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.copyid", new String[0]), true, press -> {
                if (!(this instanceof LayoutVanillaButton)) {
                    GuiScreen.func_146275_d(this.object.getActionId());
                }
                else {
                    GuiScreen.func_146275_d("vanillabtn:" + ((LayoutVanillaButton)this).getButtonId());
                }
            });
            copyIdButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.copyid.btn.desc", new String[0]), "%n%"));
            this.rightclickMenu.addContent(copyIdButton);
        }
        if (this instanceof LayoutVanillaButton) {
            final AdvancedButton copyLocatorButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.vanilla_button.copy_locator", new String[0]), true, press -> {
                final String locator = this.handler.getScreenToCustomizeIdentifier() + ":" + ((LayoutVanillaButton)this).getButtonId();
                GuiScreen.func_146275_d(locator);
            });
            copyLocatorButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.vanilla_button.copy_locator.desc", new String[0]), "%n%"));
            this.rightclickMenu.addContent(copyLocatorButton);
        }
        this.rightclickMenu.addSeparator();
        if (this.orientationCanBeChanged) {
            final FMContextMenu orientationMenu = new FMContextMenu();
            orientationMenu.setAutoclose(true);
            this.rightclickMenu.addChild((ContextMenu)orientationMenu);
            (this.oElement = new AdvancedButton(0, 0, 0, 16, "element", press -> {
                this.handler.setObjectFocused(this, false, true);
                final FMTextInputPopup pop = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.editor.items.orientation.element.setidentifier", new String[0]), null, 240, call -> {
                    if (call != null) {
                        final LayoutElement l = this.handler.getElementByActionId(call);
                        if (l != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            this.object.orientationElementIdentifier = call;
                            this.object.orientationElement = l.object;
                            this.handler.history.setPreventSnapshotSaving(true);
                            this.setOrientation("element");
                            this.handler.history.setPreventSnapshotSaving(false);
                        }
                        else {
                            new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("fancymenu.helper.editor.items.orientation.element.setidentifier.identifiernotfound", new String[0]) });
                            final FMNotificationPopup fmNotificationPopup;
                            PopupHandler.displayPopup((Popup)fmNotificationPopup);
                        }
                    }
                    return;
                });
                if (this.object.orientationElementIdentifier != null) {
                    pop.setText(this.object.orientationElementIdentifier);
                }
                PopupHandler.displayPopup((Popup)pop);
                orientationMenu.closeMenu();
            })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.orientation.element.btn.desc", new String[0]), "%n%"));
            if (this.allowOrientationByElement) {
                orientationMenu.addContent(this.oElement);
            }
            orientationMenu.addSeparator();
            orientationMenu.addContent(this.o1 = new AdvancedButton(0, 0, 0, 16, "top-left", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("top-left");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o2 = new AdvancedButton(0, 0, 0, 16, "mid-left", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("mid-left");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o3 = new AdvancedButton(0, 0, 0, 16, "bottom-left", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("bottom-left");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o4 = new AdvancedButton(0, 0, 0, 16, "top-centered", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("top-centered");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o5 = new AdvancedButton(0, 0, 0, 16, "mid-centered", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("mid-centered");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o6 = new AdvancedButton(0, 0, 0, 16, "bottom-centered", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("bottom-centered");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o7 = new AdvancedButton(0, 0, 0, 16, "top-right", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("top-right");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o8 = new AdvancedButton(0, 0, 0, 16, "mid-right", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("mid-right");
                orientationMenu.closeMenu();
            }));
            orientationMenu.addContent(this.o9 = new AdvancedButton(0, 0, 0, 16, "bottom-right", press -> {
                this.handler.setObjectFocused(this, false, true);
                this.setOrientation("bottom-right");
                orientationMenu.closeMenu();
            }));
            final AdvancedButton orientationButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.setorientation", new String[0]), true, press -> {
                orientationMenu.setParentButton((AdvancedButton)press);
                orientationMenu.openMenuAt(0, press.field_146129_i);
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    if (LayoutElement.this.object.advancedPosX != null || LayoutElement.this.object.advancedPosY != null) {
                        this.field_146124_l = false;
                    }
                    else {
                        this.field_146124_l = true;
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            orientationButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.orientation.btndesc", new String[0]), "%n%"));
            this.rightclickMenu.addContent(orientationButton);
        }
        final FMContextMenu advancedPositioningMenu = new FMContextMenu();
        advancedPositioningMenu.setAutoclose(true);
        this.rightclickMenu.addChild((ContextMenu)advancedPositioningMenu);
        final AdvancedButton advancedPositioningButton = new AdvancedButton(0, 0, 0, 0, "", true, press -> {
            advancedPositioningMenu.setParentButton((AdvancedButton)press);
            advancedPositioningMenu.openMenuAt(0, press.field_146129_i);
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (LayoutElement.this.object.advancedPosX != null || LayoutElement.this.object.advancedPosY != null) {
                    this.field_146126_j = Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning.active", new String[0]);
                }
                else {
                    this.field_146126_j = Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        advancedPositioningButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning.desc", new String[0]), "%n%"));
        if (this.supportsAdvancedPositioning) {
            this.rightclickMenu.addContent(advancedPositioningButton);
        }
        final AdvancedButton advancedPosXButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning.posx", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning.posx", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    if (call.replace(" ", "").equals("")) {
                        this.object.advancedPosX = null;
                    }
                    else {
                        this.object.advancedPosX = call;
                    }
                    this.object.posX = 0;
                    this.object.posY = 0;
                    this.object.orientation = "top-left";
                }
                return;
            });
            s.multilineMode = false;
            if (this.object.advancedPosX != null) {
                s.setText(this.object.advancedPosX);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        advancedPositioningMenu.addContent(advancedPosXButton);
        final AdvancedButton advancedPosYButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning.posy", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.helper.editor.items.features.advanced_positioning.posy", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    if (call.replace(" ", "").equals("")) {
                        this.object.advancedPosY = null;
                    }
                    else {
                        this.object.advancedPosY = call;
                    }
                    this.object.posX = 0;
                    this.object.posY = 0;
                    this.object.orientation = "top-left";
                }
                return;
            });
            s.multilineMode = false;
            if (this.object.advancedPosY != null) {
                s.setText(this.object.advancedPosY);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        advancedPositioningMenu.addContent(advancedPosYButton);
        final FMContextMenu advancedSizingMenu = new FMContextMenu();
        advancedSizingMenu.setAutoclose(true);
        this.rightclickMenu.addChild((ContextMenu)advancedSizingMenu);
        final AdvancedButton advancedSizingButton = new AdvancedButton(0, 0, 0, 0, "", true, press -> {
            advancedSizingMenu.setParentButton((AdvancedButton)press);
            advancedSizingMenu.openMenuAt(0, press.field_146129_i);
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (LayoutElement.this.object.advancedWidth != null || LayoutElement.this.object.advancedHeight != null) {
                    this.field_146126_j = Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing.active", new String[0]);
                }
                else {
                    this.field_146126_j = Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        advancedSizingButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing.desc", new String[0]), "%n%"));
        if (this.supportsAdvancedSizing) {
            this.rightclickMenu.addContent(advancedSizingButton);
        }
        final AdvancedButton advancedWidthButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing.width", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing.width", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (call.replace(" ", "").equals("")) {
                        if (this.object.advancedWidth != null || this.object.width != 50) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.object.width = 50;
                        this.object.advancedWidth = null;
                    }
                    else {
                        if (this.object.advancedWidth == null || !call.equals(this.object.advancedWidth) || this.object.width != 50) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.object.width = 50;
                        this.object.advancedWidth = call;
                        if (this instanceof LayoutVanillaButton && this.object.orientation.equals("original")) {
                            this.object.orientation = "top-left";
                            this.object.posX = 0;
                            this.object.posY = 0;
                        }
                    }
                }
                return;
            });
            s.multilineMode = false;
            if (this.object.advancedWidth != null) {
                s.setText(this.object.advancedWidth);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        advancedSizingMenu.addContent(advancedWidthButton);
        final AdvancedButton advancedHeightButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing.height", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.helper.editor.items.features.advanced_sizing.height", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (call.replace(" ", "").equals("")) {
                        if (this.object.advancedHeight != null || this.object.height != 50) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.object.height = 50;
                        this.object.advancedHeight = null;
                    }
                    else {
                        if (this.object.advancedHeight == null || !call.equals(this.object.advancedHeight) || this.object.height != 50) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.object.height = 50;
                        this.object.advancedHeight = call;
                        if (this instanceof LayoutVanillaButton && this.object.orientation.equals("original")) {
                            this.object.orientation = "top-left";
                            this.object.posX = 0;
                            this.object.posY = 0;
                        }
                    }
                }
                return;
            });
            s.multilineMode = false;
            if (this.object.advancedHeight != null) {
                s.setText(this.object.advancedHeight);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        advancedSizingMenu.addContent(advancedHeightButton);
        final FMContextMenu layersMenu = new FMContextMenu();
        layersMenu.setAutoclose(true);
        this.rightclickMenu.addChild((ContextMenu)layersMenu);
        final AdvancedButton layersButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.chooselayer", new String[0]), true, press -> {
            layersMenu.getContent().clear();
            for (final LayoutElement o : this.hoveredLayers) {
                String label = o.object.value;
                if (label == null) {
                    label = "Object";
                }
                else if (Minecraft.func_71410_x().field_71466_p.func_78256_a(label) > 200) {
                    label = Minecraft.func_71410_x().field_71466_p.func_78269_a(label, 200) + "..";
                }
                final AdvancedButton btn = new AdvancedButton(0, 0, 0, 0, label, press2 -> {
                    this.handler.clearFocusedObjects();
                    this.handler.setObjectFocused(o, true, true);
                });
                layersMenu.addContent(btn);
            }
            layersMenu.setParentButton((AdvancedButton)press);
            layersMenu.openMenuAt(0, press.field_146129_i);
        });
        this.rightclickMenu.addContent(layersButton);
        final FMContextMenu stretchMenu = new FMContextMenu();
        stretchMenu.setAutoclose(true);
        this.rightclickMenu.addChild((ContextMenu)stretchMenu);
        stretchMenu.addContent(this.stretchXButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.object.stretch.x", new String[0]), true, press -> {
            if (this.stretchX) {
                this.setStretchedX(false, true);
            }
            else {
                this.setStretchedX(true, true);
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (LayoutElement.this.object.advancedWidth != null) {
                    this.field_146124_l = false;
                }
                else {
                    this.field_146124_l = true;
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        });
        stretchMenu.addContent(this.stretchYButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.object.stretch.y", new String[0]), true, press -> {
            if (this.stretchY) {
                this.setStretchedY(false, true);
            }
            else {
                this.setStretchedY(true, true);
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (LayoutElement.this.object.advancedHeight != null) {
                    this.field_146124_l = false;
                }
                else {
                    this.field_146124_l = true;
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        });
        final AdvancedButton stretchButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.object.stretch", new String[0]), true, press -> {
            stretchMenu.setParentButton((AdvancedButton)press);
            stretchMenu.openMenuAt(0, press.field_146129_i);
        });
        if (this.stretchable) {
            this.rightclickMenu.addContent(stretchButton);
        }
        final AdvancedButton moveUpButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.object.moveup", new String[0]), press -> {
            final LayoutElement o = this.handler.moveUp(this);
            if (o != null) {
                ((AdvancedButton)press).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.object.moveup.desc", new String[] { Locals.localize("helper.creator.object.moveup.desc.subtext", new String[] { o.object.value }) }), "%n%"));
            }
        });
        moveUpButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.object.moveup.desc", new String[] { "" }), "%n%"));
        if (this.orderable) {
            this.rightclickMenu.addContent(moveUpButton);
        }
        final AdvancedButton moveDownButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.object.movedown", new String[0]), press -> {
            final LayoutElement o = this.handler.moveDown(this);
            if (o != null) {
                if (o instanceof LayoutVanillaButton) {
                    ((AdvancedButton)press).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.object.movedown.desc", new String[] { Locals.localize("helper.creator.object.movedown.desc.subtext.vanillabutton", new String[0]) }), "%n%"));
                }
                else {
                    ((AdvancedButton)press).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.object.movedown.desc", new String[] { Locals.localize("helper.creator.object.movedown.desc.subtext", new String[] { o.object.value }) }), "%n%"));
                }
            }
        });
        moveDownButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.object.movedown.desc", new String[] { "" }), "%n%"));
        if (this.orderable) {
            this.rightclickMenu.addContent(moveDownButton);
        }
        final AdvancedButton loadingRequirementsButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.editor.loading_requirement.elements.loading_requirements", new String[0]), press -> {
            final ManageRequirementsScreen s = new ManageRequirementsScreen(this.handler, this.object.loadingRequirementContainer, call -> {});
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        loadingRequirementsButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.elements.loading_requirements.desc", new String[0]), "%n%"));
        if (this.enableVisibilityRequirements) {
            this.rightclickMenu.addContent(loadingRequirementsButton);
        }
        final AdvancedButton copyButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.edit.copy", new String[0]), press -> this.handler.copySelectedElements());
        if (this.copyable) {
            this.rightclickMenu.addContent(copyButton);
        }
        final AdvancedButton destroyButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.delete", new String[0]), true, press -> this.destroyObject());
        if (this.destroyable) {
            this.rightclickMenu.addContent(destroyButton);
        }
        final FMContextMenu delayMenu = new FMContextMenu();
        delayMenu.setAutoclose(true);
        this.rightclickMenu.addChild((ContextMenu)delayMenu);
        String tdLabel = Locals.localize("helper.creator.items.delay.off", new String[0]);
        if (this.object.delayAppearance) {
            tdLabel = Locals.localize("helper.creator.items.delay.everytime", new String[0]);
        }
        if (this.object.delayAppearance && !this.object.delayAppearanceEverytime) {
            tdLabel = Locals.localize("helper.creator.items.delay.firsttime", new String[0]);
        }
        final AdvancedButton toggleDelayButton = new AdvancedButton(0, 0, 0, 0, tdLabel, true, press -> {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            if (!this.object.delayAppearance) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.delay.firsttime", new String[0]);
                this.object.delayAppearance = true;
                this.object.delayAppearanceEverytime = false;
            }
            else if (this.object.delayAppearance && !this.object.delayAppearanceEverytime) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.delay.everytime", new String[0]);
                this.object.delayAppearance = true;
                this.object.delayAppearanceEverytime = true;
            }
            else if (this.object.delayAppearance && this.object.delayAppearanceEverytime) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.delay.off", new String[0]);
                this.object.delayAppearance = false;
                this.object.delayAppearanceEverytime = false;
            }
        });
        delayMenu.addContent(toggleDelayButton);
        final AdvancedButton delaySecondsButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.delay.seconds", new String[0]), true, press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§f" + Locals.localize("helper.creator.items.delay.seconds", new String[0]), CharacterFilter.getDoubleCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (!call.equals("" + this.object.delayAppearanceSec)) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    }
                    if (call.replace(" ", "").equals("")) {
                        this.object.delayAppearanceSec = 1.0f;
                    }
                    else if (MathUtils.isFloat(call)) {
                        this.object.delayAppearanceSec = Float.parseFloat(call);
                    }
                }
                return;
            });
            p.setText("" + this.object.delayAppearanceSec);
            PopupHandler.displayPopup((Popup)p);
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (!LayoutElement.this.object.delayAppearance) {
                    this.field_146124_l = false;
                }
                else {
                    this.field_146124_l = true;
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        delayMenu.addContent(delaySecondsButton);
        delayMenu.addSeparator();
        String fiLabel = Locals.localize("helper.creator.items.delay.fadein.off", new String[0]);
        if (this.object.delayAppearance && this.object.fadeIn) {
            fiLabel = Locals.localize("helper.creator.items.delay.fadein.on", new String[0]);
        }
        final AdvancedButton toggleFadeButton = new AdvancedButton(0, 0, 0, 0, fiLabel, true, press -> {
            if (!this.object.fadeIn) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.delay.fadein.on", new String[0]);
                this.object.fadeIn = true;
            }
            else {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.delay.fadein.off", new String[0]);
                this.object.fadeIn = false;
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (!LayoutElement.this.object.delayAppearance) {
                    this.field_146124_l = false;
                }
                else {
                    this.field_146124_l = true;
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        if (this.fadeable) {
            delayMenu.addContent(toggleFadeButton);
        }
        final AdvancedButton fadeSpeedButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.delay.fadein.speed", new String[0]), true, press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§f" + Locals.localize("helper.creator.items.delay.fadein.speed", new String[0]), CharacterFilter.getDoubleCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (!call.equals("" + this.object.fadeInSpeed)) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    }
                    if (call.replace(" ", "").equals("")) {
                        this.object.fadeInSpeed = 1.0f;
                    }
                    else if (MathUtils.isFloat(call)) {
                        this.object.fadeInSpeed = Float.parseFloat(call);
                    }
                }
                return;
            });
            p.setText("" + this.object.fadeInSpeed);
            PopupHandler.displayPopup((Popup)p);
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (!LayoutElement.this.object.delayAppearance) {
                    this.field_146124_l = false;
                }
                else {
                    this.field_146124_l = true;
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        if (this.fadeable) {
            delayMenu.addContent(fadeSpeedButton);
        }
        final AdvancedButton delayButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.delay", new String[0]), true, press -> {
            delayMenu.setParentButton((AdvancedButton)press);
            delayMenu.openMenuAt(0, press.field_146129_i);
        });
        if (this.delayable) {
            this.rightclickMenu.addContent(delayButton);
        }
        this.rightclickMenu.addSeparator();
    }
    
    protected void setOrientation(final String pos) {
        if (!this.orientationCanBeChanged) {
            return;
        }
        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        if (pos.equals("mid-left")) {
            this.object.orientation = pos;
            this.object.posX = 0;
            this.object.posY = -(this.object.getHeight() / 2);
        }
        else if (pos.equals("bottom-left")) {
            this.object.orientation = pos;
            this.object.posX = 0;
            this.object.posY = -this.object.getHeight();
        }
        else if (pos.equals("top-centered")) {
            this.object.orientation = pos;
            this.object.posX = -(this.object.getWidth() / 2);
            this.object.posY = 0;
        }
        else if (pos.equals("mid-centered")) {
            this.object.orientation = pos;
            this.object.posX = -(this.object.getWidth() / 2);
            this.object.posY = -(this.object.getHeight() / 2);
        }
        else if (pos.equals("bottom-centered")) {
            this.object.orientation = pos;
            this.object.posX = -(this.object.getWidth() / 2);
            this.object.posY = -this.object.getHeight();
        }
        else if (pos.equals("top-right")) {
            this.object.orientation = pos;
            this.object.posX = -this.object.getWidth();
            this.object.posY = 0;
        }
        else if (pos.equals("mid-right")) {
            this.object.orientation = pos;
            this.object.posX = -this.object.getWidth();
            this.object.posY = -(this.object.getHeight() / 2);
        }
        else if (pos.equals("bottom-right")) {
            this.object.orientation = pos;
            this.object.posX = -this.object.getWidth();
            this.object.posY = -this.object.getHeight();
        }
        else if (pos.equals("element") && this.object.orientationElement != null) {
            this.object.orientation = pos;
            this.object.posX = 10;
            this.object.posY = 10;
        }
        else {
            this.object.orientation = pos;
            this.object.posX = 0;
            this.object.posY = 0;
        }
    }
    
    protected int orientationMouseX(final int mouseX) {
        if (this.object.orientation.endsWith("-centered")) {
            return mouseX - this.handler.field_146294_l / 2;
        }
        if (this.object.orientation.endsWith("-right")) {
            return mouseX - this.handler.field_146294_l;
        }
        return mouseX;
    }
    
    protected int orientationMouseY(final int mouseY) {
        if (this.object.orientation.startsWith("mid-")) {
            return mouseY - this.handler.field_146295_m / 2;
        }
        if (this.object.orientation.startsWith("bottom-")) {
            return mouseY - this.handler.field_146295_m;
        }
        return mouseY;
    }
    
    public void setStretchedX(final boolean b, final boolean saveSnapshot) {
        if (this.isOrientationSupportedByStretchAction(b, this.stretchY)) {
            if (saveSnapshot) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.stretchX = b;
            String stretchXLabel = Locals.localize("helper.creator.object.stretch.x", new String[0]);
            if (this.stretchX) {
                stretchXLabel = "§a" + stretchXLabel;
            }
            if (this.stretchXButton != null) {
                this.stretchXButton.field_146126_j = stretchXLabel;
            }
        }
    }
    
    public void setStretchedY(final boolean b, final boolean saveSnapshot) {
        if (this.isOrientationSupportedByStretchAction(this.stretchX, b)) {
            if (saveSnapshot) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.stretchY = b;
            String stretchYLabel = Locals.localize("helper.creator.object.stretch.y", new String[0]);
            if (this.stretchY) {
                stretchYLabel = "§a" + stretchYLabel;
            }
            if (this.stretchYButton != null) {
                this.stretchYButton.field_146126_j = stretchYLabel;
            }
        }
    }
    
    private boolean isOrientationSupportedByStretchAction(final boolean stX, final boolean stY) {
        try {
            if (stX && !stY && !this.object.orientation.equals("top-left") && !this.object.orientation.equals("mid-left") && !this.object.orientation.equals("bottom-left")) {
                LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.object.stretch.unsupportedorientation", new String[] { "top-left, mid-left, bottom-left" }));
                return false;
            }
            if (stY && !stX && !this.object.orientation.equals("top-left") && !this.object.orientation.equals("top-centered") && !this.object.orientation.equals("top-right")) {
                LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.object.stretch.unsupportedorientation", new String[] { "top-left, top-centered, top-right" }));
                return false;
            }
            if (stX && stY && !this.object.orientation.equals("top-left")) {
                LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.object.stretch.unsupportedorientation", new String[] { "top-left" }));
                return false;
            }
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private void handleStretch() {
        try {
            if (this.stretchX) {
                this.object.posX = 0;
                this.object.setWidth(Minecraft.func_71410_x().field_71462_r.field_146294_l);
            }
            if (this.stretchY) {
                this.object.posY = 0;
                this.object.setHeight(Minecraft.func_71410_x().field_71462_r.field_146295_m);
            }
            if (this.stretchX || this.stretchY) {
                this.oElement.field_146124_l = false;
            }
            if (this.orientationCanBeChanged) {
                if (this.stretchX && !this.stretchY) {
                    this.o1.field_146124_l = true;
                    this.o2.field_146124_l = true;
                    this.o3.field_146124_l = true;
                    this.o4.field_146124_l = false;
                    this.o5.field_146124_l = false;
                    this.o6.field_146124_l = false;
                    this.o7.field_146124_l = false;
                    this.o8.field_146124_l = false;
                    this.o9.field_146124_l = false;
                }
                if (this.stretchY && !this.stretchX) {
                    this.o1.field_146124_l = true;
                    this.o2.field_146124_l = false;
                    this.o3.field_146124_l = false;
                    this.o4.field_146124_l = true;
                    this.o5.field_146124_l = false;
                    this.o6.field_146124_l = false;
                    this.o7.field_146124_l = true;
                    this.o8.field_146124_l = false;
                    this.o9.field_146124_l = false;
                }
                if (this.stretchX && this.stretchY) {
                    this.o1.field_146124_l = true;
                    this.o2.field_146124_l = false;
                    this.o3.field_146124_l = false;
                    this.o4.field_146124_l = false;
                    this.o5.field_146124_l = false;
                    this.o6.field_146124_l = false;
                    this.o7.field_146124_l = false;
                    this.o8.field_146124_l = false;
                    this.o9.field_146124_l = false;
                }
                if (!this.stretchX && !this.stretchY) {
                    this.o1.field_146124_l = true;
                    this.o2.field_146124_l = true;
                    this.o3.field_146124_l = true;
                    this.o4.field_146124_l = true;
                    this.o5.field_146124_l = true;
                    this.o6.field_146124_l = true;
                    this.o7.field_146124_l = true;
                    this.o8.field_146124_l = true;
                    this.o9.field_146124_l = true;
                    this.oElement.field_146124_l = true;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void render(final int mouseX, final int mouseY) {
        this.updateHovered(mouseX, mouseY);
        try {
            this.object.render(this.handler);
            this.handleStretch();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        if (this.handler.isFocused(this)) {
            this.renderBorder(mouseX, mouseY);
        }
        else if (this.handler.getTopHoverObject() == this && (!this.handler.isObjectFocused() || (!this.handler.isFocusedHovered() && !this.handler.isFocusedDragged() && !this.handler.isFocusedGettingResized() && !this.handler.isFocusedGrabberPressed()))) {
            this.renderHighlightBorder();
        }
        if (this.activeGrabber == -1 && (!MouseInput.isLeftMouseDown() || PopupHandler.isPopupActive())) {
            MouseInput.resetCursor();
        }
        if (this.dragable && this.object.advancedPosX == null && this.object.advancedPosY == null) {
            if (this.isLeftClicked() && !this.resizing && !this.isGrabberPressed()) {
                this.dragging = true;
            }
            else if (!MouseInput.isLeftMouseDown()) {
                this.dragging = false;
            }
        }
        else {
            this.dragging = false;
        }
        if (this.resizeable) {
            if ((this.isGrabberPressed() || this.resizing) && !this.isDragged() && this.handler.isFocused(this) && this.handler.getFocusedObjects().size() == 1) {
                if (!this.resizing) {
                    this.cachedSnapshot = this.handler.history.createSnapshot();
                    this.lastGrabber = this.getActiveResizeGrabber();
                }
                this.resizing = true;
                this.handleResize(this.orientationMouseX(mouseX), this.orientationMouseY(mouseY));
            }
        }
        else {
            this.resizing = false;
        }
        if (this.isDragged() && this.handler.isFocused(this) && this.handler.getFocusedObjects().size() == 1) {
            if (!this.moving) {
                this.cachedSnapshot = this.handler.history.createSnapshot();
            }
            this.moving = true;
            if (mouseX >= 5 && mouseX <= this.handler.field_146294_l - 5 && !this.stretchX) {
                this.object.posX = this.orientationMouseX(mouseX) - this.startDiffX;
            }
            if (mouseY >= 5 && mouseY <= this.handler.field_146295_m - 5 && !this.stretchY) {
                this.object.posY = this.orientationMouseY(mouseY) - this.startDiffY;
            }
        }
        if (!this.isDragged()) {
            this.startDiffX = this.orientationMouseX(mouseX) - this.object.posX;
            this.startDiffY = this.orientationMouseY(mouseY) - this.object.posY;
            if ((this.startX != this.object.posX || this.startY != this.object.posY) && this.moving && this.cachedSnapshot != null) {
                this.handler.history.saveSnapshot(this.cachedSnapshot);
            }
            this.moving = false;
        }
        if (!MouseInput.isLeftMouseDown()) {
            if ((this.startWidth != this.object.getWidth() || this.startHeight != this.object.getHeight()) && this.resizing && this.cachedSnapshot != null) {
                this.handler.history.saveSnapshot(this.cachedSnapshot);
            }
            this.startX = this.object.posX;
            this.startY = this.object.posY;
            this.startWidth = this.object.getWidth();
            this.startHeight = this.object.getHeight();
            this.resizing = false;
        }
    }
    
    protected void renderBorder(final int mouseX, final int mouseY) {
        GuiScreen.func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler), this.object.getPosX(this.handler) + this.object.getWidth(), this.object.getPosY(this.handler) + 1, Color.BLUE.getRGB());
        GuiScreen.func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler) + this.object.getHeight() - 1, this.object.getPosX(this.handler) + this.object.getWidth(), this.object.getPosY(this.handler) + this.object.getHeight(), Color.BLUE.getRGB());
        GuiScreen.func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler), this.object.getPosX(this.handler) + 1, this.object.getPosY(this.handler) + this.object.getHeight(), Color.BLUE.getRGB());
        GuiScreen.func_73734_a(this.object.getPosX(this.handler) + this.object.getWidth() - 1, this.object.getPosY(this.handler), this.object.getPosX(this.handler) + this.object.getWidth(), this.object.getPosY(this.handler) + this.object.getHeight(), Color.BLUE.getRGB());
        final int w = 4;
        final int h = 4;
        final int yHorizontal = this.object.getPosY(this.handler) + this.object.getHeight() / 2 - h / 2;
        final int xHorizontalLeft = this.object.getPosX(this.handler) - w / 2;
        final int xHorizontalRight = this.object.getPosX(this.handler) + this.object.getWidth() - w / 2;
        final int xVertical = this.object.getPosX(this.handler) + this.object.getWidth() / 2 - w / 2;
        final int yVerticalTop = this.object.getPosY(this.handler) - h / 2;
        final int yVerticalBottom = this.object.getPosY(this.handler) + this.object.getHeight() - h / 2;
        if (this.dragable && this.resizeable && this.object.advancedPosX == null && this.object.advancedPosY == null && this.object.advancedWidth == null && this.object.advancedHeight == null) {
            if (!this.stretchX && this.resizeableX) {
                GuiScreen.func_73734_a(xHorizontalLeft, yHorizontal, xHorizontalLeft + w, yHorizontal + h, Color.BLUE.getRGB());
                GuiScreen.func_73734_a(xHorizontalRight, yHorizontal, xHorizontalRight + w, yHorizontal + h, Color.BLUE.getRGB());
            }
            if (!this.stretchY && this.resizeableY) {
                GuiScreen.func_73734_a(xVertical, yVerticalTop, xVertical + w, yVerticalTop + h, Color.BLUE.getRGB());
                GuiScreen.func_73734_a(xVertical, yVerticalBottom, xVertical + w, yVerticalBottom + h, Color.BLUE.getRGB());
            }
        }
        if (this.resizeable && this.object.advancedPosX == null && this.object.advancedPosY == null && this.object.advancedWidth == null && this.object.advancedHeight == null) {
            if (mouseX >= xHorizontalLeft && mouseX <= xHorizontalLeft + w && mouseY >= yHorizontal && mouseY <= yHorizontal + h) {
                if (!this.stretchX && this.resizeableX) {
                    MouseInput.setCursor(MouseInput.CursorType.HRESIZE);
                    this.activeGrabber = 0;
                }
                else {
                    this.activeGrabber = -1;
                }
            }
            else if (mouseX >= xHorizontalRight && mouseX <= xHorizontalRight + w && mouseY >= yHorizontal && mouseY <= yHorizontal + h) {
                if (!this.stretchX && this.resizeableX) {
                    MouseInput.setCursor(MouseInput.CursorType.HRESIZE);
                    this.activeGrabber = 1;
                }
                else {
                    this.activeGrabber = -1;
                }
            }
            else if (mouseX >= xVertical && mouseX <= xVertical + w && mouseY >= yVerticalTop && mouseY <= yVerticalTop + h) {
                if (!this.stretchY && this.resizeableY) {
                    MouseInput.setCursor(MouseInput.CursorType.VRESIZE);
                    this.activeGrabber = 2;
                }
                else {
                    this.activeGrabber = -1;
                }
            }
            else if (mouseX >= xVertical && mouseX <= xVertical + w && mouseY >= yVerticalBottom && mouseY <= yVerticalBottom + h) {
                if (!this.stretchY && this.resizeableY) {
                    MouseInput.setCursor(MouseInput.CursorType.VRESIZE);
                    this.activeGrabber = 3;
                }
                else {
                    this.activeGrabber = -1;
                }
            }
            else {
                this.activeGrabber = -1;
            }
        }
        else {
            this.activeGrabber = -1;
        }
        RenderUtils.setScale(0.5f);
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.orientation", new String[0]) + ": " + this.object.orientation, this.object.getPosX(this.handler) * 2, this.object.getPosY(this.handler) * 2 - 26, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.posx", new String[0]) + ": " + this.object.getPosX(this.handler), this.object.getPosX(this.handler) * 2, this.object.getPosY(this.handler) * 2 - 17, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.width", new String[0]) + ": " + this.object.getWidth(), this.object.getPosX(this.handler) * 2, this.object.getPosY(this.handler) * 2 - 8, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.posy", new String[0]) + ": " + this.object.getPosY(this.handler), (this.object.getPosX(this.handler) + this.object.getWidth()) * 2 + 3, (this.object.getPosY(this.handler) + this.object.getHeight()) * 2 - 14, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.height", new String[0]) + ": " + this.object.getHeight(), (this.object.getPosX(this.handler) + this.object.getWidth()) * 2 + 3, (this.object.getPosY(this.handler) + this.object.getHeight()) * 2 - 5, Color.WHITE.getRGB());
        RenderUtils.postScale();
    }
    
    protected void renderHighlightBorder() {
        final Color c = new Color(0, 200, 255, 255);
        Gui.func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler), this.object.getPosX(this.handler) + this.object.getWidth(), this.object.getPosY(this.handler) + 1, c.getRGB());
        Gui.func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler) + this.object.getHeight() - 1, this.object.getPosX(this.handler) + this.object.getWidth(), this.object.getPosY(this.handler) + this.object.getHeight(), c.getRGB());
        Gui.func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler), this.object.getPosX(this.handler) + 1, this.object.getPosY(this.handler) + this.object.getHeight(), c.getRGB());
        Gui.func_73734_a(this.object.getPosX(this.handler) + this.object.getWidth() - 1, this.object.getPosY(this.handler), this.object.getPosX(this.handler) + this.object.getWidth(), this.object.getPosY(this.handler) + this.object.getHeight(), c.getRGB());
    }
    
    public int getActiveResizeGrabber() {
        return this.activeGrabber;
    }
    
    public boolean isGrabberPressed() {
        return this.getActiveResizeGrabber() != -1 && MouseInput.isLeftMouseDown();
    }
    
    protected int getAspectWidth(final int startW, final int startH, final int height) {
        final double ratio = startW / (double)startH;
        return (int)(height * ratio);
    }
    
    protected int getAspectHeight(final int startW, final int startH, final int width) {
        final double ratio = startW / (double)startH;
        return (int)(width / ratio);
    }
    
    protected void handleResize(final int mouseX, final int mouseY) {
        final int g = this.lastGrabber;
        int diffX;
        if (mouseX > this.startX) {
            diffX = Math.abs(mouseX - this.startX);
        }
        else {
            diffX = Math.negateExact(this.startX - mouseX);
        }
        int diffY;
        if (mouseY > this.startY) {
            diffY = Math.abs(mouseY - this.startY);
        }
        else {
            diffY = Math.negateExact(this.startY - mouseY);
        }
        if (!this.stretchX) {
            if (g == 0) {
                final int w = this.startWidth + this.getOppositeInt(diffX);
                if (w >= 5) {
                    this.object.posX = this.startX + diffX;
                    this.object.setWidth(w);
                    if (LayoutElement.isShiftPressed) {
                        final int h = this.getAspectHeight(this.startWidth, this.startHeight, w);
                        if (h >= 5) {
                            this.object.setHeight(h);
                        }
                    }
                }
            }
            if (g == 1) {
                final int w = this.object.getWidth() + (diffX - this.object.getWidth());
                if (w >= 5) {
                    this.object.setWidth(w);
                    if (LayoutElement.isShiftPressed) {
                        final int h = this.getAspectHeight(this.startWidth, this.startHeight, w);
                        if (h >= 5) {
                            this.object.setHeight(h);
                        }
                    }
                }
            }
        }
        if (!this.stretchY) {
            if (g == 2) {
                final int h2 = this.startHeight + this.getOppositeInt(diffY);
                if (h2 >= 5) {
                    this.object.posY = this.startY + diffY;
                    this.object.setHeight(h2);
                    if (LayoutElement.isShiftPressed) {
                        final int w2 = this.getAspectWidth(this.startWidth, this.startHeight, h2);
                        if (w2 >= 5) {
                            this.object.setWidth(w2);
                        }
                    }
                }
            }
            if (g == 3) {
                final int h2 = this.object.getHeight() + (diffY - this.object.getHeight());
                if (h2 >= 5) {
                    this.object.setHeight(h2);
                    if (LayoutElement.isShiftPressed) {
                        final int w2 = this.getAspectWidth(this.startWidth, this.startHeight, h2);
                        if (w2 >= 5) {
                            this.object.setWidth(w2);
                        }
                    }
                }
            }
        }
    }
    
    private int getOppositeInt(final int i) {
        if (Math.abs(i) == i) {
            return Math.negateExact(i);
        }
        return Math.abs(i);
    }
    
    protected void updateHovered(final int mouseX, final int mouseY) {
        if (mouseX >= this.object.getPosX(this.handler) && mouseX <= this.object.getPosX(this.handler) + this.object.getWidth() && mouseY >= this.object.getPosY(this.handler) && mouseY <= this.object.getPosY(this.handler) + this.object.getHeight()) {
            this.hovered = true;
        }
        else {
            this.hovered = false;
        }
    }
    
    public boolean isDragged() {
        return this.dragging;
    }
    
    public boolean isGettingResized() {
        return this.resizing;
    }
    
    public boolean isLeftClicked() {
        return this.isHovered() && MouseInput.isLeftMouseDown();
    }
    
    public boolean isRightClicked() {
        return this.isHovered() && MouseInput.isRightMouseDown();
    }
    
    public boolean isHovered() {
        return this.hovered;
    }
    
    public void setX(final int x) {
        this.object.posX = x;
    }
    
    public void setY(final int y) {
        this.object.posY = y;
    }
    
    public int getX() {
        return this.object.getPosX(this.handler);
    }
    
    public int getY() {
        return this.object.getPosY(this.handler);
    }
    
    public void setWidth(final int width) {
        this.object.setWidth(width);
    }
    
    public void setHeight(final int height) {
        this.object.setHeight(height);
    }
    
    public int getWidth() {
        return this.object.getWidth();
    }
    
    public int getHeight() {
        return this.object.getHeight();
    }
    
    public boolean isDestroyable() {
        return this.destroyable;
    }
    
    public boolean isStretchable() {
        return this.stretchable;
    }
    
    public void destroyObject() {
        if (!this.destroyable) {
            return;
        }
        if (FancyMenu.config.getOrDefault("editordeleteconfirmation", (Object)true)) {
            PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                if (call) {
                    this.handler.deleteContentQueue.add(this);
                }
            }, new String[] { "§c§l" + Locals.localize("helper.creator.messages.sure", new String[0]), "", Locals.localize("helper.creator.deleteobject", new String[0]), "", "", "", "", "" }));
        }
        else {
            this.handler.deleteContentQueue.add(this);
        }
    }
    
    public void resetObjectStates() {
        this.hovered = false;
        this.dragging = false;
        this.resizing = false;
        this.activeGrabber = -1;
        if (this.rightclickMenu != null) {
            this.rightclickMenu.closeMenu();
        }
        this.handler.setObjectFocused(this, false, true);
    }
    
    public void onUpdateVanillaButton(final LayoutVanillaButton btn) {
        if (this.object.orientationElementIdentifier != null) {
            final String id = "vanillabtn:" + btn.getButtonId();
            if (this.object.orientationElementIdentifier.equals(id)) {
                this.object.orientationElement = this.handler.getElementByActionId(id).object;
            }
        }
    }
    
    public abstract List<PropertiesSection> getProperties();
    
    public void addLoadingRequirementPropertiesTo(final PropertiesSection sec) {
        this.object.loadingRequirementContainer.serializeContainerToExistingPropertiesSection(sec);
    }
    
    static {
        LayoutElement.isShiftPressed = false;
        LayoutElement.shiftListener = false;
    }
}
