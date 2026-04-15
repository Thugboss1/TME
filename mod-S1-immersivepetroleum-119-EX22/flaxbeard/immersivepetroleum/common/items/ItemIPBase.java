// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import flaxbeard.immersivepetroleum.common.IPContent;
import flaxbeard.immersivepetroleum.ImmersivePetroleum;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.item.Item;

public class ItemIPBase extends Item implements IEItemInterfaces.IColouredItem
{
    public String itemName;
    protected String[] subNames;
    boolean[] isMetaHidden;
    public boolean registerSubModels;
    
    public ItemIPBase(final String name, final int stackSize, final String... subNames) {
        this.registerSubModels = true;
        this.func_77655_b("immersivepetroleum." + name);
        this.func_77627_a(subNames != null && subNames.length > 0);
        this.func_77637_a(ImmersivePetroleum.creativeTab);
        this.func_77625_d(stackSize);
        this.itemName = name;
        this.subNames = (String[])((subNames != null && subNames.length > 0) ? subNames : null);
        this.isMetaHidden = new boolean[(this.subNames != null) ? this.subNames.length : 1];
        IPContent.registeredIPItems.add(this);
    }
    
    public String[] getSubNames() {
        return this.subNames;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            if (this.getSubNames() != null) {
                for (int i = 0; i < this.getSubNames().length; ++i) {
                    if (!this.isMetaHidden(i)) {
                        list.add((Object)new ItemStack((Item)this, 1, i));
                    }
                }
            }
            else {
                list.add((Object)new ItemStack((Item)this));
            }
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (this.getSubNames() != null) {
            final String subName = (stack.func_77952_i() < this.getSubNames().length) ? this.getSubNames()[stack.func_77952_i()] : "";
            return this.func_77658_a() + "." + subName;
        }
        return this.func_77658_a();
    }
    
    public ItemIPBase setMetaHidden(final int... meta) {
        for (final int i : meta) {
            if (i >= 0 && i < this.isMetaHidden.length) {
                this.isMetaHidden[i] = true;
            }
        }
        return this;
    }
    
    public ItemIPBase setMetaUnhidden(final int... meta) {
        for (final int i : meta) {
            if (i >= 0 && i < this.isMetaHidden.length) {
                this.isMetaHidden[i] = false;
            }
        }
        return this;
    }
    
    public boolean isMetaHidden(final int meta) {
        return this.isMetaHidden[Math.max(0, Math.min(meta, this.isMetaHidden.length - 1))];
    }
    
    public ItemIPBase setRegisterSubModels(final boolean register) {
        this.registerSubModels = register;
        return this;
    }
}
