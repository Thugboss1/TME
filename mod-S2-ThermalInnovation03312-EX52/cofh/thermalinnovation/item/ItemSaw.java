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
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.RayTracer;
import net.minecraft.entity.item.EntityItem;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.IShearable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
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
import java.util.Collection;
import net.minecraft.item.ItemAxe;
import cofh.thermalinnovation.ThermalInnovation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.core.item.IAOEBreakItem;
import cofh.core.util.core.IInitializer;

public class ItemSaw extends ItemMultiRFTool implements IInitializer, IAOEBreakItem
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int SINGLE = 0;
    public static final int TUNNEL_3 = 1;
    public static final int AREA_3 = 2;
    public static final int CUBE_3 = 3;
    public static final int AREA_5 = 4;
    public static final int[] HARVEST_LEVEL;
    public static final float[] EFFICIENCY;
    public static final float[] ATTACK_DAMAGE;
    public static final int[] ENCHANTABILITY;
    public static final int[] CAPACITY;
    public static final int[] XFER;
    public static final int[] NUM_MODES;
    public static final float[] MODE_EFF;
    public static boolean enable;
    public static ItemStack sawBasic;
    public static ItemStack sawHardened;
    public static ItemStack sawReinforced;
    public static ItemStack sawSignalum;
    public static ItemStack sawResonant;
    public static ItemStack sawCreative;
    
    public ItemSaw() {
        super("thermalinnovation");
        this.func_77655_b("saw");
        this.func_77637_a(ThermalInnovation.tabTools);
        this.toolClasses.add((Object)"axe");
        this.toolClasses.add((Object)"sword");
        this.toolClasses.add((Object)"saw");
        this.effectiveBlocks.addAll((Collection)ItemAxe.field_150917_c);
        this.effectiveBlocks.add((Object)Blocks.field_150321_G);
        this.effectiveBlocks.add((Object)Blocks.field_150395_bd);
        this.effectiveBlocks.add((Object)Blocks.field_150362_t);
        this.effectiveBlocks.add((Object)Blocks.field_150361_u);
        this.effectiveMaterials.add((Object)Material.field_151575_d);
        this.effectiveMaterials.add((Object)Material.field_151570_A);
        this.effectiveMaterials.add((Object)Material.field_151572_C);
        this.effectiveMaterials.add((Object)Material.field_151584_j);
        this.effectiveMaterials.add((Object)Material.field_151585_k);
        this.effectiveMaterials.add((Object)Material.field_151582_l);
        this.effectiveMaterials.add((Object)Material.field_151569_G);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalinnovation.saw.a.0"));
        tooltip.add(StringHelper.localize("info.thermalinnovation.saw.c." + this.getMode(stack)));
        tooltip.add(StringHelper.localizeFormat("info.thermalinnovation.saw.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        if (isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": 1.21G RF");
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemSaw.enable && this.func_194125_a(tab)) {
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
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185307_s);
        }
        return enchantment.field_77351_y.func_77557_a((Item)this) || enchantment.func_92089_a(new ItemStack(Items.field_151036_c));
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer player, final EntityLivingBase entity, final EnumHand hand) {
        if (ServerHelper.isClientWorld(entity.field_70170_p)) {
            return false;
        }
        if (entity instanceof IShearable) {
            final IShearable target = (IShearable)entity;
            final BlockPos pos = new BlockPos(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
            if (target.isShearable(stack, (IBlockAccess)entity.field_70170_p, pos)) {
                final List<ItemStack> drops = target.onSheared(stack, (IBlockAccess)entity.field_70170_p, pos, EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack));
                entity.func_70097_a(DamageSource.func_76365_a(player), 1.0f);
                for (final ItemStack drop : drops) {
                    final EntityItem func_70099_a;
                    final EntityItem ent = func_70099_a = entity.func_70099_a(drop, 1.0f);
                    func_70099_a.field_70181_x += MathHelper.RANDOM.nextFloat() * 0.05f;
                    final EntityItem entityItem = ent;
                    entityItem.field_70159_w += (MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.1f;
                    final EntityItem entityItem2 = ent;
                    entityItem2.field_70179_y += (MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.1f;
                }
                this.setActive(stack, (EntityLivingBase)player);
                if (!player.field_71075_bZ.field_75098_d) {
                    this.useEnergy(stack, 1, false);
                }
            }
            return true;
        }
        return false;
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_185887_b(world, pos) == 0.0f) {
            return false;
        }
        if (!this.canHarvestBlock(state, stack)) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, 1, false);
            }
            return false;
        }
        if (player.func_70093_af()) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, 1, false);
            }
            return false;
        }
        final float refStrength = state.func_185903_a(player, world, pos);
        if (refStrength != 0.0f) {
            final RayTraceResult traceResult = RayTracer.retrace(player, false);
            if (traceResult == null || traceResult.field_178784_b == null) {
                return false;
            }
            int count = 1;
            final int mode = this.getMode(stack);
            switch (mode) {
                case 1: {
                    count += this.breakTunnel3(player, world, pos, traceResult, refStrength);
                    break;
                }
                case 2: {
                    count += this.breakArea3(player, world, pos, traceResult, refStrength);
                    break;
                }
                case 3: {
                    count += this.breakCube3(player, world, pos, traceResult, refStrength);
                    break;
                }
                case 4: {
                    count += this.breakArea5(player, world, pos, traceResult, refStrength);
                    break;
                }
            }
            if (count > 0 && !player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, count, false);
            }
        }
        return false;
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        this.setActive(stack, entityLiving);
        return true;
    }
    
    public boolean shouldCauseBlockBreakReset(final ItemStack oldStack, final ItemStack newStack) {
        return !oldStack.equals(newStack) && (this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0 || this.isActive(oldStack) != this.isActive(newStack));
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.getEnchantability(stack);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        if (this.getEnergyStored(stack) < this.energyPerUse) {
            return 1.0f;
        }
        return (this.effectiveMaterials.contains((Object)state.func_185904_a()) || this.effectiveBlocks.contains((Object)state)) ? (this.getEfficiency(stack) - ItemSaw.MODE_EFF[this.getMode(stack)]) : 1.0f;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.MAINHAND) {
            if (this.getEnergyStored(stack) >= this.energyPerUse) {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemSaw.field_185050_h, "Tool modifier", -2.0, 0));
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemSaw.field_111210_e, "Tool modifier", (double)this.getAttackDamage(stack), 0));
            }
            else {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemSaw.field_185050_h, "Tool modifier", -3.200000047683716, 0));
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemSaw.field_111210_e, "Tool modifier", 0.0, 0));
            }
        }
        return multimap;
    }
    
    protected int getCapacity(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    protected int getReceive(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).recv;
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemSaw.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(metadata)).capacity;
    }
    
    public int getEnchantability(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).enchantability;
    }
    
    public int getHarvestLevel(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack)) || this.getEnergyStored(stack) <= this.energyPerUse) {
            return -1;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).harvestLevel;
    }
    
    public float getAttackDamage(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0.0f;
        }
        if (this.getEnergyStored(stack) < this.energyPerUse * 2) {
            return 0.0f;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).attackDamage;
    }
    
    public float getEfficiency(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0.0f;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).efficiency;
    }
    
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final ArrayList<BlockPos> area = new ArrayList<BlockPos>();
        final World world = player.func_130014_f_();
        final int mode = this.getMode(stack);
        final RayTraceResult traceResult = RayTracer.retrace(player, false);
        if (traceResult == null || traceResult.field_178784_b == null || !this.canHarvestBlock(world.func_180495_p(pos), stack) || player.func_70093_af()) {
            return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
        }
        switch (mode) {
            case 1: {
                this.getAOEBlocksTunnel3(stack, world, player, pos, traceResult, area);
                break;
            }
            case 2: {
                this.getAOEBlocksArea3(stack, world, pos, traceResult, area);
                break;
            }
            case 3: {
                this.getAOEBlocksCube3(stack, world, pos, traceResult, area);
                break;
            }
            case 4: {
                this.getAOEBlocksArea5(stack, world, pos, traceResult, area);
                break;
            }
        }
        return (ImmutableList<BlockPos>)ImmutableList.copyOf((Collection)area);
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return super.canEnchant(stack, enchantment) || enchantment == CoreEnchantments.insight || enchantment == CoreEnchantments.smelting || enchantment == CoreEnchantments.vorpal;
    }
    
    public int getNumModes(final ItemStack stack) {
        if (!ItemSaw.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).numModes;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187750_dc, SoundCategory.PLAYERS, 0.6f, 1.0f - 0.1f * this.getMode(stack));
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalinnovation.saw.c." + this.getMode(stack), new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,state=%s,type=%s", ColorHelper.hasColor0(stack) ? 1 : 0, (this.getEnergyStored(stack) > 0) ? (this.isActive(stack) ? "active" : "charged") : "drained", ((TypeEntry)ItemSaw.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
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
        ForgeRegistries.ITEMS.register(this.setRegistryName("saw"));
        ThermalInnovation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemSaw.sawBasic = this.addEntryItem(0, "standard0", EnumRarity.COMMON);
        ItemSaw.sawHardened = this.addEntryItem(1, "standard1", EnumRarity.COMMON);
        ItemSaw.sawReinforced = this.addEntryItem(2, "standard2", EnumRarity.UNCOMMON);
        ItemSaw.sawSignalum = this.addEntryItem(3, "standard3", EnumRarity.UNCOMMON);
        ItemSaw.sawResonant = this.addEntryItem(4, "standard4", EnumRarity.RARE);
        ItemSaw.sawCreative = this.addEntryItem(32000, "creative", ItemSaw.HARVEST_LEVEL[4], ItemSaw.EFFICIENCY[4], ItemSaw.ATTACK_DAMAGE[4], ItemSaw.ENCHANTABILITY[4], ItemSaw.CAPACITY[4], 0, ItemSaw.NUM_MODES[4], EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemSaw.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemSaw.sawBasic, new Object[] { " X ", "ICI", "YGY", 'C', ItemMaterial.partToolCasing, 'G', "gearIron", 'I', "ingotSilver", 'X', ItemMaterial.partSawBlade, 'Y', "ingotTin" });
        RecipeHelper.addShapedUpgradeRecipe(ItemSaw.sawHardened, new Object[] { " R ", "IXI", "RGR", 'G', "gearInvar", 'I', "ingotInvar", 'R', "ingotCopper", 'X', ItemSaw.sawBasic });
        RecipeHelper.addShapedUpgradeRecipe(ItemSaw.sawReinforced, new Object[] { " R ", "IXI", "RGR", 'G', "gearElectrum", 'I', "ingotElectrum", 'R', "gemDiamond", 'X', ItemSaw.sawHardened });
        RecipeHelper.addShapedUpgradeRecipe(ItemSaw.sawSignalum, new Object[] { " R ", "IXI", "RGR", 'G', "gearSignalum", 'I', "ingotSignalum", 'R', "dustAerotheum", 'X', ItemSaw.sawReinforced });
        RecipeHelper.addShapedUpgradeRecipe(ItemSaw.sawResonant, new Object[] { " R ", "IXI", "RGR", 'G', "gearEnderium", 'I', "ingotEnderium", 'R', "ingotLumium", 'X', ItemSaw.sawSignalum });
        RecipeHelper.addColorRecipe(ItemSaw.sawBasic, new Object[] { ItemSaw.sawBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemSaw.sawHardened, new Object[] { ItemSaw.sawHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemSaw.sawReinforced, new Object[] { ItemSaw.sawReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemSaw.sawSignalum, new Object[] { ItemSaw.sawSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemSaw.sawResonant, new Object[] { ItemSaw.sawResonant, "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemSaw.sawBasic, new Object[] { ItemSaw.sawBasic });
        RecipeHelper.addColorRemoveRecipe(ItemSaw.sawHardened, new Object[] { ItemSaw.sawHardened });
        RecipeHelper.addColorRemoveRecipe(ItemSaw.sawReinforced, new Object[] { ItemSaw.sawReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemSaw.sawSignalum, new Object[] { ItemSaw.sawSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemSaw.sawResonant, new Object[] { ItemSaw.sawResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Saw";
        ItemSaw.enable = ThermalInnovation.CONFIG.get(category, "Enable", true);
        int capacity = 40000;
        String comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic Fluxsaw. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 10000, 10000000, comment);
        int xfer = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic Fluxsaw. This base value will scale with item level.";
        xfer = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseReceive", category, xfer, 100, 1000000, comment);
        for (int i = 0; i < ItemSaw.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemSaw.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] xfer2 = ItemSaw.XFER;
            final int n2 = i;
            xfer2[n2] *= xfer;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int harvestLevel, final float efficiency, final float attackDamage, final int enchantability, final int capacity, final int xfer, final int numModes) {
        ItemSaw.typeMap.put(metadata, (Object)new TypeEntry(name, harvestLevel, efficiency, attackDamage, enchantability, capacity, xfer, numModes));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final EnumRarity rarity) {
        this.addEntry(metadata, name, ItemSaw.HARVEST_LEVEL[metadata], ItemSaw.EFFICIENCY[metadata], ItemSaw.ATTACK_DAMAGE[metadata], ItemSaw.ENCHANTABILITY[metadata], ItemSaw.CAPACITY[metadata], ItemSaw.XFER[metadata], ItemSaw.NUM_MODES[metadata]);
        return this.addItem(metadata, name, rarity);
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int harvestLevel, final float efficiency, final float attackDamage, final int enchantability, final int capacity, final int xfer, final int numModes, final EnumRarity rarity) {
        this.addEntry(metadata, name, harvestLevel, efficiency, attackDamage, enchantability, capacity, xfer, numModes);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemSaw.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        HARVEST_LEVEL = new int[] { 2, 2, 3, 3, 4 };
        EFFICIENCY = new float[] { 6.0f, 7.5f, 9.0f, 10.5f, 12.0f };
        ATTACK_DAMAGE = new float[] { 4.0f, 4.5f, 5.0f, 5.5f, 6.0f };
        ENCHANTABILITY = new int[] { 10, 10, 15, 15, 20 };
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        XFER = new int[] { 1, 4, 9, 16, 25 };
        NUM_MODES = new int[] { 2, 3, 3, 4, 5 };
        MODE_EFF = new float[] { 0.0f, 1.0f, 2.0f, 4.0f, 4.0f };
        ItemSaw.enable = true;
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
