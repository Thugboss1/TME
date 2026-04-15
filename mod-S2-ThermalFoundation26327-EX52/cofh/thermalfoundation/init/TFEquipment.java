// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import cofh.core.item.tool.ItemHorseArmorCore;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemBow;
import net.minecraft.init.Items;
import cofh.core.util.helpers.MathHelper;
import cofh.core.item.tool.ItemShieldCore;
import cofh.core.item.tool.ItemExcavatorCore;
import cofh.core.item.tool.ItemHammerCore;
import cofh.core.item.tool.ItemSickleCore;
import cofh.core.item.tool.ItemShearsCore;
import cofh.core.item.tool.ItemFishingRodCore;
import cofh.core.item.tool.ItemBowCore;
import cofh.core.item.tool.ItemHoeCore;
import cofh.core.item.tool.ItemAxeCore;
import cofh.core.item.tool.ItemPickaxeCore;
import cofh.core.item.tool.ItemShovelCore;
import cofh.core.item.tool.ItemSwordCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import cofh.core.item.ItemArmorCore;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import cofh.core.render.IModelRegister;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.entity.passive.HorseArmorType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;

public class TFEquipment
{
    public static final TFEquipment INSTANCE;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_COPPER;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_TIN;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_SILVER;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_LEAD;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_ALUMINUM;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_NICKEL;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_PLATINUM;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_STEEL;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_ELECTRUM;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_INVAR;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_BRONZE;
    public static final ItemArmor.ArmorMaterial ARMOR_MATERIAL_CONSTANTAN;
    public static final Item.ToolMaterial TOOL_MATERIAL_COPPER;
    public static final Item.ToolMaterial TOOL_MATERIAL_TIN;
    public static final Item.ToolMaterial TOOL_MATERIAL_SILVER;
    public static final Item.ToolMaterial TOOL_MATERIAL_LEAD;
    public static final Item.ToolMaterial TOOL_MATERIAL_ALUMINUM;
    public static final Item.ToolMaterial TOOL_MATERIAL_NICKEL;
    public static final Item.ToolMaterial TOOL_MATERIAL_PLATINUM;
    public static final Item.ToolMaterial TOOL_MATERIAL_STEEL;
    public static final Item.ToolMaterial TOOL_MATERIAL_ELECTRUM;
    public static final Item.ToolMaterial TOOL_MATERIAL_INVAR;
    public static final Item.ToolMaterial TOOL_MATERIAL_BRONZE;
    public static final Item.ToolMaterial TOOL_MATERIAL_CONSTANTAN;
    public static final HorseArmorType HORSE_ARMOR_COPPER;
    public static final HorseArmorType HORSE_ARMOR_TIN;
    public static final HorseArmorType HORSE_ARMOR_SILVER;
    public static final HorseArmorType HORSE_ARMOR_LEAD;
    public static final HorseArmorType HORSE_ARMOR_ALUMINUM;
    public static final HorseArmorType HORSE_ARMOR_NICKEL;
    public static final HorseArmorType HORSE_ARMOR_PLATINUM;
    public static final HorseArmorType HORSE_ARMOR_STEEL;
    public static final HorseArmorType HORSE_ARMOR_ELECTRUM;
    public static final HorseArmorType HORSE_ARMOR_INVAR;
    public static final HorseArmorType HORSE_ARMOR_BRONZE;
    public static final HorseArmorType HORSE_ARMOR_CONSTANTAN;
    
    private TFEquipment() {
    }
    
    public static void preInit() {
        for (final ArmorSet e : ArmorSet.values()) {
            e.preInit();
            ThermalFoundation.proxy.addIModelRegister((IModelRegister)e);
        }
        for (final ToolSet e2 : ToolSet.values()) {
            e2.preInit();
            ThermalFoundation.proxy.addIModelRegister((IModelRegister)e2);
        }
        for (final ToolSetVanilla e3 : ToolSetVanilla.values()) {
            e3.preInit();
            ThermalFoundation.proxy.addIModelRegister((IModelRegister)e3);
        }
        for (final HorseArmor e4 : HorseArmor.values()) {
            e4.preInit();
            ThermalFoundation.proxy.addIModelRegister((IModelRegister)e4);
        }
        MinecraftForge.EVENT_BUS.register((Object)TFEquipment.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final ArmorSet e : ArmorSet.values()) {
            e.initialize();
        }
        for (final ToolSet e2 : ToolSet.values()) {
            e2.initialize();
        }
        for (final ToolSetVanilla e3 : ToolSetVanilla.values()) {
            e3.initialize();
        }
        for (final HorseArmor e4 : HorseArmor.values()) {
            e4.initialize();
        }
    }
    
    static {
        INSTANCE = new TFEquipment();
        ARMOR_MATERIAL_COPPER = EnumHelper.addArmorMaterial("TF:COPPER", "copper_armor", 10, new int[] { 1, 3, 3, 1 }, 8, SoundEvents.field_187725_r, 0.0f);
        ARMOR_MATERIAL_TIN = EnumHelper.addArmorMaterial("TF:TIN", "tin_armor", 8, new int[] { 1, 3, 4, 1 }, 9, SoundEvents.field_187725_r, 0.0f);
        ARMOR_MATERIAL_SILVER = EnumHelper.addArmorMaterial("TF:SILVER", "silver_armor", 8, new int[] { 2, 4, 4, 1 }, 25, SoundEvents.field_187722_q, 0.0f);
        ARMOR_MATERIAL_LEAD = EnumHelper.addArmorMaterial("TF:LEAD", "lead_armor", 12, new int[] { 2, 4, 5, 3 }, 9, SoundEvents.field_187725_r, 0.0f);
        ARMOR_MATERIAL_ALUMINUM = EnumHelper.addArmorMaterial("TF:ALUMINUM", "aluminum_armor", 12, new int[] { 1, 3, 4, 2 }, 14, SoundEvents.field_187722_q, 0.0f);
        ARMOR_MATERIAL_NICKEL = EnumHelper.addArmorMaterial("TF:NICKEL", "nickel_armor", 15, new int[] { 2, 5, 5, 2 }, 18, SoundEvents.field_187725_r, 0.0f);
        ARMOR_MATERIAL_PLATINUM = EnumHelper.addArmorMaterial("TF:PLATINUM", "platinum_armor", 35, new int[] { 3, 6, 8, 3 }, 16, SoundEvents.field_187716_o, 2.0f);
        ARMOR_MATERIAL_STEEL = EnumHelper.addArmorMaterial("TF:STEEL", "steel_armor", 22, new int[] { 2, 5, 7, 2 }, 10, SoundEvents.field_187725_r, 1.0f);
        ARMOR_MATERIAL_ELECTRUM = EnumHelper.addArmorMaterial("TF:ELECTRUM", "electrum_armor", 8, new int[] { 2, 4, 4, 2 }, 30, SoundEvents.field_187722_q, 0.0f);
        ARMOR_MATERIAL_INVAR = EnumHelper.addArmorMaterial("TF:INVAR", "invar_armor", 21, new int[] { 2, 5, 7, 2 }, 12, SoundEvents.field_187725_r, 1.0f);
        ARMOR_MATERIAL_BRONZE = EnumHelper.addArmorMaterial("TF:BRONZE", "bronze_armor", 18, new int[] { 2, 6, 6, 2 }, 10, SoundEvents.field_187725_r, 1.0f);
        ARMOR_MATERIAL_CONSTANTAN = EnumHelper.addArmorMaterial("TF:CONSTANTAN", "constantan_armor", 13, new int[] { 2, 4, 4, 2 }, 12, SoundEvents.field_187725_r, 0.0f);
        TOOL_MATERIAL_COPPER = EnumHelper.addToolMaterial("TF:COPPER", 1, 175, 4.0f, 1.0f, 7);
        TOOL_MATERIAL_TIN = EnumHelper.addToolMaterial("TF:TIN", 1, 150, 4.5f, 1.0f, 7);
        TOOL_MATERIAL_SILVER = EnumHelper.addToolMaterial("TF:SILVER", 1, 75, 6.0f, 1.0f, 25);
        TOOL_MATERIAL_LEAD = EnumHelper.addToolMaterial("TF:LEAD", 1, 100, 5.0f, 1.0f, 9);
        TOOL_MATERIAL_ALUMINUM = EnumHelper.addToolMaterial("TF:ALUMINUM", 1, 225, 10.0f, 1.0f, 14);
        TOOL_MATERIAL_NICKEL = EnumHelper.addToolMaterial("TF:NICKEL", 2, 300, 6.5f, 2.5f, 18);
        TOOL_MATERIAL_PLATINUM = EnumHelper.addToolMaterial("TF:PLATINUM", 4, 1400, 9.0f, 3.5f, 16);
        TOOL_MATERIAL_STEEL = EnumHelper.addToolMaterial("TF:STEEL", 2, 400, 6.5f, 2.5f, 10);
        TOOL_MATERIAL_ELECTRUM = EnumHelper.addToolMaterial("TF:ELECTRUM", 0, 100, 14.0f, 0.5f, 30);
        TOOL_MATERIAL_INVAR = EnumHelper.addToolMaterial("TF:INVAR", 2, 425, 6.5f, 2.5f, 12);
        TOOL_MATERIAL_BRONZE = EnumHelper.addToolMaterial("TF:BRONZE", 2, 325, 6.0f, 2.0f, 10);
        TOOL_MATERIAL_CONSTANTAN = EnumHelper.addToolMaterial("TF:CONSTANTAN", 2, 275, 6.0f, 1.5f, 12);
        HORSE_ARMOR_COPPER = EnumHelper.addHorseArmor("TF:COPPER", "thermalfoundation:textures/horse_armor/copper.png", 4);
        HORSE_ARMOR_TIN = EnumHelper.addHorseArmor("TF:TIN", "thermalfoundation:textures/horse_armor/tin.png", 4);
        HORSE_ARMOR_SILVER = EnumHelper.addHorseArmor("TF:SILVER", "thermalfoundation:textures/horse_armor/silver.png", 8);
        HORSE_ARMOR_LEAD = EnumHelper.addHorseArmor("TF:LEAD", "thermalfoundation:textures/horse_armor/lead.png", 5);
        HORSE_ARMOR_ALUMINUM = EnumHelper.addHorseArmor("TF:ALUMINUM", "thermalfoundation:textures/horse_armor/aluminum.png", 5);
        HORSE_ARMOR_NICKEL = EnumHelper.addHorseArmor("TF:NICKEL", "thermalfoundation:textures/horse_armor/nickel.png", 9);
        HORSE_ARMOR_PLATINUM = EnumHelper.addHorseArmor("TF:PLATINUM", "thermalfoundation:textures/horse_armor/platinum.png", 12);
        HORSE_ARMOR_STEEL = EnumHelper.addHorseArmor("TF:STEEL", "thermalfoundation:textures/horse_armor/steel.png", 9);
        HORSE_ARMOR_ELECTRUM = EnumHelper.addHorseArmor("TF:ELECTRUM", "thermalfoundation:textures/horse_armor/electrum.png", 8);
        HORSE_ARMOR_INVAR = EnumHelper.addHorseArmor("TF:INVAR", "thermalfoundation:textures/horse_armor/invar.png", 9);
        HORSE_ARMOR_BRONZE = EnumHelper.addHorseArmor("TF:BRONZE", "thermalfoundation:textures/horse_armor/bronze.png", 8);
        HORSE_ARMOR_CONSTANTAN = EnumHelper.addHorseArmor("TF:CONSTANTAN", "thermalfoundation:textures/horse_armor/constantan.png", 8);
    }
    
    public enum ArmorSet implements IModelRegister
    {
        COPPER("copper", TFEquipment.ARMOR_MATERIAL_COPPER, "ingotCopper"), 
        TIN("tin", TFEquipment.ARMOR_MATERIAL_TIN, "ingotTin"), 
        SILVER("silver", TFEquipment.ARMOR_MATERIAL_SILVER, "ingotSilver"), 
        LEAD("lead", TFEquipment.ARMOR_MATERIAL_LEAD, "ingotLead"), 
        ALUMINUM("aluminum", TFEquipment.ARMOR_MATERIAL_ALUMINUM, "ingotAluminum"), 
        NICKEL("nickel", TFEquipment.ARMOR_MATERIAL_NICKEL, "ingotNickel"), 
        PLATINUM("platinum", TFEquipment.ARMOR_MATERIAL_PLATINUM, "ingotPlatinum"), 
        STEEL("steel", TFEquipment.ARMOR_MATERIAL_STEEL, "ingotSteel"), 
        ELECTRUM("electrum", TFEquipment.ARMOR_MATERIAL_ELECTRUM, "ingotElectrum"), 
        INVAR("invar", TFEquipment.ARMOR_MATERIAL_INVAR, "ingotInvar"), 
        BRONZE("bronze", TFEquipment.ARMOR_MATERIAL_BRONZE, "ingotBronze"), 
        CONSTANTAN("constantan", TFEquipment.ARMOR_MATERIAL_CONSTANTAN, "ingotConstantan");
        
        public final String name;
        public final String ingot;
        public final ItemArmor.ArmorMaterial ARMOR_MATERIAL;
        public ItemArmorCore itemHelmet;
        public ItemArmorCore itemChestplate;
        public ItemArmorCore itemLegs;
        public ItemArmorCore itemBoots;
        public ItemStack armorHelmet;
        public ItemStack armorChestplate;
        public ItemStack armorLegs;
        public ItemStack armorBoots;
        public boolean[] enable;
        
        private ArmorSet(final String name, final ItemArmor.ArmorMaterial material, final String ingot) {
            this.enable = new boolean[4];
            this.name = name.toLowerCase(Locale.US);
            this.ingot = ingot;
            this.ARMOR_MATERIAL = material;
        }
        
        protected void create() {
            this.itemHelmet = new ItemArmorCore(this.ARMOR_MATERIAL, EntityEquipmentSlot.HEAD);
            this.itemChestplate = new ItemArmorCore(this.ARMOR_MATERIAL, EntityEquipmentSlot.CHEST);
            this.itemLegs = new ItemArmorCore(this.ARMOR_MATERIAL, EntityEquipmentSlot.LEGS);
            this.itemBoots = new ItemArmorCore(this.ARMOR_MATERIAL, EntityEquipmentSlot.FEET);
        }
        
        protected void preInit() {
            final String ARMOR = "thermalfoundation.armor." + this.name;
            final String PATH_ARMOR = "thermalfoundation:textures/armor/";
            final String[] TEXTURE = { "thermalfoundation:textures/armor/" + this.name + "_1.png", "thermalfoundation:textures/armor/" + this.name + "_2.png" };
            final String category = "Equipment.Armor." + StringHelper.titleCase(this.name);
            this.enable[0] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Helmet", true).getBoolean(true);
            this.enable[1] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Chestplate", true).getBoolean(true);
            this.enable[2] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Leggings", true).getBoolean(true);
            this.enable[3] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Boots", true).getBoolean(true);
            for (int i = 0; i < this.enable.length; ++i) {
                final boolean[] enable = this.enable;
                final int n = i;
                enable[n] &= !TFProps.disableAllArmor;
            }
            this.create();
            this.itemHelmet.setArmorTextures(TEXTURE).setRepairIngot(this.ingot).func_77655_b(ARMOR + "Helmet").func_77637_a(ThermalFoundation.tabBasicArmor);
            this.itemHelmet.setShowInCreative(this.enable[0]);
            this.itemHelmet.setRegistryName("armor.helmet_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemHelmet);
            this.itemChestplate.setArmorTextures(TEXTURE).setRepairIngot(this.ingot).func_77655_b(ARMOR + "Chestplate").func_77637_a(ThermalFoundation.tabBasicArmor);
            this.itemChestplate.setShowInCreative(this.enable[1]);
            this.itemChestplate.setRegistryName("armor.plate_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemChestplate);
            this.itemLegs.setArmorTextures(TEXTURE).setRepairIngot(this.ingot).func_77655_b(ARMOR + "Legs").func_77637_a(ThermalFoundation.tabBasicArmor);
            this.itemLegs.setShowInCreative(this.enable[2]);
            this.itemLegs.setRegistryName("armor.legs_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemLegs);
            this.itemBoots.setArmorTextures(TEXTURE).setRepairIngot(this.ingot).func_77655_b(ARMOR + "Boots").func_77637_a(ThermalFoundation.tabBasicArmor);
            this.itemBoots.setShowInCreative(this.enable[3]);
            this.itemBoots.setRegistryName("armor.boots_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemBoots);
            this.armorHelmet = new ItemStack((Item)this.itemHelmet);
            this.armorChestplate = new ItemStack((Item)this.itemChestplate);
            this.armorLegs = new ItemStack((Item)this.itemLegs);
            this.armorBoots = new ItemStack((Item)this.itemBoots);
        }
        
        protected void initialize() {
            if (this.enable[0]) {
                RecipeHelper.addShapedRecipe(this.armorHelmet, new Object[] { "III", "I I", 'I', this.ingot });
            }
            if (this.enable[1]) {
                RecipeHelper.addShapedRecipe(this.armorChestplate, new Object[] { "I I", "III", "III", 'I', this.ingot });
            }
            if (this.enable[2]) {
                RecipeHelper.addShapedRecipe(this.armorLegs, new Object[] { "III", "I I", "I I", 'I', this.ingot });
            }
            if (this.enable[3]) {
                RecipeHelper.addShapedRecipe(this.armorBoots, new Object[] { "I I", "I I", 'I', this.ingot });
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModel(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("thermalfoundation:armor", "type=" + stackName));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels() {
            this.registerModel((Item)this.itemHelmet, "helmet_" + this.name);
            this.registerModel((Item)this.itemChestplate, "chestplate_" + this.name);
            this.registerModel((Item)this.itemLegs, "leggings_" + this.name);
            this.registerModel((Item)this.itemBoots, "boots_" + this.name);
        }
    }
    
    public enum ToolSet implements IModelRegister
    {
        COPPER("copper", TFEquipment.TOOL_MATERIAL_COPPER, "ingotCopper"), 
        TIN("tin", TFEquipment.TOOL_MATERIAL_TIN, "ingotTin"), 
        SILVER("silver", TFEquipment.TOOL_MATERIAL_SILVER, "ingotSilver"), 
        LEAD("lead", TFEquipment.TOOL_MATERIAL_LEAD, "ingotLead"), 
        ALUMINUM("aluminum", TFEquipment.TOOL_MATERIAL_ALUMINUM, "ingotAluminum"), 
        NICKEL("nickel", TFEquipment.TOOL_MATERIAL_NICKEL, "ingotNickel"), 
        PLATINUM("platinum", TFEquipment.TOOL_MATERIAL_PLATINUM, "ingotPlatinum"), 
        STEEL("steel", TFEquipment.TOOL_MATERIAL_STEEL, "ingotSteel"), 
        ELECTRUM("electrum", TFEquipment.TOOL_MATERIAL_ELECTRUM, "ingotElectrum"), 
        INVAR("invar", TFEquipment.TOOL_MATERIAL_INVAR, "ingotInvar"), 
        BRONZE("bronze", TFEquipment.TOOL_MATERIAL_BRONZE, "ingotBronze"), 
        CONSTANTAN("constantan", TFEquipment.TOOL_MATERIAL_CONSTANTAN, "ingotConstantan");
        
        public final String name;
        public final String ingot;
        public final Item.ToolMaterial material;
        private float arrowDamage;
        private float arrowSpeed;
        private float zoomMultiplier;
        private int luckModifier;
        private int speedModifier;
        public ItemSwordCore itemSword;
        public ItemShovelCore itemShovel;
        public ItemPickaxeCore itemPickaxe;
        public ItemAxeCore itemAxe;
        public ItemHoeCore itemHoe;
        public ItemBowCore itemBow;
        public ItemFishingRodCore itemFishingRod;
        public ItemShearsCore itemShears;
        public ItemSickleCore itemSickle;
        public ItemHammerCore itemHammer;
        public ItemExcavatorCore itemExcavator;
        public ItemShieldCore itemShield;
        public ItemStack toolSword;
        public ItemStack toolShovel;
        public ItemStack toolPickaxe;
        public ItemStack toolAxe;
        public ItemStack toolHoe;
        public ItemStack toolBow;
        public ItemStack toolFishingRod;
        public ItemStack toolShears;
        public ItemStack toolSickle;
        public ItemStack toolHammer;
        public ItemStack toolExcavator;
        public ItemStack toolShield;
        public boolean[] enable;
        
        private ToolSet(final String name, final Item.ToolMaterial materialIn, final String ingot) {
            this.zoomMultiplier = 0.15f;
            this.enable = new boolean[12];
            this.name = name.toLowerCase(Locale.US);
            this.ingot = ingot;
            this.material = materialIn;
            this.arrowDamage = this.material.func_78000_c() / 4.0f;
            this.arrowSpeed = this.material.func_77998_b() / 20.0f;
            this.zoomMultiplier = MathHelper.clamp(this.material.func_77998_b() / 30.0f, this.zoomMultiplier, this.zoomMultiplier * 2.0f);
            this.luckModifier = this.material.func_77996_d() / 2;
            this.speedModifier = (int)this.material.func_77998_b() / 3;
        }
        
        protected void create() {
            this.itemSword = new ItemSwordCore(this.material);
            this.itemShovel = new ItemShovelCore(this.material);
            this.itemPickaxe = new ItemPickaxeCore(this.material);
            this.itemAxe = new ItemAxeCore(this.material);
            this.itemHoe = new ItemHoeCore(this.material);
            this.itemBow = new ItemBowCore(this.material);
            this.itemFishingRod = new ItemFishingRodCore(this.material);
            this.itemShears = new ItemShearsCore(this.material);
            this.itemSickle = new ItemSickleCore(this.material);
            this.itemHammer = new ItemHammerCore(this.material);
            this.itemExcavator = new ItemExcavatorCore(this.material);
            this.itemShield = new ItemShieldCore(this.material);
        }
        
        protected void preInit() {
            final String TOOL = "thermalfoundation.tool." + this.name;
            final String category = "Equipment.Tools." + StringHelper.titleCase(this.name);
            this.enable[0] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Sword", true).getBoolean(true);
            this.enable[1] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Shovel", true).getBoolean(true);
            this.enable[2] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Pickaxe", true).getBoolean(true);
            this.enable[3] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Axe", true).getBoolean(true);
            this.enable[4] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Hoe", true).getBoolean(true);
            this.enable[5] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "Bow", true).getBoolean(true) & !TFProps.disableAllBows);
            this.enable[6] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "FishingRod", true).getBoolean(true) & !TFProps.disableAllFishingRods);
            this.enable[7] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "Shears", true).getBoolean(true) & !TFProps.disableAllShears);
            this.enable[8] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Sickle", true).getBoolean(true);
            this.enable[9] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Hammer", true).getBoolean(true);
            this.enable[10] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Excavator", true).getBoolean(true);
            this.enable[11] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "Shield", true).getBoolean(true) & !TFProps.disableAllShields);
            for (int i = 0; i < this.enable.length; ++i) {
                final boolean[] enable = this.enable;
                final int n = i;
                enable[n] &= !TFProps.disableAllTools;
            }
            this.create();
            this.itemSword.setRepairIngot(this.ingot).func_77655_b(TOOL + "Sword").func_77637_a(ThermalFoundation.tabBasicCombat);
            this.itemSword.setShowInCreative(this.enable[0] | TFProps.showDisabledEquipment);
            this.itemSword.setRegistryName("tool.sword_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemSword);
            this.itemShovel.setRepairIngot(this.ingot).func_77655_b(TOOL + "Shovel").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemShovel.setShowInCreative(this.enable[1] | TFProps.showDisabledEquipment);
            this.itemShovel.setRegistryName("tool.shovel_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemShovel);
            this.itemPickaxe.setRepairIngot(this.ingot).func_77655_b(TOOL + "Pickaxe").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemPickaxe.setShowInCreative(this.enable[2] | TFProps.showDisabledEquipment);
            this.itemPickaxe.setRegistryName("tool.pickaxe_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemPickaxe);
            this.itemAxe.setRepairIngot(this.ingot).func_77655_b(TOOL + "Axe").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemAxe.setShowInCreative(this.enable[3] | TFProps.showDisabledEquipment);
            this.itemAxe.setRegistryName("tool.axe_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemAxe);
            this.itemHoe.setRepairIngot(this.ingot).func_77655_b(TOOL + "Hoe").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemHoe.setShowInCreative(this.enable[4] | TFProps.showDisabledEquipment);
            this.itemHoe.setRegistryName("tool.hoe_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemHoe);
            this.itemBow.setRepairIngot(this.ingot).func_77655_b(TOOL + "Bow").func_77637_a(ThermalFoundation.tabBasicCombat);
            this.itemBow.setArrowDamage(this.arrowDamage).setArrowSpeed(this.arrowSpeed).setZoomMultiplier(this.zoomMultiplier);
            this.itemBow.setShowInCreative(this.enable[5] | TFProps.showDisabledEquipment);
            this.itemBow.setRegistryName("tool.bow_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemBow);
            this.itemFishingRod.setRepairIngot(this.ingot).func_77655_b(TOOL + "FishingRod").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemFishingRod.setLuckModifier(this.luckModifier).setSpeedModifier(this.speedModifier);
            this.itemFishingRod.setShowInCreative(this.enable[6]);
            this.itemFishingRod.setRegistryName("tool.fishing_rod_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemFishingRod);
            this.itemShears.setRepairIngot(this.ingot).func_77655_b(TOOL + "Shears").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemShears.setShowInCreative(this.enable[7] | TFProps.showDisabledEquipment);
            this.itemShears.setRegistryName("tool.shears_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemShears);
            this.itemSickle.setRepairIngot(this.ingot).func_77655_b(TOOL + "Sickle").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemSickle.setShowInCreative(this.enable[8] | TFProps.showDisabledEquipment);
            this.itemSickle.setRegistryName("tool.sickle_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemSickle);
            this.itemHammer.setRepairIngot(this.ingot).func_77655_b(TOOL + "Hammer").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemHammer.setShowInCreative(this.enable[9] | TFProps.showDisabledEquipment);
            this.itemHammer.setRegistryName("tool.hammer_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemHammer);
            this.itemExcavator.setRepairIngot(this.ingot).func_77655_b(TOOL + "Excavator").func_77637_a(ThermalFoundation.tabBasicTools);
            this.itemExcavator.setShowInCreative(this.enable[10] | TFProps.showDisabledEquipment);
            this.itemExcavator.setRegistryName("tool.excavator_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemExcavator);
            this.itemShield.setRepairIngot(this.ingot).func_77655_b(TOOL + "Shield").func_77637_a(ThermalFoundation.tabBasicCombat);
            this.itemShield.setShowInCreative(this.enable[11] | TFProps.showDisabledEquipment);
            this.itemShield.setRegistryName("tool.shield_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemShield);
            this.toolSword = new ItemStack((Item)this.itemSword);
            this.toolShovel = new ItemStack((Item)this.itemShovel);
            this.toolPickaxe = new ItemStack((Item)this.itemPickaxe);
            this.toolAxe = new ItemStack((Item)this.itemAxe);
            this.toolHoe = new ItemStack((Item)this.itemHoe);
            this.toolBow = new ItemStack((Item)this.itemBow);
            this.toolFishingRod = new ItemStack((Item)this.itemFishingRod);
            this.toolShears = new ItemStack((Item)this.itemShears);
            this.toolSickle = new ItemStack((Item)this.itemSickle);
            this.toolHammer = new ItemStack((Item)this.itemHammer);
            this.toolExcavator = new ItemStack((Item)this.itemExcavator);
            this.toolShield = new ItemStack((Item)this.itemShield);
        }
        
        protected void initialize() {
            if (this.enable[0]) {
                RecipeHelper.addShapedRecipe(this.toolSword, new Object[] { "I", "I", "S", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[1]) {
                RecipeHelper.addShapedRecipe(this.toolShovel, new Object[] { "I", "S", "S", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[2]) {
                RecipeHelper.addShapedRecipe(this.toolPickaxe, new Object[] { "III", " S ", " S ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[3]) {
                RecipeHelper.addShapedRecipe(this.toolAxe, new Object[] { "II", "IS", " S", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[4]) {
                RecipeHelper.addShapedRecipe(this.toolHoe, new Object[] { "II", " S", " S", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[5]) {
                RecipeHelper.addShapedRecipe(this.toolBow, new Object[] { " I#", "S #", " I#", 'I', this.ingot, 'S', "stickWood", '#', "string" });
            }
            if (this.enable[6]) {
                RecipeHelper.addShapedRecipe(this.toolFishingRod, new Object[] { "  I", " I#", "S #", 'I', this.ingot, 'S', "stickWood", '#', "string" });
            }
            if (this.enable[7]) {
                RecipeHelper.addShapedRecipe(this.toolShears, new Object[] { " I", "I ", 'I', this.ingot });
            }
            if (this.enable[8]) {
                RecipeHelper.addShapedRecipe(this.toolSickle, new Object[] { " I ", "  I", "SI ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[9]) {
                RecipeHelper.addShapedRecipe(this.toolHammer, new Object[] { "III", "ISI", " S ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[10]) {
                RecipeHelper.addShapedRecipe(this.toolExcavator, new Object[] { " I ", "ISI", " S ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[11]) {
                RecipeHelper.addShapedRecipe(this.toolShield, new Object[] { "III", "ISI", " I ", 'I', this.ingot, 'S', Items.field_185159_cQ });
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModel(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("thermalfoundation:tool", "type=" + stackName));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModelOverride(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("thermalfoundation:tool/" + stackName, "inventory"));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels() {
            this.registerModel((Item)this.itemSword, "sword_" + this.name);
            this.registerModel((Item)this.itemShovel, "shovel_" + this.name);
            this.registerModel((Item)this.itemPickaxe, "pickaxe_" + this.name);
            this.registerModel((Item)this.itemAxe, "axe_" + this.name);
            this.registerModel((Item)this.itemHoe, "hoe_" + this.name);
            this.registerModelOverride((Item)this.itemBow, "bow_" + this.name);
            this.registerModelOverride((Item)this.itemFishingRod, "fishing_rod_" + this.name);
            this.registerModel((Item)this.itemShears, "shears_" + this.name);
            this.registerModel((Item)this.itemSickle, "sickle_" + this.name);
            this.registerModel((Item)this.itemHammer, "hammer_" + this.name);
            this.registerModel((Item)this.itemExcavator, "excavator_" + this.name);
            this.registerModelOverride((Item)this.itemShield, "shield_" + this.name);
        }
    }
    
    public enum ToolSetVanilla implements IModelRegister
    {
        WOOD("wood", Item.ToolMaterial.WOOD, "plankWood") {
            @Override
            protected void create() {
                this.itemBow = Items.field_151031_f;
                this.itemFishingRod = Items.field_151112_aM;
                this.itemShears = (ItemShears)new ItemShearsCore(this.material);
                this.itemSickle = new ItemSickleCore(this.material);
                this.itemHammer = new ItemHammerCore(this.material);
                this.itemExcavator = new ItemExcavatorCore(this.material);
                this.itemShield = Items.field_185159_cQ;
            }
        }, 
        STONE("stone", Item.ToolMaterial.STONE, "cobblestone"), 
        IRON("iron", Item.ToolMaterial.IRON, "ingotIron") {
            @Override
            protected void create() {
                this.itemBow = (ItemBow)new ItemBowCore(this.material);
                this.itemFishingRod = (ItemFishingRod)new ItemFishingRodCore(this.material);
                this.itemShears = Items.field_151097_aZ;
                this.itemSickle = new ItemSickleCore(this.material);
                this.itemHammer = new ItemHammerCore(this.material);
                this.itemExcavator = new ItemExcavatorCore(this.material);
                this.itemShield = (Item)new ItemShieldCore(this.material);
            }
        }, 
        DIAMOND("diamond", Item.ToolMaterial.DIAMOND, "gemDiamond"), 
        GOLD("gold", Item.ToolMaterial.GOLD, "ingotGold");
        
        public final String name;
        public final String ingot;
        public final Item.ToolMaterial material;
        private float arrowSpeed;
        private float arrowDamage;
        private float zoomMultiplier;
        private int luckModifier;
        private int speedModifier;
        public ItemBow itemBow;
        public ItemFishingRod itemFishingRod;
        public ItemShears itemShears;
        public ItemSickleCore itemSickle;
        public ItemHammerCore itemHammer;
        public ItemExcavatorCore itemExcavator;
        public Item itemShield;
        public ItemStack toolBow;
        public ItemStack toolFishingRod;
        public ItemStack toolShears;
        public ItemStack toolSickle;
        public ItemStack toolHammer;
        public ItemStack toolExcavator;
        public ItemStack toolShield;
        public boolean[] enable;
        
        private ToolSetVanilla(final String name, final Item.ToolMaterial materialIn, final String ingot) {
            this.zoomMultiplier = 0.15f;
            this.enable = new boolean[7];
            this.name = name.toLowerCase(Locale.US);
            this.ingot = ingot;
            this.material = materialIn;
            this.arrowDamage = this.material.func_78000_c() / 4.0f;
            this.arrowSpeed = this.material.func_77998_b() / 20.0f;
            this.zoomMultiplier = MathHelper.clamp(this.material.func_77998_b() / 30.0f, 0.0f, this.zoomMultiplier * 2.0f);
            this.luckModifier = this.material.func_77996_d() / 2;
            this.speedModifier = (int)this.material.func_77998_b() / 3;
        }
        
        protected void create() {
            this.itemBow = (ItemBow)new ItemBowCore(this.material);
            this.itemFishingRod = (ItemFishingRod)new ItemFishingRodCore(this.material);
            this.itemShears = (ItemShears)new ItemShearsCore(this.material);
            this.itemSickle = new ItemSickleCore(this.material);
            this.itemHammer = new ItemHammerCore(this.material);
            this.itemExcavator = new ItemExcavatorCore(this.material);
            this.itemShield = (Item)new ItemShieldCore(this.material);
        }
        
        protected boolean enableDefault(final ToolSetVanilla type) {
            return type != ToolSetVanilla.WOOD && type != ToolSetVanilla.STONE;
        }
        
        protected void preInit() {
            final String TOOL = "thermalfoundation.tool." + this.name;
            final String category = "Equipment.Tool." + StringHelper.titleCase(this.name);
            if (this != ToolSetVanilla.WOOD) {
                this.enable[0] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "Bow", this.enableDefault(this)).getBoolean(this.enableDefault(this)) & !TFProps.disableAllBows);
                this.enable[1] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "FishingRod", this.enableDefault(this)).getBoolean(this.enableDefault(this)) & !TFProps.disableAllFishingRods);
            }
            if (this != ToolSetVanilla.IRON) {
                this.enable[2] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "Shears", this.enableDefault(this)).getBoolean(this.enableDefault(this)) & !TFProps.disableAllShears);
            }
            this.enable[3] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Sickle", this.enableDefault(this)).getBoolean(this.enableDefault(this));
            this.enable[4] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Hammer", this.enableDefault(this)).getBoolean(this.enableDefault(this));
            this.enable[5] = ThermalFoundation.CONFIG.getConfiguration().get(category, "Excavator", this.enableDefault(this)).getBoolean(this.enableDefault(this));
            if (this != ToolSetVanilla.WOOD) {
                this.enable[6] = (ThermalFoundation.CONFIG.getConfiguration().get(category, "Shield", this.enableDefault(this)).getBoolean(this.enableDefault(this)) & !TFProps.disableAllShields);
            }
            for (int i = 0; i < this.enable.length; ++i) {
                final boolean[] enable = this.enable;
                final int n = i;
                enable[n] &= !TFProps.disableAllTools;
                final boolean[] enable2 = this.enable;
                final int n2 = i;
                enable2[n2] &= !TFProps.disableVanillaTools;
            }
            this.create();
            if (this.itemBow instanceof ItemBowCore) {
                final ItemBowCore itemBow = (ItemBowCore)this.itemBow;
                itemBow.setRepairIngot(this.ingot).func_77655_b(TOOL + "Bow").func_77637_a(CreativeTabs.field_78037_j);
                itemBow.setArrowDamage(this.arrowDamage).setArrowSpeed(this.arrowSpeed).setZoomMultiplier(this.zoomMultiplier);
                itemBow.setShowInCreative(this.enable[0] | TFProps.showDisabledEquipment);
                itemBow.setRegistryName("tool.bow_" + this.name);
                ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBow);
            }
            if (this.itemFishingRod instanceof ItemFishingRodCore) {
                final ItemFishingRodCore itemFishingRod = (ItemFishingRodCore)this.itemFishingRod;
                itemFishingRod.setRepairIngot(this.ingot).func_77655_b(TOOL + "FishingRod").func_77637_a(CreativeTabs.field_78040_i);
                itemFishingRod.setLuckModifier(this.luckModifier).setSpeedModifier(this.speedModifier);
                itemFishingRod.setShowInCreative(this.enable[1] | TFProps.showDisabledEquipment);
                itemFishingRod.setRegistryName("tool.fishing_rod_" + this.name);
                ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemFishingRod);
            }
            if (this.itemShears instanceof ItemShearsCore) {
                final ItemShearsCore itemShears = (ItemShearsCore)this.itemShears;
                itemShears.setRepairIngot(this.ingot).func_77655_b(TOOL + "Shears").func_77637_a(CreativeTabs.field_78040_i);
                itemShears.setShowInCreative(this.enable[2] | TFProps.showDisabledEquipment);
                itemShears.setRegistryName("tool.shears_" + this.name);
                ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemShears);
            }
            this.itemSickle.setRepairIngot(this.ingot).func_77655_b(TOOL + "Sickle").func_77637_a(CreativeTabs.field_78040_i);
            this.itemSickle.setShowInCreative(this.enable[3] | TFProps.showDisabledEquipment);
            this.itemSickle.setRegistryName("tool.sickle_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemSickle);
            this.itemHammer.setRepairIngot(this.ingot).func_77655_b(TOOL + "Hammer").func_77637_a(CreativeTabs.field_78040_i);
            this.itemHammer.setShowInCreative(this.enable[4] | TFProps.showDisabledEquipment);
            this.itemHammer.setRegistryName("tool.hammer_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemHammer);
            this.itemExcavator.setRepairIngot(this.ingot).func_77655_b(TOOL + "Excavator").func_77637_a(CreativeTabs.field_78040_i);
            this.itemExcavator.setShowInCreative(this.enable[5] | TFProps.showDisabledEquipment);
            this.itemExcavator.setRegistryName("tool.excavator_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemExcavator);
            if (this.itemShield instanceof ItemShieldCore) {
                ((ItemShieldCore)this.itemShield).setRepairIngot(this.ingot).func_77655_b(TOOL + "Shield").func_77637_a(CreativeTabs.field_78037_j);
                ((ItemShieldCore)this.itemShield).setShowInCreative(this.enable[6] | TFProps.showDisabledEquipment);
                this.itemShield.setRegistryName("tool.shield_" + this.name);
                ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemShield);
            }
            this.toolBow = new ItemStack((Item)this.itemBow);
            this.toolFishingRod = new ItemStack((Item)this.itemFishingRod);
            this.toolShears = new ItemStack((Item)this.itemShears);
            this.toolSickle = new ItemStack((Item)this.itemSickle);
            this.toolHammer = new ItemStack((Item)this.itemHammer);
            this.toolExcavator = new ItemStack((Item)this.itemExcavator);
            this.toolShield = new ItemStack(this.itemShield);
        }
        
        protected void initialize() {
            if (this.enable[0]) {
                RecipeHelper.addShapedRecipe(this.toolBow, new Object[] { " I#", "S #", " I#", 'I', this.ingot, 'S', "stickWood", '#', "string" });
            }
            if (this.enable[1]) {
                RecipeHelper.addShapedRecipe(this.toolFishingRod, new Object[] { "  I", " I#", "S #", 'I', this.ingot, 'S', "stickWood", '#', "string" });
            }
            if (this.enable[2]) {
                RecipeHelper.addShapedRecipe(this.toolShears, new Object[] { " I", "I ", 'I', this.ingot });
            }
            if (this.enable[3]) {
                RecipeHelper.addShapedRecipe(this.toolSickle, new Object[] { " I ", "  I", "SI ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[4]) {
                RecipeHelper.addShapedRecipe(this.toolHammer, new Object[] { "III", "ISI", " S ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[5]) {
                RecipeHelper.addShapedRecipe(this.toolExcavator, new Object[] { " I ", "ISI", " S ", 'I', this.ingot, 'S', "stickWood" });
            }
            if (this.enable[6]) {
                RecipeHelper.addShapedRecipe(this.toolShield, new Object[] { "III", "ISI", " I ", 'I', this.ingot, 'S', Items.field_185159_cQ });
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModel(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("thermalfoundation:tool", "type=" + stackName));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModelOverride(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("thermalfoundation:tool/" + stackName, "inventory"));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels() {
            if (this.itemBow instanceof ItemBowCore) {
                this.registerModelOverride((Item)this.itemBow, "bow_" + this.name);
            }
            if (this.itemFishingRod instanceof ItemFishingRodCore) {
                this.registerModelOverride((Item)this.itemFishingRod, "fishing_rod_" + this.name);
            }
            if (this.itemShears instanceof ItemShearsCore) {
                this.registerModel((Item)this.itemShears, "shears_" + this.name);
            }
            this.registerModel((Item)this.itemSickle, "sickle_" + this.name);
            this.registerModel((Item)this.itemHammer, "hammer_" + this.name);
            this.registerModel((Item)this.itemExcavator, "excavator_" + this.name);
            if (this.itemShield instanceof ItemShieldCore) {
                this.registerModelOverride(this.itemShield, "shield_" + this.name);
            }
        }
    }
    
    public enum HorseArmor implements IModelRegister
    {
        COPPER("copper", TFEquipment.HORSE_ARMOR_COPPER, "ingotCopper"), 
        TIN("tin", TFEquipment.HORSE_ARMOR_TIN, "ingotTin"), 
        SILVER("silver", TFEquipment.HORSE_ARMOR_SILVER, "ingotSilver"), 
        LEAD("lead", TFEquipment.HORSE_ARMOR_LEAD, "ingotLead"), 
        ALUMINUM("aluminum", TFEquipment.HORSE_ARMOR_ALUMINUM, "ingotAluminum"), 
        NICKEL("nickel", TFEquipment.HORSE_ARMOR_NICKEL, "ingotNickel"), 
        PLATINUM("platinum", TFEquipment.HORSE_ARMOR_PLATINUM, "ingotPlatinum"), 
        STEEL("steel", TFEquipment.HORSE_ARMOR_STEEL, "ingotSteel"), 
        ELECTRUM("electrum", TFEquipment.HORSE_ARMOR_ELECTRUM, "ingotElectrum"), 
        INVAR("invar", TFEquipment.HORSE_ARMOR_INVAR, "ingotInvar"), 
        BRONZE("bronze", TFEquipment.HORSE_ARMOR_BRONZE, "ingotBronze"), 
        CONSTANTAN("constantan", TFEquipment.HORSE_ARMOR_CONSTANTAN, "ingotConstantan");
        
        public final String name;
        public final String ingot;
        public final HorseArmorType ARMOR_TYPE;
        public ItemHorseArmorCore itemArmor;
        public ItemStack armor;
        public boolean enable;
        
        private HorseArmor(final String name, final HorseArmorType type, final String ingot) {
            this.name = name.toLowerCase(Locale.US);
            this.ingot = ingot;
            this.ARMOR_TYPE = type;
        }
        
        protected void preInit() {
            final String ARMOR = "thermalfoundation.horseArmor." + this.name;
            final String category = "Items.HorseArmor";
            this.enable = ThermalFoundation.CONFIG.getConfiguration().get(category, StringHelper.titleCase(this.name), true).getBoolean(true);
            this.enable &= TFProps.enableHorseArmorCrafting;
            this.itemArmor = new ItemHorseArmorCore(this.ARMOR_TYPE);
            this.itemArmor.func_77655_b(ARMOR).func_77637_a(CreativeTabs.field_78026_f);
            this.itemArmor.setShowInCreative(this.enable);
            this.itemArmor.setRegistryName("horse_armor_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemArmor);
            this.armor = new ItemStack((Item)this.itemArmor);
        }
        
        protected void initialize() {
            if (this.enable) {
                RecipeHelper.addShapedRecipe(this.armor, new Object[] { "I I", "LCL", "I I", 'C', "blockWool", 'L', Items.field_151116_aA, 'I', this.ingot });
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModel(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("thermalfoundation:horse_armor", "type=" + stackName));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels() {
            this.registerModel((Item)this.itemArmor, "horse_armor_" + this.name);
        }
    }
}
