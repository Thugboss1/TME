// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IDatabasePlugin<I extends IIndividual>
{
    List<String> getHints();
    
    IDatabaseTab[] getTabs();
    
    Map<String, ItemStack> getIndividualStacks();
}
