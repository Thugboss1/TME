// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.modules;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.AlleleSpeciesRegisterEvent;
import binnie.extrabees.init.RecipeRegister;
import binnie.extrabees.utils.AlvearyMutationHandler;
import binnie.extrabees.worldgen.ExtraBeesWorldGenerator;
import binnie.extrabees.genetics.ExtraBeeDefinition;
import binnie.extrabees.genetics.ExtraBeesFlowers;
import binnie.extrabees.genetics.effect.ExtraBeesEffect;
import binnie.extrabees.items.types.EnumHoneyComb;
import net.minecraftforge.common.MinecraftForge;
import binnie.extrabees.init.ItemRegister;
import binnie.extrabees.init.BlockRegister;
import binnie.extrabees.utils.MaterialBeehive;
import binnie.extrabees.items.ItemMiscProduct;
import binnie.extrabees.items.ItemHoneyCrystal;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extrabees.core", containerID = "extrabees", name = "Core", unlocalizedDescription = "extrabees.module.core", coreModule = true)
public class ModuleCore extends BlankModule
{
    @Nullable
    public static Material materialBeehive;
    @Nullable
    public static Block hive;
    @Nullable
    public static Block ectoplasm;
    @Nullable
    public static Item comb;
    @Nullable
    public static Item propolis;
    @Nullable
    public static Item honeyDrop;
    @Nullable
    public static ItemHoneyCrystal honeyCrystal;
    @Nullable
    public static ItemMiscProduct itemMisc;
    @Nullable
    public static Item dictionaryBees;
    
    public ModuleCore() {
        super("forestry", "apiculture");
    }
    
    public void setupAPI() {
    }
    
    public void disabledSetupAPI() {
    }
    
    public void registerItemsAndBlocks() {
        ModuleCore.materialBeehive = new MaterialBeehive();
        BlockRegister.preInitBlocks();
        ItemRegister.preInitItems();
    }
    
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void doInit() {
        EnumHoneyComb.addSubtypes();
        ExtraBeesEffect.doInit();
        ExtraBeesFlowers.doInit();
        ExtraBeeDefinition.doInit();
        BlockRegister.doInitBlocks();
        final ExtraBeesWorldGenerator extraBeesWorldGenerator = new ExtraBeesWorldGenerator();
        extraBeesWorldGenerator.doInit();
        AlvearyMutationHandler.registerMutationItems();
    }
    
    public void registerRecipes() {
        RecipeRegister.doInitRecipes();
    }
    
    @SubscribeEvent
    public static void onRegisterSpecies(final AlleleSpeciesRegisterEvent<IAlleleBeeSpecies> event) {
        if (event.getRoot() != BeeManager.beeRoot) {
            return;
        }
        ExtraBeeDefinition.doPreInit();
    }
    
    @SubscribeEvent
    public void onMissingItem(final RegistryEvent.MissingMappings<Item> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Item> entry : event.getAllMappings()) {
            if (entry.key.toString().equals("genetics:dictionary")) {
                final ResourceLocation newTotem = new ResourceLocation("extrabees:dictionary");
                final Item value = (Item)event.getRegistry().getValue(newTotem);
                if (value == null) {
                    continue;
                }
                entry.remap((IForgeRegistryEntry)value);
            }
        }
    }
}
