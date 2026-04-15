// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide;

import java.util.Arrays;
import com.google.common.collect.Lists;
import java.util.Collections;
import org.apache.commons.lang3.tuple.ImmutablePair;
import java.util.Iterator;
import amerifrance.guideapi.entry.EntryItemStack;
import de.teamlapen.vampirism.VampirismMod;
import java.util.Collection;
import de.teamlapen.lib.lib.util.UtilLib;
import amerifrance.guideapi.api.IPage;
import java.util.ArrayList;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.item.ItemStack;

public class ItemInfoBuilder
{
    private final ItemStack stack;
    private final boolean block;
    private String name;
    private Object[] formats;
    private Object[] links;
    private boolean ignoreMissingRecipes;
    private boolean customName;
    private List<Pair<ItemStack, GuideHelper.RECIPE_TYPE>> craftableStacks;
    
    public ItemInfoBuilder(final ItemStack stack, final boolean block) {
        this.formats = new Object[0];
        this.links = null;
        this.ignoreMissingRecipes = false;
        this.craftableStacks = null;
        assert !stack.func_190926_b();
        this.stack = stack;
        this.block = block;
        this.name = stack.func_77973_b().getRegistryName().func_110623_a();
    }
    
    public ItemInfoBuilder(final Item item) {
        this(new ItemStack(item), false);
    }
    
    public ItemInfoBuilder(final Block block) {
        this(new ItemStack(block), true);
    }
    
    public void build(final Map<ResourceLocation, EntryAbstract> entries) {
        final ArrayList<IPage> pages = new ArrayList<IPage>();
        final String base = "guide.vampirism." + (this.block ? "blocks" : "items") + "." + this.name;
        pages.addAll(GuideHelper.pagesForLongText(UtilLib.translateFormatted(base + ".text", this.formats), this.stack));
        if (this.craftableStacks != null) {
            for (final Pair<ItemStack, GuideHelper.RECIPE_TYPE> craft : this.craftableStacks) {
                final IPage p = GuideHelper.getRecipePage((ItemStack)craft.getLeft(), (GuideHelper.RECIPE_TYPE)craft.getRight());
                if (p != null) {
                    pages.add(p);
                }
                else {
                    if (this.ignoreMissingRecipes) {
                        continue;
                    }
                    VampirismMod.log.e("GuideBook", "Failed to find %s recipe for %s", craft.getRight(), craft.getLeft());
                }
            }
        }
        if (this.links != null) {
            GuideHelper.addLinks(pages, this.links);
        }
        entries.put(new ResourceLocation(base), (EntryAbstract)new EntryItemStack((List)pages, this.customName ? base : (this.stack.func_77977_a() + ".name"), this.stack, true));
    }
    
    public ItemInfoBuilder craftable(final GuideHelper.RECIPE_TYPE type) {
        this.craftableStacks = Collections.singletonList((Pair<ItemStack, GuideHelper.RECIPE_TYPE>)ImmutablePair.of((Object)this.stack, (Object)type));
        return this;
    }
    
    public ItemInfoBuilder craftableStacks(final List<Object> list) {
        final int length = list.size();
        if (length % 2 != 0) {
            VampirismMod.log.w("GuideBook", "Arguments: %s", list);
            throw new IllegalArgumentException("You have to provide a recipe type after each craftable");
        }
        this.craftableStacks = Lists.newArrayList();
        final Iterator it = list.iterator();
        while (it.hasNext()) {
            final Object craftable = it.next();
            ItemStack stack;
            if (craftable instanceof ItemStack) {
                stack = (ItemStack)craftable;
            }
            else if (craftable instanceof Item) {
                stack = new ItemStack((Item)craftable);
            }
            else {
                if (!(craftable instanceof Block)) {
                    VampirismMod.log.w("GuideBook", "Arguments: %s", list);
                    throw new IllegalArgumentException("Inputs have to be items or blocks or stacks");
                }
                stack = new ItemStack((Block)craftable);
            }
            final Object type = it.next();
            if (!(type instanceof GuideHelper.RECIPE_TYPE)) {
                VampirismMod.log.w("GuideBook", "Arguments: %s", list);
                throw new IllegalArgumentException("You have to provide a recipe type after each craftable");
            }
            this.craftableStacks.add((Pair<ItemStack, GuideHelper.RECIPE_TYPE>)ImmutablePair.of((Object)stack, (Object)type));
        }
        return this;
    }
    
    public ItemInfoBuilder craftableStacks(final Object... stacks) {
        return this.craftableStacks(Arrays.asList(stacks));
    }
    
    public ItemInfoBuilder customName() {
        this.customName = true;
        return this;
    }
    
    public ItemInfoBuilder ignoreMissingRecipes() {
        this.ignoreMissingRecipes = true;
        return this;
    }
    
    public ItemInfoBuilder setFormats(final Object... formats) {
        this.formats = formats;
        return this;
    }
    
    public ItemInfoBuilder setLinks(final Object... links) {
        this.links = links;
        return this;
    }
    
    public ItemInfoBuilder setName(final String name) {
        this.name = name;
        return this;
    }
}
