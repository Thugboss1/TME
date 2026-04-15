// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.api.core.Tabs;
import forestry.modules.ModuleHelper;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import forestry.core.circuits.ItemCircuitBoard;
import net.minecraft.item.ItemStack;
import forestry.core.genetics.ItemResearchNote;

public class ItemRegistryCore extends ItemRegistry
{
    public final ItemForestry compost;
    public final ItemFertilizer fertilizerCompound;
    public final ItemForestry apatite;
    public final ItemResearchNote researchNote;
    public final ItemAlyzer portableAlyzer;
    public final ItemStack ingotCopper;
    public final ItemStack ingotTin;
    public final ItemStack ingotBronze;
    public final ItemWrench wrench;
    public final ItemPipette pipette;
    public final ItemForestry carton;
    public final ItemForestry brokenBronzePickaxe;
    public final ItemForestry brokenBronzeShovel;
    public final ItemForestryTool bronzePickaxe;
    public final ItemForestryTool bronzeShovel;
    public final ItemAssemblyKit kitShovel;
    public final ItemAssemblyKit kitPickaxe;
    public final ItemForestry sturdyCasing;
    public final ItemForestry hardenedCasing;
    public final ItemForestry impregnatedCasing;
    public final ItemForestry flexibleCasing;
    public final ItemStack gearBronze;
    public final ItemStack gearCopper;
    public final ItemStack gearTin;
    public final ItemSolderingIron solderingIron;
    public final ItemCircuitBoard circuitboards;
    public final ItemElectronTube tubes;
    public final ItemArmorNaturalist spectacles;
    public final ItemForestry peat;
    public final ItemForestry ash;
    public final ItemForestry bituminousPeat;
    public final ItemForestry mouldyWheat;
    public final ItemForestry decayingWheat;
    public final ItemForestry mulch;
    public final ItemForestry iodineCharge;
    public final ItemForestry phosphor;
    public final ItemCraftingMaterial craftingMaterial;
    public final ItemForestry stickImpregnated;
    public final ItemForestry woodPulp;
    public final ItemForestry beeswax;
    public final ItemForestry refractoryWax;
    public final ItemFruit fruits;
    
    public ItemRegistryCore() {
        this.compost = ItemRegistry.registerItem(new ItemForestry(), "fertilizer_bio");
        this.fertilizerCompound = ItemRegistry.registerItem(new ItemFertilizer(), "fertilizer_compound");
        OreDictionary.registerOre("gemApatite", (Item)(this.apatite = ItemRegistry.registerItem(new ItemForestry(), "apatite")));
        this.researchNote = ItemRegistry.registerItem(new ItemResearchNote(), "research_note");
        this.portableAlyzer = ItemRegistry.registerItem(new ItemAlyzer(), "portable_alyzer");
        this.ingotCopper = ItemRegistry.createItemForOreName("ingotCopper", "ingot_copper");
        this.ingotTin = ItemRegistry.createItemForOreName("ingotTin", "ingot_tin");
        this.ingotBronze = ItemRegistry.createItemForOreName("ingotBronze", "ingot_bronze");
        this.wrench = ItemRegistry.registerItem(new ItemWrench(), "wrench");
        this.pipette = ItemRegistry.registerItem(new ItemPipette(), "pipette");
        this.sturdyCasing = ItemRegistry.registerItem(new ItemForestry(), "sturdy_machine");
        this.hardenedCasing = ItemRegistry.registerItem(new ItemForestry(), "hardened_machine");
        this.impregnatedCasing = ItemRegistry.registerItem(new ItemForestry(), "impregnated_casing");
        this.flexibleCasing = ItemRegistry.registerItem(new ItemForestry(), "flexible_casing");
        this.craftingMaterial = ItemRegistry.registerItem(new ItemCraftingMaterial(), "crafting_material");
        this.spectacles = ItemRegistry.registerItem(new ItemArmorNaturalist(), "naturalist_helmet");
        ItemRegistry.registerItem(this.peat = new ItemForestry() {
            public int getItemBurnTime(final ItemStack itemStack) {
                return 2000;
            }
        }, "peat");
        OreDictionary.registerOre("brickPeat", (Item)this.peat);
        OreDictionary.registerOre("dustAsh", (Item)(this.ash = ItemRegistry.registerItem(new ItemForestry(), "ash")));
        ItemRegistry.registerItem(this.bituminousPeat = new ItemForestry() {
            public int getItemBurnTime(final ItemStack itemStack) {
                return 4200;
            }
        }, "bituminous_peat");
        this.gearBronze = ItemRegistry.createItemForOreName("gearBronze", "gear_bronze");
        this.gearCopper = ItemRegistry.createItemForOreName("gearCopper", "gear_copper");
        this.gearTin = ItemRegistry.createItemForOreName("gearTin", "gear_tin");
        this.circuitboards = ItemRegistry.registerItem(new ItemCircuitBoard(), "chipsets");
        this.solderingIron = new ItemSolderingIron();
        this.solderingIron.func_77656_e(5).func_77664_n();
        ItemRegistry.registerItem(this.solderingIron, "soldering_iron");
        this.tubes = ItemRegistry.registerItem(new ItemElectronTube(), "thermionic_tubes");
        this.carton = ItemRegistry.registerItem(new ItemForestry(), "carton");
        this.stickImpregnated = ItemRegistry.registerItem(new ItemForestry(), "oak_stick");
        OreDictionary.registerOre("pulpWood", (Item)(this.woodPulp = ItemRegistry.registerItem(new ItemForestry(), "wood_pulp")));
        this.brokenBronzePickaxe = ItemRegistry.registerItem(new ItemForestry(), "broken_bronze_pickaxe");
        this.brokenBronzeShovel = ItemRegistry.registerItem(new ItemForestry(), "broken_bronze_shovel");
        (this.bronzePickaxe = new ItemForestryTool(new ItemStack((Item)this.brokenBronzePickaxe))).setHarvestLevel("pickaxe", 3);
        ItemRegistry.registerItem(this.bronzePickaxe, "bronze_pickaxe");
        (this.bronzeShovel = new ItemForestryTool(new ItemStack((Item)this.brokenBronzeShovel))).setHarvestLevel("shovel", 3);
        ItemRegistry.registerItem(this.bronzeShovel, "bronze_shovel");
        ItemRegistry.registerItem(this.kitShovel = new ItemAssemblyKit(new ItemStack((Item)this.bronzeShovel)), "kit_shovel");
        ItemRegistry.registerItem(this.kitPickaxe = new ItemAssemblyKit(new ItemStack((Item)this.bronzePickaxe)), "kit_pickaxe");
        this.mouldyWheat = ItemRegistry.registerItem(new ItemForestry(), "mouldy_wheat");
        this.decayingWheat = ItemRegistry.registerItem(new ItemForestry(), "decaying_wheat");
        this.mulch = ItemRegistry.registerItem(new ItemForestry(), "mulch");
        this.iodineCharge = ItemRegistry.registerItem(new ItemForestry(), "iodine_capsule");
        this.phosphor = ItemRegistry.registerItem(new ItemForestry(), "phosphor");
        this.beeswax = ItemRegistry.registerItem(new ItemForestry(), "beeswax");
        if (ModuleHelper.isEnabled("apiculture")) {
            this.beeswax.func_77637_a(Tabs.tabApiculture);
        }
        OreDictionary.registerOre("itemBeeswax", (Item)this.beeswax);
        this.refractoryWax = ItemRegistry.registerItem(new ItemForestry(), "refractory_wax");
        this.fruits = ItemRegistry.registerItem(new ItemFruit(), "fruits");
        for (final ItemFruit.EnumFruit def : ItemFruit.EnumFruit.values()) {
            final ItemStack fruit = new ItemStack((Item)this.fruits, 1, def.ordinal());
            OreDictionary.registerOre(def.getOreDict(), fruit);
            OreDictionary.registerOre("fruitForestry", fruit);
        }
    }
}
