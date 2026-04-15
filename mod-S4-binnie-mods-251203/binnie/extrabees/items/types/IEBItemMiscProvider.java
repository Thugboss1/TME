// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items.types;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;

public interface IEBItemMiscProvider extends IEBEnumItem
{
    @SideOnly(Side.CLIENT)
    void addInformation(final List<String> p0);
    
    String getModelPath();
}
