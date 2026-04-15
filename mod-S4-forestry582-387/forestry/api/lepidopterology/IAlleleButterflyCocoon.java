// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.genetics.IAlleleProperty;

public interface IAlleleButterflyCocoon extends IAlleleProperty<IAlleleButterflyCocoon>
{
    ModelResourceLocation getCocoonItemModel(final int p0);
    
    String getCocoonName();
    
    Map<ItemStack, Float> getCocoonLoot();
    
    void clearLoot();
    
    void addLoot(final ItemStack p0, final float p1);
}
