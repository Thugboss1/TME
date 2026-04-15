// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import com.google.common.collect.Maps;
import de.teamlapen.lib.lib.util.UtilLib;
import com.google.common.base.CaseFormat;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.blocks.VampirismBlockContainer;
import net.minecraftforge.event.RegistryEvent;
import de.teamlapen.vampirism.blocks.BlockTotemBase;
import de.teamlapen.vampirism.blocks.BlockCastleStairs;
import net.minecraft.block.BlockSlab;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import de.teamlapen.lib.lib.item.ItemMetaBlock;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;
import de.teamlapen.vampirism.tileentity.TileTotem;
import de.teamlapen.vampirism.tileentity.TileSieve;
import de.teamlapen.vampirism.tileentity.TileGrinder;
import de.teamlapen.vampirism.tileentity.TilePedestal;
import de.teamlapen.vampirism.tileentity.TileGarlicBeacon;
import de.teamlapen.vampirism.tileentity.TileAlchemicalCauldron;
import de.teamlapen.vampirism.tileentity.TileSunscreenBeacon;
import de.teamlapen.vampirism.tileentity.TileAltarInspiration;
import de.teamlapen.vampirism.tileentity.TileBloodContainer;
import de.teamlapen.vampirism.tileentity.TileAltarInfusion;
import de.teamlapen.vampirism.tileentity.TileCoffin;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.vampirism.tileentity.TileTent;
import java.util.Map;
import de.teamlapen.vampirism.blocks.VampirismBlock;
import de.teamlapen.vampirism.blocks.BlockTotemTop;
import de.teamlapen.vampirism.blocks.BlockSieve;
import de.teamlapen.vampirism.blocks.BlockGrinder;
import de.teamlapen.vampirism.blocks.BlockPedestal;
import de.teamlapen.vampirism.blocks.BlockCastleSlab;
import net.minecraft.block.BlockStairs;
import de.teamlapen.vampirism.blocks.BlockGarlicBeacon;
import de.teamlapen.vampirism.blocks.BlockAlchemicalCauldron;
import de.teamlapen.vampirism.blocks.BlockAlchemicalFire;
import de.teamlapen.vampirism.blocks.BlockSunscreenBeacon;
import de.teamlapen.vampirism.blocks.BlockBloodPotionTable;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import de.teamlapen.vampirism.blocks.BlockFirePlace;
import de.teamlapen.vampirism.blocks.BlockAltarInspiration;
import de.teamlapen.vampirism.blocks.BlockBloodContainer;
import de.teamlapen.vampirism.blocks.BlockChurchAltar;
import de.teamlapen.vampirism.blocks.BlockGarlic;
import de.teamlapen.vampirism.blocks.BlockMedChair;
import de.teamlapen.vampirism.blocks.BlockHunterTable;
import de.teamlapen.vampirism.blocks.BlockAltarTip;
import de.teamlapen.vampirism.blocks.BlockAltarPillar;
import de.teamlapen.vampirism.blocks.BlockAltarInfusion;
import de.teamlapen.vampirism.blocks.BlockCoffin;
import de.teamlapen.vampirism.blocks.BlockTentMain;
import de.teamlapen.vampirism.blocks.BlockTent;
import de.teamlapen.vampirism.blocks.VampirismFlower;
import de.teamlapen.vampirism.blocks.BlockCursedEarth;
import de.teamlapen.vampirism.blocks.BlockCastleBlock;
import de.teamlapen.vampirism.blocks.BlockFluidBlood;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class ModBlocks
{
    public static final BlockFluidBlood block_blood_fluid;
    public static final BlockFluidBlood block_impure_blood_fluid;
    public static final BlockCastleBlock castle_block;
    public static final BlockCursedEarth cursed_earth;
    public static final VampirismFlower vampirism_flower;
    public static final BlockTent tent;
    public static final BlockTentMain tent_main;
    public static final BlockCoffin block_coffin;
    public static final BlockAltarInfusion altar_infusion;
    public static final BlockAltarPillar altar_pillar;
    public static final BlockAltarTip altar_tip;
    public static final BlockHunterTable hunter_table;
    public static final BlockHunterTable hunter_table2;
    public static final BlockMedChair med_chair;
    public static final BlockGarlic garlic;
    public static final BlockChurchAltar church_altar;
    public static final BlockBloodContainer blood_container;
    public static final BlockAltarInspiration altar_inspiration;
    public static final BlockFirePlace fire_place;
    public static final BlockWeaponTable weapon_table;
    public static final BlockBloodPotionTable blood_potion_table;
    public static final BlockSunscreenBeacon sunscreen_beacon;
    public static final BlockAlchemicalFire alchemical_fire;
    public static final BlockAlchemicalCauldron alchemical_cauldron;
    public static final BlockGarlicBeacon garlic_beacon;
    public static final BlockStairs castle_stairs_dark;
    public static final BlockStairs castle_stairs_dark_stone;
    public static final BlockStairs castle_stairs_purple;
    public static final BlockCastleSlab castle_slab;
    public static final BlockCastleSlab castle_slab_double;
    public static final BlockPedestal blood_pedestal;
    public static final BlockGrinder blood_grinder;
    public static final BlockSieve blood_sieve;
    public static final BlockTotemTop totem_top;
    public static final VampirismBlock totem_base;
    private static final Map<String, String> OLD_TO_NEW_TILE_MAP;
    
    private static void registerTiles() {
        registerTileEntity(TileTent.class, "tent", "VampirismTent");
        registerTileEntity(TileCoffin.class, "coffin", "VampirismCoffin");
        registerTileEntity(TileAltarInfusion.class, "altar_infusion", "VampirismAltarInfusion");
        registerTileEntity((Class<? extends TileEntity>)TileBloodContainer.class, "blood_container", "VampirismBloodContainer");
        registerTileEntity((Class<? extends TileEntity>)TileAltarInspiration.class, "altar_inspiration", "VampirismAltarInspiration");
        registerTileEntity(TileSunscreenBeacon.class, "sunscreen_beacon", "VampirismSunscreenBeacon");
        registerTileEntity(TileAlchemicalCauldron.class, "alchemical_cauldron", "VampirismAlchemicalCauldron");
        registerTileEntity(TileGarlicBeacon.class, "garlic_beacon", "VampirismGarlicBeacon");
        registerTileEntity(TilePedestal.class, "blood_pedestal");
        registerTileEntity(TileGrinder.class, "grinder");
        registerTileEntity(TileSieve.class, "sieve");
        registerTileEntity(TileTotem.class, "totem");
    }
    
    private static void registerTileEntity(final Class<? extends TileEntity> clazz, final String id, final String old) {
        registerTileEntity(clazz, id);
        ModBlocks.OLD_TO_NEW_TILE_MAP.put(old, "vampirism:" + id);
    }
    
    public static IFixableData getTileEntityIDFixer() {
        return (IFixableData)new IFixableData() {
            @Nonnull
            public NBTTagCompound func_188217_a(@Nonnull final NBTTagCompound compound) {
                final String id = compound.func_74779_i("id");
                final String newId = ModBlocks.OLD_TO_NEW_TILE_MAP.get(id);
                if (newId != null) {
                    compound.func_74778_a("id", newId);
                }
                return compound;
            }
            
            public int func_188216_a() {
                return 1;
            }
        };
    }
    
    private static void registerTileEntity(final Class<? extends TileEntity> clazz, final String id) {
        GameRegistry.registerTileEntity((Class)clazz, "vampirism:" + id);
    }
    
    static void registerItemBlocks(final IForgeRegistry<Item> registry) {
        registry.register((IForgeRegistryEntry)new ItemMetaBlock(ModBlocks.castle_block));
        final Item itemBloodContainer = (Item)new ItemBlock((Block)ModBlocks.blood_container);
        itemBloodContainer.setRegistryName(ModBlocks.blood_container.getRegistryName());
        itemBloodContainer.func_77625_d(1);
        registry.register((IForgeRegistryEntry)itemBloodContainer);
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.block_blood_fluid));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.cursed_earth));
        registry.register((IForgeRegistryEntry)new ItemMetaBlock((Block)ModBlocks.vampirism_flower));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.altar_infusion));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.altar_pillar));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.altar_tip));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.hunter_table));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.hunter_table2));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.church_altar));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.altar_inspiration));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.fire_place));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.weapon_table));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.blood_potion_table));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.sunscreen_beacon));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.alchemical_cauldron));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.garlic_beacon));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.castle_stairs_dark));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.castle_stairs_dark_stone));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.castle_stairs_purple));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.blood_pedestal));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.blood_grinder));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.blood_sieve));
        registry.register((IForgeRegistryEntry)itemBlock(ModBlocks.totem_base));
        registry.register((IForgeRegistryEntry)itemBlock((Block)ModBlocks.totem_top));
        registry.register(new ItemSlab((Block)ModBlocks.castle_slab, (BlockSlab)ModBlocks.castle_slab, (BlockSlab)ModBlocks.castle_slab_double).setRegistryName(ModBlocks.castle_slab.getRegistryName()));
    }
    
    @Nonnull
    private static ItemBlock itemBlock(@Nonnull final Block b) {
        final ItemBlock item = new ItemBlock(b);
        item.setRegistryName(b.getRegistryName());
        return item;
    }
    
    static void registerBlocks(final IForgeRegistry<Block> registry) {
        registry.register((IForgeRegistryEntry)new BlockFluidBlood(ModFluids.blood, "block_blood_fluid"));
        registry.register((IForgeRegistryEntry)new BlockFluidBlood(ModFluids.impure_blood, "block_impure_blood_fluid"));
        final BlockCastleBlock castleBlock = new BlockCastleBlock();
        registry.register((IForgeRegistryEntry)castleBlock);
        registry.register((IForgeRegistryEntry)new VampirismFlower());
        registry.register((IForgeRegistryEntry)new BlockCursedEarth());
        registry.register((IForgeRegistryEntry)new BlockTent());
        registry.register((IForgeRegistryEntry)new BlockTentMain());
        registry.register((IForgeRegistryEntry)new BlockCoffin());
        registry.register((IForgeRegistryEntry)new BlockAltarInfusion());
        registry.register((IForgeRegistryEntry)new BlockAltarPillar());
        registry.register((IForgeRegistryEntry)new BlockAltarTip());
        registry.register((IForgeRegistryEntry)new BlockHunterTable(false));
        registry.register((IForgeRegistryEntry)new BlockHunterTable(true));
        registry.register((IForgeRegistryEntry)new BlockMedChair());
        registry.register((IForgeRegistryEntry)new BlockGarlic());
        registry.register((IForgeRegistryEntry)new BlockChurchAltar());
        registry.register((IForgeRegistryEntry)new BlockBloodContainer());
        registry.register((IForgeRegistryEntry)new BlockAltarInspiration());
        registry.register((IForgeRegistryEntry)new BlockFirePlace());
        registry.register((IForgeRegistryEntry)new BlockWeaponTable());
        registry.register((IForgeRegistryEntry)new BlockBloodPotionTable());
        registry.register((IForgeRegistryEntry)new BlockSunscreenBeacon());
        registry.register((IForgeRegistryEntry)new BlockAlchemicalFire());
        registry.register((IForgeRegistryEntry)new BlockAlchemicalCauldron());
        registry.register((IForgeRegistryEntry)new BlockGarlicBeacon());
        registry.register((IForgeRegistryEntry)new BlockCastleStairs(castleBlock, BlockCastleBlock.EnumType.DARK_BRICK, "dark"));
        registry.register((IForgeRegistryEntry)new BlockCastleStairs(castleBlock, BlockCastleBlock.EnumType.DARK_STONE, "dark_stone"));
        registry.register((IForgeRegistryEntry)new BlockCastleStairs(castleBlock, BlockCastleBlock.EnumType.PURPLE_BRICK, "purple"));
        registry.register((IForgeRegistryEntry)new BlockCastleSlab.Single());
        registry.register((IForgeRegistryEntry)new BlockCastleSlab.Double());
        registry.register((IForgeRegistryEntry)new BlockPedestal());
        registry.register((IForgeRegistryEntry)new BlockGrinder());
        registry.register((IForgeRegistryEntry)new BlockSieve());
        registry.register((IForgeRegistryEntry)new BlockTotemTop());
        registry.register((IForgeRegistryEntry)new BlockTotemBase());
        registerTiles();
    }
    
    static void registerCraftingRecipes() {
    }
    
    static boolean fixMapping(final RegistryEvent.MissingMappings.Mapping<Block> mapping) {
        return checkMapping(mapping, mapping.key.func_110623_a(), false, (Block)ModBlocks.alchemical_cauldron, ModBlocks.alchemical_fire, (Block)ModBlocks.altar_infusion, (Block)ModBlocks.altar_inspiration, ModBlocks.altar_pillar, ModBlocks.altar_tip, (Block)ModBlocks.blood_container, ModBlocks.blood_potion_table, ModBlocks.castle_block, ModBlocks.church_altar, (Block)ModBlocks.block_coffin, ModBlocks.cursed_earth, ModBlocks.fire_place, (Block)ModBlocks.block_blood_fluid, (Block)ModBlocks.garlic_beacon, ModBlocks.hunter_table, ModBlocks.med_chair, (Block)ModBlocks.sunscreen_beacon, ModBlocks.tent_main, (Block)ModBlocks.vampirism_flower, ModBlocks.weapon_table);
    }
    
    private static boolean checkMapping(final RegistryEvent.MissingMappings.Mapping mapping, final String name, final boolean itemBlock, final Block... blocks) {
        for (final Block b : blocks) {
            final String newRegisteredName = (b instanceof VampirismBlock) ? ((VampirismBlock)b).getRegisteredName() : ((b instanceof VampirismBlockContainer) ? ((VampirismBlockContainer)b).getRegisteredName() : ((b instanceof VampirismFlower) ? ((VampirismFlower)b).getRegisteredName() : ((b instanceof BlockFluidBlood) ? ((BlockFluidBlood)b).getRegisteredName() : null)));
            if (newRegisteredName == null) {
                VampirismMod.log.w("ModBlocks", "Unknown block class %s. Unable to determine new registered name during mapping fix", b.getClass());
            }
            else {
                final String oldRegisteredName = newRegisteredName.replaceAll("_", "");
                if (oldRegisteredName.equals(name)) {
                    if (itemBlock) {
                        mapping.remap((IForgeRegistryEntry)Item.func_150898_a(b));
                    }
                    else {
                        mapping.remap((IForgeRegistryEntry)b);
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    static boolean fixMappingItemBlock(final RegistryEvent.MissingMappings.Mapping<Item> mapping) {
        final String converted = CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, mapping.key.func_110623_a());
        return checkMapping(mapping, converted, true, (Block)ModBlocks.alchemical_cauldron, (Block)ModBlocks.altar_infusion, (Block)ModBlocks.altar_inspiration, ModBlocks.altar_pillar, ModBlocks.altar_tip, (Block)ModBlocks.blood_container, ModBlocks.blood_potion_table, ModBlocks.castle_block, ModBlocks.church_altar, ModBlocks.cursed_earth, ModBlocks.fire_place, (Block)ModBlocks.block_blood_fluid, (Block)ModBlocks.garlic_beacon, ModBlocks.hunter_table, (Block)ModBlocks.sunscreen_beacon, (Block)ModBlocks.vampirism_flower, ModBlocks.weapon_table);
    }
    
    static {
        block_blood_fluid = UtilLib.getNull();
        block_impure_blood_fluid = UtilLib.getNull();
        castle_block = UtilLib.getNull();
        cursed_earth = UtilLib.getNull();
        vampirism_flower = UtilLib.getNull();
        tent = UtilLib.getNull();
        tent_main = UtilLib.getNull();
        block_coffin = UtilLib.getNull();
        altar_infusion = UtilLib.getNull();
        altar_pillar = UtilLib.getNull();
        altar_tip = UtilLib.getNull();
        hunter_table = UtilLib.getNull();
        hunter_table2 = UtilLib.getNull();
        med_chair = UtilLib.getNull();
        garlic = UtilLib.getNull();
        church_altar = UtilLib.getNull();
        blood_container = UtilLib.getNull();
        altar_inspiration = UtilLib.getNull();
        fire_place = UtilLib.getNull();
        weapon_table = UtilLib.getNull();
        blood_potion_table = UtilLib.getNull();
        sunscreen_beacon = UtilLib.getNull();
        alchemical_fire = UtilLib.getNull();
        alchemical_cauldron = UtilLib.getNull();
        garlic_beacon = UtilLib.getNull();
        castle_stairs_dark = UtilLib.getNull();
        castle_stairs_dark_stone = UtilLib.getNull();
        castle_stairs_purple = UtilLib.getNull();
        castle_slab = UtilLib.getNull();
        castle_slab_double = UtilLib.getNull();
        blood_pedestal = UtilLib.getNull();
        blood_grinder = UtilLib.getNull();
        blood_sieve = UtilLib.getNull();
        totem_top = UtilLib.getNull();
        totem_base = UtilLib.getNull();
        OLD_TO_NEW_TILE_MAP = Maps.newHashMap();
    }
}
