// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.init;

import thaumcraft.api.internal.CommonInternals;
import thaumcraft.common.lib.crafting.ThaumcraftCraftingManager;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import com.verdantartifice.thaumicwonders.common.fluids.FluidQuicksilver;

public class InitAspects
{
    public static void initAspects() {
        registerItemAspects();
        registerEntityAspects();
    }
    
    private static void registerItemAspects() {
        appendAspects(FluidUtil.getFilledBucket(new FluidStack((Fluid)FluidQuicksilver.INSTANCE, 1000)), new AspectList().add(Aspect.DEATH, 15).add(Aspect.ALCHEMY, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 0), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 1), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10).add(Aspect.DESIRE, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 2), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10).add(Aspect.EXCHANGE, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 3), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10).add(Aspect.CRYSTAL, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 4), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10).add(Aspect.DESIRE, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 5), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10).add(Aspect.ORDER, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 6), new AspectList().add(Aspect.METAL, 20).add(Aspect.EARTH, 5).add(Aspect.FLUX, 10).add(Aspect.ALCHEMY, 10).add(Aspect.DEATH, 10));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 7), new AspectList().add(Aspect.FLUX, 10).add(Aspect.CRYSTAL, 15));
        appendAspects(new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 8), new AspectList().add(Aspect.METAL, 10).add(Aspect.FLUX, 20));
    }
    
    private static void registerEntityAspects() {
        ThaumcraftApi.registerEntityTag("thaumicwonders.corruption_avatar", new AspectList().add(Aspect.ELDRITCH, 40).add(Aspect.MAN, 40).add(Aspect.FLUX, 40), new ThaumcraftApi.EntityTagsNBT[0]);
    }
    
    private static void appendAspects(final ItemStack stack, AspectList toAdd) {
        toAdd = toAdd.copy();
        final AspectList existing = ThaumcraftCraftingManager.getObjectTags(stack);
        if (existing != null) {
            toAdd = toAdd.add(existing);
        }
        CommonInternals.objectTags.put(CommonInternals.generateUniqueItemstackId(stack), toAdd);
    }
}
