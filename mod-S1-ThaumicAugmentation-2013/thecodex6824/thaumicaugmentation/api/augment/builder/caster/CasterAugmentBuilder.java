// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder.caster;

import java.util.Arrays;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import java.util.Set;
import thecodex6824.thaumicaugmentation.api.internal.TAInternals;
import net.minecraft.item.ItemStack;
import java.util.function.Consumer;
import net.minecraft.util.ResourceLocation;
import java.util.LinkedHashMap;

public final class CasterAugmentBuilder
{
    private static final LinkedHashMap<ResourceLocation, ProviderEntry<IBuilderCasterStrengthProvider>> STRENGTH;
    private static final LinkedHashMap<ResourceLocation, ProviderEntry<IBuilderCasterEffectProvider>> EFFECT;
    public static final IBuilderCasterStrengthProvider NULL_STRENGTH;
    public static final IBuilderCasterEffectProvider NULL_EFFECT;
    
    private CasterAugmentBuilder() {
    }
    
    public static void registerStrengthProvider(final ResourceLocation id, final IBuilderCasterStrengthProvider impl) {
        registerStrengthProvider(id, impl, stack -> {});
    }
    
    public static void registerStrengthProvider(final ResourceLocation id, final IBuilderCasterStrengthProvider impl, final Consumer<ItemStack> create) {
        CasterAugmentBuilder.STRENGTH.put(id, new ProviderEntry<IBuilderCasterStrengthProvider>(impl, create));
    }
    
    public static void registerEffectProvider(final ResourceLocation id, final IBuilderCasterEffectProvider impl) {
        registerEffectProvider(id, impl, stack -> {});
    }
    
    public static void registerEffectProvider(final ResourceLocation id, final IBuilderCasterEffectProvider impl, final Consumer<ItemStack> create) {
        CasterAugmentBuilder.EFFECT.put(id, new ProviderEntry<IBuilderCasterEffectProvider>(impl, create));
    }
    
    public static boolean doesStrengthProviderExist(final ResourceLocation id) {
        return CasterAugmentBuilder.STRENGTH.containsKey(id);
    }
    
    public static boolean doesEffectProviderExist(final ResourceLocation id) {
        return CasterAugmentBuilder.EFFECT.containsKey(id);
    }
    
    public static ItemStack createStackForStrengthProvider(final ResourceLocation id) {
        final ItemStack stack = TAInternals.createCasterStrengthProviderStack(id);
        final ProviderEntry<IBuilderCasterStrengthProvider> s = CasterAugmentBuilder.STRENGTH.get(id);
        if (s != null) {
            s.stack.accept(stack);
        }
        return stack;
    }
    
    public static ResourceLocation getStrengthProviderID(final ItemStack stack) {
        return new ResourceLocation(getStrengthProviderIDString(stack));
    }
    
    public static String getStrengthProviderIDString(final ItemStack stack) {
        return TAInternals.getCasterStrengthProviderID(stack);
    }
    
    public static ItemStack createStackForEffectProvider(final ResourceLocation id) {
        final ItemStack stack = TAInternals.createCasterEffectProviderStack(id);
        final ProviderEntry<IBuilderCasterEffectProvider> e = CasterAugmentBuilder.EFFECT.get(id);
        if (e != null) {
            e.stack.accept(stack);
        }
        return stack;
    }
    
    public static ResourceLocation getEffectProviderID(final ItemStack stack) {
        return new ResourceLocation(getEffectProviderIDString(stack));
    }
    
    public static String getEffectProviderIDString(final ItemStack stack) {
        return TAInternals.getCasterEffectProviderID(stack);
    }
    
    public static IBuilderCasterStrengthProvider getStrengthProvider(final ResourceLocation id) {
        final ProviderEntry<IBuilderCasterStrengthProvider> s = CasterAugmentBuilder.STRENGTH.get(id);
        if (s != null) {
            return s.provider;
        }
        return CasterAugmentBuilder.NULL_STRENGTH;
    }
    
    public static IBuilderCasterEffectProvider getEffectProvider(final ResourceLocation id) {
        final ProviderEntry<IBuilderCasterEffectProvider> e = CasterAugmentBuilder.EFFECT.get(id);
        if (e != null) {
            return e.provider;
        }
        return CasterAugmentBuilder.NULL_EFFECT;
    }
    
    public static Set<ResourceLocation> getAllStrengthProviders() {
        return CasterAugmentBuilder.STRENGTH.keySet();
    }
    
    public static Set<ResourceLocation> getAllEffectProviders() {
        return CasterAugmentBuilder.EFFECT.keySet();
    }
    
    static {
        STRENGTH = new LinkedHashMap<ResourceLocation, ProviderEntry<IBuilderCasterStrengthProvider>>();
        EFFECT = new LinkedHashMap<ResourceLocation, ProviderEntry<IBuilderCasterEffectProvider>>();
        NULL_STRENGTH = new IBuilderCasterStrengthProvider() {
            @Override
            public double calculateStrength(final ICustomCasterAugment augment, final FocusWrapper focus, final Entity user) {
                ThaumicAugmentation.getLogger().warn("A null strength provider was invoked! This is probably a bug.\n{}", (Object)Arrays.toString(Thread.currentThread().getStackTrace()));
                return 1.0;
            }
            
            @Override
            public int calculateTintColor(final ICustomCasterAugment augment) {
                ThaumicAugmentation.getLogger().warn("A null strength provider was invoked! This is probably a bug.\n{}", (Object)Arrays.toString(Thread.currentThread().getStackTrace()));
                return -1;
            }
        };
        NULL_EFFECT = new IBuilderCasterEffectProvider() {
            @Override
            public void apply(final ICustomCasterAugment augment, final Entity caster, final ItemStack casterStack, final FocusWrapper focus, final double strength) {
                ThaumicAugmentation.getLogger().warn("A null effect provider was invoked! This is probably a bug.\n{}", (Object)Arrays.toString(Thread.currentThread().getStackTrace()));
            }
        };
    }
    
    private static class ProviderEntry<T>
    {
        public T provider;
        public Consumer<ItemStack> stack;
        
        public ProviderEntry(final T p, final Consumer<ItemStack> s) {
            this.provider = p;
            this.stack = s;
        }
    }
}
