// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.inputfield;

import de.keksuccino.konkrete.input.CharacterFilter;
import java.io.IOException;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.fancymenu.api.item.CustomizationItem;

public class InputFieldCustomizationItem extends CustomizationItem
{
    public String linkedVariable;
    public InputFieldType type;
    public int maxTextLength;
    public AdvancedTextField textField;
    public String lastValue;
    
    public InputFieldCustomizationItem(final CustomizationItemContainer parentContainer, final PropertiesSection item) {
        super(parentContainer, item);
        this.type = InputFieldType.TEXT;
        this.maxTextLength = 10000;
        this.lastValue = "";
        this.linkedVariable = item.getEntryValue("linked_variable");
        final String inputFieldTypeString = item.getEntryValue("input_field_type");
        if (inputFieldTypeString != null) {
            final InputFieldType t = InputFieldType.getByName(inputFieldTypeString);
            if (t != null) {
                this.type = t;
            }
        }
        final String maxLengthString = item.getEntryValue("max_text_length");
        if (maxLengthString != null && MathUtils.isInteger(maxLengthString)) {
            this.maxTextLength = Integer.parseInt(maxLengthString);
        }
        if (this.maxTextLength <= 0) {
            this.maxTextLength = 1;
        }
        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
        (this.textField = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, this.getPosX(current), this.getPosY(current), this.getWidth(), this.getHeight(), true, this.type.filter)).func_146203_f(this.maxTextLength);
        if (this.linkedVariable != null) {
            final String var = VariableHandler.getVariable(this.linkedVariable);
            if (var != null) {
                this.textField.func_146180_a(var);
            }
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.shouldRender()) {
            GlStateManager.func_179147_l();
            if (isEditorActive()) {
                this.textField.func_146184_c(false);
                if (this.linkedVariable != null) {
                    final String var = VariableHandler.getVariable(this.linkedVariable);
                    if (var != null) {
                        this.textField.func_146180_a(var);
                    }
                }
            }
            this.textField.field_146209_f = this.getPosX(menu);
            this.textField.field_146210_g = this.getPosY(menu);
            this.textField.field_146218_h = this.getWidth();
            this.textField.field_146219_i = this.getHeight();
            this.textField.func_146194_f();
            if (!CustomizationItemBase.isEditorActive()) {
                if (this.linkedVariable != null) {
                    if (!this.lastValue.equals(this.textField.func_146179_b())) {
                        VariableHandler.setVariable(this.linkedVariable, this.textField.func_146179_b());
                    }
                    final String val = VariableHandler.getVariable(this.linkedVariable);
                    if (val != null) {
                        if (!this.textField.func_146179_b().equals(val)) {
                            this.textField.func_146180_a(val);
                        }
                    }
                    else {
                        this.textField.func_146180_a("");
                    }
                }
                this.lastValue = this.textField.func_146179_b();
            }
        }
    }
    
    public enum InputFieldType
    {
        INTEGER_ONLY("integer", CharacterFilter.getIntegerCharacterFiler()), 
        DECIMAL_ONLY("decimal", CharacterFilter.getDoubleCharacterFiler()), 
        URL("url", CharacterFilter.getUrlCharacterFilter()), 
        TEXT("text", (CharacterFilter)null);
        
        String name;
        CharacterFilter filter;
        
        private InputFieldType(final String name, final CharacterFilter filter) {
            this.name = name;
            this.filter = filter;
        }
        
        public String getName() {
            return this.name;
        }
        
        public CharacterFilter getFilter() {
            return this.filter;
        }
        
        public static InputFieldType getByName(final String name) {
            for (final InputFieldType i : values()) {
                if (i.getName().equals(name)) {
                    return i;
                }
            }
            return null;
        }
    }
}
