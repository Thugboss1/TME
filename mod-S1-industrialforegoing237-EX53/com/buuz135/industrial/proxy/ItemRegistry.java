// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy;

import com.buuz135.industrial.item.addon.movility.TransferAddon;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import com.buuz135.industrial.item.addon.FortuneAddonItem;
import com.buuz135.industrial.item.addon.movility.FluidTransferAddon;
import com.buuz135.industrial.item.addon.movility.ItemStackTransferAddon;
import com.buuz135.industrial.item.addon.LeafShearingAddonItem;
import com.buuz135.industrial.item.addon.EnergyFieldAddon;
import com.buuz135.industrial.item.addon.RangeAddonItem;
import com.buuz135.industrial.item.addon.AdultFilterAddonItem;
import com.buuz135.industrial.item.infinity.ItemInfinityDrill;
import com.buuz135.industrial.item.ItemArtificalDye;
import com.buuz135.industrial.item.ItemConveyorUpgrade;
import com.buuz135.industrial.item.ItemStraw;
import com.buuz135.industrial.item.BookManualItem;
import com.buuz135.industrial.item.LaserLensItem;
import com.buuz135.industrial.item.FertilizerItem;
import com.buuz135.industrial.item.IFCustomItem;
import com.buuz135.industrial.item.MobImprisonmentToolItem;
import com.buuz135.industrial.item.MeatFeederItem;

public class ItemRegistry
{
    public static MeatFeederItem meatFeederItem;
    public static MobImprisonmentToolItem mobImprisonmentToolItem;
    public static IFCustomItem tinyDryRubber;
    public static IFCustomItem dryRubber;
    public static IFCustomItem plastic;
    public static FertilizerItem fertilizer;
    public static LaserLensItem laserLensItem;
    public static LaserLensItem laserLensItem_inverted;
    public static IFCustomItem pinkSlime;
    public static BookManualItem bookManualItem;
    public static IFCustomItem pinkSlimeIngot;
    public static ItemStraw strawItem;
    public static ItemConveyorUpgrade conveyorUpgradeItem;
    public static ItemArtificalDye artificalDye;
    public static ItemInfinityDrill itemInfinityDrill;
    public static AdultFilterAddonItem adultFilterAddomItem;
    public static RangeAddonItem rangeAddonItem;
    public static EnergyFieldAddon energyFieldAddon;
    public static LeafShearingAddonItem leafShearingAddonItem;
    public static ItemStackTransferAddon itemStackTransferAddonPush;
    public static ItemStackTransferAddon itemStackTransferAddonPull;
    public static FluidTransferAddon fluidTransferAddonPush;
    public static FluidTransferAddon fluidTransferAddonPull;
    public static FortuneAddonItem fortuneAddonItem;
    
    public static void registerItems(final IForgeRegistry<Item> itemRegistry) {
        ItemRegistry.tinyDryRubber.register(itemRegistry);
        ItemRegistry.dryRubber.register(itemRegistry);
        ItemRegistry.plastic.register(itemRegistry);
        ItemRegistry.fertilizer.register(itemRegistry);
        ItemRegistry.meatFeederItem.register(itemRegistry);
        ItemRegistry.mobImprisonmentToolItem.register(itemRegistry);
        ItemRegistry.laserLensItem.register(itemRegistry);
        ItemRegistry.laserLensItem_inverted.register(itemRegistry);
        ItemRegistry.strawItem.register(itemRegistry);
        ItemRegistry.conveyorUpgradeItem.register(itemRegistry);
        ItemRegistry.pinkSlime.register(itemRegistry);
        ItemRegistry.bookManualItem.register(itemRegistry);
        ItemRegistry.pinkSlimeIngot.register(itemRegistry);
        ItemRegistry.itemInfinityDrill.register(itemRegistry);
        ItemRegistry.adultFilterAddomItem.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.rangeAddonItem.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.energyFieldAddon.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.leafShearingAddonItem.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.itemStackTransferAddonPull.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.itemStackTransferAddonPush.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.fluidTransferAddonPull.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.fluidTransferAddonPush.registerItem((IForgeRegistry)itemRegistry);
        ItemRegistry.fortuneAddonItem.registerItem((IForgeRegistry)itemRegistry);
        OreDictionary.registerOre("itemRubber", (Item)ItemRegistry.plastic);
        OreDictionary.registerOre("slimeball", (Item)ItemRegistry.pinkSlime);
        OreDictionary.registerOre("slimeballPink", (Item)ItemRegistry.pinkSlime);
        OreDictionary.registerOre("dyeBrown", (Item)ItemRegistry.fertilizer);
        OreDictionary.registerOre("fertilizer", (Item)ItemRegistry.fertilizer);
        if (BlockRegistry.dyeMixerBlock.isEnabled()) {
            (ItemRegistry.artificalDye = new ItemArtificalDye()).register(itemRegistry);
            OreDictionary.registerOre("dye", new ItemStack((Item)ItemRegistry.artificalDye, 1, 32767));
            final String[] dyes = { "White", "Orange", "Magenta", "LightBlue", "Yellow", "Lime", "Pink", "Gray", "LightGray", "Cyan", "Purple", "Blue", "Brown", "Green", "Red", "Black" };
            for (int i = 0; i < 16; ++i) {
                OreDictionary.registerOre("dye" + dyes[i], new ItemStack((Item)ItemRegistry.artificalDye, 1, i));
            }
        }
        GameRegistry.addSmelting((Item)ItemRegistry.dryRubber, new ItemStack((Item)ItemRegistry.plastic), 0.0f);
    }
    
    public static void createRecipes() {
        ItemRegistry.meatFeederItem.createRecipe();
        ItemRegistry.mobImprisonmentToolItem.createRecipe();
        ItemRegistry.laserLensItem.createRecipe();
        ItemRegistry.laserLensItem_inverted.createRecipe();
        ItemRegistry.adultFilterAddomItem.createRecipe();
        ItemRegistry.rangeAddonItem.createRecipe();
        ItemRegistry.energyFieldAddon.createRecipe();
        ItemRegistry.bookManualItem.createRecipe();
        ItemRegistry.leafShearingAddonItem.createRecipe();
        ItemRegistry.fluidTransferAddonPull.createRecipe();
        ItemRegistry.fluidTransferAddonPush.createRecipe();
        ItemRegistry.itemStackTransferAddonPull.createRecipe();
        ItemRegistry.itemStackTransferAddonPush.createRecipe();
        ItemRegistry.fortuneAddonItem.createRecipe();
        ItemRegistry.itemInfinityDrill.createRecipe();
        RecipeUtils.addShapelessRecipe(new ItemStack((Item)ItemRegistry.dryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber), new ItemStack((Item)ItemRegistry.tinyDryRubber));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 0), "ipi", "idi", "ici", 'i', "ingotIron", 'p', ItemRegistry.plastic, 'd', Blocks.field_150367_z, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 1), "ipi", "idi", "ici", 'i', "ingotIron", 'p', ItemRegistry.plastic, 'd', Blocks.field_150438_bZ, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 2), "ipi", "idi", "ici", 'i', "ingotIron", 'p', Blocks.field_150456_au, 'd', Items.field_151132_bS, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 3), "ipi", "idi", "ici", 'i', "ingotIron", 'p', Blocks.field_180399_cE, 'd', Blocks.field_150331_J, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 4), "ipi", "idi", "ici", 'i', "ingotIron", 'p', Blocks.field_150411_aY, 'd', Blocks.field_150409_cd, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 5), "ipi", "idi", "ici", 'i', "ingotIron", 'p', Items.field_185161_cS, 'd', Blocks.field_150331_J, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
        RecipeUtils.addShapedRecipe(new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, 6), "ici", "idi", "ici", 'i', "ingotIron", 'd', Blocks.field_150438_bZ, 'c', new ItemStack((Block)BlockRegistry.blockConveyor, 1, 32767));
    }
    
    public static void poke() {
    }
    
    static {
        ItemRegistry.meatFeederItem = new MeatFeederItem();
        ItemRegistry.mobImprisonmentToolItem = new MobImprisonmentToolItem();
        ItemRegistry.tinyDryRubber = new IFCustomItem("tinydryrubber");
        ItemRegistry.dryRubber = new IFCustomItem("dryrubber");
        ItemRegistry.plastic = new IFCustomItem("plastic");
        ItemRegistry.fertilizer = new FertilizerItem();
        ItemRegistry.laserLensItem = new LaserLensItem(false);
        ItemRegistry.laserLensItem_inverted = new LaserLensItem(true);
        ItemRegistry.pinkSlime = new IFCustomItem("pink_slime");
        ItemRegistry.bookManualItem = new BookManualItem();
        ItemRegistry.pinkSlimeIngot = new IFCustomItem("pink_slime_ingot");
        ItemRegistry.strawItem = new ItemStraw();
        ItemRegistry.conveyorUpgradeItem = new ItemConveyorUpgrade();
        ItemRegistry.itemInfinityDrill = new ItemInfinityDrill();
        ItemRegistry.adultFilterAddomItem = new AdultFilterAddonItem();
        ItemRegistry.rangeAddonItem = new RangeAddonItem();
        ItemRegistry.energyFieldAddon = new EnergyFieldAddon();
        ItemRegistry.leafShearingAddonItem = new LeafShearingAddonItem();
        ItemRegistry.itemStackTransferAddonPush = new ItemStackTransferAddon(TransferAddon.ActionMode.PUSH);
        ItemRegistry.itemStackTransferAddonPull = new ItemStackTransferAddon(TransferAddon.ActionMode.PULL);
        ItemRegistry.fluidTransferAddonPush = new FluidTransferAddon(TransferAddon.ActionMode.PUSH);
        ItemRegistry.fluidTransferAddonPull = new FluidTransferAddon(TransferAddon.ActionMode.PULL);
        ItemRegistry.fortuneAddonItem = new FortuneAddonItem();
    }
}
