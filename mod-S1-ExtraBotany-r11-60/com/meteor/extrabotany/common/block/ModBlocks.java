// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import com.meteor.extrabotany.common.block.fluid.BlockManaFluid;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.meteor.extrabotany.common.block.tile.TileChargePad;
import com.meteor.extrabotany.common.block.tile.TileQuantumManaBuffer;
import com.meteor.extrabotany.common.block.tile.TileLivingrockBarrel;
import com.meteor.extrabotany.common.block.tile.TileManaLiquefaction;
import com.meteor.extrabotany.common.block.tile.TileManaGenerator;
import com.meteor.extrabotany.common.block.tile.TileCocoonDesire;
import com.meteor.extrabotany.common.block.tile.TileManaBuffer;
import net.minecraft.tileentity.TileEntity;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import vazkii.botania.api.subtile.SubTileEntity;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileNecrofleur;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileGeminiOrchid;
import com.meteor.extrabotany.common.block.subtile.functional.SubTileMirrortunia;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileEdelweiss;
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
import vazkii.botania.api.BotaniaAPI;
import com.meteor.extrabotany.common.block.subtile.generating.SubTileBloodyEnchantress;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.item.block.ItemBlockMod;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "extrabotany")
public class ModBlocks
{
    public static final Block pedestal;
    public static final Block orichalcosblock;
    public static final Block blockspecial;
    public static final Block batterybox;
    public static final Block cocoondesire;
    public static final Block managenerator;
    public static final Block manaliquefying;
    public static final Block manafluid;
    public static final Block elfjar;
    public static final Block trophy;
    public static final Block quantummanabuffer;
    public static final Block dimensioncatalyst;
    public static final Block photonium;
    public static final Block shadowium;
    public static final Block chargepad;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> evt) {
        final IForgeRegistry<Block> r = (IForgeRegistry<Block>)evt.getRegistry();
        r.register((IForgeRegistryEntry)ModBlocks.pedestal);
        r.register((IForgeRegistryEntry)ModBlocks.orichalcosblock);
        r.register((IForgeRegistryEntry)ModBlocks.batterybox);
        r.register((IForgeRegistryEntry)ModBlocks.cocoondesire);
        r.register((IForgeRegistryEntry)ModBlocks.managenerator);
        r.register((IForgeRegistryEntry)ModBlocks.manaliquefying);
        r.register((IForgeRegistryEntry)ModBlocks.manafluid);
        r.register((IForgeRegistryEntry)ModBlocks.elfjar);
        r.register((IForgeRegistryEntry)ModBlocks.trophy);
        r.register((IForgeRegistryEntry)ModBlocks.quantummanabuffer);
        r.register((IForgeRegistryEntry)ModBlocks.shadowium);
        r.register((IForgeRegistryEntry)ModBlocks.photonium);
        r.register((IForgeRegistryEntry)ModBlocks.dimensioncatalyst);
        r.register((IForgeRegistryEntry)ModBlocks.chargepad);
        ExtraBotanyAPI.dimensionState = ModBlocks.dimensioncatalyst.func_176223_P();
    }
    
    @SubscribeEvent
    public static void registerItemBlocks(final RegistryEvent.Register<Item> evt) {
        final IForgeRegistry<Item> r = (IForgeRegistry<Item>)evt.getRegistry();
        r.register(new ItemBlockMod(ModBlocks.pedestal).setRegistryName(ModBlocks.pedestal.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.orichalcosblock).setRegistryName(ModBlocks.orichalcosblock.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.batterybox).setRegistryName(ModBlocks.batterybox.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.cocoondesire).setRegistryName(ModBlocks.cocoondesire.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.managenerator).setRegistryName(ModBlocks.managenerator.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.manaliquefying).setRegistryName(ModBlocks.manaliquefying.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.manafluid).setRegistryName(ModBlocks.manafluid.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.elfjar).setRegistryName(ModBlocks.elfjar.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.trophy).setRegistryName(ModBlocks.trophy.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.quantummanabuffer).setRegistryName(ModBlocks.quantummanabuffer.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.dimensioncatalyst).setRegistryName(ModBlocks.dimensioncatalyst.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.shadowium).setRegistryName(ModBlocks.shadowium.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.photonium).setRegistryName(ModBlocks.photonium.getRegistryName()));
        r.register(new ItemBlockMod(ModBlocks.chargepad).setRegistryName(ModBlocks.chargepad.getRegistryName()));
        initTileEntities();
    }
    
    private static void initTileEntities() {
        if (ConfigHandler.ENABLE_BE) {
            BotaniaAPI.registerSubTile("bloodyenchantress", (Class)SubTileBloodyEnchantress.class);
        }
        if (ConfigHandler.ENABLE_SB) {
            BotaniaAPI.registerSubTile("sunbless", (Class)SubTileSunBless.class);
        }
        if (ConfigHandler.ENABLE_MB) {
            BotaniaAPI.registerSubTile("moonbless", (Class)SubTileMoonBless.class);
        }
        if (ConfigHandler.ENABLE_OV) {
            BotaniaAPI.registerSubTile("omniviolet", (Class)SubTileOmniViolet.class);
        }
        if (ConfigHandler.ENABLE_SS) {
            BotaniaAPI.registerSubTile("stonesia", (Class)SubTileStonesia.class);
        }
        if (ConfigHandler.ENABLE_TK) {
            BotaniaAPI.registerSubTile("tinkle", (Class)SubTileTinkle.class);
        }
        if (ConfigHandler.ENABLE_BF) {
            BotaniaAPI.registerSubTile("bellflower", (Class)SubTileBellFlower.class);
        }
        if (ConfigHandler.ENABLE_AF) {
            BotaniaAPI.registerSubTile("annoyingflower", (Class)SubTileAnnoyingFlower.class);
        }
        if (ConfigHandler.ENABLE_SL) {
            BotaniaAPI.registerSubTile("stardustlotus", (Class)SubTileStardustLotus.class);
        }
        if (ConfigHandler.ENABLE_ML) {
            BotaniaAPI.registerSubTile("manalinkium", (Class)SubTileManalinkium.class);
        }
        if (ConfigHandler.ENABLE_RL) {
            BotaniaAPI.registerSubTile("reikarlily", (Class)SubTileReikarLily.class);
        }
        if (ConfigHandler.ENABLE_EO) {
            BotaniaAPI.registerSubTile("enchantedorchid", (Class)SubTileEnchantedOrchid.class);
        }
        if (ConfigHandler.ENABLE_EW) {
            BotaniaAPI.registerSubTile("edelweiss", (Class)SubTileEdelweiss.class);
        }
        if (ConfigHandler.ENABLE_MT) {
            BotaniaAPI.registerSubTile("mirrowtunia", (Class)SubTileMirrortunia.class);
        }
        if (ConfigHandler.ENABLE_GO) {
            BotaniaAPI.registerSubTile("geminiorchid", (Class)SubTileGeminiOrchid.class);
        }
        if (ConfigHandler.ENABLE_NF) {
            registerSubTileWithMini("necrofleur", (Class<? extends SubTileEntity>)SubTileNecrofleur.class);
        }
        registerTile(TilePedestal.class, "pedestal");
        registerTile((Class<? extends TileEntity>)TileManaBuffer.class, "manabarrel");
        registerTile((Class<? extends TileEntity>)TileCocoonDesire.class, "cocoondesire");
        registerTile((Class<? extends TileEntity>)TileManaGenerator.class, "managenerator");
        registerTile((Class<? extends TileEntity>)TileManaLiquefaction.class, "manaliquefaction");
        registerTile(TileLivingrockBarrel.class, "elfjar");
        registerTile((Class<? extends TileEntity>)TileQuantumManaBuffer.class, "quantummanabuffer");
        registerTile(TileChargePad.class, "chargepad");
    }
    
    private static void registerSubTileWithMini(final String key, final Class<? extends SubTileEntity> clazz) {
        BotaniaAPI.registerSubTile(key, (Class)clazz);
        for (final Class innerClazz : clazz.getDeclaredClasses()) {
            if (innerClazz.getSimpleName().equals("Mini")) {
                BotaniaAPI.registerMiniSubTile(key + "Chibi", innerClazz, key);
            }
        }
    }
    
    private static void registerTile(final Class<? extends TileEntity> clazz, final String key) {
        GameRegistry.registerTileEntity((Class)clazz, "extrabotany:" + key);
    }
    
    static {
        pedestal = new BlockPedestal();
        orichalcosblock = new BlockOrichalcos();
        blockspecial = (Block)new BlockSpecial();
        batterybox = new BlockManaBuffer();
        cocoondesire = new BlockCocoonDesire();
        managenerator = new BlockManaGenerator();
        manaliquefying = new BlockManaLiquefaction();
        manafluid = (Block)new BlockManaFluid();
        elfjar = new BlockLivingrockBarrel();
        trophy = new BlockTrophy();
        quantummanabuffer = new BlockQuantumManaBuffer();
        dimensioncatalyst = new BlockDimensionCatalyst();
        photonium = new BlockPhotonium();
        shadowium = new BlockShadowium();
        chargepad = new BlockChargePad();
    }
}
