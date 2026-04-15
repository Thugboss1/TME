// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.book;

import java.util.Map;
import java.util.Iterator;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.registry.IFRegistries;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.api.book.IPage;
import java.util.List;
import net.minecraft.block.Block;
import com.buuz135.industrial.tile.block.CustomOrientedBlock;
import com.buuz135.industrial.api.book.CategoryEntry;
import com.buuz135.industrial.api.book.page.PageText;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.util.ResourceLocation;

public class IFManual
{
    public static void buildManual() {
        for (final BookCategory bookCategory : BookCategory.values()) {
            bookCategory.getEntries().clear();
        }
        BookCategory.GETTING_STARTED.getEntries().put(new ResourceLocation("industrialforegoing", "introduction"), new CategoryEntry("Introduction", new ItemStack((Item)ItemRegistry.plastic), PageText.createTranslatedPages("text.industrialforegoing.book.welcome_manual", new String[0])));
        CustomOrientedBlock.blockList.stream().filter(CustomOrientedBlock::isEnabled).forEach(customOrientedBlock -> {
            customOrientedBlock.getCategory().getEntries();
            customOrientedBlock.getRegistryName();
            new CategoryEntry(customOrientedBlock.func_149732_F(), new ItemStack((Block)customOrientedBlock), customOrientedBlock.getBookDescriptionPages());
            final CategoryEntry categoryEntry;
            final Map<ResourceLocation, CategoryEntry> map;
            final ResourceLocation resourceLocation;
            final CategoryEntry categoryEntry2 = map.put(resourceLocation, categoryEntry);
            return;
        });
        BookCategory.MOB.getEntries().put(ItemRegistry.mobImprisonmentToolItem.getRegistryName(), new CategoryEntry(ItemRegistry.mobImprisonmentToolItem.func_77653_i(new ItemStack((Item)ItemRegistry.mobImprisonmentToolItem)), new ItemStack((Item)ItemRegistry.mobImprisonmentToolItem), PageText.createTranslatedPages("text.industrialforegoing.book.mob_imprisonment_tool", new String[0])));
        addItemEntry(ItemRegistry.meatFeederItem, PageText.createTranslatedPages("text.industrialforegoing.book.meat_feeder", new String[0]));
        addItemEntry((Item)ItemRegistry.rangeAddonItem, PageText.createTranslatedPages("text.industrialforegoing.book.range_addon", new String[0]));
        addItemEntry(ItemRegistry.strawItem, PageText.createTranslatedPages("text.industrialforegoing.book.straw", new String[0]));
        addItemEntry(ItemRegistry.pinkSlime, PageText.createTranslatedPages("text.industrialforegoing.book.pink_slime", new String[0]));
        addItemEntry((Item)ItemRegistry.fortuneAddonItem, PageText.createTranslatedPages("text.industrialforegoing.book.fortune_addon", new String[0]));
        addItemEntry(ItemRegistry.itemInfinityDrill, PageText.createTranslatedPages("text.industrialforegoing.book.infinity_drill", new String[0]));
        BookCategory.ITEM.getEntries().put(new ResourceLocation("industrialforegoing", "transfer_addons"), new CategoryEntry(new TextComponentTranslation("item.industrialforegoing.itemstack_transfer_addon.name", new Object[0]).func_150261_e(), new ItemStack((Item)ItemRegistry.itemStackTransferAddonPull), PageText.createTranslatedPages("text.industrialforegoing.book.transfer_addon", new String[0])));
        BookCategory.ITEM.getEntries().put(new ResourceLocation("industrialforegoing", "upgrades"), new CategoryEntry("Upgrades", new ItemStack((Item)ItemRegistry.dryRubber), PageText.createTranslatedPages("text.industrialforegoing.book.upgrades", new String[0])));
        BookCategory.CONVEYORS.getEntries().put(new ResourceLocation("industrialforegoing", "conveyors"), new CategoryEntry(new TextComponentTranslation("tile.industrialforegoing.conveyor.name", new Object[0]).func_150254_d(), new ItemStack((Block)BlockRegistry.blockConveyor), PageText.createTranslatedPages("text.industrialforegoing.book.conveyors", new String[0])));
        int i = 0;
        for (final ConveyorUpgradeFactory conveyorUpgradeFactory : IFRegistries.CONVEYOR_UPGRADE_REGISTRY.getValuesCollection()) {
            addEntry(BookCategory.CONVEYORS, new ItemStack((Item)ItemRegistry.conveyorUpgradeItem, 1, i), "text.industrialforegoing.book.conveyor_upgrade_" + conveyorUpgradeFactory.getRegistryName().func_110623_a());
            ++i;
        }
    }
    
    public static void addItemEntry(final Item item, final List<IPage> pages) {
        BookCategory.ITEM.getEntries().put(item.getRegistryName(), new CategoryEntry(item.func_77653_i(new ItemStack(item)), new ItemStack(item), pages));
    }
    
    public static void addEntry(final BookCategory category, final ItemStack stack, final String localization) {
        final ResourceLocation resourceLocation = new ResourceLocation(stack.func_77973_b().getRegistryName().toString() + stack.func_77960_j());
        category.getEntries().put(resourceLocation, new CategoryEntry(stack.func_82833_r(), stack, PageText.createTranslatedPages(localization, new String[0])));
    }
}
