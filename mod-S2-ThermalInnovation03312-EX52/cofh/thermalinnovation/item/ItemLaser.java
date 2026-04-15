// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import cofh.core.util.helpers.ColorHelper;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import cofh.core.item.ItemMulti;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.RayTracer;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.item.Item;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemPickaxe;
import java.util.Collection;
import net.minecraft.item.ItemAxe;
import cofh.thermalinnovation.ThermalInnovation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.core.item.IFOVUpdateItem;
import cofh.core.item.IAOEBreakItem;
import cofh.core.util.core.IInitializer;

public class ItemLaser extends ItemMultiRFTool implements IInitializer, IAOEBreakItem, IFOVUpdateItem
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int SINGLE = 0;
    public static final int CROSS_1 = 2;
    public static final int[] HARVEST_LEVEL;
    public static final float[] EFFICIENCY;
    public static final float[] ATTACK_DAMAGE;
    public static final int[] ENCHANTABILITY;
    public static final int[] CAPACITY;
    public static final int[] XFER;
    public static final int[] NUM_MODES;
    public static final float[] MODE_EFF;
    public static boolean enable;
    public static ItemStack laserBasic;
    public static ItemStack laserHardened;
    public static ItemStack laserReinforced;
    public static ItemStack laserSignalum;
    public static ItemStack laserResonant;
    public static ItemStack laserCreative;
    
    public ItemLaser() {
        super("thermalinnovation");
        this.func_77655_b("laser");
        this.func_77637_a(ThermalInnovation.tabTools);
        this.toolClasses.add((Object)"axe");
        this.toolClasses.add((Object)"pickaxe");
        this.toolClasses.add((Object)"shovel");
        this.toolClasses.add((Object)"laser");
        this.effectiveBlocks.addAll((Collection)ItemAxe.field_150917_c);
        this.effectiveBlocks.addAll((Collection)ItemPickaxe.field_150915_c);
        this.effectiveBlocks.addAll((Collection)ItemSpade.field_150916_c);
        this.effectiveBlocks.add((Object)Blocks.field_150321_G);
        this.effectiveMaterials.add((Object)Material.field_151575_d);
        this.effectiveMaterials.add((Object)Material.field_151570_A);
        this.effectiveMaterials.add((Object)Material.field_151572_C);
        this.effectiveMaterials.add((Object)Material.field_151573_f);
        this.effectiveMaterials.add((Object)Material.field_151574_g);
        this.effectiveMaterials.add((Object)Material.field_151576_e);
        this.effectiveMaterials.add((Object)Material.field_151588_w);
        this.effectiveMaterials.add((Object)Material.field_151598_x);
        this.effectiveMaterials.add((Object)Material.field_151592_s);
        this.effectiveMaterials.add((Object)Material.field_151591_t);
        this.effectiveMaterials.add((Object)Material.field_151578_c);
        this.effectiveMaterials.add((Object)Material.field_151577_b);
        this.effectiveMaterials.add((Object)Material.field_151595_p);
        this.effectiveMaterials.add((Object)Material.field_151597_y);
        this.effectiveMaterials.add((Object)Material.field_151596_z);
        this.effectiveMaterials.add((Object)Material.field_151571_B);
        this.energyPerUse = 500;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalinnovation.laser.a.0"));
        tooltip.add(StringHelper.localize("info.thermalinnovation.laser.c." + this.getMode(stack)));
        tooltip.add(StringHelper.localizeFormat("info.thermalinnovation.laser.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        if (isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": 1.21G RF");
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                if (metadata != 32000) {
                    if (TFProps.showEmptyItems) {
                        items.add((Object)this.setDefaultTag(new ItemStack((Item)this, 1, metadata), 0));
                    }
                    if (!TFProps.showFullItems) {
                        continue;
                    }
                    items.add((Object)this.setDefaultTag(new ItemStack((Item)this, 1, metadata), this.getBaseCapacity(metadata)));
                }
                else {
                    if (!TFProps.showCreativeItems) {
                        continue;
                    }
                    items.add((Object)this.setDefaultTag(new ItemStack((Item)this, 1, metadata), this.getBaseCapacity(metadata)));
                }
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean isSelected) {
        if (!this.isActive(stack)) {
            return;
        }
        final long activeTime = stack.func_77978_p().func_74763_f("Active");
        if (entity.field_70170_p.func_82737_E() > activeTime) {
            stack.func_77978_p().func_82580_o("Active");
        }
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        System.out.println("using!!!");
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185307_s);
        }
        return enchantment.field_77351_y.func_77557_a((Item)this) || enchantment.func_92089_a(new ItemStack(Items.field_151035_b)) || enchantment.func_92089_a(new ItemStack(Items.field_151037_a));
    }
    
    public boolean shouldCauseBlockBreakReset(final ItemStack oldStack, final ItemStack newStack) {
        return !oldStack.equals(newStack) && this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.getEnchantability(stack);
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        if (this.getEnergyStored(stack) < this.energyPerUse) {
            return 1.0f;
        }
        return (this.effectiveMaterials.contains((Object)state.func_185904_a()) || this.effectiveBlocks.contains((Object)state)) ? (this.getEfficiency(stack) - ItemLaser.MODE_EFF[this.getMode(stack)]) : 1.0f;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.field_71075_bZ.field_75098_d && this.getEnergyStored(stack) < this.energyPerUse) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.MAINHAND) {
            if (this.getEnergyStored(stack) >= this.energyPerUse) {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemLaser.field_185050_h, "Tool modifier", -2.200000047683716, 0));
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemLaser.field_111210_e, "Tool modifier", (double)this.getAttackDamage(stack), 0));
            }
            else {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemLaser.field_185050_h, "Tool modifier", -3.200000047683716, 0));
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemLaser.field_111210_e, "Tool modifier", 0.0, 0));
            }
        }
        return multimap;
    }
    
    protected int getCapacity(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    protected int getReceive(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).recv;
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemLaser.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(metadata)).capacity;
    }
    
    public int getEnchantability(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).enchantability;
    }
    
    public int getHarvestLevel(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack)) || this.getEnergyStored(stack) <= this.energyPerUse) {
            return -1;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).harvestLevel;
    }
    
    public float getAttackDamage(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0.0f;
        }
        if (this.getEnergyStored(stack) < this.energyPerUse * 2) {
            return 0.0f;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).attackDamage;
    }
    
    public float getEfficiency(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0.0f;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).efficiency;
    }
    
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final ArrayList<BlockPos> area = new ArrayList<BlockPos>();
        final World world = player.func_130014_f_();
        final int mode = this.getMode(stack);
        final RayTraceResult traceResult = RayTracer.retrace(player, false);
        if (traceResult == null || traceResult.field_178784_b == null || player.func_70093_af()) {
            return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
        }
        switch (mode) {
            case 0: {
                break;
            }
            default: {
                this.getAOEBlocksCross1(stack, world, pos, traceResult, area);
                break;
            }
        }
        return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
    }
    
    public float getReachDistance(final ItemStack stack) {
        return 16.0f;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return super.canEnchant(stack, enchantment) || enchantment == CoreEnchantments.insight || enchantment == CoreEnchantments.smelting;
    }
    
    public float getFOVMod(final ItemStack stack, final EntityPlayer player) {
        final float progress = MathHelper.clamp((stack.func_77988_m() - player.func_184605_cv()) / 20.0f, 0.0f, 1.0f);
        return progress * progress * 0.1f;
    }
    
    public int getNumModes(final ItemStack stack) {
        if (!ItemLaser.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).numModes;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187750_dc, SoundCategory.PLAYERS, 0.6f, 1.0f - 0.1f * this.getMode(stack));
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalinnovation.laser.c." + this.getMode(stack), new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,state=%s,type=%s", ColorHelper.hasColor0(stack) ? 1 : 0, (this.getEnergyStored(stack) > 0) ? (this.isActive(stack) ? "active" : "charged") : "drained", ((TypeEntry)ItemLaser.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
        final String[] states = { "charged", "active", "drained" };
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int color0 = 0; color0 < 2; ++color0) {
                for (int state = 0; state < 3; ++state) {
                    ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,state=%s,type=%s", color0, states[state], entry.getValue().name)) });
                }
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("laser"));
        ThermalInnovation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemLaser.laserBasic = this.addEntryItem(0, "standard0", EnumRarity.COMMON);
        ItemLaser.laserHardened = this.addEntryItem(1, "standard1", EnumRarity.COMMON);
        ItemLaser.laserReinforced = this.addEntryItem(2, "standard2", EnumRarity.UNCOMMON);
        ItemLaser.laserSignalum = this.addEntryItem(3, "standard3", EnumRarity.UNCOMMON);
        ItemLaser.laserResonant = this.addEntryItem(4, "standard4", EnumRarity.RARE);
        ItemLaser.laserCreative = this.addEntryItem(32000, "creative", ItemLaser.HARVEST_LEVEL[4], ItemLaser.EFFICIENCY[4], ItemLaser.ATTACK_DAMAGE[4], ItemLaser.ENCHANTABILITY[4], ItemLaser.CAPACITY[4], 0, ItemLaser.NUM_MODES[4], EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemLaser.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemLaser.laserBasic, new Object[] { " X ", "ICI", "YGY", 'C', ItemMaterial.partToolCasing, 'G', "gearLead", 'I', "ingotLead", 'X', ItemMaterial.partDrillHead, 'Y', "ingotTin" });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Laser";
        ItemLaser.enable = ThermalInnovation.CONFIG.get(category, "Enable", true);
        int capacity = 40000;
        String comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic Excavation Beam. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 10000, 10000000, comment);
        int xfer = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic Excavation Beam. This base value will scale with item level.";
        xfer = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseReceive", category, xfer, 100, 1000000, comment);
        for (int i = 0; i < ItemLaser.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemLaser.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] xfer2 = ItemLaser.XFER;
            final int n2 = i;
            xfer2[n2] *= xfer;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int harvestLevel, final float efficiency, final float attackDamage, final int enchantability, final int capacity, final int xfer, final int numModes) {
        ItemLaser.typeMap.put(metadata, (Object)new TypeEntry(name, harvestLevel, efficiency, attackDamage, enchantability, capacity, xfer, numModes));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final EnumRarity rarity) {
        this.addEntry(metadata, name, ItemLaser.HARVEST_LEVEL[metadata], ItemLaser.EFFICIENCY[metadata], ItemLaser.ATTACK_DAMAGE[metadata], ItemLaser.ENCHANTABILITY[metadata], ItemLaser.CAPACITY[metadata], ItemLaser.XFER[metadata], ItemLaser.NUM_MODES[metadata]);
        return this.addItem(metadata, name, rarity);
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int harvestLevel, final float efficiency, final float attackDamage, final int enchantability, final int capacity, final int xfer, final int numModes, final EnumRarity rarity) {
        this.addEntry(metadata, name, harvestLevel, efficiency, attackDamage, enchantability, capacity, xfer, numModes);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemLaser.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        HARVEST_LEVEL = new int[] { 2, 2, 3, 3, 4 };
        EFFICIENCY = new float[] { 6.0f, 7.5f, 9.0f, 10.5f, 12.0f };
        ATTACK_DAMAGE = new float[] { 3.0f, 3.5f, 4.0f, 4.5f, 5.0f };
        ENCHANTABILITY = new int[] { 10, 10, 15, 15, 20 };
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        XFER = new int[] { 1, 4, 9, 16, 25 };
        NUM_MODES = new int[] { 2, 3, 3, 4, 5 };
        MODE_EFF = new float[] { 0.0f, 2.0f, 4.0f, 8.0f, 8.0f };
        ItemLaser.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int harvestLevel;
        public final float efficiency;
        public final float attackDamage;
        public final int enchantability;
        public final int capacity;
        public final int recv;
        public final int numModes;
        
        TypeEntry(final String name, final int harvestLevel, final float efficiency, final float attackDamage, final int enchantability, final int capacity, final int recv, final int numModes) {
            this.name = name;
            this.harvestLevel = harvestLevel;
            this.efficiency = efficiency;
            this.attackDamage = attackDamage;
            this.enchantability = enchantability;
            this.capacity = capacity;
            this.recv = recv;
            this.numModes = numModes;
        }
    }
}
