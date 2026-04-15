// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.gui;

import com.google.gson.JsonElement;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.config.holder.ConfigKey;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.GuiParent;

@SideOnly(Side.CLIENT)
public class GuiConfigControl extends GuiParent
{
    public final ConfigKey.ConfigKeyField field;
    public final Side side;
    private GuiButton resetButton;
    
    public GuiConfigControl(final ConfigKey.ConfigKeyField field, final int x, final int y, final int width, final int height, final Side side) {
        super(field.name, x, y, width, height);
        this.field = field;
        final int n = 0;
        this.marginWidth = n;
        this.borderWidth = n;
        this.side = side;
    }
    
    public void setResetButton(final GuiButton resetButton) {
        this.resetButton = resetButton;
        this.updateButton();
    }
    
    public void updateButton() {
        this.resetButton.enabled = !this.field.isDefault(this.field.converation.save(this, this.field.getType(), this.field), this.side);
    }
    
    @Override
    public boolean hasBorder() {
        return false;
    }
    
    @Override
    public boolean hasBackground() {
        return false;
    }
    
    @Override
    public boolean hasMouseOverEffect() {
        return false;
    }
    
    public void init(final JsonElement initalValue) {
        this.field.converation.createControls(this, this.field, this.field.getType(), 100);
        this.field.converation.loadValue((initalValue != null) ? this.field.converation.readElement(this.field.getDefault(), false, false, initalValue, this.side, this.field) : this.field.get(), this, this.field);
    }
    
    public void reset() {
        this.field.converation.loadValue(this.field.getDefault(), this, this.field);
        this.updateButton();
    }
    
    public void changed() {
        this.updateButton();
    }
    
    public JsonElement save() {
        final Object value = this.field.converation.save(this, this.field.getType(), this.field);
        if (!this.field.get().equals(value)) {
            return this.field.converation.writeElement(value, this.field.getDefault(), true, false, this.side, this.field);
        }
        return null;
    }
}
