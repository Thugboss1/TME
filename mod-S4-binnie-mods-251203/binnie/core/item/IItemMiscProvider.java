// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;

public interface IItemMiscProvider extends IItemEnum
{
    @SideOnly(Side.CLIENT)
    void addInformation(final List<String> p0);
    
    String getModelPath();
}
