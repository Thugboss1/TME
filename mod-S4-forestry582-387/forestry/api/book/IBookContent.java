// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IBookContent
{
    default void onDeserialization() {
    }
    
    boolean addElements(final IElementGroup p0, final IGuiElementFactory p1, @Nullable final BookContent p2, @Nullable final IGuiElement p3, final int p4);
}
