// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.ilexiconn.llibrary.client.ClientProxy;
import org.lwjgl.opengl.GL11;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.server.property.IStringProperty;
import net.ilexiconn.llibrary.server.property.IFloatRangeProperty;

@SideOnly(Side.CLIENT)
public class SliderElement<T extends IElementGUI, P extends IFloatRangeProperty & IStringProperty> extends Element<T>
{
    private final P value;
    private float step;
    private boolean hasSlider;
    private float sliderWidth;
    private boolean editable;
    private boolean dragging;
    private PropertyInputElement<T> inputElement;
    
    public SliderElement(final T gui, final float posX, final float posY, final P value, final float step) {
        this(gui, posX, posY, 0.0f, value, step);
    }
    
    public SliderElement(final T gui, final float posX, final float posY, final float sliderWidth, final P value, final float step) {
        super(gui, posX, posY, (int)(38.0f + sliderWidth), 12);
        this.editable = true;
        this.value = value;
        this.step = step;
        this.hasSlider = (sliderWidth > 0.0f);
        this.sliderWidth = sliderWidth;
    }
    
    @Override
    public void init() {
        this.inputElement = (PropertyInputElement)new PropertyInputElement<T>((T)this.gui, -1.0f, 0.0f, 28, this.value).withParent(this);
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        final float posX = this.getPosX();
        final float posY = this.getPosY();
        final int width = this.getWidth();
        final int height = this.getHeight();
        this.drawRectangle(posX, posY, width, height, this.editable ? LLibrary.CONFIG.getSecondaryColor() : LLibrary.CONFIG.getSecondarySubcolor());
        final boolean selected = this.isSelected(mouseX, mouseY);
        final boolean upperSelected = this.editable && selected && mouseX >= posX + width - this.sliderWidth - 11.0f && mouseY < posY + 6.0f && mouseX < posX + width - this.sliderWidth;
        final boolean lowerSelected = this.editable && selected && mouseX >= posX + width - this.sliderWidth - 11.0f && mouseY > posY + 6.0f && mouseX < posX + width - this.sliderWidth;
        this.drawRectangle(posX + width - 11.0f - this.sliderWidth, posY, 11.0, 6.0, this.editable ? (upperSelected ? LLibrary.CONFIG.getDarkAccentColor() : LLibrary.CONFIG.getAccentColor()) : LLibrary.CONFIG.getTertiaryColor());
        this.drawRectangle(posX + width - 11.0f - this.sliderWidth, posY + 6.0f, 11.0, 6.0, this.editable ? (lowerSelected ? LLibrary.CONFIG.getDarkAccentColor() : LLibrary.CONFIG.getAccentColor()) : LLibrary.CONFIG.getTertiaryColor());
        final int textColor = LLibrary.CONFIG.getTextColor();
        this.drawRectangle(posX + width - 8.0f - this.sliderWidth, posY + 4.0f, 5.0, 1.0, textColor);
        this.drawRectangle(posX + width - 7.0f - this.sliderWidth, posY + 3.0f, 3.0, 1.0, textColor);
        this.drawRectangle(posX + width - 6.0f - this.sliderWidth, posY + 2.0f, 1.0, 1.0, textColor);
        this.drawRectangle(posX + width - 8.0f - this.sliderWidth, posY + 7.0f, 5.0, 1.0, textColor);
        this.drawRectangle(posX + width - 7.0f - this.sliderWidth, posY + 8.0f, 3.0, 1.0, textColor);
        this.drawRectangle(posX + width - 6.0f - this.sliderWidth, posY + 9.0f, 1.0, 1.0, textColor);
        GL11.glEnable(3089);
        final float scaleFactor = (float)new ScaledResolution(ClientProxy.MINECRAFT).func_78325_e();
        GL11.glScissor((int)(posX * scaleFactor), (int)((this.gui.getHeight() - (posY + height)) * scaleFactor), (int)((width - 11) * scaleFactor), (int)(height * scaleFactor));
        GL11.glDisable(3089);
        if (this.hasSlider) {
            final float offsetX = (this.sliderWidth - 4.0f) * (this.getValue() - this.value.getMinFloatValue()) / this.value.getFloatValueRange();
            final boolean indicatorSelected = this.editable && selected && mouseX >= this.getPosX() + 38.0f + offsetX && mouseX <= this.getPosX() + 38.0f + offsetX + 4.0f;
            this.drawRectangle(this.getPosX() + 38.0f + offsetX, this.getPosY(), 4.0, this.getHeight(), this.editable ? (indicatorSelected ? LLibrary.CONFIG.getDarkAccentColor() : LLibrary.CONFIG.getAccentColor()) : LLibrary.CONFIG.getTertiaryColor());
        }
    }
    
    private boolean trySetValue(final float value) {
        if (this.value.trySetFloat(value)) {
            this.inputElement.readValue();
            return true;
        }
        return false;
    }
    
    public void setEditable(final boolean editable) {
        this.editable = editable;
        this.inputElement.setEditable(editable);
    }
    
    @Deprecated
    public SliderElement<T, P> withValue(final float value) {
        this.trySetValue(value);
        return this;
    }
    
    @Override
    public boolean mouseScrolled(final float mouseX, final float mouseY, final int amount) {
        if (this.editable && (this.isSelected(mouseX, mouseY) || this.inputElement.isSelected(mouseX, mouseY))) {
            float delta = amount / 120.0f * this.step;
            if (GuiScreen.func_146272_n()) {
                delta *= 10.0f;
            }
            return this.trySetValue(MathHelper.func_76131_a(this.value.getFloat() + delta, this.value.getMinFloatValue(), this.value.getMaxFloatValue()));
        }
        return false;
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (!this.editable) {
            return super.mouseClicked(mouseX, mouseY, button);
        }
        final float offsetX = (this.sliderWidth - 4.0f) * (this.getValue() - this.value.getMinFloatValue()) / this.value.getFloatValueRange();
        final boolean selected = this.isSelected(mouseX, mouseY);
        final boolean indicatorSelected = selected && mouseX >= this.getPosX() + 38.0f + offsetX && mouseX <= this.getPosX() + 38.0f + offsetX + 4.0f;
        final boolean upperSelected = selected && mouseX >= this.getPosX() + this.getWidth() - this.sliderWidth - 11.0f && mouseY < this.getPosY() + 6.0f && mouseX < this.getPosX() + this.getWidth() - this.sliderWidth;
        final boolean lowerSelected = selected && mouseX >= this.getPosX() + this.getWidth() - this.sliderWidth - 11.0f && mouseY > this.getPosY() + 6.0f && mouseX < this.getPosX() + this.getWidth() - this.sliderWidth;
        if (!indicatorSelected) {
            if (upperSelected || lowerSelected) {
                float delta = 0.0f;
                if (upperSelected) {
                    delta += this.step;
                }
                if (lowerSelected) {
                    delta -= this.step;
                }
                if (GuiScreen.func_146272_n()) {
                    delta *= 10.0f;
                }
                if (this.trySetValue(this.value.getFloat() + delta)) {
                    this.gui.playClickSound();
                    return true;
                }
            }
            return false;
        }
        this.dragging = true;
        this.gui.playClickSound();
        return true;
    }
    
    private float getValue() {
        return this.value.getFloat();
    }
    
    @Override
    public boolean mouseDragged(final float mouseX, final float mouseY, final int button, final long timeSinceClick) {
        if (this.dragging) {
            float newValue = (mouseX - (this.getPosX() + 38.0f)) / (this.getWidth() - 38.0f - 4.0f) * this.value.getFloatValueRange() + this.value.getMinFloatValue();
            if (newValue > this.value.getMaxFloatValue()) {
                newValue = this.value.getMaxFloatValue();
            }
            if (newValue < this.value.getMinFloatValue()) {
                newValue = this.value.getMinFloatValue();
            }
            this.trySetValue(newValue);
        }
        return this.dragging;
    }
    
    @Override
    public boolean mouseReleased(final float mouseX, final float mouseY, final int button) {
        if (this.dragging) {
            this.gui.playClickSound();
        }
        return this.dragging = false;
    }
    
    public InputElementBase getValueInput() {
        return this.inputElement;
    }
}
