// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import thaumcraft.api.aspects.Aspect;
import java.util.ArrayList;
import java.util.HashMap;
import javax.annotation.Nullable;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.aspects.AspectList;
import java.util.List;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;

public class ShadowEnchantment
{
    private static final Map<Enchantment, ShadowEnchantment> ENCH_REGISTRY;
    private static final List<ShadowEnchantment> REGISTRY;
    public final Enchantment enchantment;
    protected final ByIntFunction<AspectList> aspects;
    protected final ResourceLocation icon;
    protected final String research;
    
    public ShadowEnchantment(final Enchantment enchantment, final ByIntFunction<AspectList> aspects, final ResourceLocation icon, final String research) {
        this.enchantment = enchantment;
        this.aspects = aspects;
        this.icon = icon;
        this.research = research;
    }
    
    public AspectList getAspects(final int lvl) {
        return this.aspects.apply(lvl);
    }
    
    public Enchantment getEnchantment() {
        return this.enchantment;
    }
    
    public ResourceLocation getIcon() {
        return this.icon;
    }
    
    public String getResearch() {
        return this.research;
    }
    
    public static ShadowEnchantment pick(final Enchantment ench) {
        return ShadowEnchantment.ENCH_REGISTRY.get(ench);
    }
    
    public boolean canBeAppliedBy(final EntityPlayer player) {
        if (this.research != null) {
            final IPlayerKnowledge k = ThaumcraftCapabilities.getKnowledge(player);
            return k != null && k.isResearchComplete(this.research);
        }
        return true;
    }
    
    public static void registerEnchantment(final ShadowEnchantment ench) {
        ShadowEnchantment.REGISTRY.add(ench);
        ShadowEnchantment.ENCH_REGISTRY.put(ench.enchantment, ench);
    }
    
    public static void registerEnchantment(final Enchantment ench, final ByIntFunction<AspectList> aspects, final ResourceLocation icon, @Nullable final String research) {
        registerEnchantment(new ShadowEnchantment(ench, aspects, icon, research));
    }
    
    public static AspectBuilder aspectBuilder() {
        return new AspectBuilder();
    }
    
    public static List<ShadowEnchantment> getRegistry() {
        return ShadowEnchantment.REGISTRY;
    }
    
    static {
        ENCH_REGISTRY = new HashMap<Enchantment, ShadowEnchantment>();
        REGISTRY = new ArrayList<ShadowEnchantment>();
    }
    
    public static class AspectBuilder implements ByIntFunction<AspectList>
    {
        private final Map<Aspect, Int2IntFunction> aspects;
        
        private AspectBuilder() {
            this.aspects = new HashMap<Aspect, Int2IntFunction>();
        }
        
        public AspectBuilder powByLvl(final Aspect aspect, final int baseAmount) {
            this.aspects.put(aspect, lvl -> (int)Math.round(Math.pow(baseAmount, lvl)));
            return this;
        }
        
        public AspectBuilder multiplyByLvl(final Aspect aspect, final int baseAmount) {
            this.aspects.put(aspect, lvl -> baseAmount * lvl);
            return this;
        }
        
        public AspectBuilder constant(final Aspect aspect, final int amount) {
            this.aspects.put(aspect, lvl -> amount);
            return this;
        }
        
        @Override
        public AspectList apply(final int i) {
            final AspectList list = new AspectList();
            this.aspects.forEach((a, f) -> list.add(a, f.applyAsInt(i)));
            return list;
        }
    }
    
    public interface ByIntFunction<T>
    {
        T apply(final int p0);
    }
    
    public interface Int2IntFunction
    {
        int applyAsInt(final int p0);
    }
}
