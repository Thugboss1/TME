// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.catalysts;

import thaumcraft.api.aspects.Aspect;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraftforge.oredict.OreDictionary;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.verdantartifice.thaumicwonders.common.misc.OreHelper;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemTransmuterStone extends ItemTW implements ICatalystStone
{
    public ItemTransmuterStone() {
        super("transmuter_stone");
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
            return new ItemStack(Blocks.field_150352_o);
        }
        if (OreHelper.isOreNamed(input, "ingotIron")) {
            return new ItemStack(Items.field_151043_k);
        }
        if (OreHelper.isOreNamed(input, "blockIron")) {
            return new ItemStack(Blocks.field_150340_R);
        }
        if (OreHelper.isOreNamed(input, "nuggetIron")) {
            return new ItemStack(Items.field_151074_bl);
        }
        if (OreHelper.isOreNamed(input, "clusterIron")) {
            return new ItemStack(ItemsTC.clusters, 1, 1);
        }
        if (OreHelper.isOreNamed(input, "oreGold")) {
            return new ItemStack(Blocks.field_150366_p);
        }
        if (OreHelper.isOreNamed(input, "ingotGold")) {
            return new ItemStack(Items.field_151042_j);
        }
        if (OreHelper.isOreNamed(input, "blockGold")) {
            return new ItemStack(Blocks.field_150339_S);
        }
        if (OreHelper.isOreNamed(input, "nuggetGold")) {
            return new ItemStack(Items.field_191525_da);
        }
        if (OreHelper.isOreNamed(input, "clusterGold")) {
            return new ItemStack(ItemsTC.clusters, 1, 0);
        }
        if (OreDictionary.doesOreNameExist("oreTin") && OreHelper.isOreNamed(input, "oreCopper")) {
            return (ItemStack)OreDictionary.getOres("oreTin", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("ingotTin") && OreHelper.isOreNamed(input, "ingotCopper")) {
            return (ItemStack)OreDictionary.getOres("ingotTin", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("blockTin") && OreHelper.isOreNamed(input, "blockCopper")) {
            return (ItemStack)OreDictionary.getOres("blockTin", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("nuggetTin") && OreHelper.isOreNamed(input, "nuggetCopper")) {
            return (ItemStack)OreDictionary.getOres("nuggetTin", false).get(0);
        }
        if (OreHelper.isOreNamed(input, "clusterCopper")) {
            return new ItemStack(ItemsTC.clusters, 1, 3);
        }
        if (OreDictionary.doesOreNameExist("oreCopper") && OreHelper.isOreNamed(input, "oreTin")) {
            return (ItemStack)OreDictionary.getOres("oreCopper", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("ingotCopper") && OreHelper.isOreNamed(input, "ingotTin")) {
            return (ItemStack)OreDictionary.getOres("ingotCopper", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("blockCopper") && OreHelper.isOreNamed(input, "blockTin")) {
            return (ItemStack)OreDictionary.getOres("blockCopper", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("nuggetCopper") && OreHelper.isOreNamed(input, "nuggetTin")) {
            return (ItemStack)OreDictionary.getOres("nuggetCopper", false).get(0);
        }
        if (OreHelper.isOreNamed(input, "clusterTin")) {
            return new ItemStack(ItemsTC.clusters, 1, 2);
        }
        if (OreDictionary.doesOreNameExist("oreSilver") && OreHelper.isOreNamed(input, "oreLead")) {
            return (ItemStack)OreDictionary.getOres("oreSilver", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("ingotSilver") && OreHelper.isOreNamed(input, "ingotLead")) {
            return (ItemStack)OreDictionary.getOres("ingotSilver", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("blockSilver") && OreHelper.isOreNamed(input, "blockLead")) {
            return (ItemStack)OreDictionary.getOres("blockSilver", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("nuggetSilver") && OreHelper.isOreNamed(input, "nuggetLead")) {
            return (ItemStack)OreDictionary.getOres("nuggetSilver", false).get(0);
        }
        if (OreHelper.isOreNamed(input, "clusterLead")) {
            return new ItemStack(ItemsTC.clusters, 1, 4);
        }
        if (OreDictionary.doesOreNameExist("oreLead") && OreHelper.isOreNamed(input, "oreSilver")) {
            return (ItemStack)OreDictionary.getOres("oreLead", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("ingotLead") && OreHelper.isOreNamed(input, "ingotSilver")) {
            return (ItemStack)OreDictionary.getOres("ingotLead", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("blockLead") && OreHelper.isOreNamed(input, "blockSilver")) {
            return (ItemStack)OreDictionary.getOres("blockLead", false).get(0);
        }
        if (OreDictionary.doesOreNameExist("nuggetLead") && OreHelper.isOreNamed(input, "nuggetSilver")) {
            return (ItemStack)OreDictionary.getOres("nuggetLead", false).get(0);
        }
        if (OreHelper.isOreNamed(input, "clusterSilver")) {
            return new ItemStack(ItemsTC.clusters, 1, 5);
        }
        if (input != null && !input.func_190926_b()) {
            ThaumicWonders.LOGGER.info("TRANSMUTER_STONE: Rejecting item {} with ore names {}", (Object)input.toString(), (Object)String.join(", ", (CharSequence[])OreHelper.getOreNames(input).toArray(new String[0])));
        }
        return null;
    }
    
    @Override
    public int getFluxChance() {
        return 33;
    }
    
    @Override
    public int getSparkleColor() {
        return Aspect.EXCHANGE.getColor();
    }
    
    public int func_77619_b() {
        return 10;
    }
}
