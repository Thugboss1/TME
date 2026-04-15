// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import javax.annotation.Nullable;
import net.minecraft.inventory.Slot;

public interface IContainerAnalyzerProvider extends IGuiSelectable
{
    @Nullable
    Slot getAnalyzerSlot();
}
