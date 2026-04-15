// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.lib;

import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.init.Items;
import net.foxmcloud.draconicadditions.DAFeatures;
import com.brandon3055.draconicevolution.lib.RecipeManager;

public class DARecipes
{
    public static void addRecipes() {
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, DAFeatures.inertPotatoHelm, new Object[] { "BAB", "B B", 'A', Items.field_151170_bI, 'B', Items.field_151174_bG });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, DAFeatures.inertPotatoChest, new Object[] { "B B", "BAB", "BAB", 'A', Items.field_151170_bI, 'B', Items.field_151174_bG });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, DAFeatures.inertPotatoLegs, new Object[] { "ABA", "B B", "B B", 'A', Items.field_151170_bI, 'B', Items.field_151174_bG });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, DAFeatures.inertPotatoBoots, new Object[] { "A A", "A A", 'A', Items.field_151174_bG });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, new ItemStack((Item)DEFeatures.chaosShard, 9, 1), new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 0) });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, new ItemStack((Item)DEFeatures.chaosShard, 9, 2), new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1) });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, new ItemStack((Item)DEFeatures.chaosShard, 9, 3), new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 2) });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Block)DAFeatures.chaosStabilizerCore), new ItemStack((Block)DEFeatures.reactorCore), 1250000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), DEFeatures.infusedObsidian, DEFeatures.infusedObsidian });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Block)DAFeatures.chaosStabilizerCore), new ItemStack((Block)DEFeatures.reactorCore), 2000000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), DEFeatures.infusedObsidian, DEFeatures.infusedObsidian });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticEnergyCore), new ItemStack(DEFeatures.draconicEnergyCore), 1000000000, 2, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), "blockRedstone", "blockRedstone", "blockRedstone", "blockRedstone" });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticEnergyCore), new ItemStack((Item)DEFeatures.chaosShard, 1, 0), 2000000000, 2, new Object[] { DEFeatures.draconicEnergyCore, DEFeatures.draconicEnergyCore, DEFeatures.draconicEnergyCore, DEFeatures.draconicEnergyCore, "blockDraconium", "blockDraconium", "blockDraconium", "blockDraconium" });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticStaffOfPower), new ItemStack((Item)DEFeatures.draconicStaffOfPower), 16000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), DEFeatures.chaoticCore, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticStaffOfPower), new ItemStack((Item)DEFeatures.draconicStaffOfPower), 64000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), DEFeatures.chaoticCore, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticBow), new ItemStack((Item)DEFeatures.draconicBow), 16000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), DEFeatures.chaoticCore, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticBow), new ItemStack((Item)DEFeatures.draconicBow), 64000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 1), new ItemStack((Item)DEFeatures.chaosShard, 1, 1), DEFeatures.chaoticCore, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.ALL, new ItemStack((Item)DAFeatures.chaosContainer), new ItemStack(Items.field_151133_ar), 250000, 2, new Object[] { DEFeatures.infusedObsidian, DEFeatures.infusedObsidian, DEFeatures.wyvernEnergyCore, DEFeatures.dislocator });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, DAFeatures.pwcBasic, new Object[] { "BA ", "CAA", "DAA", 'A', Items.field_151042_j, 'B', new ItemStack(Items.field_151100_aR, 1, 0), 'C', Items.field_151137_ax, 'D', DEFeatures.draconicCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, DAFeatures.pwcBasic, new Object[] { " C ", "BAB", " D ", 'A', Blocks.field_150339_S, 'B', new ItemStack(Items.field_151100_aR, 1, 0), 'C', Items.field_151137_ax, 'D', DEFeatures.draconicCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, DAFeatures.pwcWyvern, new Object[] { DAFeatures.pwcBasic, DEFeatures.wyvernCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, DAFeatures.pwcDraconic, new Object[] { DAFeatures.pwcWyvern, DEFeatures.awakenedCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, DAFeatures.pwcChaotic, new Object[] { DAFeatures.pwcDraconic, DEFeatures.chaoticCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, DAFeatures.pwdBasic, new Object[] { "BA ", "CAA", "DAA", 'A', Items.field_151043_k, 'B', new ItemStack(Items.field_151100_aR, 1, 0), 'C', Items.field_151137_ax, 'D', DEFeatures.draconicCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, DAFeatures.pwdBasic, new Object[] { " C ", "BAB", " D ", 'A', Blocks.field_150340_R, 'B', new ItemStack(Items.field_151100_aR, 1, 0), 'C', Items.field_151137_ax, 'D', DEFeatures.draconicCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, DAFeatures.pwdWyvern, new Object[] { DAFeatures.pwdBasic, DEFeatures.wyvernCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, DAFeatures.pwdDraconic, new Object[] { DAFeatures.pwdWyvern, DEFeatures.awakenedCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, DAFeatures.pwdChaotic, new Object[] { DAFeatures.pwdDraconic, DEFeatures.chaoticCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, (Item)DAFeatures.infusedPotatoHelm, new Object[] { "ABA", "ACA", "ADA", 'A', "ingotDraconium", 'B', DEFeatures.draconicCore, 'C', DAFeatures.inertPotatoHelm, 'D', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, (Item)DAFeatures.infusedPotatoHelm, new Object[] { "ABA", "CDC", "AEA", 'A', "blockDraconium", 'B', DEFeatures.draconicCore, 'C', Blocks.field_150484_ah, 'D', DAFeatures.inertPotatoHelm, 'E', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, (Item)DAFeatures.infusedPotatoChest, new Object[] { "ABA", "ACA", "ADA", 'A', "ingotDraconium", 'B', DEFeatures.draconicCore, 'C', DAFeatures.inertPotatoChest, 'D', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, (Item)DAFeatures.infusedPotatoChest, new Object[] { "ABA", "CDC", "AEA", 'A', "blockDraconium", 'B', DEFeatures.draconicCore, 'C', Blocks.field_150484_ah, 'D', DAFeatures.inertPotatoChest, 'E', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, (Item)DAFeatures.infusedPotatoLegs, new Object[] { "ABA", "ACA", "ADA", 'A', "ingotDraconium", 'B', DEFeatures.draconicCore, 'C', DAFeatures.inertPotatoLegs, 'D', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, (Item)DAFeatures.infusedPotatoLegs, new Object[] { "ABA", "CDC", "AEA", 'A', "blockDraconium", 'B', DEFeatures.draconicCore, 'C', Blocks.field_150484_ah, 'D', DAFeatures.inertPotatoLegs, 'E', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, (Item)DAFeatures.infusedPotatoBoots, new Object[] { "ABA", "ACA", "ADA", 'A', "ingotDraconium", 'B', DEFeatures.draconicCore, 'C', DAFeatures.inertPotatoBoots, 'D', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, (Item)DAFeatures.infusedPotatoBoots, new Object[] { "ABA", "CDC", "AEA", 'A', "blockDraconium", 'B', DEFeatures.draconicCore, 'C', Blocks.field_150484_ah, 'D', DAFeatures.inertPotatoBoots, 'E', DEFeatures.wyvernEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticHelm), new ItemStack((Item)DEFeatures.draconicHelm), 3200000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticHelm), new ItemStack((Item)DEFeatures.draconicHelm), 64000000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticChest), new ItemStack((Item)DEFeatures.draconicChest), 3200000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticChest), new ItemStack((Item)DEFeatures.draconicChest), 64000000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticLegs), new ItemStack((Item)DEFeatures.draconicLegs), 3200000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticLegs), new ItemStack((Item)DEFeatures.draconicLegs), 64000000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Item)DAFeatures.chaoticBoots), new ItemStack((Item)DEFeatures.draconicBoots), 3200000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.chaoticBoots), new ItemStack((Item)DEFeatures.draconicBoots), 64000000, 3, new Object[] { DEFeatures.infusedObsidian, DEFeatures.chaoticCore, DEFeatures.infusedObsidian, DAFeatures.chaoticEnergyCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, (Block)DAFeatures.armorGenerator, new Object[] { DEFeatures.generator, Items.field_151030_Z });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, (Block)DAFeatures.itemDrainer, new Object[] { " B ", "CAC", 'A', DEFeatures.generator, 'B', Items.field_151035_b, 'C', DEFeatures.awakenedCore });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.NORMAL, new ItemStack((Block)DAFeatures.chaoticArmorGenerator), new ItemStack((Block)DAFeatures.armorGenerator), 50000, 3, new Object[] { DAFeatures.chaosContainer });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Block)DAFeatures.chaoticArmorGenerator), new ItemStack((Block)DAFeatures.armorGenerator), 500000, 3, new Object[] { DAFeatures.chaosContainer, DEFeatures.infusedObsidian });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.ALL, new ItemStack((Block)DAFeatures.chaosLiquefier), new ItemStack((Block)DEFeatures.generator), 2500000, 3, new Object[] { DAFeatures.chaosHeart, DAFeatures.chaosContainer });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, (Block)DAFeatures.capacitorSupplier, new Object[] { " B ", "BAB", "BBB", 'A', Blocks.field_185764_cQ, 'B', Items.field_151042_j });
        if (RecipeManager.isEnabled((Object)DAFeatures.hermal)) {
            RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.hermal), new Object[] { "ABA", "BCB", "ABA", 'A', Blocks.field_150451_bX, 'B', new ItemStack((Item)DEFeatures.chaosShard, 1, 2), 'C', Items.field_151170_bI });
            RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.hermalHelm), new ItemStack((Item)DEFeatures.draconicHelm), 128000000, 2, new Object[] { DAFeatures.hermal, DAFeatures.chaoticEnergyCore });
            RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.hermalChest), new ItemStack((Item)DEFeatures.draconicChest), 128000000, 2, new Object[] { DAFeatures.hermal, DAFeatures.chaoticEnergyCore });
            RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.hermalLegs), new ItemStack((Item)DEFeatures.draconicLegs), 128000000, 2, new Object[] { DAFeatures.hermal, DAFeatures.chaoticEnergyCore });
            RecipeManager.addFusionTool(RecipeManager.RecipeDifficulty.HARD, new ItemStack((Item)DAFeatures.hermalBoots), new ItemStack((Item)DEFeatures.draconicBoots), 128000000, 2, new Object[] { DAFeatures.hermal, DAFeatures.chaoticEnergyCore });
        }
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, (Item)DAFeatures.basicShieldNecklace, new Object[] { "AAA", "ACA", " B ", 'A', Items.field_151043_k, 'B', DEFeatures.draconicCore, 'C', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, (Item)DAFeatures.basicShieldNecklace, new Object[] { " A ", "ACA", " B ", 'A', Blocks.field_150340_R, 'B', DEFeatures.draconicCore, 'C', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, (Item)DAFeatures.wyvernShieldNecklace, new Object[] { DAFeatures.basicShieldNecklace, DEFeatures.wyvernCore });
        RecipeManager.addShapeless(RecipeManager.RecipeDifficulty.ALL, (Item)DAFeatures.draconicShieldNecklace, new Object[] { DAFeatures.wyvernShieldNecklace, DEFeatures.awakenedCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, (Item)DAFeatures.overloadBelt, new Object[] { "AAA", "ACA", " B ", 'A', "ingotDraconium", 'B', DEFeatures.awakenedCore, 'C', Items.field_151116_aA });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.ALL, (Item)DAFeatures.vampiricShirt, new Object[] { "A A", "BCB", "ACA", 'A', "ingotDraconiumAwakened", 'B', DEFeatures.awakenedCore, 'C', Blocks.field_150325_L });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.NORMAL, (Item)DAFeatures.inertiaCancelRing, new Object[] { "ABA", "B B", "ABA", 'A', Items.field_151043_k, 'B', DEFeatures.wyvernEnergyCore });
        RecipeManager.addShaped(RecipeManager.RecipeDifficulty.HARD, (Item)DAFeatures.inertiaCancelRing, new Object[] { "ABA", "B B", "ABA", 'A', Items.field_151043_k, 'B', DEFeatures.wyvernCore });
        RecipeManager.addFusion(RecipeManager.RecipeDifficulty.ALL, new ItemStack((Block)DAFeatures.chaosCrystalStable), new ItemStack((Item)DEFeatures.chaosShard, 1, 0), 2000000000, 3, new Object[] { new ItemStack((Item)DEFeatures.chaosShard, 1, 0), new ItemStack((Item)DEFeatures.chaosShard, 1, 0), new ItemStack((Item)DEFeatures.chaosShard, 1, 0), new ItemStack((Item)DEFeatures.chaosShard, 1, 0) });
    }
}
