// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.splash;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import java.io.File;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.rendering.RenderUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;

public class TitleScreenSplashLayoutElement extends DeepCustomizationLayoutEditorElement
{
    public TitleScreenSplashLayoutElement(final DeepCustomizationElement parentDeepCustomizationElement, final DeepCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentDeepCustomizationElement, customizationItemInstance, true, handler);
    }
    
    @Override
    public void deepCustomizationPreInit() {
        super.deepCustomizationPreInit();
        this.orientationCanBeChanged = true;
        this.allowOrientationByElement = false;
    }
    
    @Override
    public void init() {
        super.init();
        final AdvancedButton resetOrientationButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.orientation.reset", new String[0]), true, press -> {
            if (!this.getSplashItem().orientation.equals("original")) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.getSplashItem().orientation = "original";
            this.getSplashItem().posX = 0;
            this.getSplashItem().posY = 0;
        });
        this.rightclickMenu.addContent(resetOrientationButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton setSplashFileButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.splash_file.set", new String[0]), true, press -> {
            final ChooseFilePopup p = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        final File f = new File(call);
                        if (f.exists() && f.getAbsolutePath().replace("\\", "/").toLowerCase().endsWith(".txt")) {
                            if (this.getSplashItem().splashTextFilePath == null || !this.getSplashItem().splashTextFilePath.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.getSplashItem().splashTextFilePath = call;
                            TitleScreenSplashItem.cachedSplashText = null;
                        }
                    }
                    else {
                        if (this.getSplashItem().splashTextFilePath != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getSplashItem().splashTextFilePath = null;
                        TitleScreenSplashItem.cachedSplashText = null;
                    }
                }
                return;
            }, new String[] { "txt" });
            if (this.getSplashItem().splashTextFilePath != null) {
                p.setText(this.getSplashItem().splashTextFilePath);
            }
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(setSplashFileButton);
        final AdvancedButton resetSplashFileButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.splash_file.reset", new String[0]), true, press -> {
            if (this.getSplashItem().splashTextFilePath != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.getSplashItem().splashTextFilePath = null;
            TitleScreenSplashItem.cachedSplashText = null;
        });
        this.rightclickMenu.addContent(resetSplashFileButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton setRotationButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.rotation.set", new String[0]), true, press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.rotation.set", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("") && MathUtils.isInteger(call)) {
                        final int i = Integer.parseInt(call);
                        if (this.getSplashItem().splashRotation != i) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getSplashItem().splashRotation = i;
                    }
                    else {
                        if (this.getSplashItem().splashRotation != -20) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getSplashItem().splashRotation = -20;
                    }
                }
                return;
            });
            p.setText("" + this.getSplashItem().splashRotation);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(setRotationButton);
        final AdvancedButton resetRotationButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.rotation.reset", new String[0]), true, press -> {
            if (this.getSplashItem().splashRotation != -20) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.getSplashItem().splashRotation = -20;
        });
        this.rightclickMenu.addContent(resetRotationButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton setColorButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.color.set", new String[0]), true, press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.color.set", new String[0]), null, 240, call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        final Color c = RenderUtils.getColorFromHexString(call);
                        if (c != null) {
                            if (!this.getSplashItem().splashColorHEX.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.getSplashItem().splashColor = c;
                            this.getSplashItem().splashColorHEX = call;
                        }
                    }
                    else {
                        if (!this.getSplashItem().splashColorHEX.equals("#ffff00")) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getSplashItem().splashColorHEX = "#ffff00";
                        this.getSplashItem().splashColor = new Color(255, 255, 0);
                    }
                }
                return;
            });
            p.setText(this.getSplashItem().splashColorHEX);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(setColorButton);
        final AdvancedButton resetColorButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash.color.reset", new String[0]), true, press -> {
            if (!this.getSplashItem().splashColorHEX.equals("#ffff00")) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.getSplashItem().splashColorHEX = "#ffff00";
            this.getSplashItem().splashColor = new Color(255, 255, 0);
        });
        this.rightclickMenu.addContent(resetColorButton);
    }
    
    protected TitleScreenSplashItem getSplashItem() {
        return (TitleScreenSplashItem)this.object;
    }
    
    @Override
    protected void setOrientation(final String pos) {
        super.setOrientation(pos);
        if (!pos.equals("original")) {
            final CustomizationItemBase object = this.object;
            object.posX += this.object.width / 2;
            final CustomizationItemBase object2 = this.object;
            object2.posY += this.object.height / 2;
        }
    }
    
    @Override
    public void render(final int mouseX, final int mouseY) {
        if (this.object.orientation.equals("original")) {
            this.dragable = false;
        }
        else {
            this.dragable = true;
        }
        super.render(mouseX, mouseY);
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        if (this.getSplashItem().splashTextFilePath != null) {
            sec.addEntry("splash_file_path", this.getSplashItem().splashTextFilePath);
        }
        sec.addEntry("splash_rotation", "" + this.getSplashItem().splashRotation);
        sec.addEntry("splash_color", this.getSplashItem().splashColorHEX);
        return sec;
    }
}
