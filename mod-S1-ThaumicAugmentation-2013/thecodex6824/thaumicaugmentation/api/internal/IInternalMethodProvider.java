// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.internal;

import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public interface IInternalMethodProvider
{
    void addConfigListener(final Runnable p0);
    
    boolean removeConfigListener(final Runnable p0);
    
    ItemStack createCasterStrengthProviderStack(final ResourceLocation p0);
    
    String getCasterStrengthProviderID(final ItemStack p0);
    
    ItemStack createCasterEffectProviderStack(final ResourceLocation p0);
    
    String getCasterEffectProviderID(final ItemStack p0);
    
    void syncImpetusTransaction(final Collection<IImpetusNode> p0);
    
    void fullySyncImpetusNode(final IImpetusNode p0);
    
    void updateImpetusNode(final IImpetusNode p0, final DimensionalBlockPos p1, final boolean p2, final boolean p3);
}
