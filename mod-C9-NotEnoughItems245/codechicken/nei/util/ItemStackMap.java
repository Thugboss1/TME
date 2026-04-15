// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import java.util.Collection;
import com.google.common.base.Objects;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedList;
import java.util.List;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;

public class ItemStackMap<T>
{
    public static NBTTagCompound WILDCARD_TAG;
    private HashMap<Item, DetailMap> itemMap;
    private int size;
    private T defaultReturn;
    
    public static int getKeyType(final int damage, final NBTTagCompound tag) {
        int i = 0;
        if (isWildcard(damage)) {
            i = 1;
        }
        if (isWildcard(tag)) {
            i |= 0x2;
        }
        return i;
    }
    
    public static ItemStack wildcard(final Item item) {
        return InventoryUtils.newItemStack(item, 1, 32767, ItemStackMap.WILDCARD_TAG);
    }
    
    public static boolean isWildcard(final int damage) {
        return damage == 32767;
    }
    
    public static boolean isWildcard(final NBTTagCompound tag) {
        return tag != null && tag.func_74767_n("*");
    }
    
    public ItemStackMap(final T defaultReturn) {
        this.itemMap = new HashMap<Item, DetailMap>();
        this.defaultReturn = defaultReturn;
    }
    
    public T get(final ItemStack key) {
        if (key.func_190926_b()) {
            return this.defaultReturn;
        }
        final DetailMap map = this.itemMap.get(key.func_77973_b());
        return (map == null) ? this.defaultReturn : map.get(key);
    }
    
    public void put(final ItemStack key, final T value) {
        if (key.func_190926_b()) {
            return;
        }
        final DetailMap map = this.itemMap.computeIfAbsent(key.func_77973_b(), k -> new DetailMap());
        map.put(key, value);
    }
    
    public void clear() {
        this.itemMap.clear();
    }
    
    public T remove(final ItemStack key) {
        if (key.func_190926_b()) {
            return this.defaultReturn;
        }
        final DetailMap map = this.itemMap.get(key.func_77973_b());
        return (map == null) ? this.defaultReturn : map.remove(key);
    }
    
    public List<ItemStack> keys() {
        final LinkedList<ItemStack> list = new LinkedList<ItemStack>();
        for (final Map.Entry<Item, DetailMap> entry : this.itemMap.entrySet()) {
            entry.getValue().addKeys(entry.getKey(), list);
        }
        return list;
    }
    
    public List<T> values() {
        final LinkedList<T> list = new LinkedList<T>();
        for (final DetailMap map : this.itemMap.values()) {
            map.addValues(list);
        }
        return list;
    }
    
    public List<Entry<T>> entries() {
        final LinkedList<Entry<T>> list = new LinkedList<Entry<T>>();
        for (final Map.Entry<Item, DetailMap> entry : this.itemMap.entrySet()) {
            entry.getValue().addEntries(entry.getKey(), list);
        }
        return list;
    }
    
    public int size() {
        return this.size;
    }
    
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    static {
        (ItemStackMap.WILDCARD_TAG = new NBTTagCompound()).func_74757_a("*", true);
    }
    
    public static class StackMetaKey
    {
        public int damage;
        public NBTTagCompound tag;
        
        public StackMetaKey(final int damage, final NBTTagCompound tag) {
            this.damage = damage;
            this.tag = tag;
        }
        
        public StackMetaKey(final ItemStack key) {
            this(InventoryUtils.actualDamage(key), key.func_77978_p());
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(new Object[] { this.damage, this.tag });
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof StackMetaKey)) {
                return false;
            }
            final StackMetaKey t = (StackMetaKey)o;
            return this.damage == t.damage && Objects.equal((Object)this.tag, (Object)t.tag);
        }
    }
    
    public static class Entry<T>
    {
        public ItemStack key;
        public T value;
        
        public Entry(final ItemStack key, final T value) {
            this.key = key;
            this.value = value;
        }
    }
    
    public class DetailMap
    {
        private boolean hasWildcard;
        private T wildcard;
        private HashMap<Integer, T> damageMap;
        private HashMap<NBTTagCompound, T> tagMap;
        private HashMap<StackMetaKey, T> metaMap;
        private int size;
        
        public T get(final ItemStack key) {
            if (this.wildcard != null) {
                return this.wildcard;
            }
            if (this.damageMap != null) {
                final T ret = this.damageMap.get(InventoryUtils.actualDamage(key));
                if (ret != null) {
                    return ret;
                }
            }
            if (this.tagMap != null) {
                final T ret = this.tagMap.get(key.func_77978_p());
                if (ret != null) {
                    return ret;
                }
            }
            if (this.metaMap != null) {
                final T ret = this.metaMap.get(new StackMetaKey(key));
                return (ret == null) ? ItemStackMap.this.defaultReturn : ret;
            }
            return ItemStackMap.this.defaultReturn;
        }
        
        public T put(final ItemStack key, final T value) {
            try {
                switch (ItemStackMap.getKeyType(InventoryUtils.actualDamage(key), key.func_77978_p())) {
                    case 0: {
                        if (this.metaMap == null) {
                            this.metaMap = new HashMap<StackMetaKey, T>();
                        }
                        return this.metaMap.put(new StackMetaKey(key), value);
                    }
                    case 1: {
                        if (this.tagMap == null) {
                            this.tagMap = new HashMap<NBTTagCompound, T>();
                        }
                        return this.tagMap.put(key.func_77978_p(), value);
                    }
                    case 2: {
                        if (this.damageMap == null) {
                            this.damageMap = new HashMap<Integer, T>();
                        }
                        return this.damageMap.put(InventoryUtils.actualDamage(key), value);
                    }
                    case 3: {
                        final T ret = this.wildcard;
                        this.wildcard = value;
                        this.hasWildcard = true;
                        return ret;
                    }
                }
            }
            finally {
                this.updateSize();
            }
            return null;
        }
        
        public T remove(final ItemStack key) {
            try {
                switch (ItemStackMap.getKeyType(InventoryUtils.actualDamage(key), key.func_77978_p())) {
                    case 0: {
                        return (this.metaMap != null) ? this.metaMap.remove(new StackMetaKey(key)) : ItemStackMap.this.defaultReturn;
                    }
                    case 1: {
                        return (this.tagMap != null) ? this.tagMap.remove(key.func_77978_p()) : ItemStackMap.this.defaultReturn;
                    }
                    case 2: {
                        return (this.damageMap != null) ? this.damageMap.remove(InventoryUtils.actualDamage(key)) : ItemStackMap.this.defaultReturn;
                    }
                    case 3: {
                        final T ret = this.wildcard;
                        this.wildcard = null;
                        this.hasWildcard = false;
                        return ret;
                    }
                }
            }
            finally {
                this.updateSize();
            }
            return null;
        }
        
        private void updateSize() {
            final int newSize = (this.hasWildcard ? 1 : 0) + ((this.metaMap != null) ? this.metaMap.size() : 0) + ((this.tagMap != null) ? this.tagMap.size() : 0) + ((this.damageMap != null) ? this.damageMap.size() : 0);
            if (newSize != this.size) {
                final ItemStackMap this$0 = ItemStackMap.this;
                this$0.size += newSize - this.size;
                this.size = newSize;
            }
        }
        
        public void addKeys(final Item item, final List<ItemStack> list) {
            if (this.wildcard != null) {
                list.add(ItemStackMap.wildcard(item));
            }
            if (this.damageMap != null) {
                for (final int damage : this.damageMap.keySet()) {
                    list.add(InventoryUtils.newItemStack(item, 1, damage, ItemStackMap.WILDCARD_TAG));
                }
            }
            if (this.tagMap != null) {
                for (final NBTTagCompound tag : this.tagMap.keySet()) {
                    list.add(InventoryUtils.newItemStack(item, 1, 32767, tag));
                }
            }
            if (this.metaMap != null) {
                for (final StackMetaKey key : this.metaMap.keySet()) {
                    list.add(InventoryUtils.newItemStack(item, 1, key.damage, key.tag));
                }
            }
        }
        
        public void addValues(final List<T> list) {
            if (this.wildcard != null) {
                list.add(this.wildcard);
            }
            if (this.damageMap != null) {
                list.addAll((Collection<? extends T>)this.damageMap.values());
            }
            if (this.tagMap != null) {
                list.addAll((Collection<? extends T>)this.tagMap.values());
            }
            if (this.metaMap != null) {
                list.addAll((Collection<? extends T>)this.metaMap.values());
            }
        }
        
        public void addEntries(final Item item, final List<Entry<T>> list) {
            if (this.wildcard != null) {
                list.add(new Entry<T>(InventoryUtils.newItemStack(item, 1, 32767, ItemStackMap.WILDCARD_TAG), this.wildcard));
            }
            if (this.damageMap != null) {
                for (final Map.Entry<Integer, T> entry : this.damageMap.entrySet()) {
                    list.add(new Entry<T>(InventoryUtils.newItemStack(item, 1, (int)entry.getKey(), ItemStackMap.WILDCARD_TAG), entry.getValue()));
                }
            }
            if (this.tagMap != null) {
                for (final Map.Entry<NBTTagCompound, T> entry2 : this.tagMap.entrySet()) {
                    list.add(new Entry<T>(InventoryUtils.newItemStack(item, 1, 32767, (NBTTagCompound)entry2.getKey()), entry2.getValue()));
                }
            }
            if (this.metaMap != null) {
                for (final Map.Entry<StackMetaKey, T> entry3 : this.metaMap.entrySet()) {
                    list.add(new Entry<T>(InventoryUtils.newItemStack(item, 1, entry3.getKey().damage, entry3.getKey().tag), entry3.getValue()));
                }
            }
        }
    }
}
