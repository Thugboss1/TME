// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.item;

import cofh.core.util.helpers.ColorHelper;
import cofh.thermalfoundation.item.ItemFertilizer;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.capabilities.FluidContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.IGrowable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.block.BlockFarmland;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.EnumActionResult;
import cofh.core.util.RayTracer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.item.Item;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import cofh.thermalcultivation.ThermalCultivation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.api.item.IMultiModeItem;
import cofh.api.fluid.IFluidContainerItem;
import cofh.core.item.IEnchantableItem;
import cofh.api.item.IColorableItem;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemWateringCan extends ItemMulti implements IInitializer, IColorableItem, IEnchantableItem, IFluidContainerItem, IMultiModeItem
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int CAPACITY_BASE = 4000;
    public static final int[] CAPACITY;
    public static final int[] CHANCE;
    public static final int[] WATER_PER_USE;
    public static final int CHANCE_CREATIVE = 200;
    public static boolean enable;
    public static boolean allowFakePlayers;
    public static boolean removeSourceBlocks;
    public static ItemStack wateringCanBasic;
    public static ItemStack wateringCanHardened;
    public static ItemStack wateringCanReinforced;
    public static ItemStack wateringCanSignalum;
    public static ItemStack wateringCanResonant;
    public static ItemStack wateringCanCreative;
    
    public ItemWateringCan() {
        super("thermalcultivation");
        this.func_77655_b("watering_can");
        this.func_77637_a(ThermalCultivation.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    protected static boolean isWater(final IBlockState state) {
        return (state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i) && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }
    
    public ItemStack setDefaultTag(final ItemStack stack, final int water) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("Water", water);
        stack.func_77978_p().func_74768_a("Mode", this.getNumModes(stack) - 1);
        return stack;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        final int radius = this.getRadius(stack) * 2 + 1;
        tooltip.add(StringHelper.getInfoText("info.thermalcultivation.watering_can.a.0"));
        tooltip.add(StringHelper.localize("info.cofh.area") + ": " + radius + "x" + radius);
        if (this.getNumModes(stack) > 1) {
            tooltip.add(StringHelper.localizeFormat("info.thermalcultivation.watering_can.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        }
        if (isCreative(stack)) {
            tooltip.add(StringHelper.localize(FluidRegistry.WATER.getUnlocalizedName()) + ": " + StringHelper.localize("info.cofh.infinite"));
        }
        else {
            tooltip.add(StringHelper.localize(StringHelper.localize(FluidRegistry.WATER.getUnlocalizedName()) + ": " + StringHelper.formatNumber((long)this.getWaterStored(stack)) + " / " + StringHelper.formatNumber((long)this.getCapacity(stack)) + " mB"));
            tooltip.add(StringHelper.getNoticeText("info.thermalcultivation.watering_can.c.0"));
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemWateringCan.enable && this.func_194125_a(tab)) {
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
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return !isCreative(stack);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || ItemHelper.getItemDamage(oldStack) != ItemHelper.getItemDamage(newStack) || this.getWaterStored(oldStack) > 0 != this.getWaterStored(newStack) > 0 || (this.getWaterStored(newStack) > 0 && this.isActive(oldStack) != this.isActive(newStack)));
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return !isCreative(stack) && this.getWaterStored(stack) > 0;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 4219135;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack, 0);
        }
        return MathHelper.clamp(1.0 - stack.func_77978_p().func_74762_e("Water") / (double)this.getCapacity(stack), 0.0, 1.0);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final RayTraceResult traceResult = RayTracer.retrace(player, true);
        final ItemStack stack = player.func_184586_b(hand);
        if (traceResult == null || traceResult.field_178784_b == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        final BlockPos tracePos = traceResult.func_178782_a();
        if (!player.func_70093_af() || !world.func_175660_a(player, tracePos) || (player instanceof FakePlayer && !ItemWateringCan.allowFakePlayers)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (isWater(world.func_180495_p(tracePos)) && this.getSpace(stack) > 0) {
            if (ItemWateringCan.removeSourceBlocks) {
                world.func_180501_a(tracePos, Blocks.field_150350_a.func_176223_P(), 11);
            }
            this.fill(stack, new FluidStack(FluidRegistry.WATER, 1000), true);
            player.func_184185_a(SoundEvents.field_187630_M, 1.0f, 1.0f);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final RayTraceResult traceResult = RayTracer.retrace(player, true);
        if (traceResult == null || traceResult.field_178784_b == null || (player instanceof FakePlayer && !ItemWateringCan.allowFakePlayers)) {
            return EnumActionResult.FAIL;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final BlockPos tracePos = traceResult.func_178782_a();
        final IBlockState traceState = world.func_180495_p(tracePos);
        final BlockPos offsetPos = tracePos.func_177972_a(traceResult.field_178784_b);
        if (this.getWaterStored(stack) < ItemWateringCan.WATER_PER_USE[0]) {
            return EnumActionResult.FAIL;
        }
        this.setActive(stack, player);
        final int radius = this.getRadius(stack);
        final int x = offsetPos.func_177958_n();
        final double y = offsetPos.func_177956_o() + 0.4;
        final int z = offsetPos.func_177952_p();
        for (int i = x - radius; i <= x + radius; ++i) {
            for (int k = z - radius; k <= z + radius; ++k) {
                world.func_175688_a(EnumParticleTypes.WATER_DROP, (double)(i + world.field_73012_v.nextFloat()), y, (double)(k + world.field_73012_v.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
            }
        }
        final Iterable<BlockPos.MutableBlockPos> area = BlockPos.func_177975_b(offsetPos.func_177982_a(-radius, -1, -radius), offsetPos.func_177982_a(radius, 1, radius));
        for (final BlockPos scan : area) {
            final IBlockState state = world.func_180495_p(scan);
            if (state.func_177230_c() instanceof BlockFarmland) {
                final int moisture = (int)state.func_177229_b((IProperty)BlockFarmland.field_176531_a);
                if (moisture >= 7) {
                    continue;
                }
                world.func_180501_a(scan, state.func_177226_a((IProperty)BlockFarmland.field_176531_a, (Comparable)7), 3);
            }
        }
        if (ServerHelper.isServerWorld(world)) {
            if (world.field_73012_v.nextInt(100) < this.getChance(ItemHelper.getItemDamage(stack)) - 5 * this.getMode(stack)) {
                for (final BlockPos scan : area) {
                    final Block plant = world.func_180495_p(scan).func_177230_c();
                    if (plant instanceof IGrowable || plant instanceof IPlantable || plant == Blocks.field_150391_bh || plant == Blocks.field_185766_cS) {
                        world.func_180497_b(scan, plant, 0, 1);
                    }
                }
            }
            if (!player.field_71075_bZ.field_75098_d) {
                this.drain(stack, ItemWateringCan.WATER_PER_USE[this.getMode(stack)], true);
            }
        }
        return EnumActionResult.FAIL;
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemWateringCan.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemWateringCan.typeMap.get(metadata)).capacity;
    }
    
    public int getChance(final int metadata) {
        if (!ItemWateringCan.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemWateringCan.typeMap.get(metadata)).chance;
    }
    
    public int getMaxRadius(final int metadata) {
        if (!ItemWateringCan.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemWateringCan.typeMap.get(metadata)).radius;
    }
    
    public int getRadius(final ItemStack stack) {
        return 1 + this.getMode(stack);
    }
    
    public int getSpace(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack, 0);
        }
        return this.getCapacity(stack) - this.getWaterStored(stack);
    }
    
    public int getWaterStored(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack, 0);
        }
        return stack.func_77978_p().func_74762_e("Water");
    }
    
    public void setActive(final ItemStack stack, final EntityPlayer player) {
        stack.func_77978_p().func_74772_a("Active", player.field_70170_p.func_82737_E() + 10L);
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return !isCreative(stack) && enchantment == CoreEnchantments.holding;
    }
    
    public FluidStack getFluid(final ItemStack container) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container, 0);
        }
        final int stored = container.func_77978_p().func_74762_e("Water");
        return new FluidStack(FluidRegistry.WATER, stored);
    }
    
    public int getCapacity(final ItemStack stack) {
        if (!ItemWateringCan.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemWateringCan.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    public int fill(final ItemStack container, final FluidStack resource, final boolean doFill) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container, 0);
        }
        if (resource == null || resource.amount <= 0 || !FluidRegistry.WATER.equals(resource.getFluid())) {
            return 0;
        }
        int stored = container.func_77978_p().func_74762_e("Water");
        final int fill = Math.min(resource.amount, this.getCapacity(container) - stored);
        if (doFill && !isCreative(container)) {
            stored += fill;
            container.func_77978_p().func_74768_a("Water", stored);
        }
        return fill;
    }
    
    public FluidStack drain(final ItemStack container, final int maxDrain, final boolean doDrain) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container, 0);
        }
        if (maxDrain == 0) {
            return null;
        }
        if (isCreative(container)) {
            return new FluidStack(FluidRegistry.WATER, maxDrain);
        }
        int stored = container.func_77978_p().func_74762_e("Water");
        final int drain = Math.min(maxDrain, stored);
        if (doDrain) {
            stored -= drain;
            container.func_77978_p().func_74768_a("Water", stored);
        }
        return new FluidStack(FluidRegistry.WATER, drain);
    }
    
    public int getNumModes(final ItemStack stack) {
        return this.getMaxRadius(ItemHelper.getItemDamage(stack));
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187624_K, SoundCategory.PLAYERS, 0.6f, 1.0f - 0.1f * this.getMode(stack));
        final int radius = this.getRadius(stack) * 2 + 1;
        ChatHelper.sendIndexedChatMessageToPlayer(player, new TextComponentTranslation("info.cofh.area", new Object[0]).func_150258_a(": " + radius + "x" + radius));
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new FluidContainerItemWrapper(stack, (IFluidContainerItem)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,type=%s,water=%s", ColorHelper.hasColor0(stack) ? 1 : 0, ((TypeEntry)ItemWateringCan.typeMap.get(ItemHelper.getItemDamage(stack))).name, (this.getWaterStored(stack) > 0) ? (this.isActive(stack) ? "tipped" : "level") : "empty")));
        final String[] states = { "level", "tipped", "empty" };
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int color0 = 0; color0 < 2; ++color0) {
                for (int state = 0; state < 3; ++state) {
                    ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,type=%s,water=%s", color0, entry.getValue().name, states[state])) });
                }
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("watering_can"));
        ThermalCultivation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemWateringCan.wateringCanBasic = this.addEntryItem(0, "standard0", ItemWateringCan.CAPACITY[0], ItemWateringCan.CHANCE[0], 1, EnumRarity.COMMON);
        ItemWateringCan.wateringCanHardened = this.addEntryItem(1, "standard1", ItemWateringCan.CAPACITY[1], ItemWateringCan.CHANCE[1], 2, EnumRarity.COMMON);
        ItemWateringCan.wateringCanReinforced = this.addEntryItem(2, "standard2", ItemWateringCan.CAPACITY[2], ItemWateringCan.CHANCE[2], 3, EnumRarity.UNCOMMON);
        ItemWateringCan.wateringCanSignalum = this.addEntryItem(3, "standard3", ItemWateringCan.CAPACITY[3], ItemWateringCan.CHANCE[3], 4, EnumRarity.UNCOMMON);
        ItemWateringCan.wateringCanResonant = this.addEntryItem(4, "standard4", ItemWateringCan.CAPACITY[4], ItemWateringCan.CHANCE[4], 5, EnumRarity.RARE);
        ItemWateringCan.wateringCanCreative = this.addEntryItem(32000, "creative", ItemWateringCan.CAPACITY[4], 200, 5, EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemWateringCan.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemWateringCan.wateringCanBasic, new Object[] { "I  ", "IXI", " I ", 'I', "ingotCopper", 'X', Items.field_151133_ar });
        RecipeHelper.addShapedUpgradeRecipe(ItemWateringCan.wateringCanHardened, new Object[] { " R ", "IXI", "RYR", 'I', "ingotInvar", 'R', new ItemStack(Items.field_151100_aR, 1, 15), 'X', ItemWateringCan.wateringCanBasic, 'Y', "dustRedstone" });
        RecipeHelper.addShapedUpgradeRecipe(ItemWateringCan.wateringCanReinforced, new Object[] { " R ", "IXI", "RYR", 'I', "ingotElectrum", 'R', ItemFertilizer.fertilizerBasic, 'X', ItemWateringCan.wateringCanHardened, 'Y', "blockGlassHardened" });
        RecipeHelper.addShapedUpgradeRecipe(ItemWateringCan.wateringCanSignalum, new Object[] { " R ", "IXI", "RYR", 'I', "ingotSignalum", 'R', ItemFertilizer.fertilizerRich, 'X', ItemWateringCan.wateringCanReinforced, 'Y', "dustCryotheum" });
        RecipeHelper.addShapedUpgradeRecipe(ItemWateringCan.wateringCanResonant, new Object[] { " R ", "IXI", "RYR", 'I', "ingotEnderium", 'R', ItemFertilizer.fertilizerFlux, 'X', ItemWateringCan.wateringCanSignalum, 'Y', "dustPyrotheum" });
        RecipeHelper.addColorRecipe(ItemWateringCan.wateringCanBasic, new Object[] { ItemWateringCan.wateringCanBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemWateringCan.wateringCanHardened, new Object[] { ItemWateringCan.wateringCanHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemWateringCan.wateringCanReinforced, new Object[] { ItemWateringCan.wateringCanReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemWateringCan.wateringCanSignalum, new Object[] { ItemWateringCan.wateringCanSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemWateringCan.wateringCanResonant, new Object[] { ItemWateringCan.wateringCanResonant, "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemWateringCan.wateringCanBasic, new Object[] { ItemWateringCan.wateringCanBasic });
        RecipeHelper.addColorRemoveRecipe(ItemWateringCan.wateringCanHardened, new Object[] { ItemWateringCan.wateringCanHardened });
        RecipeHelper.addColorRemoveRecipe(ItemWateringCan.wateringCanReinforced, new Object[] { ItemWateringCan.wateringCanReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemWateringCan.wateringCanSignalum, new Object[] { ItemWateringCan.wateringCanSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemWateringCan.wateringCanResonant, new Object[] { ItemWateringCan.wateringCanResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.WateringCan";
        ItemWateringCan.enable = ThermalCultivation.CONFIG.get(category, "Enable", true);
        String comment = "If TRUE, Fake Players (such as Autonomous Activators) will be able to use the Watering Can.";
        ItemWateringCan.allowFakePlayers = ThermalCultivation.CONFIG.getConfiguration().getBoolean("AllowFakePlayers", category, ItemWateringCan.allowFakePlayers, comment);
        comment = "If TRUE, Water Source blocks will be removed when collecting water from the world.";
        ItemWateringCan.removeSourceBlocks = ThermalCultivation.CONFIG.getConfiguration().getBoolean("RemoveWaterBlocks", category, ItemWateringCan.removeSourceBlocks, comment);
        int capacity = 4000;
        comment = "Adjust this value to change the amount of Water (in mB) stored by a Basic Watering Can. This base value will scale with item level.";
        capacity = ThermalCultivation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, capacity / 5, capacity * 5, comment);
        for (int i = 0; i < ItemWateringCan.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemWateringCan.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int capacity, final int chance, final int radius) {
        ItemWateringCan.typeMap.put(metadata, (Object)new TypeEntry(name, capacity, chance, radius));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int capacity, final int chance, final int radius, final EnumRarity rarity) {
        this.addEntry(metadata, name, capacity, chance, radius);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemWateringCan.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        CHANCE = new int[] { 40, 50, 60, 70, 80 };
        WATER_PER_USE = new int[] { 50, 150, 300, 500, 750 };
        ItemWateringCan.enable = true;
        ItemWateringCan.allowFakePlayers = false;
        ItemWateringCan.removeSourceBlocks = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int capacity;
        public final int chance;
        public final int radius;
        
        TypeEntry(final String name, final int capacity, final int chance, final int radius) {
            this.name = name;
            this.capacity = capacity;
            this.chance = chance;
            this.radius = radius;
        }
    }
}
