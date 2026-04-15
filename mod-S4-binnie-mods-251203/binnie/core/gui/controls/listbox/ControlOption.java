// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.controls.listbox;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.core.IControlValue;
import binnie.core.gui.controls.core.Control;

public class ControlOption<T> extends Control implements IControlValue<T>
{
    private T value;
    
    public ControlOption(final ControlList<T> controlList, final T option, final int height) {
        super(controlList, 0, height, controlList.getSize().xPos(), 20);
        this.value = option;
        this.addAttribute(Attribute.MOUSE_OVER);
        this.addSelfEventHandler((Class<? super Event>)EventMouse.Down.class, event -> controlList.setValue(this.getValue()));
    }
    
    @Override
    public void onUpdateClient() {
        int colour = 10526880;
        if (this.isCurrentSelection()) {
            colour = 16777215;
        }
        this.setColor(colour);
    }
    
    @Override
    public T getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final T value) {
        this.value = value;
    }
    
    public boolean isCurrentSelection() {
        return this.getValue().equals(((IControlValue)this.getParent()).getValue());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        if (this.isCurrentSelection()) {
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, this.getArea());
        }
    }
}
