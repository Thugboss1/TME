// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item;

import de.keksuccino.fancymenu.FancyMenu;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import javax.annotation.Nonnull;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;

public abstract class LayoutEditorElement extends LayoutElement
{
    public final CustomizationItemContainer parentItemContainer;
    
    public LayoutEditorElement(@Nonnull final CustomizationItemContainer parentContainer, @Nonnull final CustomizationItem customizationItemInstance, final boolean destroyable, @Nonnull final LayoutEditorScreen handler, final boolean doInit) {
        super(customizationItemInstance, destroyable, handler, doInit);
        this.parentItemContainer = parentContainer;
    }
    
    public LayoutEditorElement(@Nonnull final CustomizationItemContainer parentContainer, @Nonnull final CustomizationItem customizationItemInstance, final boolean destroyable, @Nonnull final LayoutEditorScreen handler) {
        super(customizationItemInstance, destroyable, handler);
        this.parentItemContainer = parentContainer;
    }
    
    @Override
    public void init() {
        super.init();
    }
    
    @Override
    public void render(final int mouseX, final int mouseY) {
        super.render(mouseX, mouseY);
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
            FancyMenu.LOGGER.warn("[FANCYMENU] WARNING! Entry key 'action' for serialized customization item instances is reserved by the system. Overriding entry!");
            sec.removeEntry("action");
        }
        sec.addEntry("action", "custom_layout_element:" + this.parentItemContainer.getIdentifier());
        sec.addEntry("actionid", this.object.getActionId());
        if (this.object.advancedPosX != null) {
            sec.addEntry("advanced_posx", this.object.advancedPosX);
        }
        if (this.object.advancedPosY != null) {
            sec.addEntry("advanced_posy", this.object.advancedPosY);
        }
        if (this.object.advancedWidth != null) {
            sec.addEntry("advanced_width", this.object.advancedWidth);
        }
        if (this.object.advancedHeight != null) {
            sec.addEntry("advanced_height", this.object.advancedHeight);
        }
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
        this.addLoadingRequirementPropertiesTo(sec);
        l.add(sec);
        return l;
    }
    
    public class SimplePropertiesSection extends PropertiesSection
    {
        public SimplePropertiesSection() {
            super("customization");
        }
    }
}
