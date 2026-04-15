// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.custom;

import net.minecraft.block.BlockAir;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import java.util.ArrayList;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.client.util.ITooltipFlag;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.utils.type.HashMapList;
import net.minecraft.entity.player.EntityPlayer;

public class GuiStackSelectorAll extends GuiStackSelector
{
    public StackCollector collector;
    
    public GuiStackSelectorAll(final String name, final int x, final int y, final int width, final EntityPlayer player, final StackCollector collector, final boolean searchBar) {
        super(name, x, y, width, player, searchBar);
        this.collector = collector;
        this.updateCollectedStacks();
        this.selectFirst();
    }
    
    public GuiStackSelectorAll(final String name, final int x, final int y, final int width, final EntityPlayer player, final StackCollector collector) {
        this(name, x, y, width, player, collector, false);
    }
    
    @Override
    protected HashMapList<String, ItemStack> collectItems() {
        if (this.collector != null) {
            return this.collector.collect(this.getPlayer());
        }
        return null;
    }
    
    public void setSelectedForce(final ItemStack stack) {
        if (!this.setSelected(stack)) {
            String display;
            try {
                display = stack.func_82833_r();
            }
            catch (final Exception e) {
                display = ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString();
            }
            this.caption = display;
            this.selected = stack;
            this.raiseEvent(new GuiControlChangedEvent(this));
        }
    }
    
    public static StackCollector getCollectorFromPlayer(final EntityPlayer player, final StackSelector selector) {
        if (player.func_184812_l_()) {
            return new CreativeCollector(selector);
        }
        return new InventoryCollector(selector);
    }
    
    public static boolean contains(final String search, final ItemStack stack) {
        if (search.equals("")) {
            return true;
        }
        if (getItemName(stack).toLowerCase().contains(search)) {
            return true;
        }
        for (final String line : stack.func_82840_a((EntityPlayer)null, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL)) {
            if (line.toLowerCase().contains(search)) {
                return true;
            }
        }
        return false;
    }
    
    public static String getItemName(final ItemStack stack) {
        String itemName = "";
        try {
            itemName = stack.func_82833_r();
        }
        catch (final Exception e) {
            if (Block.func_149634_a(stack.func_77973_b()) != null) {
                itemName = ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)Block.func_149634_a(stack.func_77973_b()))).toString();
            }
            else {
                itemName = ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString();
            }
        }
        return itemName;
    }
    
    public abstract static class StackCollector
    {
        public StackSelector selector;
        
        public StackCollector(final StackSelector selector) {
            this.selector = selector;
        }
        
        public abstract HashMapList<String, ItemStack> collect(final EntityPlayer p0);
    }
    
    public static class InventoryCollector extends StackCollector
    {
        public InventoryCollector(final StackSelector selector) {
            super(selector);
        }
        
        @Override
        public HashMapList<String, ItemStack> collect(final EntityPlayer player) {
            final HashMapList<String, ItemStack> stacks = new HashMapList<String, ItemStack>();
            if (player != null) {
                final List<ItemStack> tempStacks = new ArrayList<ItemStack>();
                for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                    if (!stack.func_190926_b() && this.selector.allow(stack)) {
                        tempStacks.add(stack.func_77946_l());
                    }
                    else {
                        if (!stack.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                            continue;
                        }
                        this.collect((IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null), tempStacks);
                    }
                }
                stacks.add("selector.inventory", tempStacks);
            }
            return stacks;
        }
        
        protected void collect(final IItemHandler inventory, final List<ItemStack> stacks) {
            for (int i = 0; i < inventory.getSlots(); ++i) {
                final ItemStack stack = inventory.getStackInSlot(i);
                if (!stack.func_190926_b() && this.selector.allow(stack)) {
                    stacks.add(stack.func_77946_l());
                }
                else if (stack.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                    this.collect((IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null), stacks);
                }
            }
        }
    }
    
    public static class CreativeCollector extends InventoryCollector
    {
        public CreativeCollector(final StackSelector selector) {
            super(selector);
        }
        
        @Override
        public HashMapList<String, ItemStack> collect(final EntityPlayer player) {
            final HashMapList<String, ItemStack> stacks = super.collect(player);
            final NonNullList<ItemStack> tempStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            for (final Item item : Item.field_150901_e) {
                if (item != null && item.func_77640_w() != null) {
                    item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)tempStacks);
                }
            }
            final List<ItemStack> newStacks = new ArrayList<ItemStack>();
            for (final ItemStack stack : tempStacks) {
                if (!stack.func_190926_b() && this.selector.allow(stack)) {
                    newStacks.add(stack);
                }
            }
            stacks.add("selector.all", newStacks);
            return stacks;
        }
    }
    
    public abstract static class StackSelector
    {
        public abstract boolean allow(final ItemStack p0);
    }
    
    public static class SearchSelector extends StackSelector
    {
        public String search;
        
        public SearchSelector() {
            this.search = "";
        }
        
        @Override
        public boolean allow(final ItemStack stack) {
            return GuiStackSelectorAll.contains(this.search, stack);
        }
    }
    
    public static class GuiBlockSelector extends SearchSelector
    {
        @Override
        public boolean allow(final ItemStack stack) {
            return super.allow(stack) && Block.func_149634_a(stack.func_77973_b()) != null && !(Block.func_149634_a(stack.func_77973_b()) instanceof BlockAir);
        }
    }
}
