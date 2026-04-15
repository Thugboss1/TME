// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.lib;

import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiPickColourDialog;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiSlideControl;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiTextField;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiSelectDialog;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

@Deprecated
public class GuiEvent<E extends MGuiElementBase, EVENT extends GuiEvent>
{
    private E element;
    private String eventString;
    
    public GuiEvent(final E element) {
        this.eventString = "";
        this.element = element;
    }
    
    public E getElement() {
        return this.element;
    }
    
    public EVENT setEventString(final String eventString) {
        this.eventString = eventString;
        return (EVENT)this;
    }
    
    public String getEventString() {
        return this.eventString;
    }
    
    public boolean isButton() {
        return this instanceof ButtonEvent;
    }
    
    public ButtonEvent asButton() {
        return this.isButton() ? ((ButtonEvent)this) : null;
    }
    
    public boolean isSelector() {
        return this instanceof SelectEvent;
    }
    
    public SelectEvent asSelect() {
        return this.isSelector() ? ((SelectEvent)this) : null;
    }
    
    public boolean isTextFiled() {
        return this instanceof TextFieldEvent;
    }
    
    public TextFieldEvent asTextField() {
        return this.isTextFiled() ? ((TextFieldEvent)this) : null;
    }
    
    public boolean isSlider() {
        return this instanceof SliderMoveEvent;
    }
    
    public SliderMoveEvent asSlider() {
        return this.isSlider() ? ((SliderMoveEvent)this) : null;
    }
    
    public boolean isColour() {
        return this instanceof ColourEvent;
    }
    
    public ColourEvent asColour() {
        return this.isColour() ? ((ColourEvent)this) : null;
    }
    
    @Deprecated
    public static class ButtonEvent extends GuiEvent<GuiButton, ButtonEvent>
    {
        public ButtonEvent(final GuiButton element) {
            super(element);
        }
    }
    
    @Deprecated
    public static class SelectEvent extends GuiEvent<GuiSelectDialog, SelectEvent>
    {
        private final Object selected;
        private final MGuiElementBase itemRenderer;
        
        public SelectEvent(final GuiSelectDialog element, final Object selected, final MGuiElementBase itemRenderer) {
            super(element);
            this.selected = selected;
            this.itemRenderer = itemRenderer;
        }
        
        public Object getSelectedItem() {
            return this.selected;
        }
        
        public MGuiElementBase getSelectedItemRenderer() {
            return this.itemRenderer;
        }
    }
    
    @Deprecated
    public static class TextFieldEvent extends GuiEvent<GuiTextField, TextFieldEvent>
    {
        private final String theText;
        private final boolean textChanged;
        private final boolean enterPressed;
        
        public TextFieldEvent(final GuiTextField element, final String theText, final boolean textChanged, final boolean enterPressed) {
            super(element);
            this.theText = theText;
            this.textChanged = textChanged;
            this.enterPressed = enterPressed;
        }
        
        public String getText() {
            return this.theText;
        }
        
        public boolean textChanged() {
            return this.textChanged;
        }
        
        public boolean textEnterPressed() {
            return this.enterPressed;
        }
    }
    
    @Deprecated
    public static class SliderMoveEvent extends GuiEvent<GuiSlideControl, SliderMoveEvent>
    {
        private final double position;
        private final double prevPosition;
        private final boolean isPressed;
        
        public SliderMoveEvent(final GuiSlideControl element, final double position, final double prevPosition, final boolean isPressed) {
            super(element);
            this.position = position;
            this.prevPosition = prevPosition;
            this.isPressed = isPressed;
        }
        
        public boolean sliderPressed() {
            return this.isPressed;
        }
        
        public double sliderPosition() {
            return this.position;
        }
        
        public double getPrevPosition() {
            return this.prevPosition;
        }
    }
    
    @Deprecated
    public static class ColourEvent extends GuiEvent<GuiPickColourDialog, ColourEvent>
    {
        private final int colour;
        private final boolean canceled;
        private final boolean selected;
        
        public ColourEvent(final GuiPickColourDialog element, final int colour, final boolean canceled, final boolean selected) {
            super(element);
            this.colour = colour;
            this.canceled = canceled;
            this.selected = selected;
        }
        
        public int getColour() {
            return this.colour;
        }
        
        public boolean colourCanceled() {
            return this.canceled;
        }
        
        public boolean colourPicked() {
            return this.selected;
        }
    }
}
