// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.client.style.Style;
import org.lwjgl.util.Color;
import com.creativemd.creativecore.common.gui.container.GuiParent;

public class GuiColorPicker extends GuiParent
{
    public Color color;
    
    public GuiColorPicker(final String name, final int x, final int y, final Color color, final boolean hasAlpha, final int alphaMin) {
        super(name, x, y, 140, hasAlpha ? 40 : 30);
        this.marginWidth = 0;
        this.color = color;
        this.setStyle(Style.emptyStyle);
        this.addControl(new GuiButtonHold("r-", "<", 0, 0, 1, 5) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                GuiColorPicker.this.onColorChanged();
                final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("r");
                slider.setValue(slider.value - 1.0);
            }
        });
        this.addControl(new GuiButtonHold("r+", ">", 98, 0, 1, 5) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                GuiColorPicker.this.onColorChanged();
                final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("r");
                slider.setValue(slider.value + 1.0);
            }
        });
        this.addControl(new GuiButtonHold("g-", "<", 0, 10, 1, 5) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                GuiColorPicker.this.onColorChanged();
                final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("g");
                slider.setValue(slider.value - 1.0);
            }
        });
        this.addControl(new GuiButtonHold("g+", ">", 98, 10, 1, 5) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                GuiColorPicker.this.onColorChanged();
                final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("g");
                slider.setValue(slider.value + 1.0);
            }
        });
        this.addControl(new GuiButtonHold("b-", "<", 0, 20, 1, 5) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                GuiColorPicker.this.onColorChanged();
                final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("b");
                slider.setValue(slider.value - 1.0);
            }
        });
        this.addControl(new GuiButtonHold("b+", ">", 98, 20, 1, 5) {
            @Override
            public void onClicked(final int x, final int y, final int button) {
                GuiColorPicker.this.onColorChanged();
                final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("b");
                slider.setValue(slider.value + 1.0);
            }
        });
        if (hasAlpha) {
            this.addControl(new GuiButtonHold("a-", "<", 0, 30, 1, 5) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    GuiColorPicker.this.onColorChanged();
                    final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("a");
                    slider.setValue(slider.value - 1.0);
                }
            });
            this.addControl(new GuiButtonHold("a+", ">", 98, 30, 1, 5) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    GuiColorPicker.this.onColorChanged();
                    final GuiColoredSteppedSlider slider = (GuiColoredSteppedSlider)GuiColorPicker.this.get("a");
                    slider.setValue(slider.value + 1.0);
                }
            });
        }
        else {
            color.setAlpha(255);
        }
        this.addControl(new GuiColoredSteppedSlider("r", 8, 0, 84, 5, this, ColorUtils.ColorPart.RED).setStyle(GuiColorPicker.defaultStyle));
        this.addControl(new GuiColoredSteppedSlider("g", 8, 10, 84, 5, this, ColorUtils.ColorPart.GREEN).setStyle(GuiColorPicker.defaultStyle));
        this.addControl(new GuiColoredSteppedSlider("b", 8, 20, 84, 5, this, ColorUtils.ColorPart.BLUE).setStyle(GuiColorPicker.defaultStyle));
        if (hasAlpha) {
            final GuiColoredSteppedSlider alpha = new GuiColoredSteppedSlider("a", 8, 30, 84, 5, this, ColorUtils.ColorPart.ALPHA);
            alpha.minValue = alphaMin;
            this.addControl(alpha.setStyle(GuiColorPicker.defaultStyle));
        }
        this.addControl(new GuiColorPlate("plate", 107, 2, 20, 20, color).setStyle(GuiColorPicker.defaultStyle));
    }
    
    public void onColorChanged() {
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
}
