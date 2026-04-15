// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import forestry.api.gui.IGuiElement;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class BookContent<D>
{
    public String type;
    @Nullable
    public D data;
    
    public BookContent() {
        this.data = null;
    }
    
    @Nullable
    public abstract Class<? extends D> getDataClass();
    
    public void onDeserialization() {
    }
    
    public abstract boolean addElements(final IElementGroup p0, final IGuiElementFactory p1, @Nullable final BookContent p2, @Nullable final IGuiElement p3, final int p4);
}
