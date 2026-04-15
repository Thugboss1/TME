// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.WebStringCustomizationItem;
import de.keksuccino.konkrete.gui.content.AdvancedButton;

@Deprecated
public class LayoutWebString extends LayoutElement
{
    protected AdvancedButton alignmentLeftBtn;
    protected AdvancedButton alignmentRightBtn;
    protected AdvancedButton alignmentCenteredBtn;
    
    @Deprecated
    public LayoutWebString(final WebStringCustomizationItem parent, final LayoutEditorScreen handler) {
        super(parent, true, handler);
        this.setScale(this.getStringScale());
    }
    
    @Override
    public void init() {
        super.init();
        final AdvancedButton scaleB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.string.setscale", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.string.setscale", new String[0]) + ":", CharacterFilter.getDoubleCharacterFiler(), 240, this::setScaleCallback)));
        this.rightclickMenu.addContent(scaleB);
        String sLabel = Locals.localize("helper.creator.items.string.setshadow", new String[0]);
        if (this.getObject().shadow) {
            sLabel = Locals.localize("helper.creator.items.string.setnoshadow", new String[0]);
        }
        final AdvancedButton shadowB = new AdvancedButton(0, 0, 0, 16, sLabel, true, press -> {
            if (this.getObject().shadow) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.string.setshadow", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().shadow = false;
            }
            else {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.string.setnoshadow", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().shadow = true;
            }
        });
        this.rightclickMenu.addContent(shadowB);
        final FMContextMenu alignmentMenu = new FMContextMenu();
        alignmentMenu.setAutoclose(true);
        this.rightclickMenu.addChild((ContextMenu)alignmentMenu);
        String al = Locals.localize("helper.creator.items.string.alignment.left", new String[0]);
        if (this.getObject().alignment == CustomizationItemBase.Alignment.LEFT) {
            al = "§a" + al;
        }
        alignmentMenu.addContent(this.alignmentLeftBtn = new AdvancedButton(0, 0, 0, 0, al, true, press -> {
            this.getObject().alignment = CustomizationItemBase.Alignment.LEFT;
            ((AdvancedButton)press).field_146126_j = "§a" + Locals.localize("helper.creator.items.string.alignment.left", new String[0]);
            this.alignmentRightBtn.field_146126_j = Locals.localize("helper.creator.items.string.alignment.right", new String[0]);
            this.alignmentCenteredBtn.field_146126_j = Locals.localize("helper.creator.items.string.alignment.centered", new String[0]);
        }));
        String ar = Locals.localize("helper.creator.items.string.alignment.right", new String[0]);
        if (this.getObject().alignment == CustomizationItemBase.Alignment.RIGHT) {
            ar = "§a" + ar;
        }
        alignmentMenu.addContent(this.alignmentRightBtn = new AdvancedButton(0, 0, 0, 0, ar, true, press -> {
            this.getObject().alignment = CustomizationItemBase.Alignment.RIGHT;
            ((AdvancedButton)press).field_146126_j = "§a" + Locals.localize("helper.creator.items.string.alignment.right", new String[0]);
            this.alignmentLeftBtn.field_146126_j = Locals.localize("helper.creator.items.string.alignment.left", new String[0]);
            this.alignmentCenteredBtn.field_146126_j = Locals.localize("helper.creator.items.string.alignment.centered", new String[0]);
        }));
        String ac = Locals.localize("helper.creator.items.string.alignment.centered", new String[0]);
        if (this.getObject().alignment == CustomizationItemBase.Alignment.CENTERED) {
            ac = "§a" + ac;
        }
        alignmentMenu.addContent(this.alignmentCenteredBtn = new AdvancedButton(0, 0, 0, 0, ac, true, press -> {
            this.getObject().alignment = CustomizationItemBase.Alignment.CENTERED;
            ((AdvancedButton)press).field_146126_j = "§a" + Locals.localize("helper.creator.items.string.alignment.centered", new String[0]);
            this.alignmentRightBtn.field_146126_j = Locals.localize("helper.creator.items.string.alignment.right", new String[0]);
            this.alignmentLeftBtn.field_146126_j = Locals.localize("helper.creator.items.string.alignment.left", new String[0]);
        }));
        final AdvancedButton alignmentBtn = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.string.alignment", new String[0]), true, press -> {
            alignmentMenu.setParentButton((AdvancedButton)press);
            alignmentMenu.openMenuAt(0, press.field_146129_i);
        });
        alignmentBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.string.alignment.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(alignmentBtn);
        String mLabel = Locals.localize("helper.creator.webstring.multiline", new String[0]);
        if (this.getObject().multiline) {
            mLabel = Locals.localize("helper.creator.webstring.nomultiline", new String[0]);
        }
        final AdvancedButton multilineB = new AdvancedButton(0, 0, 0, 16, mLabel, true, press -> {
            if (this.getObject().multiline) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.webstring.multiline", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().multiline = false;
                this.getObject().updateContent(this.getObject().value);
            }
            else {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.webstring.nomultiline", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().multiline = true;
                this.getObject().updateContent(this.getObject().value);
            }
        });
        this.rightclickMenu.addContent(multilineB);
    }
    
    private float getStringScale() {
        return ((WebStringCustomizationItem)this.object).scale;
    }
    
    private WebStringCustomizationItem getObject() {
        return (WebStringCustomizationItem)this.object;
    }
    
    @Override
    public boolean isGrabberPressed() {
        return false;
    }
    
    @Override
    public int getActiveResizeGrabber() {
        return -1;
    }
    
    @Override
    protected void setOrientation(final String pos) {
        super.setOrientation(pos);
        if (this.getObject().alignment == CustomizationItemBase.Alignment.CENTERED) {
            if (this.object.orientation.endsWith("-right")) {
                final CustomizationItemBase object = this.object;
                object.posX += this.object.width;
            }
            if (this.object.orientation.endsWith("-centered")) {
                final CustomizationItemBase object2 = this.object;
                object2.posX += this.object.width / 2;
            }
        }
        else if (this.getObject().alignment == CustomizationItemBase.Alignment.RIGHT) {
            if (this.object.orientation.endsWith("-right")) {
                final CustomizationItemBase object3 = this.object;
                object3.posX += this.object.width;
            }
            if (this.object.orientation.endsWith("-left")) {
                final CustomizationItemBase object4 = this.object;
                object4.posX += this.object.width;
            }
            if (this.object.orientation.endsWith("-centered")) {
                final CustomizationItemBase object5 = this.object;
                object5.posX += this.object.width / 2;
            }
        }
        else if (this.getObject().alignment == CustomizationItemBase.Alignment.LEFT && this.object.orientation.endsWith("-centered")) {
            final CustomizationItemBase object6 = this.object;
            object6.posX += this.object.width / 2;
        }
    }
    
    public void setScale(final float scale) {
        if (this.getObject().scale != scale) {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        }
        ((WebStringCustomizationItem)this.object).scale = scale;
    }
    
    public void updateContent(final String url) {
        this.getObject().updateContent(url);
    }
    
    private void setScaleCallback(final String scale) {
        if (scale == null) {
            return;
        }
        if (MathUtils.isFloat(scale)) {
            this.setScale(Float.valueOf(scale));
        }
        else {
            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.items.string.scale.invalidvalue.title", new String[0]), "", Locals.localize("helper.creator.items.string.scale.invalidvalue.desc", new String[0]), "", "", "", "", "");
        }
    }
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        final PropertiesSection p1 = new PropertiesSection("customization");
        p1.addEntry("action", "addwebtext");
        p1.addEntry("actionid", this.object.getActionId());
        if (this.object.delayAppearance) {
            p1.addEntry("delayappearance", "true");
            p1.addEntry("delayappearanceeverytime", "" + this.object.delayAppearanceEverytime);
            p1.addEntry("delayappearanceseconds", "" + this.object.delayAppearanceSec);
            if (this.object.fadeIn) {
                p1.addEntry("fadein", "true");
                p1.addEntry("fadeinspeed", "" + this.object.fadeInSpeed);
            }
        }
        p1.addEntry("url", ((WebStringCustomizationItem)this.object).rawURL);
        p1.addEntry("x", "" + this.object.posX);
        p1.addEntry("y", "" + this.object.posY);
        p1.addEntry("orientation", this.object.orientation);
        if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
            p1.addEntry("orientation_element", this.object.orientationElementIdentifier);
        }
        p1.addEntry("scale", "" + this.getObject().scale);
        p1.addEntry("shadow", "" + this.getObject().shadow);
        p1.addEntry("multiline", "" + this.getObject().multiline);
        p1.addEntry("alignment", this.getObject().alignment.key);
        this.addLoadingRequirementPropertiesTo(p1);
        l.add(p1);
        return l;
    }
}
