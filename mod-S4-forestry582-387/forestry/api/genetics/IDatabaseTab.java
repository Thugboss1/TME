// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IDatabaseElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IDatabaseTab<I extends IIndividual>
{
    void createElements(final IDatabaseElement p0, final I p1, final ItemStack p2);
    
    ItemStack getIconStack();
    
    @Nullable
    default String getTooltip(final I individual) {
        return null;
    }
    
    default DatabaseMode getMode() {
        return DatabaseMode.ACTIVE;
    }
}
