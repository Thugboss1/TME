// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

import net.minecraft.item.EnumRarity;
import cofh.thermalfoundation.item.ItemFertilizer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.ServerHelper;
import cofh.api.core.IAugmentable;
import cofh.api.core.ISecurable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.api.item.IAugmentItem;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemAugment extends ItemMulti implements IInitializer, IAugmentItem
{
    private Int2ObjectOpenHashMap<AugmentEntry> augmentMap;
    public static ItemStack fluidStorage;
    public static ItemStack energyStorage;
    public static ItemStack enderReception;
    public static ItemStack enderTransmission;
    public static ItemStack machinePower;
    public static ItemStack machineSecondary;
    public static ItemStack machineSecondaryNull;
    public static ItemStack machineEssenceCrystals;
    public static ItemStack machineFurnaceFood;
    public static ItemStack machineFurnaceOre;
    public static ItemStack machineFurnacePyrolysis;
    public static ItemStack machinePulverizerGeode;
    public static ItemStack machinePulverizerPetrotheum;
    public static ItemStack machineSawmillTapper;
    public static ItemStack machineSmelterPyrotheum;
    public static ItemStack machineSmelterFlux;
    public static ItemStack machineInsolatorFertilizer;
    public static ItemStack machineInsolatorTree;
    public static ItemStack machineInsolatorMonoculture;
    public static ItemStack machineCompactorCoin;
    public static ItemStack machineCompactorGear;
    public static ItemStack machineCrucibleLava;
    public static ItemStack machineCrucibleAlloy;
    public static ItemStack machineRefineryFossil;
    public static ItemStack machineRefineryBio;
    public static ItemStack machineRefineryPotion;
    public static ItemStack machineChargerThroughput;
    public static ItemStack machineChargerRepair;
    public static ItemStack machineChargerWireless;
    public static ItemStack machineCentrifugeMobs;
    public static ItemStack machineCrafterInput;
    public static ItemStack machineCrafterTank;
    public static ItemStack machineBrewerReagent;
    public static ItemStack machineEnchanterEmpowered;
    public static ItemStack machineExtruderNoWater;
    public static ItemStack machineExtruderSedimentary;
    public static ItemStack dynamoPower;
    public static ItemStack dynamoEfficiency;
    public static ItemStack dynamoCoilDuct;
    public static ItemStack dynamoThrottle;
    public static ItemStack dynamoBoiler;
    public static ItemStack dynamoSteamTurbine;
    public static ItemStack dynamoMagmaticCoolant;
    public static ItemStack dynamoCompressionCoolant;
    public static ItemStack dynamoCompressionFuel;
    public static ItemStack dynamoCompressionBiofuel;
    public static ItemStack dynamoReactantElemental;
    public static ItemStack dynamoEnervationEnchant;
    public static ItemStack dynamoNumismaticGem;
    public static ItemStack apparatusDepth;
    public static ItemStack apparatusRadius;
    public static ItemStack apparatusBreakerFluid;
    public static ItemStack apparatusCollectorEntity;
    
    public ItemAugment() {
        super("thermalexpansion");
        this.augmentMap = (Int2ObjectOpenHashMap<AugmentEntry>)new Int2ObjectOpenHashMap();
        this.func_77655_b("augment");
        this.func_77637_a(ThermalExpansion.tabUtils);
    }
    
    public String func_77653_i(final ItemStack stack) {
        return StringHelper.localize("info.thermalexpansion.augment.0") + ": " + super.func_77653_i(stack);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final IAugmentItem.AugmentType type = this.getAugmentType(stack);
        final String id = this.getAugmentIdentifier(stack);
        if (id.isEmpty()) {
            return;
        }
        int i = 0;
        for (String line = "info.thermalexpansion.augment." + id + "." + i; StringHelper.canLocalize(line); line = "info.thermalexpansion.augment." + id + "." + i) {
            tooltip.add(StringHelper.localize(line));
            ++i;
        }
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        i = 0;
        for (String line = "info.thermalexpansion.augment." + id + ".a." + i; StringHelper.canLocalize(line); line = "info.thermalexpansion.augment." + id + ".a." + i) {
            tooltip.add("§a" + StringHelper.localize(line));
            ++i;
        }
        i = 0;
        for (String line = "info.thermalexpansion.augment." + id + ".b." + i; StringHelper.canLocalize(line); line = "info.thermalexpansion.augment." + id + ".b." + i) {
            tooltip.add("§4" + StringHelper.localize(line));
            ++i;
        }
        i = 0;
        for (String line = "info.thermalexpansion.augment." + id + ".c." + i; StringHelper.canLocalize(line); line = "info.thermalexpansion.augment." + id + ".c." + i) {
            tooltip.add("§e" + StringHelper.localize(line));
            ++i;
        }
        switch (type) {
            case MODE: {
                tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.augment.noticeMode"));
                break;
            }
            case ENDER: {
                tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.augment.noticeEnder"));
                break;
            }
            case CREATIVE: {
                tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.augment.noticeCreative"));
                break;
            }
        }
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!block.hasTileEntity(state)) {
            return EnumActionResult.PASS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISecurable && !((ISecurable)tile).canPlayerAccess(player)) {
            return EnumActionResult.PASS;
        }
        if (tile instanceof IAugmentable) {
            if (((IAugmentable)tile).getAugmentSlots().length <= 0) {
                return EnumActionResult.PASS;
            }
            if (ServerHelper.isServerWorld(world)) {
                if (((IAugmentable)tile).installAugment(stack)) {
                    if (!player.field_71075_bZ.field_75098_d) {
                        stack.func_190918_g(1);
                    }
                    player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187692_g, SoundCategory.PLAYERS, 0.4f, 0.8f);
                    ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.thermalfoundation.augment.install.success", new Object[0]));
                }
                else {
                    ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.thermalfoundation.augment.install.failure", new Object[0]));
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public IAugmentItem.AugmentType getAugmentType(final ItemStack stack) {
        if (!this.augmentMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return IAugmentItem.AugmentType.CREATIVE;
        }
        return ((AugmentEntry)this.augmentMap.get(ItemHelper.getItemDamage(stack))).type;
    }
    
    public String getAugmentIdentifier(final ItemStack stack) {
        if (!this.augmentMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return "";
        }
        return ((AugmentEntry)this.augmentMap.get(ItemHelper.getItemDamage(stack))).identifier;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("augment"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemAugment.machinePower = this.addAugmentItem(128, "machinePower");
        ItemAugment.machineSecondary = this.addAugmentItem(129, "machineSecondary");
        ItemAugment.machineSecondaryNull = this.addAugmentItem(130, "machineSecondaryNull", IAugmentItem.AugmentType.ADVANCED);
        ItemAugment.machineFurnaceFood = this.addAugmentItem(256, "machineFurnaceFood", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineFurnaceOre = this.addAugmentItem(257, "machineFurnaceOre", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineFurnacePyrolysis = this.addAugmentItem(258, "machineFurnacePyrolysis", IAugmentItem.AugmentType.MODE);
        ItemAugment.machinePulverizerPetrotheum = this.addAugmentItem(273, "machinePulverizerPetrotheum", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineSawmillTapper = this.addAugmentItem(288, "machineSawmillTapper", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineSmelterFlux = this.addAugmentItem(303, "machineSmelterFlux");
        ItemAugment.machineSmelterPyrotheum = this.addAugmentItem(304, "machineSmelterPyrotheum", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineInsolatorFertilizer = this.addAugmentItem(320, "machineInsolatorFertilizer");
        ItemAugment.machineInsolatorTree = this.addAugmentItem(323, "machineInsolatorTree", IAugmentItem.AugmentType.ADVANCED);
        ItemAugment.machineInsolatorMonoculture = this.addAugmentItem(324, "machineInsolatorMonoculture", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineCompactorCoin = this.addAugmentItem(336, "machineCompactorCoin", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineCompactorGear = this.addAugmentItem(337, "machineCompactorGear", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineCrucibleLava = this.addAugmentItem(352, "machineCrucibleLava", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineRefineryFossil = this.addAugmentItem(368, "machineRefineryFossil", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineRefineryPotion = this.addAugmentItem(369, "machineRefineryPotion", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineChargerThroughput = this.addAugmentItem(400, "machineChargerThroughput", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineChargerRepair = this.addAugmentItem(401, "machineChargerRepair", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineChargerWireless = this.addAugmentItem(402, "machineChargerWireless", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineCentrifugeMobs = this.addAugmentItem(416, "machineCentrifugeMobs", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineCrafterInput = this.addAugmentItem(432, "machineCrafterInput", IAugmentItem.AugmentType.ADVANCED);
        ItemAugment.machineCrafterTank = this.addAugmentItem(433, "machineCrafterTank", IAugmentItem.AugmentType.ADVANCED);
        ItemAugment.machineBrewerReagent = this.addAugmentItem(448, "machineBrewerReagent");
        ItemAugment.machineExtruderNoWater = this.addAugmentItem(496, "machineExtruderNoWater", IAugmentItem.AugmentType.MODE);
        ItemAugment.machineExtruderSedimentary = this.addAugmentItem(497, "machineExtruderSedimentary", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoPower = this.addAugmentItem(512, "dynamoPower");
        ItemAugment.dynamoEfficiency = this.addAugmentItem(513, "dynamoEfficiency");
        ItemAugment.dynamoCoilDuct = this.addAugmentItem(514, "dynamoCoilDuct", IAugmentItem.AugmentType.ADVANCED);
        ItemAugment.dynamoThrottle = this.addAugmentItem(515, "dynamoThrottle", IAugmentItem.AugmentType.ADVANCED);
        ItemAugment.dynamoBoiler = this.addAugmentItem(576, "dynamoBoiler", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoSteamTurbine = this.addAugmentItem(640, "dynamoSteamTurbine", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoMagmaticCoolant = this.addAugmentItem(656, "dynamoMagmaticCoolant", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoCompressionCoolant = this.addAugmentItem(672, "dynamoCompressionCoolant", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoCompressionFuel = this.addAugmentItem(673, "dynamoCompressionFuel", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoCompressionBiofuel = this.addAugmentItem(674, "dynamoCompressionBiofuel", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoReactantElemental = this.addAugmentItem(688, "dynamoReactantElemental", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoEnervationEnchant = this.addAugmentItem(704, "dynamoEnervationEnchant", IAugmentItem.AugmentType.MODE);
        ItemAugment.dynamoNumismaticGem = this.addAugmentItem(720, "dynamoNumismaticGem", IAugmentItem.AugmentType.MODE);
        return true;
    }
    
    public boolean initialize() {
        final String category = "Item.Augment";
        String comment = "If TRUE, the recipe for the Furnace's Food Specialization is enabled.";
        final boolean enableAugmentFurnaceFood = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentFurnaceFood", category, true, comment);
        comment = "If TRUE, the recipe for the Furnace's Ore Specialization is enabled.";
        final boolean enableAugmentFurnaceOre = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentFurnaceOre", category, true, comment);
        comment = "If TRUE, the recipe for the Furnace's Pyrolysis Specialization is enabled.";
        final boolean enableAugmentFurnacePyrolysis = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentFurnacePyrolysis", category, true, comment);
        comment = "If TRUE, the recipe for the Pulverizer's Petrotheum Specialization is enabled.";
        final boolean enableAugmentPulverizerPetrotheum = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentPulverizerPetrotheum", category, true, comment);
        comment = "If TRUE, the recipe for the Smelter's Pyrotheum Specialization is enabled.";
        final boolean enableAugmentSmelterPyrotheum = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentSmelterPyrotheum", category, true, comment);
        comment = "If TRUE, the recipe for the Compactor's Coin Specialization is enabled.";
        final boolean enableAugmentCompactorCoin = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentCompactorCoin", category, true, comment);
        comment = "If TRUE, the recipe for the Compactor's Gear Specialization is enabled.";
        final boolean enableAugmentCompactorGear = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentCompactorGear", category, true, comment);
        comment = "If TRUE, the recipe for the Refinery's Potion Specialization is enabled.";
        final boolean enableAugmentRefineryPotion = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentRefineryPotion", category, true, comment);
        comment = "If TRUE, the recipe for the Extruder's Sedimentary Specialization is enabled.";
        final boolean enableAugmentExtruderSedimentary = ThermalExpansion.CONFIG.getConfiguration().getBoolean("AugmentExtruderSedimentary", category, true, comment);
        RecipeHelper.addShapedRecipe(ItemAugment.machinePower, new Object[] { " I ", "ICI", " I ", 'C', ItemMaterial.powerCoilGold, 'I', "ingotGold" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineSecondary, new Object[] { " I ", "ICI", " I ", 'C', ItemMaterial.redstoneServo, 'I', "ingotBronze" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineSecondaryNull, new Object[] { " I ", "ICI", " I ", 'C', Items.field_151129_at, 'I', "nuggetInvar" });
        if (enableAugmentFurnaceFood) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineFurnaceFood, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearCopper", 'I', "plateSilver", 'X', Blocks.field_150336_V });
        }
        if (enableAugmentFurnaceOre) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineFurnaceOre, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearBronze", 'I', "plateInvar", 'X', "dustPyrotheum" });
        }
        if (enableAugmentFurnacePyrolysis) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineFurnacePyrolysis, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearInvar", 'I', "plateCopper", 'X', Blocks.field_150385_bj });
        }
        if (enableAugmentPulverizerPetrotheum) {
            RecipeHelper.addShapedRecipe(ItemAugment.machinePulverizerPetrotheum, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearSignalum", 'I', "plateBronze", 'X', "dustPetrotheum" });
        }
        RecipeHelper.addShapedRecipe(ItemAugment.machineSawmillTapper, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearTin", 'I', "plateCopper", 'X', Items.field_151133_ar });
        RecipeHelper.addShapedRecipe(ItemAugment.machineSmelterFlux, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearSilver", 'I', ItemMaterial.crystalSlagRich, 'X', "blockGlassHardened" });
        if (enableAugmentSmelterPyrotheum) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineSmelterPyrotheum, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateNickel", 'X', "dustPyrotheum" });
        }
        RecipeHelper.addShapedRecipe(ItemAugment.machineInsolatorFertilizer, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearSilver", 'I', ItemFertilizer.fertilizerRich, 'X', "blockGlassHardened" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineInsolatorTree, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearInvar", 'I', "plateLumium", 'X', Blocks.field_150331_J });
        RecipeHelper.addShapedRecipe(ItemAugment.machineInsolatorMonoculture, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateNickel", 'X', ItemFertilizer.fertilizerFlux });
        if (enableAugmentCompactorCoin) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineCompactorCoin, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearInvar", 'I', "plateElectrum", 'X', "gemEmerald" });
        }
        if (enableAugmentCompactorGear) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineCompactorGear, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearIron", 'I', "plateLead", 'X', Blocks.field_150331_J });
        }
        RecipeHelper.addShapedRecipe(ItemAugment.machineCrucibleLava, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearInvar", 'I', Blocks.field_150331_J, 'X', Blocks.field_150385_bj });
        RecipeHelper.addShapedRecipe(ItemAugment.machineRefineryFossil, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearConstantan", 'I', "blockGlassHardened", 'X', Items.field_151072_bj });
        if (enableAugmentRefineryPotion) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineRefineryPotion, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateLead", 'X', Items.field_151066_bu });
        }
        RecipeHelper.addShapedRecipe(ItemAugment.machineChargerThroughput, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearElectrum", 'I', "plateSilver", 'X', "ingotLead" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineChargerRepair, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearIron", 'I', "blockGlassHardened", 'X', "blockIron" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineChargerWireless, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearElectrum", 'I', "plateSilver", 'X', "blockGlassHardened" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineCentrifugeMobs, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearInvar", 'I', Items.field_151048_u, 'X', Blocks.field_150331_J });
        RecipeHelper.addShapedRecipe(ItemAugment.machineCrafterInput, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearTin", 'I', "ingotIron", 'X', "blockGlass" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineCrafterTank, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', Items.field_151133_ar, 'I', "ingotCopper", 'X', "blockGlass" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineBrewerReagent, new Object[] { " G ", "YCZ", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearSilver", 'X', "blockGlass", 'Y', "dustGlowstone", 'Z', "dustRedstone" });
        RecipeHelper.addShapedRecipe(ItemAugment.machineExtruderNoWater, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.redstoneServo, 'G', "gearCopper", 'I', "plateInvar", 'X', "dustCryotheum" });
        if (enableAugmentExtruderSedimentary) {
            RecipeHelper.addShapedRecipe(ItemAugment.machineExtruderSedimentary, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearNickel", 'I', "plateLead", 'X', "dustAerotheum" });
        }
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoPower, new Object[] { " I ", "ICI", " I ", 'C', ItemMaterial.powerCoilSilver, 'I', "ingotSilver" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoEfficiency, new Object[] { " I ", "ICI", " I ", 'C', ItemMaterial.powerCoilElectrum, 'I', "ingotLead" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoCoilDuct, new Object[] { " I ", "ICI", " I ", 'C', "ingotCopper", 'I', "nuggetLead" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoThrottle, new Object[] { " I ", "ICI", " I ", 'C', "ingotElectrum", 'I', "nuggetLead" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoBoiler, new Object[] { " G ", "ICI", " X ", 'C', Items.field_151133_ar, 'G', "gearIron", 'I', "plateCopper", 'X', "blockGlassHardened" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoSteamTurbine, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearIron", 'I', "plateCopper", 'X', "ingotIron" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoMagmaticCoolant, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateInvar", 'X', "dustCryotheum" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoCompressionCoolant, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearInvar", 'I', "plateTin", 'X', "dustCryotheum" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoCompressionFuel, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateCopper", 'X', "dustPyrotheum" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoCompressionBiofuel, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearBronze", 'I', "plateConstantan", 'X', "dustAerotheum" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoReactantElemental, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateLead", 'X', "dustAerotheum" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoEnervationEnchant, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateGold", 'X', "gemLapis" });
        RecipeHelper.addShapedRecipe(ItemAugment.dynamoNumismaticGem, new Object[] { " G ", "ICI", " X ", 'C', ItemMaterial.powerCoilElectrum, 'G', "gearSignalum", 'I', "plateElectrum", 'X', "gemEmerald" });
        return true;
    }
    
    private static void config() {
    }
    
    private void addAugmentEntry(final int metadata, final IAugmentItem.AugmentType type, final String identifier) {
        this.augmentMap.put(metadata, (Object)new AugmentEntry(type, identifier));
    }
    
    private ItemStack addAugmentItem(final int metadata, final String name) {
        this.addAugmentEntry(metadata, IAugmentItem.AugmentType.BASIC, name);
        return this.addItem(metadata, name);
    }
    
    private ItemStack addAugmentItem(final int metadata, final String name, final EnumRarity rarity) {
        this.addAugmentEntry(metadata, IAugmentItem.AugmentType.BASIC, name);
        return this.addItem(metadata, name, rarity);
    }
    
    private ItemStack addAugmentItem(final int metadata, final String name, final IAugmentItem.AugmentType type) {
        EnumRarity rarity = null;
        switch (type) {
            case ADVANCED:
            case MODE: {
                rarity = EnumRarity.UNCOMMON;
                break;
            }
            case ENDER: {
                rarity = EnumRarity.RARE;
                break;
            }
            case CREATIVE: {
                rarity = EnumRarity.EPIC;
                break;
            }
            default: {
                rarity = EnumRarity.COMMON;
                break;
            }
        }
        return this.addAugmentItem(metadata, name, type, rarity);
    }
    
    private ItemStack addAugmentItem(final int metadata, final String name, final IAugmentItem.AugmentType type, final EnumRarity rarity) {
        this.addAugmentEntry(metadata, type, name);
        return this.addItem(metadata, name, rarity);
    }
    
    public class AugmentEntry
    {
        public final IAugmentItem.AugmentType type;
        public final String identifier;
        
        AugmentEntry(final IAugmentItem.AugmentType type, final String identifier) {
            this.type = type;
            this.identifier = identifier;
        }
    }
}
