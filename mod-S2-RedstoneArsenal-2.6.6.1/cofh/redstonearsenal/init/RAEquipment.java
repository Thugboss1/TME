// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.init;

import cofh.redstonearsenal.item.tool.ItemShieldFlux;
import cofh.redstonearsenal.item.tool.ItemExcavatorFlux;
import cofh.redstonearsenal.item.tool.ItemHammerFlux;
import cofh.redstonearsenal.item.tool.ItemSickleFlux;
import cofh.redstonearsenal.item.tool.ItemFishingRodFlux;
import cofh.redstonearsenal.item.tool.ItemBowFlux;
import cofh.redstonearsenal.item.tool.ItemAxeFlux;
import cofh.redstonearsenal.item.tool.ItemPickaxeFlux;
import cofh.redstonearsenal.item.tool.ItemShovelFlux;
import cofh.redstonearsenal.item.tool.ItemSwordFlux;
import cofh.redstonearsenal.item.tool.ItemBattleWrenchFlux;
import cofh.redstonearsenal.item.tool.ItemWrenchFlux;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import cofh.core.util.helpers.RecipeHelper;
import cofh.redstonearsenal.item.ItemMaterial;
import cofh.core.util.helpers.EnergyHelper;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import cofh.redstonearsenal.item.armor.ItemArmorFlux;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import cofh.core.render.IModelRegister;
import cofh.redstonearsenal.RedstoneArsenal;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;

public class RAEquipment
{
    public static final RAEquipment INSTANCE;
    public static ItemArmor.ArmorMaterial armorMaterialFlux;
    public static Item.ToolMaterial toolMaterialFlux;
    
    private RAEquipment() {
    }
    
    public static void preInit() {
        for (final ArmorSet e : ArmorSet.values()) {
            e.preInit();
            RedstoneArsenal.proxy.addIModelRegister((IModelRegister)e);
        }
        for (final ToolSet e2 : ToolSet.values()) {
            e2.preInit();
            RedstoneArsenal.proxy.addIModelRegister((IModelRegister)e2);
        }
        MinecraftForge.EVENT_BUS.register((Object)RAEquipment.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        for (final ArmorSet e : ArmorSet.values()) {
            e.initialize();
        }
        for (final ToolSet e2 : ToolSet.values()) {
            e2.initialize();
        }
    }
    
    static {
        INSTANCE = new RAEquipment();
        int helm = 3;
        int legs = 6;
        int chest = 8;
        int boots = 3;
        int harvestLevel = 4;
        float efficiency = 8.0f;
        String category = "Equipment.Armor";
        String comment = "Adjust this value to set the default protection provided by the Flux-Infused Boots.";
        boots = RedstoneArsenal.CONFIG.getConfiguration().getInt("BootsProtection", category, boots, 1, 10, comment);
        comment = "Adjust this value to set the default protection provided by the Flux-Infused Leggings.";
        legs = RedstoneArsenal.CONFIG.getConfiguration().getInt("LegsProtection", category, legs, 1, 10, comment);
        comment = "Adjust this value to set the default protection provided by the Flux-Infused Chestplate.";
        chest = RedstoneArsenal.CONFIG.getConfiguration().getInt("ChestProtection", category, chest, 1, 10, comment);
        comment = "Adjust this value to set the default protection provided by the Flux-Infused Helmet.";
        helm = RedstoneArsenal.CONFIG.getConfiguration().getInt("HelmProtection", category, helm, 1, 10, comment);
        category = "Equipment.Tools";
        comment = "Adjust this value to set the default harvest level of Flux-Infused Tools.";
        harvestLevel = RedstoneArsenal.CONFIG.getConfiguration().getInt("HarvestLevel", category, harvestLevel, 0, 10, comment);
        comment = "Adjust this value to set the default efficiency (mining speed) of Flux-Infused Tools";
        efficiency = RedstoneArsenal.CONFIG.getConfiguration().getFloat("Efficiency", category, efficiency, 2.0f, 32.0f, comment);
        RAEquipment.armorMaterialFlux = EnumHelper.addArmorMaterial("RA:FLUXELECTRUM", "flux_armor", 100, new int[] { boots, legs, chest, helm }, 20, SoundEvents.field_187725_r, 2.0f);
        RAEquipment.toolMaterialFlux = EnumHelper.addToolMaterial("RA:FLUXELECTRUM", harvestLevel, 100, efficiency, 0.0f, 25);
    }
    
    public enum ArmorSet implements IModelRegister
    {
        FLUX("flux", RAEquipment.armorMaterialFlux);
        
        private final String name;
        private final ItemArmor.ArmorMaterial ARMOR_MATERIAL;
        public ItemArmorFlux itemHelmet;
        public ItemArmorFlux itemPlate;
        public ItemArmorFlux itemLegs;
        public ItemArmorFlux itemBoots;
        public ItemStack armorHelmet;
        public ItemStack armorPlate;
        public ItemStack armorLegs;
        public ItemStack armorBoots;
        public boolean[] enable;
        
        private ArmorSet(final String name, final ItemArmor.ArmorMaterial material) {
            this.enable = new boolean[4];
            this.name = name.toLowerCase(Locale.US);
            this.ARMOR_MATERIAL = material;
        }
        
        protected void create() {
            this.itemHelmet = new ItemArmorFlux(this.ARMOR_MATERIAL, EntityEquipmentSlot.HEAD);
            this.itemPlate = new ItemArmorFlux(this.ARMOR_MATERIAL, EntityEquipmentSlot.CHEST);
            this.itemLegs = new ItemArmorFlux(this.ARMOR_MATERIAL, EntityEquipmentSlot.LEGS);
            this.itemBoots = new ItemArmorFlux(this.ARMOR_MATERIAL, EntityEquipmentSlot.FEET);
        }
        
        protected void preInit() {
            final String ARMOR = "redstonearsenal.armor." + this.name;
            final String PATH_ARMOR = "redstonearsenal:textures/armor/";
            final String[] TEXTURE = { "redstonearsenal:textures/armor/" + this.name + "_1.png", "redstonearsenal:textures/armor/" + this.name + "_2.png" };
            final String category = "Equipment.Armor." + StringHelper.titleCase(this.name);
            this.enable[0] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Helmet", true).getBoolean(true);
            this.enable[1] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Chestplate", true).getBoolean(true);
            this.enable[2] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Leggings", true).getBoolean(true);
            this.enable[3] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Boots", true).getBoolean(true);
            this.create();
            this.itemHelmet.setArmorTextures(TEXTURE).func_77655_b(ARMOR + "Helmet").func_77637_a(RedstoneArsenal.tabBasicArmor);
            this.itemHelmet.setShowInCreative(this.enable[0]);
            this.itemHelmet.setRegistryName("armor.helmet_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemHelmet);
            this.itemPlate.setArmorTextures(TEXTURE).func_77655_b(ARMOR + "Plate").func_77637_a(RedstoneArsenal.tabBasicArmor);
            this.itemPlate.setShowInCreative(this.enable[1]);
            this.itemPlate.setRegistryName("armor.plate_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemPlate);
            this.itemLegs.setArmorTextures(TEXTURE).func_77655_b(ARMOR + "Legs").func_77637_a(RedstoneArsenal.tabBasicArmor);
            this.itemLegs.setShowInCreative(this.enable[2]);
            this.itemLegs.setRegistryName("armor.legs_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemLegs);
            this.itemBoots.setArmorTextures(TEXTURE).func_77655_b(ARMOR + "Boots").func_77637_a(RedstoneArsenal.tabBasicArmor);
            this.itemBoots.setShowInCreative(this.enable[3]);
            this.itemBoots.setRegistryName("armor.boots_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemBoots);
            this.armorHelmet = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemHelmet), 0);
            this.armorPlate = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemPlate), 0);
            this.armorLegs = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemLegs), 0);
            this.armorBoots = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemBoots), 0);
        }
        
        protected void initialize() {
            if (this.enable[0]) {
                RecipeHelper.addShapedRecipe(this.armorHelmet, new Object[] { "III", "I I", 'I', ItemMaterial.plateArmorFlux });
            }
            if (this.enable[1]) {
                RecipeHelper.addShapedRecipe(this.armorPlate, new Object[] { "I I", "III", "III", 'I', ItemMaterial.plateArmorFlux });
            }
            if (this.enable[2]) {
                RecipeHelper.addShapedRecipe(this.armorLegs, new Object[] { "III", "I I", "I I", 'I', ItemMaterial.plateArmorFlux });
            }
            if (this.enable[3]) {
                RecipeHelper.addShapedRecipe(this.armorBoots, new Object[] { "I I", "I I", 'I', ItemMaterial.plateArmorFlux });
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModel(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("redstonearsenal:armor", "type=" + stackName));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels() {
            this.registerModel((Item)this.itemHelmet, "helmet_" + this.name);
            this.registerModel((Item)this.itemPlate, "chestplate_" + this.name);
            this.registerModel((Item)this.itemLegs, "leggings_" + this.name);
            this.registerModel((Item)this.itemBoots, "boots_" + this.name);
        }
    }
    
    public enum ToolSet implements IModelRegister
    {
        FLUX("flux", RAEquipment.toolMaterialFlux);
        
        private final String name;
        private final Item.ToolMaterial TOOL_MATERIAL;
        private float arrowDamage;
        private float arrowSpeed;
        private float zoomMultiplier;
        private int luckModifier;
        private int speedModifier;
        public ItemWrenchFlux itemWrench;
        public ItemBattleWrenchFlux itemBattleWrench;
        public ItemSwordFlux itemSword;
        public ItemShovelFlux itemShovel;
        public ItemPickaxeFlux itemPickaxe;
        public ItemAxeFlux itemAxe;
        public ItemBowFlux itemBow;
        public ItemFishingRodFlux itemFishingRod;
        public ItemSickleFlux itemSickle;
        public ItemHammerFlux itemHammer;
        public ItemExcavatorFlux itemExcavator;
        public ItemShieldFlux itemShield;
        public ItemStack toolWrench;
        public ItemStack toolBattleWrench;
        public ItemStack toolSword;
        public ItemStack toolShovel;
        public ItemStack toolPickaxe;
        public ItemStack toolAxe;
        public ItemStack toolBow;
        public ItemStack toolFishingRod;
        public ItemStack toolSickle;
        public ItemStack toolHammer;
        public ItemStack toolExcavator;
        public ItemStack toolShield;
        public boolean[] enable;
        
        private ToolSet(final String name, final Item.ToolMaterial material) {
            this.arrowDamage = 0.5f;
            this.arrowSpeed = 0.5f;
            this.zoomMultiplier = 0.35f;
            this.luckModifier = 1;
            this.speedModifier = 1;
            this.enable = new boolean[12];
            this.name = name.toLowerCase(Locale.US);
            this.TOOL_MATERIAL = material;
        }
        
        protected void create() {
            this.itemWrench = new ItemWrenchFlux(this.TOOL_MATERIAL);
            this.itemBattleWrench = new ItemBattleWrenchFlux(this.TOOL_MATERIAL);
            this.itemSword = new ItemSwordFlux(this.TOOL_MATERIAL);
            this.itemShovel = new ItemShovelFlux(this.TOOL_MATERIAL);
            this.itemPickaxe = new ItemPickaxeFlux(this.TOOL_MATERIAL);
            this.itemAxe = new ItemAxeFlux(this.TOOL_MATERIAL);
            this.itemBow = new ItemBowFlux(this.TOOL_MATERIAL);
            this.itemFishingRod = new ItemFishingRodFlux(this.TOOL_MATERIAL);
            this.itemSickle = new ItemSickleFlux(this.TOOL_MATERIAL);
            this.itemHammer = new ItemHammerFlux(this.TOOL_MATERIAL);
            this.itemExcavator = new ItemExcavatorFlux(this.TOOL_MATERIAL);
            this.itemShield = new ItemShieldFlux(this.TOOL_MATERIAL);
        }
        
        protected void preInit() {
            final String TOOL = "redstonearsenal.tool." + this.name;
            final String category = "Equipment.Tools." + StringHelper.titleCase(this.name);
            this.enable[0] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Wrench", true).getBoolean(true);
            this.enable[1] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "BattleWrench", true).getBoolean(true);
            this.enable[2] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Sword", true).getBoolean(true);
            this.enable[3] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Shovel", true).getBoolean(true);
            this.enable[4] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Pickaxe", true).getBoolean(true);
            this.enable[5] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Axe", true).getBoolean(true);
            this.enable[6] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Bow", true).getBoolean(true);
            this.enable[7] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "FishingRod", true).getBoolean(true);
            this.enable[8] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Sickle", true).getBoolean(true);
            this.enable[9] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Hammer", true).getBoolean(true);
            this.enable[10] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Excavator", true).getBoolean(true);
            this.enable[11] = RedstoneArsenal.CONFIG.getConfiguration().get(category, "Shield", true).getBoolean(true);
            this.create();
            this.itemWrench.func_77655_b(TOOL + "Wrench").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemWrench.setShowInCreative(this.enable[0]);
            this.itemWrench.setRegistryName("tool.wrench_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemWrench);
            this.itemBattleWrench.func_77655_b(TOOL + "BattleWrench").func_77637_a(RedstoneArsenal.tabBasicCombat);
            this.itemBattleWrench.setShowInCreative(this.enable[1]);
            this.itemBattleWrench.setRegistryName("tool.battlewrench_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemBattleWrench);
            this.itemSword.func_77655_b(TOOL + "Sword").func_77637_a(RedstoneArsenal.tabBasicCombat);
            this.itemSword.setShowInCreative(this.enable[2]);
            this.itemSword.setRegistryName("tool.sword_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemSword);
            this.itemShovel.func_77655_b(TOOL + "Shovel").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemShovel.setShowInCreative(this.enable[3]);
            this.itemShovel.setRegistryName("tool.shovel_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemShovel);
            this.itemPickaxe.func_77655_b(TOOL + "Pickaxe").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemPickaxe.setShowInCreative(this.enable[4]);
            this.itemPickaxe.setRegistryName("tool.pickaxe_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemPickaxe);
            this.itemAxe.func_77655_b(TOOL + "Axe").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemAxe.setShowInCreative(this.enable[5]);
            this.itemAxe.setRegistryName("tool.axe_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemAxe);
            this.itemBow.func_77655_b(TOOL + "Bow").func_77637_a(RedstoneArsenal.tabBasicCombat);
            this.itemBow.setArrowDamage(this.arrowDamage).setArrowSpeed(this.arrowSpeed).setZoomMultiplier(this.zoomMultiplier);
            this.itemBow.setShowInCreative(this.enable[6]);
            this.itemBow.setRegistryName("tool.bow_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemBow);
            this.itemFishingRod.func_77655_b(TOOL + "FishingRod").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemFishingRod.setLuckModifier(this.luckModifier).setSpeedModifier(this.speedModifier);
            this.itemFishingRod.setShowInCreative(this.enable[7]);
            this.itemFishingRod.setRegistryName("tool.fishing_rod_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemFishingRod);
            this.itemSickle.func_77655_b(TOOL + "Sickle").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemSickle.setShowInCreative(this.enable[8]);
            this.itemSickle.setRegistryName("tool.sickle_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemSickle);
            this.itemHammer.func_77655_b(TOOL + "Hammer").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemHammer.setShowInCreative(this.enable[9]);
            this.itemHammer.setRegistryName("tool.hammer_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemHammer);
            this.itemExcavator.func_77655_b(TOOL + "Excavator").func_77637_a(RedstoneArsenal.tabBasicTools);
            this.itemExcavator.setShowInCreative(this.enable[10]);
            this.itemExcavator.setRegistryName("tool.excavator_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemExcavator);
            this.itemShield.func_77655_b(TOOL + "Shield").func_77637_a(RedstoneArsenal.tabBasicCombat);
            this.itemShield.setShowInCreative(this.enable[11]);
            this.itemShield.setRegistryName("tool.shield_" + this.name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)this.itemShield);
            this.toolWrench = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemWrench), 0);
            this.toolBattleWrench = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemBattleWrench), 0);
            this.toolSword = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemSword), 0);
            this.toolShovel = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemShovel), 0);
            this.toolPickaxe = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemPickaxe), 0);
            this.toolAxe = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemAxe), 0);
            this.toolBow = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemBow), 0);
            this.toolFishingRod = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemFishingRod), 0);
            this.toolSickle = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemSickle), 0);
            this.toolHammer = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemHammer), 0);
            this.toolExcavator = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemExcavator), 0);
            this.toolShield = EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this.itemShield), 0);
        }
        
        protected void initialize() {
            if (this.enable[0]) {
                RecipeHelper.addShapedRecipe(this.toolWrench, new Object[] { "I I", " R ", " I ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[1]) {
                RecipeHelper.addShapedRecipe(this.toolBattleWrench, new Object[] { "I I", " G ", " R ", 'I', "ingotElectrumFlux", 'G', "gearElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[2]) {
                RecipeHelper.addShapedRecipe(this.toolSword, new Object[] { " I ", " I ", " R ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[3]) {
                RecipeHelper.addShapedRecipe(this.toolShovel, new Object[] { " I ", " R ", " R ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[4]) {
                RecipeHelper.addShapedRecipe(this.toolPickaxe, new Object[] { "III", " R ", " R ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[5]) {
                RecipeHelper.addShapedRecipe(this.toolAxe, new Object[] { "II ", "IR ", " R ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[6]) {
                RecipeHelper.addShapedRecipe(this.toolBow, new Object[] { " IS", "R S", " IS", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux, 'S', "string" });
            }
            if (this.enable[7]) {
                RecipeHelper.addShapedRecipe(this.toolFishingRod, new Object[] { "  I", " IS", "R S", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux, 'S', "string" });
            }
            if (this.enable[8]) {
                RecipeHelper.addShapedRecipe(this.toolSickle, new Object[] { " I ", "  I", "RI ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[9]) {
                RecipeHelper.addShapedRecipe(this.toolHammer, new Object[] { "III", "IRI", " R ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[10]) {
                RecipeHelper.addShapedRecipe(this.toolExcavator, new Object[] { " I ", "IRI", " R ", 'I', "ingotElectrumFlux", 'R', ItemMaterial.rodObsidianFlux });
            }
            if (this.enable[11]) {
                RecipeHelper.addShapedRecipe(this.toolShield, new Object[] { "IRI", "III", " I ", 'I', "ingotElectrumFlux", 'R', "gemCrystalFlux" });
            }
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModel(final Item item, final String stackName) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("redstonearsenal:tool/" + stackName, "inventory"));
        }
        
        @SideOnly(Side.CLIENT)
        public void registerModels() {
            this.registerModel((Item)this.itemWrench, "wrench_" + this.name);
            this.registerModel((Item)this.itemBattleWrench, "battle_wrench_" + this.name);
            this.registerModel((Item)this.itemSword, "sword_" + this.name);
            this.registerModel((Item)this.itemShovel, "shovel_" + this.name);
            this.registerModel((Item)this.itemPickaxe, "pickaxe_" + this.name);
            this.registerModel((Item)this.itemAxe, "axe_" + this.name);
            this.registerModel((Item)this.itemBow, "bow_" + this.name);
            this.registerModel((Item)this.itemFishingRod, "fishing_rod_" + this.name);
            this.registerModel((Item)this.itemSickle, "sickle_" + this.name);
            this.registerModel((Item)this.itemHammer, "hammer_" + this.name);
            this.registerModel((Item)this.itemExcavator, "excavator_" + this.name);
            this.registerModel((Item)this.itemShield, "shield_" + this.name);
        }
    }
}
