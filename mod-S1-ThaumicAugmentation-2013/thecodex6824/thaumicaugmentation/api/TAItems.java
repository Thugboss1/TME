// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("thaumicaugmentation")
public final class TAItems
{
    public static final Item GAUNTLET;
    public static final Item MATERIAL;
    public static final Item SEAL_COPIER;
    public static final Item ARCANE_DOOR;
    public static final Item KEY;
    public static final Item VOID_BOOTS;
    public static final Item RIFT_SEED;
    public static final Item AUGMENT_CASTER_RIFT_ENERGY_STORAGE;
    public static final Item AUGMENT_VIS_BATTERY;
    public static final Item FRACTURE_LOCATOR;
    public static final Item AUGMENT_BUILDER_POWER;
    public static final Item AUGMENT_BUILDER_EFFECT;
    public static final Item AUGMENT_CUSTOM;
    public static final Item MORPHIC_TOOL;
    public static final Item PRIMAL_CUTTER;
    public static final Item RIFT_JAR;
    public static final Item IMPETUS_MIRROR;
    public static final Item IMPETUS_LINKER;
    public static final Item BIOME_SELECTOR;
    public static final Item THAUMOSTATIC_HARNESS;
    public static final Item THAUMOSTATIC_HARNESS_AUGMENT;
    public static final Item ELYTRA_HARNESS;
    public static final Item ELYTRA_HARNESS_AUGMENT;
    public static final Item AUTOCASTER_PLACER;
    public static final Item IMPULSE_CANNON;
    public static final Item IMPULSE_CANNON_AUGMENT;
    public static final Item FOCUS_ANCIENT;
    public static final Item ELDRITCH_LOCK_KEY;
    public static final Item STARFIELD_GLASS;
    public static final Item OBELISK_PLACER;
    public static final Item RESEARCH_NOTES;
    public static CreativeTabs CREATIVE_TAB;
    public static CreativeTabs BIOME_SELECTOR_CREATIVE_TAB;
    
    private TAItems() {
    }
    
    public static Item[] getAllItems() {
        return new Item[] { TAItems.GAUNTLET, TAItems.MATERIAL, TAItems.SEAL_COPIER, TAItems.ARCANE_DOOR, TAItems.KEY, TAItems.VOID_BOOTS, TAItems.RIFT_SEED, TAItems.AUGMENT_CASTER_RIFT_ENERGY_STORAGE, TAItems.AUGMENT_VIS_BATTERY, TAItems.FRACTURE_LOCATOR, TAItems.AUGMENT_BUILDER_POWER, TAItems.AUGMENT_BUILDER_EFFECT, TAItems.AUGMENT_CUSTOM, TAItems.MORPHIC_TOOL, TAItems.PRIMAL_CUTTER, TAItems.RIFT_JAR, TAItems.IMPETUS_MIRROR, TAItems.IMPETUS_LINKER, TAItems.BIOME_SELECTOR, TAItems.THAUMOSTATIC_HARNESS, TAItems.THAUMOSTATIC_HARNESS_AUGMENT, TAItems.ELYTRA_HARNESS, TAItems.ELYTRA_HARNESS_AUGMENT, TAItems.AUTOCASTER_PLACER, TAItems.IMPULSE_CANNON, TAItems.IMPULSE_CANNON_AUGMENT, TAItems.FOCUS_ANCIENT, TAItems.ELDRITCH_LOCK_KEY, TAItems.STARFIELD_GLASS, TAItems.OBELISK_PLACER, TAItems.RESEARCH_NOTES };
    }
    
    static {
        GAUNTLET = null;
        MATERIAL = null;
        SEAL_COPIER = null;
        ARCANE_DOOR = null;
        KEY = null;
        VOID_BOOTS = null;
        RIFT_SEED = null;
        AUGMENT_CASTER_RIFT_ENERGY_STORAGE = null;
        AUGMENT_VIS_BATTERY = null;
        FRACTURE_LOCATOR = null;
        AUGMENT_BUILDER_POWER = null;
        AUGMENT_BUILDER_EFFECT = null;
        AUGMENT_CUSTOM = null;
        MORPHIC_TOOL = null;
        PRIMAL_CUTTER = null;
        RIFT_JAR = null;
        IMPETUS_MIRROR = null;
        IMPETUS_LINKER = null;
        BIOME_SELECTOR = null;
        THAUMOSTATIC_HARNESS = null;
        THAUMOSTATIC_HARNESS_AUGMENT = null;
        ELYTRA_HARNESS = null;
        ELYTRA_HARNESS_AUGMENT = null;
        AUTOCASTER_PLACER = null;
        IMPULSE_CANNON = null;
        IMPULSE_CANNON_AUGMENT = null;
        FOCUS_ANCIENT = null;
        ELDRITCH_LOCK_KEY = null;
        STARFIELD_GLASS = null;
        OBELISK_PLACER = null;
        RESEARCH_NOTES = null;
        TAItems.CREATIVE_TAB = new CreativeTabs("thaumicaugmentation") {
            public ItemStack func_78016_d() {
                return new ItemStack(TAItems.MATERIAL, 1, 2);
            }
        };
        (TAItems.BIOME_SELECTOR_CREATIVE_TAB = new CreativeTabs("thaumicaugmentation.biome_selector") {
            public ItemStack func_78016_d() {
                return new ItemStack(TAItems.BIOME_SELECTOR);
            }
            
            public boolean hasSearchBar() {
                return true;
            }
        }).func_78025_a("item_search.png");
    }
}
