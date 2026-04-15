// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.catalysts;

import thaumcraft.api.aspects.Aspect;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.common.config.ModConfig;
import thaumcraft.api.items.ItemsTC;
import com.verdantartifice.thaumicwonders.common.misc.OreHelper;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemAlchemistStone extends ItemTW implements ICatalystStone
{
    public ItemAlchemistStone() {
        super("alchemist_stone");
        this.func_77656_e(63);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public boolean isBookEnchantable(final ItemStack stack, final ItemStack book) {
        return false;
    }
    
    @Override
    public ItemStack getRefiningResult(final ItemStack input) {
        if (OreHelper.isOreNamed(input, "oreIron")) {
            return new ItemStack(ItemsTC.clusters, 1, 0);
        }
        if (OreHelper.isOreNamed(input, "oreGold")) {
            return new ItemStack(ItemsTC.clusters, 1, 1);
        }
        if (ModConfig.foundCopperOre && OreHelper.isOreNamed(input, "oreCopper")) {
            return new ItemStack(ItemsTC.clusters, 1, 2);
        }
        if (ModConfig.foundTinOre && OreHelper.isOreNamed(input, "oreTin")) {
            return new ItemStack(ItemsTC.clusters, 1, 3);
        }
        if (ModConfig.foundSilverOre && OreHelper.isOreNamed(input, "oreSilver")) {
            return new ItemStack(ItemsTC.clusters, 1, 4);
        }
        if (ModConfig.foundLeadOre && OreHelper.isOreNamed(input, "oreLead")) {
            return new ItemStack(ItemsTC.clusters, 1, 5);
        }
        if (OreHelper.isOreNamed(input, "oreCinnabar")) {
            return new ItemStack(ItemsTC.clusters, 1, 6);
        }
        if (input != null && !input.func_190926_b()) {
            ThaumicWonders.LOGGER.info("ALCHEMIST_STONE: Rejecting item {} with ore names {}", (Object)input.toString(), (Object)String.join(", ", (CharSequence[])OreHelper.getOreNames(input).toArray(new String[0])));
        }
        return null;
    }
    
    @Override
    public int getFluxChance() {
        return 50;
    }
    
    @Override
    public int getSparkleColor() {
        return Aspect.ORDER.getColor();
    }
    
    public int func_77619_b() {
        return 10;
    }
}
