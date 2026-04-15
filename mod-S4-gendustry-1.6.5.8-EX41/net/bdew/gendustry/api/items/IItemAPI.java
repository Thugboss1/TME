// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.items;

import forestry.api.genetics.IGenome;
import java.util.List;
import net.minecraft.item.ItemStack;

public interface IItemAPI
{
    boolean isFullTemplate(final ItemStack p0);
    
    boolean isEmptyTemplate(final ItemStack p0);
    
    boolean isCompleteTemplate(final ItemStack p0);
    
    boolean isFullSample(final ItemStack p0);
    
    boolean isEmptySample(final ItemStack p0);
    
    IGeneSample getSampleInfo(final ItemStack p0);
    
    List<IGeneSample> getTemplateSamples(final ItemStack p0);
    
    IGenome getTemplateGenome(final ItemStack p0);
}
