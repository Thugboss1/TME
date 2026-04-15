// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.item;

import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import cofh.core.item.ItemMulti;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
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
import cofh.thermalinnovation.ThermalInnovation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.api.item.IMultiModeItem;
import cofh.core.util.core.IInitializer;

public class ItemPump extends ItemMultiRFTool implements IInitializer, IMultiModeItem
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int CAPACITY_BASE = 40000;
    public static final int XFER_BASE = 1000;
    public static final int ENERGY_PER_USE = 100;
    public static final int[] CAPACITY;
    public static final int[] XFER;
    public static final int[] MAX_RADIUS;
    public static boolean enable;
    public static ItemStack pumpBasic;
    public static ItemStack pumpHardened;
    public static ItemStack pumpReinforced;
    public static ItemStack pumpSignalum;
    public static ItemStack pumpResonant;
    public static ItemStack pumpCreative;
    
    public ItemPump() {
        super("thermalinnovation");
        this.func_77655_b("pump");
        this.func_77637_a(ThermalInnovation.tabTools);
        this.energyPerUse = 100;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalinnovation.pump.a.0"));
        tooltip.add(StringHelper.localize("info.thermalinnovation.pump.c." + this.getMode(stack)));
        tooltip.add(StringHelper.localizeFormat("info.thermalinnovation.pump.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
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
    
    public int getItemEnchantability(final ItemStack stack) {
        return 10;
    }
    
    protected int getCapacity(final ItemStack stack) {
        if (!ItemPump.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemPump.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    protected int getReceive(final ItemStack stack) {
        if (!ItemPump.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemPump.typeMap.get(ItemHelper.getItemDamage(stack))).recv;
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemPump.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemPump.typeMap.get(metadata)).capacity;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("state=%s,type=%s", (this.getEnergyStored(stack) > 0) ? (this.isActive(stack) ? "active" : "charged") : "drained", ((TypeEntry)ItemPump.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
        final String[] states = { "charged", "active", "drained" };
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int i = 0; i < 3; ++i) {
                ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("state=%s,type=%s", states[i], entry.getValue().name)) });
            }
        }
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187630_M, SoundCategory.PLAYERS, 0.4f, 0.8f + 0.4f * this.getMode(stack));
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalinnovation.pump.c." + this.getMode(stack), new Object[0]));
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return ItemHelper.getItemDamage(stack) != 32000 && enchantment == CoreEnchantments.holding;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("pump"));
        ThermalInnovation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemPump.pumpBasic = this.addEntryItem(0, "standard0", 0, EnumRarity.COMMON);
        ItemPump.pumpHardened = this.addEntryItem(1, "standard1", 1, EnumRarity.COMMON);
        ItemPump.pumpReinforced = this.addEntryItem(2, "standard2", 2, EnumRarity.UNCOMMON);
        ItemPump.pumpSignalum = this.addEntryItem(3, "standard3", 3, EnumRarity.UNCOMMON);
        ItemPump.pumpResonant = this.addEntryItem(4, "standard4", 4, EnumRarity.RARE);
        ItemPump.pumpCreative = this.addEntryItem(32000, "creative", ItemPump.CAPACITY[4], 0, 4, EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        return ItemPump.enable;
    }
    
    private static void config() {
        final String category = "Item.Pump";
        ItemPump.enable = ThermalInnovation.CONFIG.get(category, "Enable", true);
        int capacity = 40000;
        String comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic FluiVac. This base value will scale with item level.";
        capacity = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 10000, 10000000, comment);
        int xfer = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic FluiVac. This base value will scale with item level.";
        xfer = ThermalInnovation.CONFIG.getConfiguration().getInt("BaseReceive", category, xfer, 100, 1000000, comment);
        for (int i = 0; i < ItemPump.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemPump.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] xfer2 = ItemPump.XFER;
            final int n2 = i;
            xfer2[n2] *= xfer;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int capacity, final int xfer, final int level) {
        ItemPump.typeMap.put(metadata, (Object)new TypeEntry(name, capacity, xfer, level));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int level, final EnumRarity rarity) {
        this.addEntry(metadata, name, ItemPump.CAPACITY[metadata], ItemPump.XFER[metadata], level);
        return this.addItem(metadata, name, rarity);
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int capacity, final int xfer, final int radius, final EnumRarity rarity) {
        this.addEntry(metadata, name, capacity, xfer, radius);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemPump.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        XFER = new int[] { 1, 4, 9, 16, 25 };
        MAX_RADIUS = new int[] { 0, 1, 1, 2, 2 };
        ItemPump.enable = true;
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
