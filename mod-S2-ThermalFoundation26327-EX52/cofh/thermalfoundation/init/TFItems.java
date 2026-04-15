// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.thermalfoundation.util.TFCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import cofh.thermalfoundation.item.tome.ItemTomeExperience;
import cofh.thermalfoundation.item.tome.ItemTomeLexicon;
import cofh.thermalfoundation.item.diagram.ItemDiagramRedprint;
import cofh.thermalfoundation.item.ItemGeode;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalfoundation.item.ItemDye;
import cofh.thermalfoundation.item.ItemFertilizer;
import cofh.thermalfoundation.item.ItemBait;
import cofh.thermalfoundation.item.ItemCoin;
import cofh.thermalfoundation.item.tome.ItemTome;
import cofh.thermalfoundation.item.diagram.ItemDiagram;
import cofh.thermalfoundation.item.ItemSecurity;
import cofh.thermalfoundation.item.ItemUpgrade;
import cofh.thermalfoundation.item.ItemMeter;
import cofh.thermalfoundation.item.ItemWrench;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TFItems
{
    public static final TFItems INSTANCE;
    private static ArrayList<IInitializer> initList;
    public static ItemWrench itemWrench;
    public static ItemMeter itemMeter;
    public static ItemUpgrade itemUpgrade;
    public static ItemSecurity itemSecurity;
    public static ItemDiagram itemDiagramRedprint;
    public static ItemTome itemTomeLexicon;
    public static ItemTome itemTomeExperience;
    public static ItemCoin itemCoin;
    public static ItemBait itemBait;
    public static ItemFertilizer itemFertilizer;
    public static ItemDye itemDye;
    public static ItemMaterial itemMaterial;
    public static ItemGeode itemGeode;
    
    private TFItems() {
    }
    
    public static void preInit() {
        TFItems.itemWrench = new ItemWrench();
        TFItems.itemMeter = new ItemMeter();
        TFItems.itemUpgrade = new ItemUpgrade();
        TFItems.itemSecurity = new ItemSecurity();
        TFItems.itemDiagramRedprint = new ItemDiagramRedprint();
        TFItems.itemTomeLexicon = new ItemTomeLexicon();
        TFItems.itemTomeExperience = new ItemTomeExperience();
        TFItems.itemCoin = new ItemCoin();
        TFItems.itemFertilizer = new ItemFertilizer();
        TFItems.itemBait = new ItemBait();
        TFItems.itemDye = new ItemDye();
        TFItems.itemMaterial = new ItemMaterial();
        TFItems.itemGeode = new ItemGeode();
        TFItems.initList.add((IInitializer)TFItems.itemWrench);
        TFItems.initList.add((IInitializer)TFItems.itemMeter);
        TFItems.initList.add((IInitializer)TFItems.itemUpgrade);
        TFItems.initList.add((IInitializer)TFItems.itemSecurity);
        TFItems.initList.add((IInitializer)TFItems.itemDiagramRedprint);
        TFItems.initList.add((IInitializer)TFItems.itemTomeLexicon);
        TFItems.initList.add((IInitializer)TFItems.itemTomeExperience);
        TFItems.initList.add((IInitializer)TFItems.itemCoin);
        TFItems.initList.add((IInitializer)TFItems.itemFertilizer);
        TFItems.initList.add((IInitializer)TFItems.itemBait);
        TFItems.initList.add((IInitializer)TFItems.itemDye);
        TFItems.initList.add((IInitializer)TFItems.itemMaterial);
        TFItems.initList.add((IInitializer)TFItems.itemGeode);
        for (final IInitializer init : TFItems.initList) {
            init.preInit();
        }
        TFProps.itemList.addAll((Collection<? extends ItemStack>)TFItems.itemMaterial.getAllItems());
        TFProps.utilList.add(ItemWrench.wrenchBasic);
        TFProps.utilList.add(ItemDiagramRedprint.diagramRedprint);
        TFProps.utilList.add(ItemTomeLexicon.tomeLexicon);
        MinecraftForge.EVENT_BUS.register((Object)TFItems.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final IInitializer init : TFItems.initList) {
            init.initialize();
        }
        TFCrafting.loadRecipes();
    }
    
    @SubscribeEvent
    public void missingMapping(final RegistryEvent.MissingMappings<Item> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Item> entry : event.getAllMappings()) {
            final String string = entry.key.toString();
            switch (string) {
                case "thermalexpansion:upgrade": {
                    entry.remap(ForgeRegistries.ITEMS.getValue(new ResourceLocation("thermalfoundation:upgrade")));
                    continue;
                }
                case "thermalfoundation:diagram": {
                    entry.remap(ForgeRegistries.ITEMS.getValue(new ResourceLocation("thermalfoundation:diagram_redprint")));
                    continue;
                }
                case "thermalfoundation:tome": {
                    entry.remap(ForgeRegistries.ITEMS.getValue(new ResourceLocation("thermalfoundation:tome_lexicon")));
                    continue;
                }
            }
        }
    }
    
    static {
        INSTANCE = new TFItems();
        TFItems.initList = new ArrayList<IInitializer>();
    }
}
