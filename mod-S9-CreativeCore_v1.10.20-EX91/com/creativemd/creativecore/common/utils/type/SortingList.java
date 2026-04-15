// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.ListIterator;
import java.util.Iterator;
import com.creativemd.creativecore.common.utils.stack.InfoMaterial;
import net.minecraft.block.material.Material;
import com.creativemd.creativecore.common.utils.stack.InfoItemStack;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.utils.stack.InfoItem;
import net.minecraft.item.Item;
import com.creativemd.creativecore.common.utils.stack.InfoBlock;
import net.minecraft.block.Block;
import com.creativemd.creativecore.common.utils.stack.InfoOre;
import com.creativemd.creativecore.common.utils.stack.InfoContainOre;
import com.creativemd.creativecore.common.utils.stack.InfoName;
import java.util.Collection;
import java.util.ArrayList;
import com.creativemd.creativecore.common.config.api.CreativeConfig;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import java.util.List;

@CreativeConfig
public class SortingList implements List<InfoStack>
{
    @CreativeConfig
    public List<InfoStack> entries;
    @CreativeConfig
    public boolean isWhitelist;
    
    public SortingList(final SortingList list) {
        this.entries = new ArrayList<InfoStack>();
        this.isWhitelist = list.isWhitelist;
        this.entries = new ArrayList<InfoStack>(list.entries);
    }
    
    public SortingList() {
        this(true);
    }
    
    public SortingList(final boolean isWhitelist) {
        this.entries = new ArrayList<InfoStack>();
        this.isWhitelist = isWhitelist;
    }
    
    public boolean isBlacklist() {
        return !this.isWhitelist;
    }
    
    public boolean isWhitelist() {
        return this.isWhitelist;
    }
    
    public void setListType(final boolean isWhitelist) {
        this.isWhitelist = isWhitelist;
    }
    
    public void setWhitelist() {
        this.isWhitelist = true;
    }
    
    public void setBlacklist() {
        this.isWhitelist = false;
    }
    
    public void addSortingObjects(final Object... objects) {
        for (int i = 0; i < objects.length; ++i) {
            this.addSortingObject(objects[i]);
        }
    }
    
    public void addSortingObject(final Object object) {
        if (object instanceof InfoStack) {
            this.add((InfoStack)object);
            return;
        }
        final InfoStack info = InfoStack.parseObject(object);
        if (info != null) {
            this.add(info);
        }
    }
    
    public void addSortingByNameContains(final String name) {
        this.add((InfoStack)new InfoName(name));
    }
    
    public void addSortingByOreContains(final String name) {
        this.add((InfoStack)new InfoContainOre(name));
    }
    
    public void addSortingByOre(final String ore) {
        this.add((InfoStack)new InfoOre(ore));
    }
    
    public void addSortingByBlock(final Block block) {
        this.add((InfoStack)new InfoBlock(block));
    }
    
    public void addSortingByItem(final Item item) {
        this.add((InfoStack)new InfoItem(item));
    }
    
    public void addSortingByItemStack(final ItemStack stack) {
        this.add((InfoStack)new InfoItemStack(stack));
    }
    
    public void addSortingByMaterial(final Material material) {
        this.add((InfoStack)new InfoMaterial(material));
    }
    
    protected boolean canBeFoundInList(final Object object) {
        final InfoStack info = InfoStack.parseObject(object);
        if (info == null) {
            return false;
        }
        for (final InfoStack infoStack : this.entries) {
            if (infoStack.isInstanceIgnoreSize(infoStack)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean canBeFoundInList(final ItemStack stack) {
        for (final InfoStack infoStack : this.entries) {
            if (infoStack.isInstanceIgnoreSize(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean canPass(final Object object) {
        return this.canBeFoundInList(object) == this.isWhitelist;
    }
    
    public boolean canPass(final ItemStack stack) {
        return this.canBeFoundInList(stack) == this.isWhitelist;
    }
    
    @Override
    public boolean add(final InfoStack arg0) {
        return this.entries.add(arg0);
    }
    
    @Override
    public void add(final int arg0, final InfoStack arg1) {
        this.entries.add(arg0, arg1);
    }
    
    @Override
    public boolean addAll(final Collection<? extends InfoStack> arg0) {
        return this.addAll(arg0);
    }
    
    @Override
    public boolean addAll(final int arg0, final Collection<? extends InfoStack> arg1) {
        return this.addAll(arg0, arg1);
    }
    
    @Override
    public void clear() {
        this.entries = new ArrayList<InfoStack>();
    }
    
    @Override
    public boolean contains(final Object arg0) {
        return this.entries.contains(arg0);
    }
    
    @Override
    public boolean containsAll(final Collection<?> arg0) {
        return this.entries.containsAll(arg0);
    }
    
    @Override
    public InfoStack get(final int arg0) {
        return this.entries.get(arg0);
    }
    
    @Override
    public int indexOf(final Object arg0) {
        return this.entries.indexOf(arg0);
    }
    
    @Override
    public boolean isEmpty() {
        return this.entries.isEmpty();
    }
    
    @Override
    public Iterator<InfoStack> iterator() {
        return this.entries.iterator();
    }
    
    @Override
    public int lastIndexOf(final Object arg0) {
        return this.entries.lastIndexOf(arg0);
    }
    
    @Override
    public ListIterator<InfoStack> listIterator() {
        return this.entries.listIterator();
    }
    
    @Override
    public ListIterator<InfoStack> listIterator(final int arg0) {
        return this.entries.listIterator(arg0);
    }
    
    @Override
    public boolean remove(final Object arg0) {
        return this.entries.remove(arg0);
    }
    
    @Override
    public InfoStack remove(final int arg0) {
        return this.entries.remove(arg0);
    }
    
    @Override
    public boolean removeAll(final Collection<?> arg0) {
        return this.entries.removeAll(arg0);
    }
    
    @Override
    public boolean retainAll(final Collection<?> arg0) {
        return this.entries.retainAll(arg0);
    }
    
    @Override
    public InfoStack set(final int index, final InfoStack element) {
        return this.entries.set(index, element);
    }
    
    @Override
    public int size() {
        return this.entries.size();
    }
    
    @Override
    public List<InfoStack> subList(final int fromIndex, final int toIndex) {
        return this.entries.subList(fromIndex, toIndex);
    }
    
    @Override
    public Object[] toArray() {
        return this.entries.toArray();
    }
    
    @Override
    public <T> T[] toArray(final T[] a) {
        return this.entries.toArray(a);
    }
}
