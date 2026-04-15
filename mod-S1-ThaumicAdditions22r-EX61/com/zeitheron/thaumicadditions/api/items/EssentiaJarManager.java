// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.items;

import java.util.function.Predicate;
import com.google.common.base.Predicates;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import thaumcraft.api.blocks.BlocksTC;
import java.util.HashMap;
import com.zeitheron.hammercore.utils.base.Cast;
import thaumcraft.common.blocks.essentia.BlockJarItem;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.thaumicadditions.blocks.BlockAbstractEssentiaJar;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.item.Item;
import java.util.Map;

public class EssentiaJarManager
{
    private static final Map<Item, Function<ItemStack, IJar>> JARS;
    
    public static void registerJar(final Item item, final IJar jar) {
        EssentiaJarManager.JARS.put(item, stack -> jar);
    }
    
    public static void registerJar(final Item item, final Function<ItemStack, IJar> jar) {
        EssentiaJarManager.JARS.put(item, jar);
    }
    
    public static IJar fromStack(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final Function<ItemStack, IJar> jarsup = EssentiaJarManager.JARS.get(stack.func_77973_b());
        return (jarsup == null) ? null : jarsup.apply(stack);
    }
    
    static {
        JARS = new HashMap<Item, Function<ItemStack, IJar>>();
        final Function<ItemStack, IJar> vanillaJar;
        registerJar(Item.func_150898_a(BlocksTC.jarNormal), vanillaJar = (Function<ItemStack, IJar>)(stack -> {
            final BlockJarItem item = (BlockJarItem)Cast.cast((Object)stack.func_77973_b(), (Class)BlockJarItem.class);
            return new IJar() {
                final /* synthetic */ BlockJarItem val$item;
                
                @Override
                public AspectList getEssentia(final ItemStack stack) {
                    return item.getAspects(stack);
                }
                
                @Override
                public int drain(final ItemStack stack, final Aspect aspect, int amount) {
                    final AspectList list = this.getEssentia(stack);
                    final int d;
                    if ((d = list.getAmount(aspect)) > 0) {
                        amount = Math.min(d, amount);
                        list.remove(aspect, amount);
                        item.setAspects(stack, list);
                        return amount;
                    }
                    return 0;
                }
                
                @Override
                public int fill(final ItemStack stack, final Aspect aspect, int amount) {
                    final AspectList list = this.getEssentia(stack);
                    final int d;
                    if ((d = list.getAmount(aspect)) < 250) {
                        amount = Math.min(250 - d, amount);
                        list.add(aspect, amount);
                        item.setAspects(stack, list);
                        return amount;
                    }
                    return 0;
                }
                
                @Override
                public int capacity(final ItemStack jarStack) {
                    return 250;
                }
            };
        }));
        registerJar(Item.func_150898_a(BlocksTC.jarVoid), vanillaJar);
        ForgeRegistries.ITEMS.getValuesCollection().stream().filter((Predicate)Predicates.instanceOf((Class)BlockAbstractEssentiaJar.BlockAbstractJarItem.class)).forEach(ji -> {
            final BlockAbstractEssentiaJar.BlockAbstractJarItem item2 = (BlockAbstractEssentiaJar.BlockAbstractJarItem)ji;
            final int capacity = item2.field_150939_a.capacity;
            registerJar(ji, stack -> new IJar() {
                final /* synthetic */ BlockAbstractEssentiaJar.BlockAbstractJarItem val$item;
                final /* synthetic */ int val$capacity;
                
                @Override
                public AspectList getEssentia(final ItemStack stack) {
                    return item.getAspects(stack);
                }
                
                @Override
                public int drain(final ItemStack stack, final Aspect aspect, int amount) {
                    final AspectList list = this.getEssentia(stack);
                    final int d;
                    if ((d = list.getAmount(aspect)) > 0) {
                        amount = Math.min(d, amount);
                        list.remove(aspect, amount);
                        item.setAspects(stack, list);
                        return amount;
                    }
                    return 0;
                }
                
                @Override
                public int fill(final ItemStack stack, final Aspect aspect, int amount) {
                    final AspectList list = this.getEssentia(stack);
                    final int d;
                    if ((d = list.getAmount(aspect)) < capacity) {
                        amount = Math.min(capacity - d, amount);
                        list.add(aspect, amount);
                        item.setAspects(stack, list);
                        return amount;
                    }
                    return 0;
                }
                
                @Override
                public int capacity(final ItemStack jarStack) {
                    return capacity;
                }
            });
        });
    }
    
    public interface IJar
    {
        AspectList getEssentia(final ItemStack p0);
        
        int drain(final ItemStack p0, final Aspect p1, final int p2);
        
        int fill(final ItemStack p0, final Aspect p1, final int p2);
        
        int capacity(final ItemStack p0);
    }
}
