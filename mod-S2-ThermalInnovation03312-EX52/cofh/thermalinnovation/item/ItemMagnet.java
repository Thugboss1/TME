// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import cofh.core.util.helpers.ColorHelper;
import cofh.core.util.helpers.RecipeHelper;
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
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import cofh.core.init.CoreProps;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import cofh.thermalfoundation.init.TFSounds;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.RayTracer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.filter.ItemFilterWrapper;
import net.minecraft.util.EntitySelectors;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import cofh.core.util.CoreUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import cofh.core.util.helpers.EnergyHelper;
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
import cofh.thermalinnovation.ThermalInnovation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraftforge.fml.common.Optional;
import baubles.api.IBauble;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMultiRF;

@Optional.Interface(iface = "baubles.api.IBauble", modid = "baubles")
public class ItemMagnet extends ItemMultiRF implements IInitializer, IBauble
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int CAPACITY_BASE = 40000;
    public static final int XFER_BASE = 1000;
    public static final int ENERGY_PER_ITEM = 25;
    public static final int ENERGY_PER_USE = 250;
    public static final int[] CAPACITY;
    public static final int[] XFER;
    public static boolean enable;
    public static ItemStack magnetBasic;
    public static ItemStack magnetHardened;
    public static ItemStack magnetReinforced;
    public static ItemStack magnetSignalum;
    public static ItemStack magnetResonant;
    public static ItemStack magnetCreative;
    
    public ItemMagnet() {
        super("thermalinnovation");
        this.func_77655_b("magnet");
        this.func_77637_a(ThermalInnovation.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        final int radius = this.getRadius(stack);
        tooltip.add(StringHelper.getInfoText("info.thermalinnovation.magnet.a.0"));
        tooltip.add(StringHelper.localize("info.thermalinnovation.magnet.a.1"));
        tooltip.add(StringHelper.getNoticeText("info.thermalinnovation.magnet.a.2"));
        tooltip.add(StringHelper.localizeFormat("info.thermalinnovation.magnet.b." + this.getMode(stack), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        tooltip.add("§6" + StringHelper.localize("info.cofh.radius") + ": " + radius + "§r");
        if (isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": 1.21G RF");
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemMagnet.enable && this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                if (metadata != 32000) {
                    if (TFProps.showEmptyItems) {
                        items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, metadata), 0));
                    }
                    if (!TFProps.showFullItems) {
                        continue;
                    }
                    items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, metadata), this.getBaseCapacity(metadata)));
                }
                else {
                    if (!TFProps.showCreativeItems) {
                        continue;
                    }
                    items.add((Object)EnergyHelper.setDefaultEnergyTag(new ItemStack((Item)this, 1, metadata), this.getBaseCapacity(metadata)));
                }
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (world.func_82737_E() % 8L != 0L) {
            return;
        }
        if (!(entity instanceof EntityPlayer) || CoreUtils.isFakePlayer(entity) || entity.func_70093_af() || this.getMode(stack) <= 0) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        if (this.getEnergyStored(stack) < 25 && !player.field_71075_bZ.field_75098_d) {
            return;
        }
        final int radius = this.getRadius(stack);
        final int radSq = radius * radius;
        final AxisAlignedBB area = new AxisAlignedBB(player.func_180425_c().func_177982_a(-radius, -radius, -radius), player.func_180425_c().func_177982_a(1 + radius, 1 + radius, 1 + radius));
        final List<EntityItem> items = world.func_175647_a((Class)EntityItem.class, area, EntitySelectors.field_94557_a);
        final ItemFilterWrapper wrapper = new ItemFilterWrapper(stack, getFilterSize(stack));
        if (ServerHelper.isClientWorld(world)) {
            for (final EntityItem item : items) {
                if (!item.func_174874_s()) {
                    if (item.getEntityData().func_74767_n("PreventRemoteMovement")) {
                        continue;
                    }
                    if (item.func_174791_d().func_72436_e(player.func_174791_d()) > radSq || !wrapper.getFilter().matches(item.func_92059_d())) {
                        continue;
                    }
                    world.func_175688_a(EnumParticleTypes.REDSTONE, item.field_70165_t, item.field_70163_u, item.field_70161_v, 0.0, 0.0, 0.0, new int[] { 0 });
                }
            }
        }
        else {
            int itemCount = 0;
            for (final EntityItem item2 : items) {
                if (!item2.func_174874_s()) {
                    if (item2.getEntityData().func_74767_n("PreventRemoteMovement")) {
                        continue;
                    }
                    if ((item2.func_145800_j() != null && item2.func_145800_j().equals(player.func_70005_c_()) && item2.field_70292_b < 64) || item2.func_174791_d().func_72436_e(player.func_174791_d()) > radSq || !wrapper.getFilter().matches(item2.func_92059_d())) {
                        continue;
                    }
                    item2.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                    item2.func_174867_a(0);
                    ++itemCount;
                }
            }
            if (!player.field_71075_bZ.field_75098_d) {
                this.extractEnergy(stack, 25 * itemCount, false);
            }
        }
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player)) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (player.func_70093_af()) {
            player.openGui((Object)ThermalInnovation.instance, 17, world, 0, 0, 0);
        }
        else if (this.getEnergyStored(stack) >= 250 || player.field_71075_bZ.field_75098_d) {
            final RayTraceResult traceResult = RayTracer.retrace(player, 64.0);
            if (traceResult == null || traceResult.field_72313_a != RayTraceResult.Type.BLOCK) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
            }
            final int radius = this.getRadius(stack);
            final int radSq = radius * radius;
            final AxisAlignedBB area = new AxisAlignedBB(traceResult.func_178782_a().func_177982_a(-radius, -radius, -radius), traceResult.func_178782_a().func_177982_a(1 + radius, 1 + radius, 1 + radius));
            final List<EntityItem> items = world.func_175647_a((Class)EntityItem.class, area, EntitySelectors.field_94557_a);
            final ItemFilterWrapper wrapper = new ItemFilterWrapper(stack, getFilterSize(stack));
            if (ServerHelper.isClientWorld(world)) {
                for (final EntityItem item : items) {
                    if (item.func_174791_d().func_72436_e(traceResult.field_72307_f) <= radSq && wrapper.getFilter().matches(item.func_92059_d())) {
                        world.func_175688_a(EnumParticleTypes.PORTAL, item.field_70165_t, item.field_70163_u, item.field_70161_v, 0.0, 0.0, 0.0, new int[] { 0 });
                    }
                }
            }
            else {
                int itemCount = 0;
                for (final EntityItem item2 : items) {
                    if (item2.func_174791_d().func_72436_e(traceResult.field_72307_f) <= radSq && wrapper.getFilter().matches(item2.func_92059_d())) {
                        item2.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                        item2.func_174867_a(0);
                        ++itemCount;
                    }
                }
                if (!player.field_71075_bZ.field_75098_d) {
                    this.extractEnergy(stack, 250 + 25 * itemCount, false);
                }
            }
            player.func_184609_a(hand);
            stack.func_190915_d(5);
            player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), TFSounds.magnetUse, SoundCategory.PLAYERS, 0.4f, 1.0f);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.FAIL;
    }
    
    protected int getCapacity(final ItemStack stack) {
        if (!ItemMagnet.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemMagnet.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    protected int getReceive(final ItemStack stack) {
        if (!ItemMagnet.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemMagnet.typeMap.get(ItemHelper.getItemDamage(stack))).recv;
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemMagnet.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemMagnet.typeMap.get(metadata)).capacity;
    }
    
    public int getRadius(final ItemStack stack) {
        if (!ItemMagnet.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemMagnet.typeMap.get(ItemHelper.getItemDamage(stack))).level + 4;
    }
    
    public static int getLevel(final ItemStack stack) {
        if (!ItemMagnet.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemMagnet.typeMap.get(ItemHelper.getItemDamage(stack))).level;
    }
    
    public static int getFilterSize(final ItemStack stack) {
        return CoreProps.FILTER_SIZE[getLevel(stack)];
    }
    
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.TRINKET;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final World world = player.field_70170_p;
        if (world.func_82737_E() % 8L != 0L) {
            return;
        }
        if (!(player instanceof EntityPlayer) || CoreUtils.isFakePlayer((Entity)player) || player.func_70093_af() || this.getMode(stack) <= 0) {
            return;
        }
        final EntityPlayer castPlayer = (EntityPlayer)player;
        if (this.getEnergyStored(stack) < 25 && !castPlayer.field_71075_bZ.field_75098_d) {
            return;
        }
        final int radius = this.getRadius(stack);
        final int radSq = radius * radius;
        final AxisAlignedBB area = new AxisAlignedBB(player.func_180425_c().func_177982_a(-radius, -radius, -radius), player.func_180425_c().func_177982_a(1 + radius, 1 + radius, 1 + radius));
        final List<EntityItem> items = world.func_175647_a((Class)EntityItem.class, area, EntitySelectors.field_94557_a);
        final ItemFilterWrapper wrapper = new ItemFilterWrapper(stack, getFilterSize(stack));
        if (ServerHelper.isClientWorld(world)) {
            for (final EntityItem item : items) {
                if (item.getEntityData().func_74767_n("PreventRemoteMovement")) {
                    continue;
                }
                if (item.func_174791_d().func_72436_e(player.func_174791_d()) > radSq || !wrapper.getFilter().matches(item.func_92059_d())) {
                    continue;
                }
                world.func_175688_a(EnumParticleTypes.REDSTONE, item.field_70165_t, item.field_70163_u, item.field_70161_v, 0.0, 0.0, 0.0, new int[] { 0 });
            }
        }
        else {
            int itemCount = 0;
            for (final EntityItem item2 : items) {
                if (item2.getEntityData().func_74767_n("PreventRemoteMovement")) {
                    continue;
                }
                if ((item2.func_145800_j() != null && item2.func_145800_j().equals(player.func_70005_c_()) && item2.field_70292_b < 64) || item2.func_174791_d().func_72436_e(player.func_174791_d()) > radSq || !wrapper.getFilter().matches(item2.func_92059_d())) {
                    continue;
                }
                item2.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                item2.func_174867_a(0);
                ++itemCount;
            }
            if (!castPlayer.field_71075_bZ.field_75098_d) {
                this.extractEnergy(stack, 25 * itemCount, false);
            }
        }
    }
    
    public boolean willAutoSync(final ItemStack stack, final EntityLivingBase player) {
        return true;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), TFSounds.magnetUse, SoundCategory.PLAYERS, 0.4f, 0.8f + 0.4f * this.getMode(stack));
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalinnovation.magnet.c." + this.getMode(stack), new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,state=%s,type=%s", ColorHelper.hasColor0(stack) ? 1 : 0, (this.getEnergyStored(stack) > 0) ? ((this.getMode(stack) == 1) ? "active" : "charged") : "drained", ((TypeEntry)ItemMagnet.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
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
        ForgeRegistries.ITEMS.register(this.setRegistryName("magnet"));
        ThermalInnovation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemMagnet.magnetBasic = this.addEntryItem(0, "standard0", 0, EnumRarity.COMMON);
        ItemMagnet.magnetHardened = this.addEntryItem(1, "standard1", 1, EnumRarity.COMMON);
        ItemMagnet.magnetReinforced = this.addEntryItem(2, "standard2", 2, EnumRarity.UNCOMMON);
        ItemMagnet.magnetSignalum = this.addEntryItem(3, "standard3", 3, EnumRarity.UNCOMMON);
        ItemMagnet.magnetResonant = this.addEntryItem(4, "standard4", 4, EnumRarity.RARE);
        ItemMagnet.magnetCreative = this.addEntryItem(32000, "creative", ItemMagnet.CAPACITY[4], 0, 4, EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemMagnet.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemMagnet.magnetBasic, new Object[] { "IRI", "XIX", " R ", 'I', "ingotIron", 'R', "dustRedstone", 'X', "ingotLead" });
        RecipeHelper.addShapedUpgradeRecipe(ItemMagnet.magnetHardened, new Object[] { " R ", "IXI", "R R", 'I', "ingotInvar", 'R', "nuggetCopper", 'X', ItemMagnet.magnetBasic });
        RecipeHelper.addShapedUpgradeRecipe(ItemMagnet.magnetReinforced, new Object[] { " R ", "IXI", "R R", 'I', "ingotElectrum", 'R', "nuggetInvar", 'X', ItemMagnet.magnetHardened });
        RecipeHelper.addShapedUpgradeRecipe(ItemMagnet.magnetSignalum, new Object[] { " R ", "IXI", "R R", 'I', "ingotSignalum", 'R', "nuggetElectrum", 'X', ItemMagnet.magnetReinforced });
        RecipeHelper.addShapedUpgradeRecipe(ItemMagnet.magnetResonant, new Object[] { " R ", "IXI", "R R", 'I', "ingotEnderium", 'R', "nuggetSignalum", 'X', ItemMagnet.magnetSignalum });
        RecipeHelper.addColorRecipe(ItemMagnet.magnetBasic, new Object[] { ItemMagnet.magnetBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemMagnet.magnetHardened, new Object[] { ItemMagnet.magnetHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemMagnet.magnetReinforced, new Object[] { ItemMagnet.magnetReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemMagnet.magnetSignalum, new Object[] { ItemMagnet.magnetSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemMagnet.magnetResonant, new Object[] { ItemMagnet.magnetResonant, "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemMagnet.magnetBasic, new Object[] { ItemMagnet.magnetBasic });
        RecipeHelper.addColorRemoveRecipe(ItemMagnet.magnetHardened, new Object[] { ItemMagnet.magnetHardened });
        RecipeHelper.addColorRemoveRecipe(ItemMagnet.magnetReinforced, new Object[] { ItemMagnet.magnetReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemMagnet.magnetSignalum, new Object[] { ItemMagnet.magnetSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemMagnet.magnetResonant, new Object[] { ItemMagnet.magnetResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Magnet";
        ItemMagnet.enable = ThermalInnovation.CONFIG.get(category, "Enable", true);
        int capacity = 40000;
        String comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic Fluxomagnet. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 10000, 10000000, comment);
        int xfer = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic Fluxomagnet. This base value will scale with item level.";
        xfer = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseReceive", category, xfer, 100, 1000000, comment);
        for (int i = 0; i < ItemMagnet.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemMagnet.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] xfer2 = ItemMagnet.XFER;
            final int n2 = i;
            xfer2[n2] *= xfer;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int capacity, final int xfer, final int level) {
        ItemMagnet.typeMap.put(metadata, (Object)new TypeEntry(name, capacity, xfer, level));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int level, final EnumRarity rarity) {
        this.addEntry(metadata, name, ItemMagnet.CAPACITY[metadata], ItemMagnet.XFER[metadata], level);
        return this.addItem(metadata, name, rarity);
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int capacity, final int xfer, final int radius, final EnumRarity rarity) {
        this.addEntry(metadata, name, capacity, xfer, radius);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemMagnet.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        XFER = new int[] { 1, 4, 9, 16, 25 };
        ItemMagnet.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int capacity;
        public final int recv;
        public final int level;
        
        TypeEntry(final String name, final int capacity, final int recv, final int level) {
            this.name = name;
            this.capacity = capacity;
            this.recv = recv;
            this.level = level;
        }
    }
}
