// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import java.util.HashMap;
import com.zeitheron.thaumicadditions.api.utils.IOcasionalPositionedEvent;
import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.internal.SimpleRegistration;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.thaumicadditions.api.events.ProvideThaumicAspectsEvent;
import com.zeitheron.thaumicadditions.blocks.BlockCrystal;
import com.zeitheron.thaumicadditions.tiles.jars.TileMithminiteJar;
import com.zeitheron.thaumicadditions.tiles.jars.TileAdaminiteJar;
import com.zeitheron.thaumicadditions.tiles.jars.TileMithrilliumJar;
import com.zeitheron.thaumicadditions.tiles.jars.TileEldritchJar;
import com.zeitheron.thaumicadditions.tiles.jars.TileThaumiumJar;
import com.zeitheron.thaumicadditions.tiles.jars.TileBrassJar;
import com.zeitheron.thaumicadditions.blocks.BlockAbstractEssentiaJar;
import com.zeitheron.thaumicadditions.blocks.sink.BlockEssentiaSinkAux;
import com.zeitheron.thaumicadditions.blocks.sink.BlockEssentiaSink;
import com.zeitheron.thaumicadditions.blocks.BlockVoidAnvil;
import com.zeitheron.thaumicadditions.blocks.BlockThaumicLectern;
import com.zeitheron.thaumicadditions.blocks.BlockShadowEnchanter;
import com.zeitheron.thaumicadditions.blocks.plants.BlockVoidCrop;
import com.zeitheron.thaumicadditions.blocks.plants.BlockVisCrop;
import thaumcraft.api.aspects.Aspect;
import java.util.Map;
import com.zeitheron.thaumicadditions.blocks.BlockSeal;
import com.zeitheron.thaumicadditions.blocks.BlockGrowthChamber;
import com.zeitheron.thaumicadditions.blocks.BlockTotem;
import com.zeitheron.thaumicadditions.blocks.BlockArcaneCake;
import com.zeitheron.thaumicadditions.blocks.BlockFluxConcentrator;
import com.zeitheron.thaumicadditions.blocks.plants.BlockPuriflower;
import com.zeitheron.thaumicadditions.blocks.BlockEntitySummoner;
import com.zeitheron.thaumicadditions.blocks.BlockCrystalBore;
import com.zeitheron.thaumicadditions.blocks.BlockCrystalCrusher;
import com.zeitheron.thaumicadditions.blocks.BlockAuraCharger;
import com.zeitheron.thaumicadditions.blocks.BlockAspectCombiner;
import com.zeitheron.thaumicadditions.blocks.BlockAuraDisperser;
import com.zeitheron.thaumicadditions.blocks.BlockCrystalWater;
import com.zeitheron.thaumicadditions.blocks.BlockAbstractSmelter;

public class BlocksTAR
{
    public static final BlockAbstractSmelter MITHRILLIUM_SMELTER;
    public static final BlockAbstractSmelter ADAMINITE_SMELTER;
    public static final BlockAbstractSmelter MITHMINITE_SMELTER;
    public static final BlockCrystalWater CRYSTAL_WATER;
    public static final BlockAuraDisperser AURA_DISPERSER;
    public static final BlockAspectCombiner ASPECT_COMBINER;
    public static final BlockAuraCharger AURA_CHARGER;
    public static final BlockCrystalCrusher CRYSTAL_CRUSHER;
    public static final BlockCrystalBore CRYSTAL_BORE;
    public static final BlockEntitySummoner ENTITY_SUMMONER;
    public static final BlockPuriflower PURIFLOWER;
    public static final BlockFluxConcentrator FLUX_CONCENTRATOR;
    public static final BlockArcaneCake CAKE;
    public static final BlockTotem DAWN_TOTEM;
    public static final BlockTotem TWILIGHT_TOTEM;
    public static final BlockGrowthChamber GROWTH_CHAMBER;
    public static final BlockSeal SEAL;
    public static final Map<Aspect, BlockVisCrop> VIS_CROPS;
    public static final BlockVoidCrop VOID_CROP;
    public static final BlockShadowEnchanter SHADOW_ENCHANTER;
    public static final BlockThaumicLectern THAUMIC_LECTERN;
    public static final BlockVoidAnvil VOID_ANVIL;
    public static final BlockEssentiaSink ESSENTIA_SINK;
    public static final BlockEssentiaSinkAux ESSENTIA_SINK_AUX;
    public static final BlockAbstractEssentiaJar<TileBrassJar> BRASS_JAR;
    public static final BlockAbstractEssentiaJar<TileThaumiumJar> THAUMIUM_JAR;
    public static final BlockAbstractEssentiaJar<TileEldritchJar> ELDRITCH_JAR;
    public static final BlockAbstractEssentiaJar<TileMithrilliumJar> MITHRILLIUM_JAR;
    public static final BlockAbstractEssentiaJar<TileAdaminiteJar> ADAMINITE_JAR;
    public static final BlockAbstractEssentiaJar<TileMithminiteJar> MITHMINITE_JAR;
    public static final BlockCrystal CRYSTAL_BLOCK;
    
    public static void loadAspectBlocks() {
        final ProvideThaumicAspectsEvent evt = new ProvideThaumicAspectsEvent();
        MinecraftForge.EVENT_BUS.post((Event)evt);
        for (final Aspect a : evt.getAspects()) {
            if (!BlocksTAR.VIS_CROPS.containsKey(a)) {
                final BlockVisCrop block;
                BlocksTAR.VIS_CROPS.put(a, block = new BlockVisCrop(a));
                SimpleRegistration.registerBlock((Block)block, "thaumadditions", (CreativeTabs)null);
            }
        }
    }
    
    static {
        MITHRILLIUM_SMELTER = new BlockAbstractSmelter("mithrillium_smelter", 1.0f, 20, 1000);
        ADAMINITE_SMELTER = new BlockAbstractSmelter("adaminite_smelter", 1.2f, 15, 2000);
        MITHMINITE_SMELTER = new BlockAbstractSmelter("mithminite_smelter", 1.5f, 10, 4000);
        CRYSTAL_WATER = new BlockCrystalWater();
        AURA_DISPERSER = new BlockAuraDisperser();
        ASPECT_COMBINER = new BlockAspectCombiner();
        AURA_CHARGER = new BlockAuraCharger();
        CRYSTAL_CRUSHER = new BlockCrystalCrusher();
        CRYSTAL_BORE = new BlockCrystalBore();
        ENTITY_SUMMONER = new BlockEntitySummoner();
        PURIFLOWER = new BlockPuriflower();
        FLUX_CONCENTRATOR = new BlockFluxConcentrator();
        CAKE = new BlockArcaneCake();
        DAWN_TOTEM = new BlockTotem("dawn", IOcasionalPositionedEvent.DAWN);
        TWILIGHT_TOTEM = new BlockTotem("twilight", IOcasionalPositionedEvent.TWILIGHT);
        GROWTH_CHAMBER = new BlockGrowthChamber();
        SEAL = new BlockSeal();
        VIS_CROPS = new HashMap<Aspect, BlockVisCrop>();
        VOID_CROP = BlockVoidCrop.CROP;
        SHADOW_ENCHANTER = new BlockShadowEnchanter();
        THAUMIC_LECTERN = new BlockThaumicLectern();
        VOID_ANVIL = new BlockVoidAnvil();
        ESSENTIA_SINK = new BlockEssentiaSink();
        ESSENTIA_SINK_AUX = new BlockEssentiaSinkAux();
        BRASS_JAR = new BlockAbstractEssentiaJar<TileBrassJar>(TileBrassJar.class, 275, "jar_brass");
        THAUMIUM_JAR = new BlockAbstractEssentiaJar<TileThaumiumJar>(TileThaumiumJar.class, 350, "jar_thaumium");
        ELDRITCH_JAR = new BlockAbstractEssentiaJar<TileEldritchJar>(TileEldritchJar.class, 500, "jar_eldritch");
        MITHRILLIUM_JAR = new BlockAbstractEssentiaJar<TileMithrilliumJar>(TileMithrilliumJar.class, 1000, "jar_mithrillium");
        ADAMINITE_JAR = new BlockAbstractEssentiaJar<TileAdaminiteJar>(TileAdaminiteJar.class, 2000, "jar_adaminite");
        MITHMINITE_JAR = new BlockAbstractEssentiaJar<TileMithminiteJar>(TileMithminiteJar.class, 4000, "jar_mithminite");
        CRYSTAL_BLOCK = new BlockCrystal();
    }
}
