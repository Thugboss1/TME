// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer;

import org.apache.logging.log4j.LogManager;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.awt.Color;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import javax.annotation.Nonnull;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;

public abstract class DeepCustomizationLayoutEditorElement extends LayoutElement
{
    private static final Logger LOGGER;
    public final DeepCustomizationElement parentDeepCustomizationElement;
    protected int dragMouseX;
    protected int dragMouseY;
    
    public DeepCustomizationLayoutEditorElement(@Nonnull final DeepCustomizationElement parentDeepCustomizationElement, @Nonnull final DeepCustomizationItem customizationItemInstance, final boolean destroyable, @Nonnull final LayoutEditorScreen handler, final boolean doInit) {
        super(customizationItemInstance, destroyable, handler, doInit);
        this.dragMouseX = -1000;
        this.dragMouseY = -1000;
        this.parentDeepCustomizationElement = parentDeepCustomizationElement;
    }
    
    public DeepCustomizationLayoutEditorElement(@Nonnull final DeepCustomizationElement parentDeepCustomizationElement, @Nonnull final DeepCustomizationItem customizationItemInstance, final boolean destroyable, @Nonnull final LayoutEditorScreen handler) {
        super(customizationItemInstance, destroyable, handler);
        this.dragMouseX = -1000;
        this.dragMouseY = -1000;
        this.parentDeepCustomizationElement = parentDeepCustomizationElement;
    }
    
    public void deepCustomizationPreInit() {
        this.stretchable = false;
        this.orderable = false;
        this.fadeable = false;
        this.copyable = false;
        this.delayable = false;
        this.resizeable = false;
        this.dragable = false;
        this.orientationCanBeChanged = false;
        this.enableVisibilityRequirements = false;
        this.enableElementIdCopyButton = false;
        this.supportsAdvancedPositioning = false;
        this.supportsAdvancedSizing = false;
    }
    
    @Override
    public void init() {
        this.deepCustomizationPreInit();
        super.init();
    }
    
    @Override
    public void render(final int mouseX, final int mouseY) {
        if (!this.getDeepCustomizationItem().hidden) {
            super.render(mouseX, mouseY);
        }
        else {
            if (this.handler.isFocused(this)) {
                this.handler.setObjectFocused(this, false, true);
            }
            this.hovered = false;
            if (this.rightclickMenu.isOpen()) {
                this.rightclickMenu.closeMenu();
            }
        }
        this.handleMoveWarning();
    }
    
    protected void handleMoveWarning() {
        if (!this.dragable) {
            if (MouseInput.isLeftMouseDown() && this.handler.isFocused(this) && this.hovered) {
                final int mX = MouseInput.getMouseX();
                final int mY = MouseInput.getMouseY();
                if (this.dragMouseX == -1000 && this.dragMouseY == -1000) {
                    this.dragMouseX = mX;
                    this.dragMouseY = mY;
                }
                if ((mX != this.dragMouseX || mY != this.dragMouseY) && (boolean)FancyMenu.config.getOrDefault("showvanillamovewarning", (Object)true)) {
                    FMNotificationPopup p;
                    if (this.orientationCanBeChanged) {
                        p = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.element.vanilla.orientation_needed", new String[0]), "%n%"));
                    }
                    else {
                        p = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.element.moving_not_allowed", new String[0]), "%n%"));
                    }
                    PopupHandler.displayPopup((Popup)p);
                }
                this.dragMouseX = mX;
                this.dragMouseY = mY;
            }
            else {
                this.dragMouseX = -1000;
                this.dragMouseY = -1000;
            }
        }
    }
    
    @Override
    public boolean isHovered() {
        return !this.getDeepCustomizationItem().hidden && super.isHovered();
    }
    
    @Override
    public boolean isLeftClicked() {
        return !this.getDeepCustomizationItem().hidden && super.isLeftClicked();
    }
    
    @Override
    public boolean isRightClicked() {
        return !this.getDeepCustomizationItem().hidden && super.isRightClicked();
    }
    
    @Override
    protected void renderBorder(final int mouseX, final int mouseY) {
        final String cachedOri = this.object.orientation;
        if (!this.orientationCanBeChanged) {
            this.object.orientation = "original";
        }
        super.renderBorder(mouseX, mouseY);
        this.object.orientation = cachedOri;
    }
    
    @Override
    public void destroyObject() {
        if (this.isDestroyable()) {
            if (FancyMenu.config.getOrDefault("editordeleteconfirmation", (Object)true)) {
                final FMNotificationPopup pop = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.element.vanilla.delete.confirm", new String[0]), "%n%"));
                PopupHandler.displayPopup((Popup)pop);
            }
            if (!this.getDeepCustomizationItem().hidden) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.getDeepCustomizationItem().hidden = true;
            this.handler.setObjectFocused(this, false, true);
            this.resetObjectStates();
        }
    }
    
    public DeepCustomizationItem getDeepCustomizationItem() {
        return (DeepCustomizationItem)this.object;
    }
    
    public abstract SimplePropertiesSection serializeItem();
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        PropertiesSection sec = this.serializeItem();
        if (sec == null) {
            sec = new SimplePropertiesSection();
        }
        if (sec.hasEntry("action")) {
            DeepCustomizationLayoutEditorElement.LOGGER.warn("WARN: Entry key 'action' for serialized customization item instances is reserved by the system. Overriding entry!");
            sec.removeEntry("action");
        }
        sec.addEntry("action", "deep_customization_element:" + this.parentDeepCustomizationElement.getIdentifier());
        sec.addEntry("actionid", this.object.getActionId());
        if (this.object.delayAppearance) {
            sec.addEntry("delayappearance", "true");
            sec.addEntry("delayappearanceeverytime", "" + this.object.delayAppearanceEverytime);
            sec.addEntry("delayappearanceseconds", "" + this.object.delayAppearanceSec);
            if (this.object.fadeIn) {
                sec.addEntry("fadein", "true");
                sec.addEntry("fadeinspeed", "" + this.object.fadeInSpeed);
            }
        }
        sec.addEntry("x", "" + this.object.posX);
        sec.addEntry("y", "" + this.object.posY);
        sec.addEntry("orientation", this.object.orientation);
        if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
            sec.addEntry("orientation_element", this.object.orientationElementIdentifier);
        }
        if (this.stretchX) {
            sec.addEntry("x", "0");
            sec.addEntry("width", "%guiwidth%");
        }
        else {
            sec.addEntry("x", "" + this.object.posX);
            sec.addEntry("width", "" + this.object.getWidth());
        }
        if (this.stretchY) {
            sec.addEntry("y", "0");
            sec.addEntry("height", "%guiheight%");
        }
        else {
            sec.addEntry("y", "" + this.object.posY);
            sec.addEntry("height", "" + this.object.getHeight());
        }
        sec.addEntry("hidden", "" + this.getDeepCustomizationItem().hidden);
        this.addLoadingRequirementPropertiesTo(sec);
        l.add(sec);
        return l;
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/DeepCustomizationLayoutEditorElement");
    }
    
    public class SimplePropertiesSection extends PropertiesSection
    {
        public SimplePropertiesSection() {
            super("customization");
        }
    }
}
