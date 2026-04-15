// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tinkering;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface IToolStationDisplay
{
    @Deprecated
    String getLocalizedToolName();
    
    default String getLocalizedName() {
        return this.getLocalizedToolName();
    }
    
    List<String> getInformation(final ItemStack p0);
}
