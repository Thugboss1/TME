// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import binnie.core.api.genetics.IGene;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesRoot;

public interface IGeneItem
{
    @Nullable
    ISpeciesRoot getSpeciesRoot();
    
    @SideOnly(Side.CLIENT)
    void getInfo(final List<String> p0);
    
    int getColor(final int p0);
    
    void writeToItem(final ItemStack p0);
    
    void addGene(final IGene p0);
}
