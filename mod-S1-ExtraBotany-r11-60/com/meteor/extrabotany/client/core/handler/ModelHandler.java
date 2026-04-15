// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.core.handler;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.function.IntFunction;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.state.IBlockState;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileNecrofleur;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileGeminiOrchid;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileEdelweiss;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileMirrortunia;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileEnchantedOrchid;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileReikarLily;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileManalinkium;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileStardustLotus;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileAnnoyingFlower;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileBellFlower;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileTinkle;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileStonesia;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileOmniViolet;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileMoonBless;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileSunBless;
import vazkii.botania.api.BotaniaAPIClient;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileBloodyEnchantress;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.item.Item;
import com.meteor.extrabotany.client.render.IModelReg;
import java.util.Locale;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import vazkii.botania.client.model.SpecialFlowerModel;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.client.renderer.block.statemap.DefaultStateMapper;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IRegistryDelegate;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "extrabotany")
public class ModelHandler
{
    public static boolean isClient;
    private static final Map<IRegistryDelegate<Block>, IStateMapper> customStateMappers;
    private static final DefaultStateMapper fallbackMapper;
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void registerModels(final ModelRegistryEvent evt) {
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)SpecialFlowerModel.Loader.INSTANCE);
        OBJLoader.INSTANCE.addDomain("extrabotany".toLowerCase(Locale.ROOT));
        registerSubtiles();
        for (final Block block : Block.field_149771_c) {
            if (block instanceof IModelReg) {
                ((IModelReg)block).registerModels();
            }
        }
        for (final Item item : Item.field_150901_e) {
            if (item instanceof IModelReg) {
                ((IModelReg)item).registerModels();
            }
        }
        ModelHandler.isClient = true;
    }
    
    private static void registerSubtiles() {
        if (ConfigHandler.ENABLE_BE) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileBloodyEnchantress.class, new ModelResourceLocation("botania:bloodyenchantress"));
        }
        if (ConfigHandler.ENABLE_SB) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileSunBless.class, new ModelResourceLocation("botania:sunbless"));
        }
        if (ConfigHandler.ENABLE_MB) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileMoonBless.class, new ModelResourceLocation("botania:moonbless"));
        }
        if (ConfigHandler.ENABLE_OV) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileOmniViolet.class, new ModelResourceLocation("botania:omniviolet"));
        }
        if (ConfigHandler.ENABLE_SS) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileStonesia.class, new ModelResourceLocation("botania:stonesia"));
        }
        if (ConfigHandler.ENABLE_TK) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileTinkle.class, new ModelResourceLocation("botania:tinkle"));
        }
        if (ConfigHandler.ENABLE_BF) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileBellFlower.class, new ModelResourceLocation("botania:bellflower"));
        }
        if (ConfigHandler.ENABLE_AF) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileAnnoyingFlower.class, new ModelResourceLocation("botania:annoyingflower"));
        }
        if (ConfigHandler.ENABLE_SL) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileStardustLotus.class, new ModelResourceLocation("botania:stardustlotus"));
        }
        if (ConfigHandler.ENABLE_ML) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileManalinkium.class, new ModelResourceLocation("botania:manalinkium"));
        }
        if (ConfigHandler.ENABLE_RL) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileReikarLily.class, new ModelResourceLocation("botania:reikarlily"));
        }
        if (ConfigHandler.ENABLE_EO) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileEnchantedOrchid.class, new ModelResourceLocation("botania:enchantedorchid"));
        }
        if (ConfigHandler.ENABLE_MT) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileMirrortunia.class, new ModelResourceLocation("botania:mirrowtunia"));
        }
        if (ConfigHandler.ENABLE_EW) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileEdelweiss.class, new ModelResourceLocation("botania:edelweiss"));
        }
        if (ConfigHandler.ENABLE_GO) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileGeminiOrchid.class, new ModelResourceLocation("botania:geminiorchid"));
        }
        if (ConfigHandler.ENABLE_NF) {
            BotaniaAPIClient.registerSubtileModel((Class)SubTileNecrofleur.class, new ModelResourceLocation("botania:necrofleur"));
            BotaniaAPIClient.registerSubtileModel((Class)SubTileNecrofleur.Mini.class, new ModelResourceLocation("botania:necrofleurChibi"));
        }
    }
    
    private static ModelResourceLocation getMrlForState(final IBlockState state) {
        return ModelHandler.customStateMappers.getOrDefault(state.func_177230_c().delegate, (IStateMapper)ModelHandler.fallbackMapper).func_178130_a(state.func_177230_c()).get(state);
    }
    
    public static void registerBlockToState(final Block b, final int meta, final IBlockState state) {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(b), meta, getMrlForState(state));
    }
    
    public static void registerBlockToState(final Block b, final int maxExclusive) {
        for (int i = 0; i < maxExclusive; ++i) {
            registerBlockToState(b, i, b.func_176203_a(i));
        }
    }
    
    public static void registerItemMetas(final Item item, final int maxExclusive, final IntFunction<String> metaToName) {
        for (int i = 0; i < maxExclusive; ++i) {
            ModelLoader.setCustomModelResourceLocation(item, i, new ModelResourceLocation("extrabotany:" + metaToName.apply(i), "inventory"));
        }
    }
    
    static {
        ModelHandler.isClient = false;
        customStateMappers = (Map)ReflectionHelper.getPrivateValue((Class)ModelLoader.class, (Object)null, new String[] { "customStateMappers" });
        fallbackMapper = new DefaultStateMapper();
    }
}
