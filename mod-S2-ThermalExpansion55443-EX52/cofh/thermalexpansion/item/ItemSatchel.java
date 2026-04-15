// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

import cofh.thermalfoundation.item.ItemSecurity;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Locale;
import net.minecraft.util.ResourceLocation;
import cofh.api.core.ISecurable;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.helpers.ColorHelper;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.filter.ItemFilterWrapper;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import cofh.core.init.CoreProps;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraftforge.items.ItemHandlerHelper;
import cofh.core.gui.container.InventoryContainerItemWrapper;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.EnumActionResult;
import cofh.core.util.CoreUtils;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.SecurityHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.api.item.IMultiModeItem;
import cofh.api.item.IInventoryContainerItem;
import cofh.core.item.IEnchantableItem;
import cofh.api.item.IColorableItem;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemSatchel extends ItemMulti implements IInitializer, IColorableItem, IEnchantableItem, IInventoryContainerItem, IMultiModeItem
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int VOID = 100;
    public static final int TINT_INDEX_0 = 2;
    public static final int TINT_INDEX_1 = 3;
    public static boolean enable;
    public static boolean enableSecurity;
    public static ItemStack satchelBasic;
    public static ItemStack satchelHardened;
    public static ItemStack satchelReinforced;
    public static ItemStack satchelSignalum;
    public static ItemStack satchelResonant;
    public static ItemStack satchelVoid;
    public static ItemStack satchelCreative;
    
    public static ItemStack setDefaultInventoryTag(final ItemStack container) {
        if (container.func_77978_p() == null) {
            container.func_77982_d(new NBTTagCompound());
        }
        container.func_77978_p().func_74757_a("Accessible", true);
        return container;
    }
    
    public static boolean needsTag(final ItemStack container) {
        return container.func_77978_p() == null || !container.func_77978_p().func_74764_b("Accessible");
    }
    
    public ItemSatchel() {
        super("thermalexpansion");
        this.func_77655_b("satchel");
        this.func_77637_a(ThermalExpansion.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        SecurityHelper.addAccessInformation(stack, (List)tooltip);
        if (isVoid(stack)) {
            tooltip.add(StringHelper.getInfoText("info.thermalexpansion.satchel.a.v"));
            tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.satchel.a.2"));
            tooltip.add(StringHelper.localizeFormat("info.thermalexpansion.satchel.b." + this.getMode(stack), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
            return;
        }
        if (isCreative(stack)) {
            tooltip.add(StringHelper.getInfoText("info.thermalexpansion.satchel.a.c"));
            tooltip.add(StringHelper.localize("info.thermalexpansion.satchel.a.1"));
            ItemHelper.addInventoryInformation(stack, (List)tooltip);
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.satchel.a.0"));
        tooltip.add(StringHelper.localize("info.thermalexpansion.satchel.a.1"));
        tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.satchel.a.2"));
        tooltip.add(StringHelper.localizeFormat("info.thermalexpansion.satchel.b." + this.getMode(stack), new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        ItemHelper.addInventoryInformation(stack, (List)tooltip);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemSatchel.enable && this.func_194125_a(tab)) {
            for (final int metadata : this.itemList) {
                if (metadata != 32000) {
                    items.add((Object)setDefaultInventoryTag(new ItemStack((Item)this, 1, metadata)));
                }
                else {
                    if (!TFProps.showCreativeItems) {
                        continue;
                    }
                    items.add((Object)setDefaultInventoryTag(new ItemStack((Item)this, 1, metadata)));
                }
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (isVoid(stack) && stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("Random")) {
            stack.func_77978_p().func_82580_o("Random");
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y) && super.canApplyAtEnchantingTable(stack, enchantment);
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return !isCreative(stack) && !isVoid(stack);
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public int func_77619_b() {
        return 10;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (CoreUtils.isFakePlayer((Entity)player) || hand != EnumHand.MAIN_HAND) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (needsTag(stack)) {
            setDefaultInventoryTag(stack);
        }
        if (ServerHelper.isServerWorld(world)) {
            if (SecurityHelper.isSecure(stack) && SecurityHelper.isDefaultUUID(SecurityHelper.getOwner(stack).getId())) {
                SecurityHelper.setOwner(stack, player.func_146103_bH());
                ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.cofh.secure.item.success", new Object[0]));
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
            }
            if (canPlayerAccess(stack, player)) {
                if (player.func_70093_af() && ItemHelper.getItemDamage(stack) != 32000) {
                    player.openGui((Object)ThermalExpansion.instance, 17, world, 0, 0, 0);
                }
                else {
                    player.openGui((Object)ThermalExpansion.instance, 16, world, 0, 0, 0);
                }
            }
            else if (SecurityHelper.isSecure(stack)) {
                ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.cofh.secure.warning", new Object[] { SecurityHelper.getOwnerName(stack) }));
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.func_175623_d(pos)) {
            return EnumActionResult.PASS;
        }
        final PlayerInteractEvent event = (PlayerInteractEvent)new PlayerInteractEvent.RightClickBlock(player, hand, pos, side, new Vec3d((double)hitX, (double)hitY, (double)hitZ));
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af() && canPlayerAccess(stack, player)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
                final IItemHandler cap = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
                if (ServerHelper.isServerWorld(world)) {
                    this.emptyInventoryIntoTarget(stack, cap);
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    private void emptyInventoryIntoTarget(final ItemStack stack, final IItemHandler target) {
        final InventoryContainerItemWrapper wrapper = new InventoryContainerItemWrapper(stack);
        for (int i = 0; i < this.getSizeInventory(stack); ++i) {
            final ItemStack slot = wrapper.func_70301_a(i);
            if (!slot.func_190926_b()) {
                final ItemStack remainder = ItemHandlerHelper.insertItem(target, slot, false);
                if (!isCreative(stack)) {
                    wrapper.func_70299_a(i, remainder);
                }
            }
        }
        wrapper.func_70296_d();
    }
    
    public static boolean hasHoldingEnchant(final ItemStack stack) {
        return EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack) > 0;
    }
    
    public static boolean isVoid(final ItemStack stack) {
        return ItemHelper.getItemDamage(stack) == 100;
    }
    
    public static int getLevel(final ItemStack stack) {
        if (!ItemSatchel.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemSatchel.typeMap.get(ItemHelper.getItemDamage(stack))).level;
    }
    
    public static int getStorageIndex(final ItemStack stack) {
        if (isCreative(stack) || isVoid(stack) || !ItemSatchel.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int level = ((TypeEntry)ItemSatchel.typeMap.get(ItemHelper.getItemDamage(stack))).level;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return Math.min(1 + level + enchant, CoreProps.STORAGE_SIZE.length - 1);
    }
    
    public static int getFilterSize(final ItemStack stack) {
        return CoreProps.FILTER_SIZE[getLevel(stack)];
    }
    
    public static boolean onItemPickup(final EntityItemPickupEvent event, final ItemStack stack) {
        if (!canPlayerAccess(stack, event.getEntityPlayer()) || ((ItemSatchel)stack.func_77973_b()).getMode(stack) <= 0 || isCreative(stack)) {
            return false;
        }
        final ItemFilterWrapper wrapper = new ItemFilterWrapper(stack, getFilterSize(stack));
        final ItemStack eventItem = event.getItem().func_92059_d();
        if (wrapper.getFilter().matches(eventItem)) {
            if (isVoid(stack)) {
                eventItem.func_190920_e(0);
                stack.func_190915_d(5);
                final EntityPlayer player = event.getEntityPlayer();
                player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, (MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.7f + 1.0f);
                stack.func_77978_p().func_74768_a("Random", MathHelper.RANDOM.nextInt());
                return true;
            }
            if (!(eventItem.func_77973_b() instanceof IInventoryContainerItem) || ((IInventoryContainerItem)eventItem.func_77973_b()).getSizeInventory(stack) <= 0) {
                final int count = eventItem.func_190916_E();
                final InventoryContainerItemWrapper inv = new InventoryContainerItemWrapper(stack);
                for (int i = 0; i < inv.func_70302_i_(); ++i) {
                    final ItemStack slot = inv.func_70301_a(i);
                    if (slot.func_190926_b()) {
                        inv.func_70299_a(i, eventItem.func_77946_l());
                        eventItem.func_190920_e(0);
                    }
                    else if (ItemHandlerHelper.canItemStacksStack(eventItem, slot)) {
                        final int fill = slot.func_77976_d() - slot.func_190916_E();
                        if (fill > eventItem.func_190916_E()) {
                            slot.func_190920_e(slot.func_190916_E() + eventItem.func_190916_E());
                        }
                        else {
                            slot.func_190920_e(slot.func_77976_d());
                        }
                        eventItem.func_77979_a(fill);
                    }
                    if (eventItem.func_190926_b()) {
                        break;
                    }
                }
                if (eventItem.func_190916_E() != count) {
                    stack.func_190915_d(5);
                    final EntityPlayer player2 = event.getEntityPlayer();
                    player2.field_70170_p.func_184148_a((EntityPlayer)null, player2.field_70165_t, player2.field_70163_u, player2.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((MathHelper.RANDOM.nextFloat() - MathHelper.RANDOM.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                    inv.func_70296_d();
                }
            }
        }
        return eventItem.func_190926_b();
    }
    
    public int colorMultiplier(final ItemStack stack, final int tintIndex) {
        if (tintIndex == 2 && ColorHelper.hasColor0(stack)) {
            return ColorHelper.getColor0(stack);
        }
        if (tintIndex == 3 && ColorHelper.hasColor1(stack)) {
            return ColorHelper.getColor1(stack);
        }
        return 16777215;
    }
    
    public int getMaxColorIndex(final ItemStack stack) {
        return 1;
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.holding;
    }
    
    public int getSizeInventory(final ItemStack container) {
        return CoreProps.STORAGE_SIZE[getStorageIndex(container)];
    }
    
    public int getNumModes(final ItemStack stack) {
        return isCreative(stack) ? 1 : 2;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.4f, 0.8f + 0.4f * this.getMode(stack));
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalexpansion.satchel.c." + this.getMode(stack), new Object[0]));
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("access=%s,color0=%s,color1=%s,type=%s", SecurityHelper.getAccess(stack).toString().toLowerCase(Locale.US), ColorHelper.hasColor0(stack) ? 1 : 0, ColorHelper.hasColor1(stack) ? 1 : 0, ((TypeEntry)ItemSatchel.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int access = 0; access < ISecurable.AccessMode.values().length; ++access) {
                for (int color0 = 0; color0 < 2; ++color0) {
                    for (int color2 = 0; color2 < 2; ++color2) {
                        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("access=%s,color0=%s,color1=%s,type=%s", ISecurable.AccessMode.values()[access].toString().toLowerCase(Locale.US), color0, color2, entry.getValue().name)) });
                    }
                }
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("satchel"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemSatchel.satchelBasic = this.addEntryItem(0, "standard0", 0, EnumRarity.COMMON);
        ItemSatchel.satchelHardened = this.addEntryItem(1, "standard1", 1, EnumRarity.COMMON);
        ItemSatchel.satchelReinforced = this.addEntryItem(2, "standard2", 2, EnumRarity.UNCOMMON);
        ItemSatchel.satchelSignalum = this.addEntryItem(3, "standard3", 3, EnumRarity.UNCOMMON);
        ItemSatchel.satchelResonant = this.addEntryItem(4, "standard4", 4, EnumRarity.RARE);
        ItemSatchel.satchelVoid = this.addEntryItem(100, "void", 4, EnumRarity.UNCOMMON);
        ItemSatchel.satchelCreative = this.addEntryItem(32000, "creative", 4, EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemSatchel.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemSatchel.satchelBasic, new Object[] { " R ", "IXI", "R R", 'I', "ingotTin", 'R', Items.field_151116_aA, 'X', "blockWool" });
        RecipeHelper.addShapedRecipe(ItemSatchel.satchelBasic, new Object[] { " R ", "IXI", "R R", 'I', "ingotTin", 'R', "blockRockwool", 'X', "blockWool" });
        RecipeHelper.addShapedUpgradeRecipe(ItemSatchel.satchelHardened, new Object[] { " R ", "IXI", "R R", 'I', "ingotInvar", 'R', "nuggetTin", 'X', ItemSatchel.satchelBasic });
        RecipeHelper.addShapedUpgradeRecipe(ItemSatchel.satchelReinforced, new Object[] { " R ", "IXI", "R R", 'I', "ingotElectrum", 'R', "nuggetInvar", 'X', ItemSatchel.satchelHardened });
        RecipeHelper.addShapedUpgradeRecipe(ItemSatchel.satchelSignalum, new Object[] { " R ", "IXI", "R R", 'I', "ingotSignalum", 'R', "nuggetElectrum", 'X', ItemSatchel.satchelReinforced });
        RecipeHelper.addShapedUpgradeRecipe(ItemSatchel.satchelResonant, new Object[] { " R ", "IXI", "R R", 'I', "ingotEnderium", 'R', "nuggetSignalum", 'X', ItemSatchel.satchelSignalum });
        RecipeHelper.addShapedRecipe(ItemSatchel.satchelVoid, new Object[] { " R ", "IXI", "R R", 'I', "cobblestone", 'R', Items.field_151116_aA, 'X', Items.field_151129_at });
        RecipeHelper.addShapedRecipe(ItemSatchel.satchelVoid, new Object[] { " R ", "IXI", "R R", 'I', "cobblestone", 'R', "blockRockwool", 'X', Items.field_151129_at });
        RecipeHelper.addShapelessSecureRecipe(ItemSatchel.satchelBasic, new Object[] { ItemSatchel.satchelBasic, ItemSecurity.lock });
        RecipeHelper.addShapelessSecureRecipe(ItemSatchel.satchelHardened, new Object[] { ItemSatchel.satchelHardened, ItemSecurity.lock });
        RecipeHelper.addShapelessSecureRecipe(ItemSatchel.satchelReinforced, new Object[] { ItemSatchel.satchelReinforced, ItemSecurity.lock });
        RecipeHelper.addShapelessSecureRecipe(ItemSatchel.satchelSignalum, new Object[] { ItemSatchel.satchelSignalum, ItemSecurity.lock });
        RecipeHelper.addShapelessSecureRecipe(ItemSatchel.satchelResonant, new Object[] { ItemSatchel.satchelResonant, ItemSecurity.lock });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelBasic, new Object[] { ItemSatchel.satchelBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelHardened, new Object[] { ItemSatchel.satchelHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelReinforced, new Object[] { ItemSatchel.satchelReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelSignalum, new Object[] { ItemSatchel.satchelSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelResonant, new Object[] { ItemSatchel.satchelResonant, "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelBasic, new Object[] { ItemSatchel.satchelBasic, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelHardened, new Object[] { ItemSatchel.satchelHardened, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelReinforced, new Object[] { ItemSatchel.satchelReinforced, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelSignalum, new Object[] { ItemSatchel.satchelSignalum, "dye", "dye" });
        RecipeHelper.addColorRecipe(ItemSatchel.satchelResonant, new Object[] { ItemSatchel.satchelResonant, "dye", "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemSatchel.satchelBasic, new Object[] { ItemSatchel.satchelBasic });
        RecipeHelper.addColorRemoveRecipe(ItemSatchel.satchelHardened, new Object[] { ItemSatchel.satchelHardened });
        RecipeHelper.addColorRemoveRecipe(ItemSatchel.satchelReinforced, new Object[] { ItemSatchel.satchelReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemSatchel.satchelSignalum, new Object[] { ItemSatchel.satchelSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemSatchel.satchelResonant, new Object[] { ItemSatchel.satchelResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Satchel";
        ItemSatchel.enable = ThermalExpansion.CONFIG.get(category, "Enable", ItemSatchel.enable);
    }
    
    private void addTypeEntry(final int metadata, final String name, final int level) {
        ItemSatchel.typeMap.put(metadata, (Object)new TypeEntry(name, level));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int level, final EnumRarity rarity) {
        this.addTypeEntry(metadata, name, level);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemSatchel.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        ItemSatchel.enable = true;
        ItemSatchel.enableSecurity = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int level;
        
        TypeEntry(final String name, final int level) {
            this.name = name;
            this.level = level;
        }
    }
}
