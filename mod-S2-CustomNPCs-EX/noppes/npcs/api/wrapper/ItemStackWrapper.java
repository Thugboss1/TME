// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.ItemStackEmptyWrapper;
import noppes.npcs.NoppesUtilPlayer;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemWrittenBook;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.init.Items;
import noppes.npcs.items.ItemScripted;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.item.ItemSword;
import net.minecraftforge.common.IPlantable;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EnumCreatureAttribute;
import com.google.common.collect.HashMultimap;
import net.minecraft.item.ItemFood;
import noppes.npcs.api.entity.IEntityLiving;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.INbt;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import java.util.Iterator;
import com.google.common.collect.Multimap;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.nbt.NBTTagList;
import noppes.npcs.api.CustomNPCsException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTPrimitive;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.api.entity.data.IData;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Map;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import noppes.npcs.api.item.IItemStack;

public class ItemStackWrapper implements IItemStack, ICapabilityProvider, ICapabilitySerializable
{
    private Map<String, Object> tempData;
    @CapabilityInject(ItemStackWrapper.class)
    public static Capability<ItemStackWrapper> ITEMSCRIPTEDDATA_CAPABILITY;
    private static final EntityEquipmentSlot[] VALID_EQUIPMENT_SLOTS;
    public ItemStack item;
    private NBTTagCompound storedData;
    public static ItemStackWrapper AIR;
    private final IData tempdata;
    private final IData storeddata;
    private static final ResourceLocation key;
    
    protected ItemStackWrapper(final ItemStack item) {
        this.tempData = new HashMap<String, Object>();
        this.storedData = new NBTTagCompound();
        this.tempdata = new IData() {
            @Override
            public void put(final String key, final Object value) {
                ItemStackWrapper.this.tempData.put(key, value);
            }
            
            @Override
            public Object get(final String key) {
                return ItemStackWrapper.this.tempData.get(key);
            }
            
            @Override
            public void remove(final String key) {
                ItemStackWrapper.this.tempData.remove(key);
            }
            
            @Override
            public boolean has(final String key) {
                return ItemStackWrapper.this.tempData.containsKey(key);
            }
            
            @Override
            public void clear() {
                ItemStackWrapper.this.tempData.clear();
            }
            
            @Override
            public String[] getKeys() {
                return (String[])ItemStackWrapper.this.tempData.keySet().toArray(new String[ItemStackWrapper.this.tempData.size()]);
            }
        };
        this.storeddata = new IData() {
            @Override
            public void put(final String key, final Object value) {
                if (value instanceof Number) {
                    ItemStackWrapper.this.storedData.func_74780_a(key, ((Number)value).doubleValue());
                }
                else if (value instanceof String) {
                    ItemStackWrapper.this.storedData.func_74778_a(key, (String)value);
                }
            }
            
            @Override
            public Object get(final String key) {
                if (!ItemStackWrapper.this.storedData.func_74764_b(key)) {
                    return null;
                }
                final NBTBase base = ItemStackWrapper.this.storedData.func_74781_a(key);
                if (base instanceof NBTPrimitive) {
                    return ((NBTPrimitive)base).func_150286_g();
                }
                return ((NBTTagString)base).func_150285_a_();
            }
            
            @Override
            public void remove(final String key) {
                ItemStackWrapper.this.storedData.func_82580_o(key);
            }
            
            @Override
            public boolean has(final String key) {
                return ItemStackWrapper.this.storedData.func_74764_b(key);
            }
            
            @Override
            public void clear() {
                ItemStackWrapper.this.storedData = new NBTTagCompound();
            }
            
            @Override
            public String[] getKeys() {
                return ItemStackWrapper.this.storedData.func_150296_c().toArray(new String[ItemStackWrapper.this.storedData.func_150296_c().size()]);
            }
        };
        this.item = item;
    }
    
    @Override
    public IData getTempdata() {
        return this.tempdata;
    }
    
    @Override
    public IData getStoreddata() {
        return this.storeddata;
    }
    
    @Override
    public int getStackSize() {
        return this.item.func_190916_E();
    }
    
    @Override
    public void setStackSize(final int size) {
        if (size > this.getMaxStackSize()) {
            throw new CustomNPCsException("Can't set the stacksize bigger than MaxStacksize", new Object[0]);
        }
        this.item.func_190920_e(size);
    }
    
    @Override
    public void setAttribute(final String name, final double value) {
        this.setAttribute(name, value, -1);
    }
    
    @Override
    public void setAttribute(final String name, final double value, final int slot) {
        if (slot < -1 || slot > 5) {
            throw new CustomNPCsException("Slot has to be between -1 and 5, given was: " + slot, new Object[0]);
        }
        NBTTagCompound compound = this.item.func_77978_p();
        if (compound == null) {
            this.item.func_77982_d(compound = new NBTTagCompound());
        }
        final NBTTagList nbttaglist = compound.func_150295_c("AttributeModifiers", 10);
        final NBTTagList newList = new NBTTagList();
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound c = nbttaglist.func_150305_b(i);
            if (!c.func_74779_i("AttributeName").equals(name)) {
                newList.func_74742_a((NBTBase)c);
            }
        }
        if (value != 0.0) {
            final NBTTagCompound nbttagcompound = SharedMonsterAttributes.func_111262_a(new AttributeModifier(name, value, 0));
            nbttagcompound.func_74778_a("AttributeName", name);
            if (slot >= 0) {
                nbttagcompound.func_74778_a("Slot", EntityEquipmentSlot.values()[slot].func_188450_d());
            }
            newList.func_74742_a((NBTBase)nbttagcompound);
        }
        compound.func_74782_a("AttributeModifiers", (NBTBase)newList);
    }
    
    @Override
    public double getAttribute(final String name) {
        final NBTTagCompound compound = this.item.func_77978_p();
        if (compound == null) {
            return 0.0;
        }
        final Multimap<String, AttributeModifier> map = (Multimap<String, AttributeModifier>)this.item.func_111283_C(EntityEquipmentSlot.MAINHAND);
        for (final Map.Entry<String, AttributeModifier> entry : map.entries()) {
            if (entry.getKey().equals(name)) {
                final AttributeModifier mod = entry.getValue();
                return mod.func_111164_d();
            }
        }
        return 0.0;
    }
    
    @Override
    public boolean hasAttribute(final String name) {
        final NBTTagCompound compound = this.item.func_77978_p();
        if (compound == null) {
            return false;
        }
        final NBTTagList nbttaglist = compound.func_150295_c("AttributeModifiers", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound c = nbttaglist.func_150305_b(i);
            if (c.func_74779_i("AttributeName").equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getItemDamage() {
        return this.item.func_77952_i();
    }
    
    @Override
    public void setItemDamage(final int value) {
        this.item.func_77964_b(value);
    }
    
    @Override
    public void addEnchantment(final String id, final int strenght) {
        final Enchantment ench = Enchantment.func_180305_b(id);
        if (ench == null) {
            throw new CustomNPCsException("Unknown enchant id:" + id, new Object[0]);
        }
        this.item.func_77966_a(ench, strenght);
    }
    
    @Override
    public boolean isEnchanted() {
        return this.item.func_77948_v();
    }
    
    @Override
    public boolean hasEnchant(final String id) {
        final Enchantment ench = Enchantment.func_180305_b(id);
        if (ench == null) {
            throw new CustomNPCsException("Unknown enchant id:" + id, new Object[0]);
        }
        if (!this.isEnchanted()) {
            return false;
        }
        final int enchId = Enchantment.func_185258_b(ench);
        final NBTTagList list = this.item.func_77986_q();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            if (compound.func_74765_d("id") == enchId) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean removeEnchant(final String id) {
        final Enchantment ench = Enchantment.func_180305_b(id);
        if (ench == null) {
            throw new CustomNPCsException("Unknown enchant id:" + id, new Object[0]);
        }
        if (!this.isEnchanted()) {
            return false;
        }
        final int enchId = Enchantment.func_185258_b(ench);
        final NBTTagList list = this.item.func_77986_q();
        final NBTTagList newList = new NBTTagList();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            if (compound.func_74765_d("id") != enchId) {
                newList.func_74742_a((NBTBase)compound);
            }
        }
        if (list.func_74745_c() == newList.func_74745_c()) {
            return false;
        }
        this.item.func_77978_p().func_74782_a("ench", (NBTBase)newList);
        return true;
    }
    
    @Override
    public boolean isBlock() {
        final Block block = Block.func_149634_a(this.item.func_77973_b());
        return block != null && block != Blocks.field_150350_a;
    }
    
    @Override
    public boolean hasCustomName() {
        return this.item.func_82837_s();
    }
    
    @Override
    public void setCustomName(final String name) {
        this.item.func_151001_c(name);
    }
    
    @Override
    public String getDisplayName() {
        return this.item.func_82833_r();
    }
    
    @Override
    public String getItemName() {
        return this.item.func_77973_b().func_77653_i(this.item);
    }
    
    @Override
    public String getName() {
        return Item.field_150901_e.func_177774_c((Object)this.item.func_77973_b()) + "";
    }
    
    @Override
    public INbt getNbt() {
        NBTTagCompound compound = this.item.func_77978_p();
        if (compound == null) {
            this.item.func_77982_d(compound = new NBTTagCompound());
        }
        return NpcAPI.Instance().getINbt(compound);
    }
    
    @Override
    public boolean hasNbt() {
        final NBTTagCompound compound = this.item.func_77978_p();
        return compound != null && !compound.func_82582_d();
    }
    
    @Override
    public ItemStack getMCItemStack() {
        return this.item;
    }
    
    public static ItemStack MCItem(final IItemStack item) {
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        return item.getMCItemStack();
    }
    
    @Override
    public void damageItem(final int damage, final IEntityLiving living) {
        this.item.func_77972_a(damage, (living == null) ? null : living.getMCEntity());
    }
    
    @Override
    public boolean isBook() {
        return false;
    }
    
    @Override
    public int getFoodLevel() {
        if (this.item.func_77973_b() instanceof ItemFood) {
            return ((ItemFood)this.item.func_77973_b()).func_150905_g(this.item);
        }
        return 0;
    }
    
    @Override
    public IItemStack copy() {
        return createNew(this.item.func_77946_l());
    }
    
    @Override
    public int getMaxStackSize() {
        return this.item.func_77976_d();
    }
    
    @Override
    public int getMaxItemDamage() {
        return this.item.func_77958_k();
    }
    
    @Override
    public INbt getItemNbt() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.item.func_77955_b(compound);
        return NpcAPI.Instance().getINbt(compound);
    }
    
    @Override
    public double getAttackDamage() {
        final HashMultimap map = (HashMultimap)this.item.func_111283_C(EntityEquipmentSlot.MAINHAND);
        final Iterator iterator = map.entries().iterator();
        double damage = 0.0;
        while (iterator.hasNext()) {
            final Map.Entry entry = iterator.next();
            if (entry.getKey().equals(SharedMonsterAttributes.field_111264_e.func_111108_a())) {
                final AttributeModifier mod = entry.getValue();
                damage = mod.func_111164_d();
            }
        }
        damage += EnchantmentHelper.func_152377_a(this.item, EnumCreatureAttribute.UNDEFINED);
        return damage;
    }
    
    @Override
    public boolean isEmpty() {
        return this.item.func_190926_b();
    }
    
    @Override
    public int getType() {
        if (this.item.func_77973_b() instanceof IPlantable) {
            return 5;
        }
        if (this.item.func_77973_b() instanceof ItemSword) {
            return 4;
        }
        return 0;
    }
    
    @Override
    public boolean isWearable() {
        for (final EntityEquipmentSlot slot : ItemStackWrapper.VALID_EQUIPMENT_SLOTS) {
            if (this.item.func_77973_b().isValidArmor(this.item, slot, (Entity)EntityNPCInterface.CommandPlayer)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == ItemStackWrapper.ITEMSCRIPTEDDATA_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (this.hasCapability(capability, facing)) {
            return (T)this;
        }
        return null;
    }
    
    public static void register(final AttachCapabilitiesEvent<ItemStack> event) {
        final ItemStackWrapper wrapper = createNew((ItemStack)event.getObject());
        event.addCapability(ItemStackWrapper.key, (ICapabilityProvider)wrapper);
    }
    
    private static ItemStackWrapper createNew(final ItemStack item) {
        if (item == null || item.func_190926_b()) {
            return ItemStackWrapper.AIR;
        }
        if (item.func_77973_b() instanceof ItemScripted) {
            return new ItemScriptedWrapper(item);
        }
        if (item.func_77973_b() == Items.field_151164_bB || item.func_77973_b() == Items.field_151099_bA || item.func_77973_b() instanceof ItemWritableBook || item.func_77973_b() instanceof ItemWrittenBook) {
            return new ItemBookWrapper(item);
        }
        if (item.func_77973_b() instanceof ItemArmor) {
            return new ItemArmorWrapper(item);
        }
        final Block block = Block.func_149634_a(item.func_77973_b());
        if (block != Blocks.field_150350_a) {
            return new ItemBlockWrapper(item);
        }
        return new ItemStackWrapper(item);
    }
    
    @Override
    public String[] getLore() {
        final NBTTagCompound compound = this.item.func_179543_a("display");
        if (compound == null || compound.func_150299_b("Lore") != 9) {
            return new String[0];
        }
        final NBTTagList nbttaglist = compound.func_150295_c("Lore", 8);
        if (nbttaglist.func_82582_d()) {
            return new String[0];
        }
        final List<String> lore = new ArrayList<String>();
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            lore.add(nbttaglist.func_150307_f(i));
        }
        return lore.toArray(new String[lore.size()]);
    }
    
    @Override
    public void setLore(final String[] lore) {
        final NBTTagCompound compound = this.item.func_190925_c("display");
        if (lore == null || lore.length == 0) {
            compound.func_82580_o("Lore");
            return;
        }
        final NBTTagList nbtlist = new NBTTagList();
        for (final String s : lore) {
            nbtlist.func_74742_a((NBTBase)new NBTTagString(s));
        }
        compound.func_74782_a("Lore", (NBTBase)nbtlist);
    }
    
    public NBTBase serializeNBT() {
        return (NBTBase)this.getMCNbt();
    }
    
    public void deserializeNBT(final NBTBase nbt) {
        this.setMCNbt((NBTTagCompound)nbt);
    }
    
    public NBTTagCompound getMCNbt() {
        final NBTTagCompound compound = new NBTTagCompound();
        if (!this.storedData.func_82582_d()) {
            compound.func_74782_a("StoredData", (NBTBase)this.storedData);
        }
        return compound;
    }
    
    public void setMCNbt(final NBTTagCompound compound) {
        this.storedData = compound.func_74775_l("StoredData");
    }
    
    @Override
    public void removeNbt() {
        this.item.func_77982_d((NBTTagCompound)null);
    }
    
    @Override
    public boolean compare(IItemStack item, final boolean ignoreNBT) {
        if (item == null) {
            item = ItemStackWrapper.AIR;
        }
        return NoppesUtilPlayer.compareItems(this.getMCItemStack(), item.getMCItemStack(), false, ignoreNBT);
    }
    
    static {
        ItemStackWrapper.ITEMSCRIPTEDDATA_CAPABILITY = null;
        VALID_EQUIPMENT_SLOTS = new EntityEquipmentSlot[] { EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET };
        ItemStackWrapper.AIR = new ItemStackEmptyWrapper();
        key = new ResourceLocation("customnpcs", "itemscripteddata");
    }
}
