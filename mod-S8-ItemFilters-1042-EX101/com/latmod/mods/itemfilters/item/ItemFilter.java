// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.item;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.latmod.mods.itemfilters.filters.AlwaysTrueItemFilter;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import com.latmod.mods.itemfilters.ItemFilters;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Iterator;
import com.latmod.mods.itemfilters.filters.LogicFilter;
import com.latmod.mods.itemfilters.api.IRegisteredItemFilter;
import java.util.function.Supplier;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.latmod.mods.itemfilters.api.IItemFilter;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.util.INBTSerializable;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemFilter extends Item
{
    public ItemFilterData initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return new ItemFilterData();
    }
    
    @Nullable
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final IItemFilter filter = ItemFiltersAPI.getFilter(stack);
        if (filter instanceof INBTSerializable || stack.func_77942_o()) {
            final NBTTagCompound nbt = new NBTTagCompound();
            if (stack.func_77978_p() != null) {
                nbt.func_74782_a("nbt", (NBTBase)stack.func_77978_p());
            }
            if (filter instanceof INBTSerializable) {
                nbt.func_74782_a("filter", ((INBTSerializable)filter).serializeNBT());
            }
            return nbt;
        }
        return null;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        stack.func_77982_d((nbt == null) ? null : ((NBTTagCompound)nbt.func_74781_a("nbt")));
        final IItemFilter filter = ItemFiltersAPI.getFilter(stack);
        filter.resetData();
        if (nbt != null && filter instanceof INBTSerializable) {
            final NBTBase nbt2 = nbt.func_74781_a("filter");
            if (nbt2 != null) {
                ((INBTSerializable)filter).deserializeNBT(nbt2);
            }
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final Supplier<IRegisteredItemFilter> supplier : ItemFiltersAPI.REGISTRY.values()) {
                final IRegisteredItemFilter filter = supplier.get();
                if (!(filter instanceof LogicFilter)) {
                    final ItemStack stack = new ItemStack((Item)this);
                    ((ItemFilterData)ItemFiltersAPI.getFilter(stack)).filter = filter;
                    items.add((Object)stack);
                }
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IItemFilter filter = ItemFiltersAPI.getFilter(stack);
        if (filter instanceof ItemFilterData) {
            if (world.field_72995_K) {
                if (player.func_70093_af()) {
                    ItemFilters.PROXY.openSelectionGUI((ItemFilterData)filter, hand);
                }
                else {
                    ItemFilters.PROXY.openGUI(filter, hand);
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, (List)tooltip, flag);
        final IItemFilter filter = ItemFiltersAPI.getFilter(stack);
        if (filter instanceof ItemFilterData) {
            final IRegisteredItemFilter f = ((ItemFilterData)filter).filter;
            tooltip.add(TextFormatting.ITALIC + I18n.func_135052_a("filter.itemfilters." + f.getID() + ".name", new Object[0]));
            if (GuiScreen.func_146272_n()) {
                tooltip.add(TextFormatting.DARK_GRAY + "" + TextFormatting.ITALIC + I18n.func_135052_a("filter.itemfilters." + f.getID() + ".filter", new Object[0]));
            }
        }
    }
    
    public static class ItemFilterData implements IItemFilter, ICapabilitySerializable<NBTTagCompound>
    {
        public IRegisteredItemFilter filter;
        
        public ItemFilterData() {
            this.filter = AlwaysTrueItemFilter.INSTANCE;
        }
        
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == ItemFiltersAPI.CAPABILITY;
        }
        
        @Nullable
        public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return (T)((capability == ItemFiltersAPI.CAPABILITY) ? this : null);
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74778_a("id", this.filter.getID());
            final NBTBase nbt2 = (this.filter instanceof INBTSerializable) ? ((INBTSerializable)this.filter).serializeNBT() : null;
            if (nbt2 != null && !nbt2.func_82582_d()) {
                nbt.func_74782_a("data", nbt2);
            }
            return nbt;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.filter = ItemFiltersAPI.createFromID(nbt.func_74779_i("id"));
            if (this.filter == null) {
                this.filter = AlwaysTrueItemFilter.INSTANCE;
            }
            if (this.filter instanceof INBTSerializable && nbt.func_74764_b("data")) {
                ((INBTSerializable)this.filter).deserializeNBT(nbt.func_74781_a("data"));
            }
        }
        
        @Override
        public boolean filter(final ItemStack stack) {
            return this.filter.filter(stack);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void openEditingGUI(final Runnable save) {
            this.filter.openEditingGUI(save);
        }
        
        @Override
        public void getValidItems(final List<ItemStack> list) {
            this.filter.getValidItems(list);
        }
    }
}
