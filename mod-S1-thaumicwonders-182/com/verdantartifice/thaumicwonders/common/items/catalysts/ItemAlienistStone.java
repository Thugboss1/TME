// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.catalysts;

import net.minecraft.item.EnumRarity;
import thaumcraft.api.aspects.Aspect;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.config.ModConfig;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import com.verdantartifice.thaumicwonders.common.misc.OreHelper;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemAlienistStone extends ItemTW implements ICatalystStone
{
    public ItemAlienistStone() {
        super("alienist_stone");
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
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 0);
        }
        if (OreHelper.isOreNamed(input, "oreGold")) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 1);
        }
        if (ModConfig.foundCopperOre && OreHelper.isOreNamed(input, "oreCopper")) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 2);
        }
        if (ModConfig.foundTinOre && OreHelper.isOreNamed(input, "oreTin")) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 3);
        }
        if (ModConfig.foundSilverOre && OreHelper.isOreNamed(input, "oreSilver")) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 4);
        }
        if (ModConfig.foundLeadOre && OreHelper.isOreNamed(input, "oreLead")) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 5);
        }
        if (OreHelper.isOreNamed(input, "oreCinnabar")) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 6);
        }
        if (input.func_77973_b() == ItemsTC.voidSeed) {
            return new ItemStack(ItemsTW.ELDRITCH_CLUSTER, 1, 8);
        }
        if (input != null && !input.func_190926_b()) {
            ThaumicWonders.LOGGER.info("ALIENIST_STONE: Rejecting item {} with ore names {}", (Object)input.toString(), (Object)String.join(", ", (CharSequence[])OreHelper.getOreNames(input).toArray(new String[0])));
        }
        return null;
    }
    
    @Override
    public int getFluxChance() {
        return 10;
    }
    
    @Override
    public int getSparkleColor() {
        return Aspect.FLUX.getColor();
    }
    
    public int func_77619_b() {
        return 10;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
}
