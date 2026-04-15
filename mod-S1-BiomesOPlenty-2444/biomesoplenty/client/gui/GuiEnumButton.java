// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiEnumButton<T extends Enum> extends GuiButton
{
    private T value;
    private String localizationStr;
    private final GuiBOPPageList.GuiResponder guiResponder;
    
    public GuiEnumButton(final GuiBOPPageList.GuiResponder responder, final int fieldId, final int x, final int y, final String localizationStr, final T initialValue) {
        super(fieldId, x, y, 150, 20, "");
        this.localizationStr = localizationStr;
        this.value = initialValue;
        this.field_146126_j = this.buildDisplayString();
        this.guiResponder = responder;
    }
    
    private String buildDisplayString() {
        return I18n.func_135052_a(this.localizationStr, new Object[] { this.value.toString() });
    }
    
    public void setValue(final T value) {
        this.value = value;
        this.field_146126_j = this.buildDisplayString();
        this.guiResponder.handleEnumSelection(this.field_146127_k, value.ordinal());
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (super.func_146116_c(mc, mouseX, mouseY)) {
            final Object[] values = (Object[])this.value.getClass().getEnumConstants();
            final int len = values.length;
            this.value = (T)values[(this.value.ordinal() + 1) % len];
            this.field_146126_j = this.buildDisplayString();
            this.guiResponder.handleEnumSelection(this.field_146127_k, this.value.ordinal());
            return true;
        }
        return false;
    }
}
