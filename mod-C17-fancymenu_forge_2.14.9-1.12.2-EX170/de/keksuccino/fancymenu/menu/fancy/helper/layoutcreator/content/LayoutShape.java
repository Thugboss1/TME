// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.rendering.RenderUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.fancymenu.menu.fancy.item.ShapeCustomizationItem;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;

public class LayoutShape extends LayoutElement
{
    public LayoutShape(final CustomizationItemBase object, final LayoutEditorScreen handler) {
        super(object, true, handler);
    }
    
    @Override
    public void init() {
        this.stretchable = true;
        super.init();
        this.rightclickMenu.setAutoclose(true);
        final AdvancedButton colorB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.shape.color", new String[0]), true, press -> {
            final FMTextInputPopup t = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.shape.color", new String[0]) + ":", null, 240, call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        final Color c = RenderUtils.getColorFromHexString(call);
                        if (c != null) {
                            if (!this.getObject().getColorString().equalsIgnoreCase(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.getObject().setColor(call);
                        }
                    }
                    else {
                        if (!this.getObject().getColorString().equalsIgnoreCase("#ffffff")) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getObject().setColor("#ffffff");
                    }
                }
                return;
            });
            t.setText(this.getObject().getColorString());
            PopupHandler.displayPopup((Popup)t);
        });
        colorB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.shape.color.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(colorB);
    }
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        final PropertiesSection s = new PropertiesSection("customization");
        if (this.getObject().shape != null) {
            s.addEntry("actionid", this.object.getActionId());
            if (this.object.advancedPosX != null) {
                s.addEntry("advanced_posx", this.object.advancedPosX);
            }
            if (this.object.advancedPosY != null) {
                s.addEntry("advanced_posy", this.object.advancedPosY);
            }
            if (this.object.advancedWidth != null) {
                s.addEntry("advanced_width", this.object.advancedWidth);
            }
            if (this.object.advancedHeight != null) {
                s.addEntry("advanced_height", this.object.advancedHeight);
            }
            if (this.object.delayAppearance) {
                s.addEntry("delayappearance", "true");
                s.addEntry("delayappearanceeverytime", "" + this.object.delayAppearanceEverytime);
                s.addEntry("delayappearanceseconds", "" + this.object.delayAppearanceSec);
                if (this.object.fadeIn) {
                    s.addEntry("fadein", "true");
                    s.addEntry("fadeinspeed", "" + this.object.fadeInSpeed);
                }
            }
            s.addEntry("action", "addshape");
            s.addEntry("shape", this.getObject().shape.name);
            s.addEntry("color", this.getObject().getColorString());
            s.addEntry("orientation", this.object.orientation);
            if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
                s.addEntry("orientation_element", this.object.orientationElementIdentifier);
            }
            if (this.stretchX) {
                s.addEntry("x", "0");
                s.addEntry("width", "%guiwidth%");
            }
            else {
                s.addEntry("x", "" + this.object.posX);
                s.addEntry("width", "" + this.object.width);
            }
            if (this.stretchY) {
                s.addEntry("y", "0");
                s.addEntry("height", "%guiheight%");
            }
            else {
                s.addEntry("y", "" + this.object.posY);
                s.addEntry("height", "" + this.object.height);
            }
            this.addLoadingRequirementPropertiesTo(s);
            l.add(s);
        }
        return l;
    }
    
    protected ShapeCustomizationItem getObject() {
        return (ShapeCustomizationItem)this.object;
    }
}
