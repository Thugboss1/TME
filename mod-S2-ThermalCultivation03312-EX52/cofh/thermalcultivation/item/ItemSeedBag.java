// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.item;

import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import cofh.core.init.CoreProps;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.init.CoreEnchantments;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.block.state.IBlockState;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.IPlantable;
import cofh.core.gui.container.InventoryContainerItemWrapper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import cofh.core.util.CoreUtils;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.Iterator;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalcultivation.ThermalCultivation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.HashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.api.item.INBTCopyIngredient;
import cofh.core.item.IEnchantableItem;
import cofh.api.item.IInventoryContainerItem;
import cofh.api.item.IMultiModeItem;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemSeedBag extends ItemMulti implements IInitializer, IMultiModeItem, IInventoryContainerItem, IEnchantableItem, INBTCopyIngredient
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    private static HashMap<Item, Integer> colorMap;
    public static final int CREATIVE = 32000;
    public static boolean enable;
    public static ItemStack seedBagBasic;
    public static ItemStack seedBagHardened;
    public static ItemStack seedBagReinforced;
    public static ItemStack seedBagSignalum;
    public static ItemStack seedBagResonant;
    public static ItemStack seedBagCreative;
    
    public ItemSeedBag() {
        super("thermalcultivation");
        this.func_77655_b("seed_bag");
        this.func_77637_a(ThermalCultivation.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                if (metadata != 32000) {
                    items.add((Object)this.setDefaultInventoryTag(new ItemStack((Item)this, 1, metadata)));
                }
                else {
                    if (!TFProps.showCreativeItems) {
                        continue;
                    }
                    items.add((Object)this.setDefaultInventoryTag(new ItemStack((Item)this, 1, metadata)));
                }
            }
        }
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        final int range = this.getRange(stack) * 2 + 1;
        tooltip.add(StringHelper.getInfoText("info.thermalcultivation.seed_bag.0"));
        tooltip.add(StringHelper.localize("info.cofh.area") + ": " + range + "x" + range);
        if (this.getNumModes(stack) > 1) {
            tooltip.add(StringHelper.localizeFormat("info.thermalcultivation.seed_bag.1", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        }
        ItemHelper.addInventoryInformation(stack, (List)tooltip);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player) || hand != EnumHand.MAIN_HAND) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!stack.func_77942_o()) {
            this.setDefaultInventoryTag(stack);
        }
        if (player.func_70093_af()) {
            player.openGui((Object)ThermalCultivation.instance, 0, world, 0, 0, 0);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player) || hand != EnumHand.MAIN_HAND) {
            return EnumActionResult.FAIL;
        }
        if (!stack.func_77942_o()) {
            this.setDefaultInventoryTag(stack);
        }
        if (facing != EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        if (ServerHelper.isServerWorld(world)) {
            final int range = this.getRange(stack);
            final InventoryContainerItemWrapper wrapper = new InventoryContainerItemWrapper(stack);
            for (int x = -range; x <= range; ++x) {
                for (int z = -range; z <= range; ++z) {
                    final BlockPos target = pos.func_177982_a(x, 0, z);
                    for (int i = 0; i < wrapper.func_70302_i_(); ++i) {
                        final ItemStack item = wrapper.func_70301_a(i);
                        if (!item.func_190926_b()) {
                            if (item.func_77973_b() instanceof IPlantable) {
                                final IPlantable plantable = (IPlantable)item.func_77973_b();
                                final IBlockState state = world.func_180495_p(target);
                                if (player.func_175151_a(target.func_177972_a(facing), facing, item) && state.func_177230_c().canSustainPlant(state, (IBlockAccess)world, target, EnumFacing.UP, plantable) && world.func_175623_d(target.func_177984_a())) {
                                    world.func_175656_a(target.func_177984_a(), plantable.getPlant((IBlockAccess)world, target));
                                    if (player instanceof EntityPlayerMP) {
                                        CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, target.func_177984_a(), item);
                                    }
                                    if (!isCreative(stack)) {
                                        item.func_190918_g(1);
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            wrapper.func_70296_d();
        }
        return EnumActionResult.SUCCESS;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return !isCreative(stack);
    }
    
    public int func_77619_b() {
        return 10;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return ItemHelper.getItemDamage(stack) != 32000 && enchantment == CoreEnchantments.holding;
    }
    
    public ItemStack setDefaultInventoryTag(final ItemStack container) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        container.func_77978_p().func_74768_a("Mode", this.getNumModes(container) - 1);
        return container;
    }
    
    @SideOnly(Side.CLIENT)
    public static int getSeedColor(final Item seed) {
        final TextureAtlasSprite sprite = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(new ItemStack(seed)).func_177554_e();
        final int[] data = sprite.func_147965_a(0)[0];
        final long[] avgColor = new long[3];
        int dropped = 0;
        final int minDiversion = 15;
        for (int j = 0; j < sprite.func_94216_b(); ++j) {
            for (int i = 0; i < sprite.func_94211_a(); ++i) {
                final int color = data[j * sprite.func_94211_a() + i];
                final int red = color & 0xFF;
                final int green = color >> 8 & 0xFF;
                final int blue = color >> 16 & 0xFF;
                if (Math.abs(red - green) > minDiversion || Math.abs(red - blue) > minDiversion || Math.abs(green - blue) > minDiversion) {
                    final long[] array = avgColor;
                    final int n = 2;
                    array[n] += red;
                    final long[] array2 = avgColor;
                    final int n2 = 1;
                    array2[n2] += green;
                    final long[] array3 = avgColor;
                    final int n3 = 0;
                    array3[n3] += blue;
                }
                else {
                    ++dropped;
                }
            }
        }
        final int count = sprite.func_94211_a() * sprite.func_94216_b() - dropped;
        final int avgR = (int)(avgColor[2] / count);
        final int avgG = (int)(avgColor[1] / count);
        final int avgB = (int)(avgColor[0] / count);
        return avgR | avgG << 8 | avgB << 16;
    }
    
    public static boolean onItemPickup(final EntityItemPickupEvent event, final ItemStack stack) {
        final ItemStack eventItem = event.getItem().func_92059_d();
        final int count = eventItem.func_190916_E();
        if (getCurrentSeed(stack) == null || !eventItem.func_77973_b().equals(getCurrentSeed(stack))) {
            return false;
        }
        final InventoryContainerItemWrapper inv = new InventoryContainerItemWrapper(stack);
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack slot = inv.func_70301_a(i);
            if (ItemHandlerHelper.canItemStacksStackRelaxed(eventItem, slot)) {
                final int fill = slot.func_77976_d() - slot.func_190916_E();
                if (fill > eventItem.func_190916_E()) {
                    slot.func_190920_e(slot.func_190916_E() + eventItem.func_190916_E());
                }
                else {
                    slot.func_190920_e(slot.func_77976_d());
                }
                eventItem.func_77979_a(fill);
            }
            else if (slot.func_190926_b()) {
                inv.func_70299_a(i, eventItem.func_77946_l());
                eventItem.func_190920_e(0);
            }
            if (eventItem.func_190926_b()) {
                break;
            }
        }
        if (eventItem.func_190916_E() != count) {
            stack.func_190915_d(5);
            final EntityPlayer player = event.getEntityPlayer();
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            inv.func_70296_d();
        }
        eventItem.func_190920_e(0);
        return eventItem.func_190926_b();
    }
    
    public static int getLevel(final ItemStack stack) {
        if (!ItemSeedBag.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemSeedBag.typeMap.get(ItemHelper.getItemDamage(stack))).level;
    }
    
    public static Item getCurrentSeed(final ItemStack stack) {
        final InventoryContainerItemWrapper wrapper = new InventoryContainerItemWrapper(stack);
        for (int i = 0; i < wrapper.func_70302_i_(); ++i) {
            final ItemStack item = wrapper.func_70301_a(i);
            if (!item.func_190926_b()) {
                return item.func_77973_b();
            }
        }
        return null;
    }
    
    public int getMaxRange(final int metadata) {
        if (!ItemSeedBag.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemSeedBag.typeMap.get(metadata)).range;
    }
    
    public int getRange(final ItemStack stack) {
        return 1 + this.getMode(stack);
    }
    
    public static boolean hasHoldingEnchant(final ItemStack stack) {
        return EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack) > 0;
    }
    
    public static int getStorageIndex(final ItemStack stack) {
        if (isCreative(stack) || !ItemSeedBag.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int level = ((TypeEntry)ItemSeedBag.typeMap.get(ItemHelper.getItemDamage(stack))).level;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return Math.min(1 + level + enchant, CoreProps.STORAGE_SIZE.length - 1);
    }
    
    public int getNumModes(final ItemStack stack) {
        return this.getMaxRange(ItemHelper.getItemDamage(stack));
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187907_gg, SoundCategory.PLAYERS, 0.6f, 1.0f - 0.1f * this.getMode(stack));
        final int radius = this.getRange(stack) * 2 + 1;
        ChatHelper.sendIndexedChatMessageToPlayer(player, new TextComponentTranslation("info.cofh.area", new Object[0]).func_150258_a(": " + radius + "x" + radius));
    }
    
    public int getSizeInventory(final ItemStack container) {
        return CoreProps.STORAGE_SIZE[getStorageIndex(container)];
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("seed_bag"));
        ThermalCultivation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemSeedBag.seedBagBasic = this.addEntryItem(0, "standard0", 0, 1, EnumRarity.COMMON);
        ItemSeedBag.seedBagHardened = this.addEntryItem(1, "standard1", 1, 2, EnumRarity.COMMON);
        ItemSeedBag.seedBagReinforced = this.addEntryItem(2, "standard2", 2, 3, EnumRarity.UNCOMMON);
        ItemSeedBag.seedBagSignalum = this.addEntryItem(3, "standard3", 3, 4, EnumRarity.UNCOMMON);
        ItemSeedBag.seedBagResonant = this.addEntryItem(4, "standard4", 4, 5, EnumRarity.RARE);
        ItemSeedBag.seedBagCreative = this.addEntryItem(32000, "creative", 4, 5, EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        return ItemSeedBag.enable;
    }
    
    private static void config() {
        final String category = "Item.SeedBag";
        ItemSeedBag.enable = ThermalCultivation.CONFIG.get(category, "Enable", true);
    }
    
    private void addEntry(final int metadata, final String name, final int level, final int radius) {
        ItemSeedBag.typeMap.put(metadata, (Object)new TypeEntry(name, level, radius));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int level, final int radius, final EnumRarity rarity) {
        this.addEntry(metadata, name, level, radius);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemSeedBag.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        ItemSeedBag.colorMap = new HashMap<Item, Integer>();
        ItemSeedBag.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int level;
        public final int range;
        
        TypeEntry(final String name, final int level, final int range) {
            this.name = name;
            this.level = level;
            this.range = range;
        }
    }
}
