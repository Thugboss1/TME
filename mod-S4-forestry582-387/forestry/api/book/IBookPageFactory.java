// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.book;

import forestry.api.gui.IGuiElement;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IBookPageFactory
{
    Collection<IGuiElement> load(final IBookEntry p0, final int p1, final int p2, final int p3);
}
