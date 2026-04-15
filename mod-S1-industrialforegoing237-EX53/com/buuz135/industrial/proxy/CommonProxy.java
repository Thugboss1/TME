// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.EntityLivingBase;
import java.util.ArrayList;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import com.buuz135.industrial.entity.EntityPinkSlime;
import com.buuz135.industrial.utils.compat.baubles.MeatFeederBauble;
import com.buuz135.industrial.utils.apihandlers.CraftTweakerHelper;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import net.minecraftforge.common.config.Configuration;
import com.buuz135.industrial.proxy.network.SpecialParticleMessage;
import com.buuz135.industrial.proxy.network.ConveyorSplittingSyncEntityMessage;
import net.minecraftforge.fml.relauncher.Side;
import com.buuz135.industrial.proxy.network.ConveyorButtonInteractMessage;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.buuz135.industrial.gui.GuiHandler;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.buuz135.industrial.proxy.event.SkullHandler;
import com.buuz135.industrial.proxy.event.PlantInteractorHarvestDropsHandler;
import com.buuz135.industrial.proxy.event.FakePlayerRideEntityHandler;
import com.buuz135.industrial.utils.apihandlers.PlantRecollectableRegistryHandler;
import com.buuz135.industrial.proxy.event.WorldTickHandler;
import com.buuz135.industrial.proxy.event.MobDeathHandler;
import com.buuz135.industrial.proxy.event.MeatFeederTickHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.common.crafting.CraftingHelper;
import com.buuz135.industrial.utils.apihandlers.json.ConfigurationConditionFactory;
import com.buuz135.industrial.registry.IFRegistries;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemDye;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Bootstrap;
import net.minecraft.block.BlockDispenser;
import com.buuz135.industrial.config.CustomConfiguration;
import com.buuz135.industrial.api.recipe.LaserDrillEntry;
import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.utils.CraftingUtils;
import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.DamageSource;
import java.util.List;
import java.util.Random;

public class CommonProxy
{
    public static final String CONTRIBUTORS_FILE = "https://raw.githubusercontent.com/Buuz135/Industrial-Foregoing/master/contributors.json";
    public static Random random;
    public static List<String> CONTRIBUTORS;
    public static DamageSource custom;
    public static ResourceLocation PINK_SLIME_LOOT;
    public static File configFolder;
    
    private static String readUrl(final String urlString) throws Exception {
        BufferedReader reader = null;
        try {
            final URL url = new URL(urlString);
            reader = new BufferedReader(new InputStreamReader(url.openStream()));
            final StringBuffer buffer = new StringBuffer();
            final char[] chars = new char[1024];
            int read;
            while ((read = reader.read(chars)) != -1) {
                buffer.append(chars, 0, read);
            }
            return buffer.toString();
        }
        finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    public void init() {
        RecipeHandlers.loadBioReactorEntries();
        RecipeHandlers.loadSludgeRefinerEntries();
        RecipeHandlers.loadProteinReactorEntries();
        RecipeHandlers.loadFluidDictionaryEntries();
        RecipeHandlers.loadWoodToLatexEntries();
        RecipeHandlers.loadOreEntries();
    }
    
    public void postInit() {
        CraftingUtils.generateCrushedRecipes();
        BlockRegistry.createRecipes();
        ItemRegistry.createRecipes();
        RecipeUtils.generateConstants();
        RecipeHandlers.executeCraftweakerActions();
        LaserDrillEntry.loadLaserConfigs(CommonProxy.configFolder);
        ItemRegistry.itemInfinityDrill.configuration(CustomConfiguration.config);
        if (CustomConfiguration.config.hasChanged()) {
            CustomConfiguration.config.save();
        }
        BlockDispenser.field_149943_a.func_82595_a((Object)ItemRegistry.fertilizer, (Object)new Bootstrap.BehaviorDispenseOptional() {
            protected ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
                this.field_190911_b = true;
                final World world = source.func_82618_k();
                final BlockPos blockpos = source.func_180699_d().func_177972_a((EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a));
                if (ItemDye.func_179234_a(stack, world, blockpos)) {
                    if (!world.field_72995_K) {
                        world.func_175718_b(2005, blockpos, 0);
                    }
                }
                else {
                    this.field_190911_b = false;
                }
                return stack;
            }
        });
    }
    
    public void preInit(final FMLPreInitializationEvent event) {
        CommonProxy.configFolder = event.getModConfigurationDirectory();
        LaserDrillEntry.addOreFile(new ResourceLocation("industrialforegoing", "default_ores.json"));
        IFRegistries.poke();
        CraftingHelper.register(new ResourceLocation("industrialforegoing", "configuration_value"), (IConditionFactory)new ConfigurationConditionFactory());
        CommonProxy.random = new Random();
        FluidsRegistry.registerFluids();
        BlockRegistry.poke();
        ItemRegistry.poke();
        MinecraftForge.EVENT_BUS.register((Object)new BlockRegistry());
        MinecraftForge.EVENT_BUS.register((Object)new ItemRegistry());
        MinecraftForge.EVENT_BUS.register((Object)new StrawRegistry());
        MinecraftForge.EVENT_BUS.register((Object)new ConveyorRegistry());
        MinecraftForge.EVENT_BUS.register((Object)new MeatFeederTickHandler());
        MinecraftForge.EVENT_BUS.register((Object)new MobDeathHandler());
        MinecraftForge.EVENT_BUS.register((Object)new WorldTickHandler());
        MinecraftForge.EVENT_BUS.register((Object)new PlantRecollectableRegistryHandler());
        MinecraftForge.EVENT_BUS.register((Object)new FakePlayerRideEntityHandler());
        MinecraftForge.EVENT_BUS.register((Object)new PlantInteractorHarvestDropsHandler());
        MinecraftForge.EVENT_BUS.register((Object)new SkullHandler());
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)IndustrialForegoing.instance, (IGuiHandler)new GuiHandler());
        int id = 0;
        IndustrialForegoing.NETWORK.registerMessage((Class)ConveyorButtonInteractMessage.Handler.class, (Class)ConveyorButtonInteractMessage.class, ++id, Side.SERVER);
        IndustrialForegoing.NETWORK.registerMessage((Class)ConveyorSplittingSyncEntityMessage.Handler.class, (Class)ConveyorSplittingSyncEntityMessage.class, ++id, Side.CLIENT);
        IndustrialForegoing.NETWORK.registerMessage((Class)SpecialParticleMessage.Handler.class, (Class)SpecialParticleMessage.class, ++id, Side.CLIENT);
        (CustomConfiguration.config = new Configuration(event.getSuggestedConfigurationFile())).load();
        CustomConfiguration.sync();
        (CustomConfiguration.configValues = new HashMap<String, Boolean>()).put("useTEFrames", CustomConfiguration.config.getBoolean("useTEFrames", "general", true, "Adds recipes using Thermal Expansion frames"));
        CustomConfiguration.configValues.put("useEnderIOFrames", CustomConfiguration.config.getBoolean("useEnderIOFrames", "general", true, "Adds recipes using EnderIO frames"));
        CustomConfiguration.configValues.put("useOriginalFrames", CustomConfiguration.config.getBoolean("useOriginalFrames", "general", true, "Adds recipes using TeslaCoreLib frames"));
        CustomConfiguration.configValues.put("useMekanismFrames", CustomConfiguration.config.getBoolean("useMekanismFrames", "general", true, "Adds recipes using Mekanism Steel Casing"));
        CustomConfiguration.configValues.put("machines.wither_builder.HCWither", CustomConfiguration.config.getBoolean("HCWither", "machines.wither_builder", false, "If enabled, only the wither builder will be able to place wither skulls. That means that players won't be able to place wither skulls. The recipe will change, but that will need a restart."));
        if (Loader.isModLoaded("crafttweaker")) {
            CraftTweakerHelper.register();
        }
        if (Loader.isModLoaded("baubles")) {
            MinecraftForge.EVENT_BUS.register((Object)new MeatFeederBauble.Event());
        }
        EntityRegistry.registerModEntity(new ResourceLocation("industrialforegoing", "pink_slime"), (Class)EntityPinkSlime.class, "pink_slime", 135135, (Object)IndustrialForegoing.instance, 32, 1, false, 10485860, 16777215);
        CommonProxy.PINK_SLIME_LOOT = LootTableList.func_186375_a(new ResourceLocation("industrialforegoing", "entities/pink_slime"));
        try {
            new JsonParser().parse(readUrl("https://raw.githubusercontent.com/Buuz135/Industrial-Foregoing/master/contributors.json")).getAsJsonObject().get("uuid").getAsJsonArray().forEach(jsonElement -> CommonProxy.CONTRIBUTORS.add(jsonElement.getAsString()));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        CommonProxy.CONTRIBUTORS = new ArrayList<String>();
        CommonProxy.custom = new DamageSource("if_custom") {
            public ITextComponent func_151519_b(final EntityLivingBase entityLivingBaseIn) {
                return (ITextComponent)new TextComponentTranslation("text.industrialforegoing.chat.slaughter_kill", new Object[] { entityLivingBaseIn.func_145748_c_().func_150254_d(), TextFormatting.RESET });
            }
        };
    }
}
