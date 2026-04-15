// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.slider;

import java.io.IOException;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.slider.ListSliderButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.slider.RangeSliderButton;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.slider.AdvancedSliderButton;
import java.util.List;
import de.keksuccino.fancymenu.api.item.CustomizationItem;

public class SliderCustomizationItem extends CustomizationItem
{
    public String linkedVariable;
    public SliderType type;
    public List<String> listValues;
    public int minRangeValue;
    public int maxRangeValue;
    public String labelPrefix;
    public String labelSuffix;
    public AdvancedSliderButton slider;
    
    public SliderCustomizationItem(final CustomizationItemContainer parentContainer, final PropertiesSection item) {
        super(parentContainer, item);
        this.type = SliderType.RANGE;
        this.listValues = new ArrayList<String>();
        this.minRangeValue = 1;
        this.maxRangeValue = 10;
        this.linkedVariable = item.getEntryValue("linked_variable");
        final String sliderTypeString = item.getEntryValue("slider_type");
        if (sliderTypeString != null) {
            final SliderType t = SliderType.getByName(sliderTypeString);
            if (t != null) {
                this.type = t;
            }
        }
        this.labelPrefix = item.getEntryValue("label_prefix");
        this.labelSuffix = item.getEntryValue("label_suffix");
        if (this.type == SliderType.RANGE) {
            final String minRangeString = item.getEntryValue("min_range_value");
            if (minRangeString != null && MathUtils.isInteger(minRangeString)) {
                this.minRangeValue = Integer.parseInt(minRangeString);
            }
            final String maxRangeString = item.getEntryValue("max_range_value");
            if (maxRangeString != null && MathUtils.isInteger(maxRangeString)) {
                this.maxRangeValue = Integer.parseInt(maxRangeString);
            }
        }
        if (this.type == SliderType.LIST) {
            final String listValueString = item.getEntryValue("list_values");
            if (listValueString != null) {
                this.listValues = deserializeValuesList(listValueString);
            }
        }
        if (this.listValues.isEmpty()) {
            this.listValues.add("some_value");
            this.listValues.add("another_value");
            this.listValues.add("yet_another_value");
        }
        if (this.listValues.size() == 1) {
            this.listValues.add("dummy_value");
        }
        this.initializeSlider();
    }
    
    public void initializeSlider() {
        String valString = null;
        if (this.linkedVariable != null) {
            valString = VariableHandler.getVariable(this.linkedVariable);
        }
        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
        if (this.type == SliderType.RANGE) {
            int selectedRangeValue = this.minRangeValue;
            if (valString != null && MathUtils.isInteger(valString)) {
                selectedRangeValue = Integer.parseInt(valString);
            }
            this.slider = new RangeSliderButton(this.getPosX(current), this.getPosY(current), this.getWidth(), this.getHeight(), true, this.minRangeValue, this.maxRangeValue, selectedRangeValue, apply -> {
                if (this.linkedVariable != null) {
                    VariableHandler.setVariable(this.linkedVariable, "" + ((RangeSliderButton)apply).getSelectedRangeValue());
                }
                return;
            });
        }
        if (this.type == SliderType.LIST) {
            int selectedIndex = 0;
            if (valString != null) {
                int i = 0;
                for (final String s : this.listValues) {
                    if (s.equals(valString)) {
                        selectedIndex = i;
                        break;
                    }
                    ++i;
                }
            }
            this.slider = new ListSliderButton(this.getPosX(current), this.getPosY(current), this.getWidth(), this.getHeight(), true, this.listValues, selectedIndex, apply -> {
                if (this.linkedVariable != null) {
                    VariableHandler.setVariable(this.linkedVariable, ((ListSliderButton)apply).getSelectedListValue());
                }
                return;
            });
        }
        if (this.slider != null) {
            this.slider.setLabelPrefix(this.labelPrefix);
            this.slider.setLabelSuffix(this.labelSuffix);
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.shouldRender()) {
            GlStateManager.func_179147_l();
            if (isEditorActive()) {
                this.slider.field_146124_l = false;
            }
            this.slider.field_146128_h = this.getPosX(menu);
            this.slider.field_146129_i = this.getPosY(menu);
            this.slider.field_146120_f = this.getWidth();
            this.slider.field_146121_g = this.getHeight();
            this.slider.func_191745_a(Minecraft.func_71410_x(), MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
            if (this.linkedVariable != null) {
                final String valString = VariableHandler.getVariable(this.linkedVariable);
                if (valString != null) {
                    if (this.type == SliderType.RANGE && MathUtils.isInteger(valString)) {
                        final int val = Integer.parseInt(valString);
                        if (((RangeSliderButton)this.slider).getSelectedRangeValue() != val) {
                            ((RangeSliderButton)this.slider).setSelectedRangeValue(val);
                        }
                    }
                    if (this.type == SliderType.LIST && !((ListSliderButton)this.slider).getSelectedListValue().equals(valString)) {
                        int newIndex = 0;
                        int i = 0;
                        for (final String s : this.listValues) {
                            if (s.equals(valString)) {
                                newIndex = i;
                                break;
                            }
                            ++i;
                        }
                        ((ListSliderButton)this.slider).setSelectedIndex(newIndex);
                    }
                }
            }
            if (this.type == SliderType.RANGE) {
                ((RangeSliderButton)this.slider).maxValue = this.maxRangeValue;
                ((RangeSliderButton)this.slider).minValue = this.minRangeValue;
            }
        }
    }
    
    public static String serializeValuesList(final List<String> list) {
        String s = "";
        for (final String s2 : list) {
            s = s + s2 + ";";
        }
        return s;
    }
    
    public static List<String> deserializeValuesList(final String list) {
        final List<String> l = new ArrayList<String>();
        if (list.contains(";")) {
            for (final String s : list.split("[;]")) {
                if (!s.replace(" ", "").equals("")) {
                    l.add(s);
                }
            }
        }
        return l;
    }
    
    public enum SliderType
    {
        LIST("list"), 
        RANGE("range");
        
        String name;
        
        private SliderType(final String name) {
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        public static SliderType getByName(final String name) {
            for (final SliderType i : values()) {
                if (i.getName().equals(name)) {
                    return i;
                }
            }
            return null;
        }
    }
}
