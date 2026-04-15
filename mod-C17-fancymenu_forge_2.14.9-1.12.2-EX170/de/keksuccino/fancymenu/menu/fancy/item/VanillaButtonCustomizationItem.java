// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import de.keksuccino.konkrete.input.StringUtils;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.sound.SoundHandler;
import java.io.File;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.button.ButtonData;

public class VanillaButtonCustomizationItem extends CustomizationItemBase
{
    public ButtonData parent;
    private String normalLabel;
    private boolean hovered;
    public String hoverLabelRaw;
    public String labelRaw;
    protected boolean normalLabelCached;
    public MenuHandlerBase handler;
    public LoadingRequirementContainer loadingRequirements;
    
    public VanillaButtonCustomizationItem(final PropertiesSection item, final ButtonData parent, final MenuHandlerBase handler) {
        super(item);
        this.normalLabel = "";
        this.hovered = false;
        this.normalLabelCached = false;
        this.loadingRequirements = null;
        this.parent = parent;
        this.handler = handler;
        if (this.action != null && this.parent != null) {
            if (this.action.equalsIgnoreCase("addhoversound")) {
                this.value = CustomizationItemBase.fixBackslashPath(item.getEntryValue("path"));
                if (this.value != null) {
                    final File f = new File(MenuCustomization.getAbsoluteGameDirectoryPath(this.value));
                    if (f.exists() && f.isFile()) {
                        if (!SoundHandler.soundExists(this.value)) {
                            MenuCustomization.registerSound(this.value, this.value);
                        }
                    }
                    else {
                        System.out.println("################### ERROR ###################");
                        System.out.println("[FancyMenu] Soundfile '" + this.value + "'for 'addhoversound' customization action not found!");
                        System.out.println("#############################################");
                        this.value = null;
                    }
                }
            }
            if (this.action.equalsIgnoreCase("sethoverlabel")) {
                this.hoverLabelRaw = item.getEntryValue("label");
                if (this.parent != null) {
                    this.normalLabel = this.parent.getButton().field_146126_j;
                }
                this.updateValues();
            }
            if (this.action.equalsIgnoreCase("renamebutton") || this.action.equalsIgnoreCase("setbuttonlabel")) {
                this.labelRaw = item.getEntryValue("value");
                this.updateValues();
            }
            if (this.action.equalsIgnoreCase("movebutton")) {
                String x = item.getEntryValue("x");
                String y = item.getEntryValue("y");
                if (x != null) {
                    x = PlaceholderParser.replacePlaceholders(x);
                    if (MathUtils.isInteger(x)) {
                        this.posX = Integer.parseInt(x);
                    }
                }
                if (y != null) {
                    y = PlaceholderParser.replacePlaceholders(y);
                    if (MathUtils.isInteger(y)) {
                        this.posY = Integer.parseInt(y);
                    }
                }
                final String o = item.getEntryValue("orientation");
                if (o != null) {
                    this.orientation = o;
                }
                final String oe = item.getEntryValue("orientation_element");
                if (oe != null) {
                    this.orientationElementIdentifier = oe;
                }
            }
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.parent != null) {
            this.updateValues();
            if (this.action.equalsIgnoreCase("vanilla_button_visibility_requirements") && this.loadingRequirements != null && !this.handler.isVanillaButtonHidden(this.parent.getButton())) {
                this.loadingRequirementContainer = this.loadingRequirements;
                this.parent.getButton().field_146125_m = this.loadingRequirementsMet();
            }
            if (this.action.equals("addhoversound")) {
                if (this.parent.getButton().func_146115_a() && this.parent.getButton().field_146124_l && !this.hovered && this.value != null) {
                    SoundHandler.resetSound(this.value);
                    SoundHandler.playSound(this.value);
                    this.hovered = true;
                }
                if (!this.parent.getButton().func_146115_a()) {
                    this.hovered = false;
                }
            }
            if (this.action.equals("sethoverlabel") && this.value != null) {
                this.parent.hasHoverLabel = true;
                if (this.parent.getButton().func_146115_a() && this.parent.getButton().field_146124_l) {
                    if (!this.normalLabelCached) {
                        this.normalLabelCached = true;
                        this.normalLabel = this.parent.getButton().field_146126_j;
                    }
                    this.parent.getButton().field_146126_j = this.value;
                }
                else if (this.normalLabelCached) {
                    this.normalLabelCached = false;
                    this.parent.getButton().field_146126_j = this.normalLabel;
                }
            }
            if ((this.action.equalsIgnoreCase("renamebutton") || this.action.equalsIgnoreCase("setbuttonlabel")) && this.value != null && (!this.parent.getButton().func_146115_a() || !this.parent.hasHoverLabel)) {
                this.parent.getButton().field_146126_j = this.value;
            }
            if (this.action.equalsIgnoreCase("movebutton")) {
                this.parent.getButton().field_146128_h = this.getPosX(menu);
                this.parent.getButton().field_146129_i = this.getPosY(menu);
            }
            if (this.action.equalsIgnoreCase("resizebutton")) {
                this.parent.getButton().field_146120_f = this.getWidth();
                this.parent.getButton().field_146121_g = this.getHeight();
            }
        }
    }
    
    protected void updateValues() {
        if ((this.action.equalsIgnoreCase("renamebutton") || this.action.equalsIgnoreCase("setbuttonlabel")) && this.labelRaw != null) {
            if (!CustomizationItemBase.isEditorActive()) {
                this.value = PlaceholderParser.replacePlaceholders(this.labelRaw);
            }
            else {
                this.value = StringUtils.convertFormatCodes(this.labelRaw, "&", "§");
            }
        }
        if (this.action.equals("sethoverlabel") && this.hoverLabelRaw != null) {
            if (!CustomizationItemBase.isEditorActive()) {
                this.value = PlaceholderParser.replacePlaceholders(this.hoverLabelRaw);
            }
            else {
                this.value = StringUtils.convertFormatCodes(this.hoverLabelRaw, "&", "§");
            }
        }
    }
    
    public String getButtonId() {
        if (this.parent.getCompatibilityId() != null) {
            return this.parent.getCompatibilityId();
        }
        return "" + this.parent.getId();
    }
}
