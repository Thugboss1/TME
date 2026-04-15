// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.PlaceholderInputPopup;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.StringCustomizationItem;
import de.keksuccino.konkrete.gui.content.AdvancedButton;

@Deprecated
public class LayoutString extends LayoutElement
{
    protected AdvancedButton alignmentLeftBtn;
    protected AdvancedButton alignmentRightBtn;
    protected AdvancedButton alignmentCenteredBtn;
    
    @Deprecated
    public LayoutString(final StringCustomizationItem parent, final LayoutEditorScreen handler) {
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
        final AdvancedButton editTextB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.string.edit", new String[0]), true, press -> {
            final PlaceholderInputPopup i = new PlaceholderInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.string.edit", new String[0]) + ":", null, 240, this::setTextCallback);
            i.setText(StringUtils.convertFormatCodes(this.object.value, "§", "&"));
            PopupHandler.displayPopup((Popup)i);
        });
        this.rightclickMenu.addContent(editTextB);
    }
    
    @Override
    protected void renderBorder(final int mouseX, final int mouseY) {
        func_73734_a(this.getStringPosX(), this.getStringPosY(), this.getStringPosX() + this.object.width, this.getStringPosY() + 1, Color.BLUE.getRGB());
        func_73734_a(this.getStringPosX(), this.getStringPosY() + this.object.height, this.getStringPosX() + this.object.width + 1, this.getStringPosY() + this.object.height + 1, Color.BLUE.getRGB());
        func_73734_a(this.getStringPosX(), this.getStringPosY(), this.getStringPosX() + 1, this.getStringPosY() + this.object.height, Color.BLUE.getRGB());
        func_73734_a(this.getStringPosX() + this.object.width, this.getStringPosY(), this.getStringPosX() + this.object.width + 1, this.getStringPosY() + this.object.height, Color.BLUE.getRGB());
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        RenderUtils.setScale(0.5f);
        font.func_78276_b(Locals.localize("helper.creator.items.border.orientation", new String[0]) + ": " + this.object.orientation, this.getStringPosX() * 2, this.getStringPosY() * 2 - 44, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.string.border.scale", new String[0]) + ": " + this.getStringScale(), this.getStringPosX() * 2, this.getStringPosY() * 2 - 35, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.string.border.alignment", new String[0]) + ": " + this.getObject().alignment.key, this.getStringPosX() * 2, this.getStringPosY() * 2 - 26, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.posx", new String[0]) + ": " + this.getStringPosX(), this.getStringPosX() * 2, this.getStringPosY() * 2 - 17, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.width", new String[0]) + ": " + this.object.width, this.getStringPosX() * 2, this.getStringPosY() * 2 - 8, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.posy", new String[0]) + ": " + this.getStringPosY(), (this.getStringPosX() + this.object.width) * 2 + 3, (this.getStringPosY() + this.object.height) * 2 - 14, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.height", new String[0]) + ": " + this.object.height, (this.getStringPosX() + this.object.width) * 2 + 3, (this.getStringPosY() + this.object.height) * 2 - 5, Color.WHITE.getRGB());
        RenderUtils.postScale();
    }
    
    @Override
    protected void renderHighlightBorder() {
        final Color c = new Color(0, 200, 255, 255);
        func_73734_a(this.getStringPosX(), this.getStringPosY(), this.getStringPosX() + this.object.width, this.getStringPosY() + 1, c.getRGB());
        func_73734_a(this.getStringPosX(), this.getStringPosY() + this.object.height, this.getStringPosX() + this.object.width + 1, this.getStringPosY() + this.object.height + 1, c.getRGB());
        func_73734_a(this.getStringPosX(), this.getStringPosY(), this.getStringPosX() + 1, this.getStringPosY() + this.object.height, c.getRGB());
        func_73734_a(this.getStringPosX() + this.object.width, this.getStringPosY(), this.getStringPosX() + this.object.width + 1, this.getStringPosY() + this.object.height, c.getRGB());
    }
    
    private int getStringPosX() {
        return (int)(this.object.getPosX(this.handler) * this.getStringScale());
    }
    
    private int getStringPosY() {
        return (int)(this.object.getPosY(this.handler) * this.getStringScale());
    }
    
    private float getStringScale() {
        return ((StringCustomizationItem)this.object).scale;
    }
    
    private StringCustomizationItem getObject() {
        return (StringCustomizationItem)this.object;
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
        ((StringCustomizationItem)this.object).scale = scale;
        this.setWidth((int)(Minecraft.func_71410_x().field_71466_p.func_78256_a(this.object.value) * scale));
        this.setHeight((int)(7.0f * scale));
    }
    
    public void setText(final String text) {
        if (!this.getObject().valueRaw.equals(text)) {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        }
        this.getObject().valueRaw = text;
        this.getObject().value = text;
        this.setScale(this.getStringScale());
    }
    
    private void setTextCallback(final String text) {
        if (text == null) {
            return;
        }
        if (text.length() > 0) {
            this.setText(StringUtils.convertFormatCodes(text, "&", "§"));
        }
        else {
            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.texttooshort.title", new String[0]), "", Locals.localize("helper.creator.texttooshort.desc", new String[0]), "", "", "", "");
        }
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
    protected void updateHovered(final int mouseX, final int mouseY) {
        if (mouseX >= this.getStringPosX() && mouseX <= this.getStringPosX() + this.object.width && mouseY >= this.getStringPosY() && mouseY <= this.getStringPosY() + this.object.height) {
            this.hovered = true;
        }
        else {
            this.hovered = false;
        }
    }
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        final PropertiesSection p1 = new PropertiesSection("customization");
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
        p1.addEntry("action", "addtext");
        p1.addEntry("value", this.object.value);
        p1.addEntry("x", "" + this.object.posX);
        p1.addEntry("y", "" + this.object.posY);
        p1.addEntry("orientation", this.object.orientation);
        if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
            p1.addEntry("orientation_element", this.object.orientationElementIdentifier);
        }
        p1.addEntry("scale", "" + this.getObject().scale);
        p1.addEntry("shadow", "" + this.getObject().shadow);
        p1.addEntry("alignment", "" + this.getObject().alignment.key);
        this.addLoadingRequirementPropertiesTo(p1);
        l.add(p1);
        return l;
    }
}
