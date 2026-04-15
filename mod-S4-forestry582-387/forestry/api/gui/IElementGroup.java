// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.gui.style.ITextStyle;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IElementGroup extends IGuiElement
{
     <E extends IGuiElement> E add(final E p0);
    
     <E extends IGuiElement> E remove(final E p0);
    
    default IElementGroup add(final IGuiElement... elements) {
        for (final IGuiElement element : elements) {
            this.add(element);
        }
        return this;
    }
    
    default IElementGroup remove(final IGuiElement... elements) {
        for (final IGuiElement element : elements) {
            this.remove(element);
        }
        return this;
    }
    
    default IElementGroup add(final Collection<IGuiElement> elements) {
        elements.forEach(this::add);
        return this;
    }
    
    default IElementGroup remove(final Collection<IGuiElement> elements) {
        elements.forEach(this::remove);
        return this;
    }
    
    void clear();
    
    @Nullable
    IGuiElement getLastElement();
    
    List<IGuiElement> getElements();
    
    IItemElement item(final int p0, final int p1, final ItemStack p2);
    
    default IItemElement item(final ItemStack itemStack) {
        return this.item(0, 0, itemStack);
    }
    
    ILabelElement label(final String p0);
    
    ILabelElement label(final String p0, final ITextStyle p1);
    
    ILabelElement label(final String p0, final GuiElementAlignment p1);
    
    ILabelElement label(final String p0, final GuiElementAlignment p1, final ITextStyle p2);
    
    ILabelElement label(final String p0, final int p1, final int p2, final GuiElementAlignment p3, final ITextStyle p4);
    
    ILabelElement label(final String p0, final int p1, final int p2, final int p3, final int p4, final GuiElementAlignment p5, final ITextStyle p6);
    
    ITextElement splitText(final String p0, final int p1);
    
    ITextElement splitText(final String p0, final int p1, final ITextStyle p2);
    
    ITextElement splitText(final String p0, final int p1, final GuiElementAlignment p2, final ITextStyle p3);
    
    ITextElement splitText(final String p0, final int p1, final int p2, final int p3, final GuiElementAlignment p4, final ITextStyle p5);
    
    default IElementLayout vertical(final int width) {
        return this.vertical(0, 0, width);
    }
    
    IElementLayout vertical(final int p0, final int p1, final int p2);
    
    IElementLayout horizontal(final int p0, final int p1, final int p2);
    
    default IElementLayout horizontal(final int height) {
        return this.horizontal(0, 0, height);
    }
    
    IElementGroup pane(final int p0, final int p1, final int p2, final int p3);
    
    default IElementGroup pane(final int width, final int height) {
        return this.pane(0, 0, width, height);
    }
    
    IElementLayoutHelper layoutHelper(final IElementLayoutHelper.LayoutFactory p0, final int p1, final int p2);
}
