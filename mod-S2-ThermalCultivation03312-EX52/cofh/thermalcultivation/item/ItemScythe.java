// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.item;

import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.block.Block;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.block.IGrowable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.core.key.KeyBindingItemMultiMode;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.EnergyHelper;
import cofh.thermalcultivation.ThermalCultivation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMultiRF;

public class ItemScythe extends ItemMultiRF implements IInitializer
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int CAPACITY_BASE = 20000;
    public static final int XFER_BASE = 1000;
    public static final int ENERGY_PER_USE = 50;
    public static final int[] ENCHANTABILITY;
    public static final int[] CAPACITY;
    public static final int[] XFER;
    public static boolean enable;
    public static ItemStack scytheBasic;
    public static ItemStack scytheHardened;
    public static ItemStack scytheReinforced;
    public static ItemStack scytheSignalum;
    public static ItemStack scytheResonant;
    public static ItemStack scytheCreative;
    
    public ItemScythe() {
        super("thermalcultivation");
        this.func_77655_b("scythe");
        this.func_77637_a(ThermalCultivation.tabTools);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public ItemStack setDefaultTag(final ItemStack stack, final int energy) {
        EnergyHelper.setDefaultEnergyTag(stack, energy);
        stack.func_77978_p().func_74768_a("Mode", this.getNumModes(stack) - 1);
        return stack;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        final int radius = this.getRadius(stack) * 2 + 1;
        tooltip.add(StringHelper.getInfoText("info.thermalcultivation.scythe.a.0"));
        tooltip.add(StringHelper.localize("info.cofh.area") + ": " + radius + "x" + radius);
        if (this.getNumModes(stack) > 1) {
            tooltip.add(StringHelper.localizeFormat("info.thermalcultivation.scythe.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        }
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
                    items.add((Object)this.setDefaultTag(new ItemStack((Item)this, 1, metadata), 0));
                    items.add((Object)this.setDefaultTag(new ItemStack((Item)this, 1, metadata), this.getBaseCapacity(metadata)));
                }
                else {
                    items.add((Object)this.setDefaultTag(new ItemStack((Item)this, 1, metadata), this.getBaseCapacity(metadata)));
                }
            }
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        if (EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185307_s);
        }
        if (EnumEnchantmentType.DIGGER.equals((Object)enchantment.field_77351_y)) {
            return enchantment.equals(Enchantments.field_185308_t);
        }
        return !EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y) && super.canApplyAtEnchantingTable(stack, enchantment);
    }
    
    public boolean onBlockStartBreak(final ItemStack stack, final BlockPos pos, final EntityPlayer player) {
        final World world = player.field_70170_p;
        final IBlockState state = world.func_180495_p(pos);
        if (player.func_70093_af()) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, 1, false);
            }
            return false;
        }
        int count = 0;
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
    Label_0163:
        for (int radius = this.getRadius(stack), i = x - radius; i <= x + radius; ++i) {
            for (int k = z - radius; k <= z + radius; ++k) {
                final BlockPos adjPos = new BlockPos(i, y, k);
                if (this.getEnergyStored(stack) < 50 * count + 1) {
                    break Label_0163;
                }
                if (this.harvestBlock(world, adjPos, player)) {
                    ++count;
                }
            }
        }
        if (count > 0 && !player.field_71075_bZ.field_75098_d) {
            this.useEnergy(stack, count, false);
            return true;
        }
        return false;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.getEnchantability(stack);
    }
    
    protected boolean harvestBlock(final World world, final BlockPos pos, final EntityPlayer player) {
        if (world.func_175623_d(pos)) {
            return false;
        }
        EntityPlayerMP playerMP = null;
        if (player instanceof EntityPlayerMP) {
            playerMP = (EntityPlayerMP)player;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (!(block instanceof IGrowable)) {
            return false;
        }
        final IGrowable grow = (IGrowable)block;
        if (grow.func_176473_a(world, pos, state, world.field_72995_K)) {
            return false;
        }
        if (!ForgeHooks.canHarvestBlock(block, player, (IBlockAccess)world, pos)) {
            return false;
        }
        int xpToDrop = 0;
        if (playerMP != null) {
            xpToDrop = ForgeHooks.onBlockBreakEvent(world, playerMP.field_71134_c.func_73081_b(), playerMP, pos);
            if (xpToDrop == -1) {
                return false;
            }
        }
        if (player.field_71075_bZ.field_75098_d) {
            if (!world.field_72995_K) {
                if (block.removedByPlayer(state, world, pos, player, false)) {
                    block.func_176206_d(world, pos, state);
                }
                playerMP.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
            }
            else {
                if (block.removedByPlayer(state, world, pos, player, false)) {
                    block.func_176206_d(world, pos, state);
                }
                Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
            }
        }
        if (!world.field_72995_K) {
            if (block.removedByPlayer(state, world, pos, player, true)) {
                block.func_176206_d(world, pos, state);
                block.func_180657_a(world, player, pos, state, world.func_175625_s(pos), player.func_184614_ca());
                if (xpToDrop > 0) {
                    block.func_180637_b(world, pos, xpToDrop);
                }
            }
            playerMP.field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
        }
        else {
            if (block.removedByPlayer(state, world, pos, player, true)) {
                block.func_176206_d(world, pos, state);
            }
            Minecraft.func_71410_x().func_147114_u().func_147297_a((Packet)new CPacketPlayerDigging(CPacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, Minecraft.func_71410_x().field_71476_x.field_178784_b));
        }
        return true;
    }
    
    protected int getCapacity(final ItemStack stack) {
        if (!ItemScythe.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemScythe.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    protected int getReceive(final ItemStack stack) {
        if (!ItemScythe.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemScythe.typeMap.get(ItemHelper.getItemDamage(stack))).recv;
    }
    
    protected int useEnergy(final ItemStack stack, final int count, final boolean simulate) {
        if (isCreative(stack)) {
            return 0;
        }
        final int unbreakingLevel = MathHelper.clamp(EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack), 0, 10);
        if (MathHelper.RANDOM.nextInt(2 + unbreakingLevel) >= 2) {
            return 0;
        }
        return this.extractEnergy(stack, count * 50, simulate);
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemScythe.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemScythe.typeMap.get(metadata)).capacity;
    }
    
    public int getEnchantability(final ItemStack stack) {
        if (!ItemScythe.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemScythe.typeMap.get(ItemHelper.getItemDamage(stack))).enchantability;
    }
    
    public int getMaxRadius(final int metadata) {
        if (!ItemScythe.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemScythe.typeMap.get(metadata)).radius;
    }
    
    public int getRadius(final ItemStack stack) {
        return 1 + this.getMode(stack);
    }
    
    public int getNumModes(final ItemStack stack) {
        return this.getMaxRadius(ItemHelper.getItemDamage(stack));
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187730_dW, SoundCategory.PLAYERS, 0.6f, 1.0f - 0.1f * this.getMode(stack));
        final int radius = this.getRadius(stack) * 2 + 1;
        ChatHelper.sendIndexedChatMessageToPlayer(player, new TextComponentTranslation("info.cofh.area", new Object[0]).func_150258_a(": " + radius + "x" + radius));
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("scythe"));
        ThermalCultivation.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemScythe.scytheBasic = this.addEntryItem(0, "standard0", ItemScythe.ENCHANTABILITY[0], ItemScythe.CAPACITY[0], ItemScythe.XFER[0], 1, EnumRarity.COMMON);
        ItemScythe.scytheHardened = this.addEntryItem(1, "standard1", ItemScythe.ENCHANTABILITY[1], ItemScythe.CAPACITY[1], ItemScythe.XFER[1], 2, EnumRarity.COMMON);
        ItemScythe.scytheReinforced = this.addEntryItem(2, "standard2", ItemScythe.ENCHANTABILITY[2], ItemScythe.CAPACITY[2], ItemScythe.XFER[2], 3, EnumRarity.UNCOMMON);
        ItemScythe.scytheSignalum = this.addEntryItem(3, "standard3", ItemScythe.ENCHANTABILITY[3], ItemScythe.CAPACITY[3], ItemScythe.XFER[3], 4, EnumRarity.UNCOMMON);
        ItemScythe.scytheResonant = this.addEntryItem(4, "standard4", ItemScythe.ENCHANTABILITY[4], ItemScythe.CAPACITY[4], ItemScythe.XFER[4], 5, EnumRarity.RARE);
        ItemScythe.scytheCreative = this.addEntryItem(32000, "creative", ItemScythe.ENCHANTABILITY[4], ItemScythe.CAPACITY[4], 0, 5, EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        return ItemScythe.enable;
    }
    
    private static void config() {
        final String category = "Item.Scythe";
        ItemScythe.enable = ThermalCultivation.CONFIG.get(category, "Enable", true);
        int capacity = 20000;
        String comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic Harvest Scythe. This base value will scale with item level.";
        capacity = ThermalCultivation.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 10000, 10000000, comment);
        int xfer = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic Harvest Scythe. This base value will scale with item level.";
        xfer = ThermalCultivation.CONFIG.getConfiguration().getInt("BaseReceive", category, xfer, 100, 1000000, comment);
        for (int i = 0; i < ItemScythe.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemScythe.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] xfer2 = ItemScythe.XFER;
            final int n2 = i;
            xfer2[n2] *= xfer;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int enchantability, final int capacity, final int xfer, final int radius) {
        ItemScythe.typeMap.put(metadata, (Object)new TypeEntry(name, enchantability, capacity, xfer, radius));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int enchantability, final int capacity, final int xfer, final int radius, final EnumRarity rarity) {
        this.addEntry(metadata, name, enchantability, capacity, xfer, radius);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemScythe.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        ENCHANTABILITY = new int[] { 10, 10, 15, 15, 20 };
        CAPACITY = new int[] { 1, 3, 6, 10, 15 };
        XFER = new int[] { 1, 4, 9, 16, 25 };
        ItemScythe.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int enchantability;
        public final int capacity;
        public final int recv;
        public final int radius;
        
        TypeEntry(final String name, final int enchantability, final int capacity, final int recv, final int radius) {
            this.name = name;
            this.enchantability = enchantability;
            this.capacity = capacity;
            this.recv = recv;
            this.radius = radius;
        }
    }
}
