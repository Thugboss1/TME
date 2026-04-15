// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.item;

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
import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraftforge.energy.IEnergyStorage;
import cofh.redstoneflux.api.IEnergyContainerItem;
import java.util.Arrays;
import com.google.common.collect.Iterables;
import cofh.core.util.helpers.BaublesHelper;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.CoreUtils;
import cofh.core.util.helpers.ServerHelper;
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
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraftforge.fml.common.Optional;
import baubles.api.IBauble;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMultiRF;

@Optional.Interface(iface = "baubles.api.IBauble", modid = "baubles")
public class ItemCapacitor extends ItemMultiRF implements IInitializer, IBauble
{
    private static Int2ObjectOpenHashMap<TypeEntry> typeMap;
    public static final int EQUIPMENT = 0;
    public static final int INVENTORY = 1;
    public static final int CAPACITY_BASE = 1000000;
    public static final int XFER_BASE = 1000;
    public static final int[] CAPACITY;
    public static final int[] RECV;
    public static final int[] SEND;
    public static boolean enable;
    public static ItemStack capacitorBasic;
    public static ItemStack capacitorHardened;
    public static ItemStack capacitorReinforced;
    public static ItemStack capacitorSignalum;
    public static ItemStack capacitorResonant;
    public static ItemStack capacitorCreative;
    
    public ItemCapacitor() {
        super("thermalexpansion");
        this.func_77655_b("capacitor");
        this.func_77637_a(ThermalExpansion.tabTools);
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
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.capacitor.a.0"));
        if (this.isActive(stack)) {
            tooltip.add(StringHelper.getNoticeText("info.thermalexpansion.capacitor.d." + this.getMode(stack)));
            tooltip.add(StringHelper.getDeactivationText("info.thermalexpansion.capacitor.c.1"));
        }
        else {
            tooltip.add(StringHelper.getActivationText("info.thermalexpansion.capacitor.c.0"));
        }
        tooltip.add(StringHelper.localizeFormat("info.thermalexpansion.capacitor.b.0", new Object[] { StringHelper.getKeyName(KeyBindingItemMultiMode.INSTANCE.getKey()) }));
        if (isCreative(stack)) {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": 1.21G RF");
            tooltip.add(StringHelper.localize("info.cofh.send") + ": " + StringHelper.formatNumber((long)this.getSend(stack)) + " RF/t");
        }
        else {
            tooltip.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber((long)this.getEnergyStored(stack)) + " / " + StringHelper.getScaledNumber((long)this.getMaxEnergyStored(stack)) + " RF");
            tooltip.add(StringHelper.localize("info.cofh.send") + "/" + StringHelper.localize("info.cofh.receive") + ": " + StringHelper.formatNumber((long)this.getSend(stack)) + "/" + StringHelper.formatNumber((long)this.getReceive(stack)) + " RF/t");
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (ItemCapacitor.enable && this.func_194125_a(tab)) {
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
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean isSelected) {
        if (ServerHelper.isClientWorld(world) || CoreUtils.isFakePlayer(entity) || !this.isActive(stack)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        Iterable<ItemStack> equipment = null;
        switch (this.getMode(stack)) {
            case 0: {
                equipment = Iterables.concat(player.func_184209_aF(), BaublesHelper.getBaubles((Entity)player));
                break;
            }
            case 1: {
                equipment = (Iterable<ItemStack>)player.field_71071_by.field_70462_a;
                break;
            }
            default: {
                equipment = Iterables.concat((Iterable)Arrays.asList((Iterable)player.field_71071_by.field_70462_a, (Iterable)player.field_71071_by.field_70460_b, (Iterable)player.field_71071_by.field_184439_c, BaublesHelper.getBaubles((Entity)player)));
                break;
            }
        }
        for (final ItemStack equipmentStack : equipment) {
            if (equipmentStack.equals(stack)) {
                continue;
            }
            if (EnergyHelper.isEnergyContainerItem(equipmentStack)) {
                this.extractEnergy(stack, ((IEnergyContainerItem)equipmentStack.func_77973_b()).receiveEnergy(equipmentStack, Math.min(this.getEnergyStored(stack), this.getSend(stack)), false), false);
            }
            else {
                if (!EnergyHelper.isEnergyHandler(equipmentStack)) {
                    continue;
                }
                final IEnergyStorage handler = EnergyHelper.getEnergyHandler(equipmentStack);
                if (handler == null) {
                    continue;
                }
                this.extractEnergy(stack, handler.receiveEnergy(Math.min(this.getEnergyStored(stack), this.getSend(stack)), false), false);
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
        if (player.func_70093_af() && this.setActiveState(stack, !this.isActive(stack))) {
            if (this.isActive(stack)) {
                player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.8f);
            }
            else {
                player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.2f, 0.5f);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.FAIL;
    }
    
    public boolean setActiveState(final ItemStack stack, final boolean state) {
        if (this.getEnergyStored(stack) > 0) {
            stack.func_77978_p().func_74757_a("Active", state);
            return true;
        }
        stack.func_77978_p().func_74757_a("Active", false);
        return false;
    }
    
    protected int getCapacity(final ItemStack stack) {
        if (!ItemCapacitor.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        final int capacity = ((TypeEntry)ItemCapacitor.typeMap.get(ItemHelper.getItemDamage(stack))).capacity;
        final int enchant = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
        return capacity + capacity * enchant / 2;
    }
    
    protected int getReceive(final ItemStack stack) {
        if (!ItemCapacitor.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemCapacitor.typeMap.get(ItemHelper.getItemDamage(stack))).recv;
    }
    
    public int getSend(final ItemStack stack) {
        if (!ItemCapacitor.typeMap.containsKey(ItemHelper.getItemDamage(stack))) {
            return 0;
        }
        return ((TypeEntry)ItemCapacitor.typeMap.get(ItemHelper.getItemDamage(stack))).send;
    }
    
    public int getBaseCapacity(final int metadata) {
        if (!ItemCapacitor.typeMap.containsKey(metadata)) {
            return 0;
        }
        return ((TypeEntry)ItemCapacitor.typeMap.get(metadata)).capacity;
    }
    
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.TRINKET;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        final World world = entity.field_70170_p;
        if (ServerHelper.isClientWorld(world) || !this.isActive(stack)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        Iterable<ItemStack> equipment = null;
        switch (this.getMode(stack)) {
            case 0: {
                equipment = Iterables.concat(entity.func_184209_aF(), BaublesHelper.getBaubles((Entity)entity));
                break;
            }
            case 1: {
                equipment = (Iterable<ItemStack>)player.field_71071_by.field_70462_a;
                break;
            }
            default: {
                equipment = Iterables.concat((Iterable)Arrays.asList((Iterable)player.field_71071_by.field_70462_a, (Iterable)player.field_71071_by.field_70460_b, (Iterable)player.field_71071_by.field_184439_c, BaublesHelper.getBaubles((Entity)player)));
                break;
            }
        }
        for (final ItemStack equipmentStack : equipment) {
            if (equipmentStack.equals(stack)) {
                continue;
            }
            if (EnergyHelper.isEnergyContainerItem(equipmentStack)) {
                this.extractEnergy(stack, ((IEnergyContainerItem)equipmentStack.func_77973_b()).receiveEnergy(equipmentStack, Math.min(this.getEnergyStored(stack), this.getSend(stack)), false), false);
            }
            else {
                if (!EnergyHelper.isEnergyHandler(equipmentStack)) {
                    continue;
                }
                final IEnergyStorage handler = EnergyHelper.getEnergyHandler(equipmentStack);
                if (handler == null) {
                    continue;
                }
                this.extractEnergy(stack, handler.receiveEnergy(Math.min(this.getEnergyStored(stack), this.getSend(stack)), false), false);
            }
        }
    }
    
    public boolean willAutoSync(final ItemStack stack, final EntityLivingBase player) {
        return true;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77978_p() == null) {
            EnergyHelper.setDefaultEnergyTag(container, 0);
        }
        if (isCreative(container)) {
            return maxExtract;
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int extract = Math.min(maxExtract, Math.min(stored, this.getSend(container)));
        if (!simulate) {
            stored -= extract;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return extract;
    }
    
    public int getNumModes(final ItemStack stack) {
        return 3;
    }
    
    public void onModeChange(final EntityPlayer player, final ItemStack stack) {
        player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187750_dc, SoundCategory.PLAYERS, 0.4f, (this.isActive(stack) ? 0.7f : 0.5f) + 0.1f * this.getMode(stack));
        ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("info.thermalexpansion.capacitor.d." + this.getMode(stack), new Object[0]));
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerItemWrapper(stack, (IEnergyContainerItem)this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,mode=%s_%s,type=%s", ColorHelper.hasColor0(stack) ? 1 : 0, (this.getEnergyStored(stack) > 0 && this.isActive(stack)) ? 1 : 0, this.getMode(stack), ((TypeEntry)ItemCapacitor.typeMap.get(ItemHelper.getItemDamage(stack))).name)));
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            for (int color0 = 0; color0 < 2; ++color0) {
                for (int active = 0; active < 2; ++active) {
                    for (int mode = 0; mode < 3; ++mode) {
                        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation(this.getRegistryName(), String.format("color0=%s,mode=%s_%s,type=%s", color0, active, mode, entry.getValue().name)) });
                    }
                }
            }
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("capacitor"));
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        config();
        ItemCapacitor.capacitorBasic = this.addEntryItem(0, "standard0", EnumRarity.COMMON);
        ItemCapacitor.capacitorHardened = this.addEntryItem(1, "standard1", EnumRarity.COMMON);
        ItemCapacitor.capacitorReinforced = this.addEntryItem(2, "standard2", EnumRarity.UNCOMMON);
        ItemCapacitor.capacitorSignalum = this.addEntryItem(3, "standard3", EnumRarity.UNCOMMON);
        ItemCapacitor.capacitorResonant = this.addEntryItem(4, "standard4", EnumRarity.RARE);
        ItemCapacitor.capacitorCreative = this.addEntryItem(32000, "creative", ItemCapacitor.SEND[4] * 10, 0, ItemCapacitor.CAPACITY[4], EnumRarity.EPIC);
        return true;
    }
    
    public boolean initialize() {
        if (!ItemCapacitor.enable) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemCapacitor.capacitorBasic, new Object[] { " R ", "IXI", "RYR", 'I', "ingotLead", 'R', "dustRedstone", 'X', "ingotCopper", 'Y', "dustSulfur" });
        RecipeHelper.addShapedUpgradeRecipe(ItemCapacitor.capacitorHardened, new Object[] { " R ", "IXI", "RYR", 'I', "ingotInvar", 'R', "dustRedstone", 'X', ItemCapacitor.capacitorBasic, 'Y', "ingotTin" });
        RecipeHelper.addShapedUpgradeRecipe(ItemCapacitor.capacitorReinforced, new Object[] { " R ", "IXI", "RYR", 'I', "ingotElectrum", 'R', "dustRedstone", 'X', ItemCapacitor.capacitorHardened, 'Y', "blockGlassHardened" });
        RecipeHelper.addShapedUpgradeRecipe(ItemCapacitor.capacitorSignalum, new Object[] { " R ", "IXI", "RYR", 'I', "ingotSignalum", 'R', "dustRedstone", 'X', ItemCapacitor.capacitorReinforced, 'Y', "dustCryotheum" });
        RecipeHelper.addShapedUpgradeRecipe(ItemCapacitor.capacitorResonant, new Object[] { " R ", "IXI", "RYR", 'I', "ingotEnderium", 'R', "dustRedstone", 'X', ItemCapacitor.capacitorSignalum, 'Y', "dustPyrotheum" });
        RecipeHelper.addColorRecipe(ItemCapacitor.capacitorBasic, new Object[] { ItemCapacitor.capacitorBasic, "dye" });
        RecipeHelper.addColorRecipe(ItemCapacitor.capacitorHardened, new Object[] { ItemCapacitor.capacitorHardened, "dye" });
        RecipeHelper.addColorRecipe(ItemCapacitor.capacitorReinforced, new Object[] { ItemCapacitor.capacitorReinforced, "dye" });
        RecipeHelper.addColorRecipe(ItemCapacitor.capacitorSignalum, new Object[] { ItemCapacitor.capacitorSignalum, "dye" });
        RecipeHelper.addColorRecipe(ItemCapacitor.capacitorResonant, new Object[] { ItemCapacitor.capacitorResonant, "dye" });
        RecipeHelper.addColorRemoveRecipe(ItemCapacitor.capacitorBasic, new Object[] { ItemCapacitor.capacitorBasic });
        RecipeHelper.addColorRemoveRecipe(ItemCapacitor.capacitorHardened, new Object[] { ItemCapacitor.capacitorHardened });
        RecipeHelper.addColorRemoveRecipe(ItemCapacitor.capacitorReinforced, new Object[] { ItemCapacitor.capacitorReinforced });
        RecipeHelper.addColorRemoveRecipe(ItemCapacitor.capacitorSignalum, new Object[] { ItemCapacitor.capacitorSignalum });
        RecipeHelper.addColorRemoveRecipe(ItemCapacitor.capacitorResonant, new Object[] { ItemCapacitor.capacitorResonant });
        return true;
    }
    
    private static void config() {
        final String category = "Item.Capacitor";
        ItemCapacitor.enable = ThermalExpansion.CONFIG.get(category, "Enable", true);
        int capacity = 1000000;
        String comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic Flux Capacitor. This base value will scale with item level.";
        capacity = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 10000, 10000000, comment);
        int recv = 2000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic Flux Capacitor. This base value will scale with item level.";
        recv = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseReceive", category, recv, 100, 1000000, comment);
        int send = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be sent by a Basic Flux Capacitor. This base value will scale with item level.";
        send = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseSend", category, send, 100, 1000000, comment);
        for (int i = 0; i < ItemCapacitor.CAPACITY.length; ++i) {
            final int[] capacity2 = ItemCapacitor.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] recv2 = ItemCapacitor.RECV;
            final int n2 = i;
            recv2[n2] *= recv;
            final int[] send2 = ItemCapacitor.SEND;
            final int n3 = i;
            send2[n3] *= send;
        }
    }
    
    private void addEntry(final int metadata, final String name, final int send, final int recv, final int capacity) {
        ItemCapacitor.typeMap.put(metadata, (Object)new TypeEntry(name, send, recv, capacity));
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final EnumRarity rarity) {
        this.addEntry(metadata, name, ItemCapacitor.SEND[metadata], ItemCapacitor.RECV[metadata], ItemCapacitor.CAPACITY[metadata]);
        return this.addItem(metadata, name, rarity);
    }
    
    private ItemStack addEntryItem(final int metadata, final String name, final int send, final int recv, final int capacity, final EnumRarity rarity) {
        this.addEntry(metadata, name, send, recv, capacity);
        return this.addItem(metadata, name, rarity);
    }
    
    static {
        ItemCapacitor.typeMap = (Int2ObjectOpenHashMap<TypeEntry>)new Int2ObjectOpenHashMap();
        CAPACITY = new int[] { 1, 4, 9, 16, 25 };
        RECV = new int[] { 1, 4, 9, 16, 25 };
        SEND = new int[] { 1, 4, 9, 16, 25 };
        ItemCapacitor.enable = true;
    }
    
    public class TypeEntry
    {
        public final String name;
        public final int send;
        public final int recv;
        public final int capacity;
        
        TypeEntry(final String name, final int send, final int recv, final int capacity) {
            this.name = name;
            this.send = send;
            this.recv = recv;
            this.capacity = capacity;
        }
    }
}
