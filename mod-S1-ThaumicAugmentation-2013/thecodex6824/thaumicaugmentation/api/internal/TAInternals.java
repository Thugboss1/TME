// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.internal;

import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class TAInternals
{
    private static IInternalMethodProvider provider;
    
    private TAInternals() {
    }
    
    public static void setInternalMethodProvider(final IInternalMethodProvider provider) {
        TAInternals.provider = provider;
    }
    
    public static void addConfigListener(final Runnable listener) {
        TAInternals.provider.addConfigListener(listener);
    }
    
    public static boolean removeConfigListener(final Runnable listener) {
        return TAInternals.provider.removeConfigListener(listener);
    }
    
    public static ItemStack createCasterStrengthProviderStack(final ResourceLocation id) {
        return TAInternals.provider.createCasterStrengthProviderStack(id);
    }
    
    public static String getCasterStrengthProviderID(final ItemStack stack) {
        return TAInternals.provider.getCasterStrengthProviderID(stack);
    }
    
    public static ItemStack createCasterEffectProviderStack(final ResourceLocation id) {
        return TAInternals.provider.createCasterEffectProviderStack(id);
    }
    
    public static String getCasterEffectProviderID(final ItemStack stack) {
        return TAInternals.provider.getCasterEffectProviderID(stack);
    }
    
    public static void syncImpetusTransaction(final Collection<IImpetusNode> path) {
        TAInternals.provider.syncImpetusTransaction(path);
    }
    
    public static void fullySyncImpetusNode(final IImpetusNode node) {
        TAInternals.provider.fullySyncImpetusNode(node);
    }
    
    public static void updateImpetusNode(final IImpetusNode node, final DimensionalBlockPos connection, final boolean output, final boolean remove) {
        TAInternals.provider.updateImpetusNode(node, connection, output, remove);
    }
}
