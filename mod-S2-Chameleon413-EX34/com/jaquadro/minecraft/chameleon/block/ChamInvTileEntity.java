// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import com.jaquadro.minecraft.chameleon.block.tiledata.CustomNameData;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.world.IWorldNameable;
import net.minecraft.inventory.IInventory;

public class ChamInvTileEntity extends ChamTileEntity implements IInventory, IWorldNameable
{
    private static final InventoryBasic emptyInventory;
    private CustomNameData customNameData;
    
    @Override
    public void injectData(final TileDataShim shim) {
        super.injectData(shim);
        if (shim instanceof CustomNameData) {
            this.customNameData = (CustomNameData)shim;
        }
    }
    
    @Override
    public void injectPortableData(final TileDataShim shim) {
        super.injectPortableData(shim);
        if (shim instanceof CustomNameData) {
            this.customNameData = (CustomNameData)shim;
        }
    }
    
    public int func_70302_i_() {
        return ChamInvTileEntity.emptyInventory.func_70302_i_();
    }
    
    public boolean func_191420_l() {
        return true;
    }
    
    @Nullable
    public ItemStack func_70301_a(final int index) {
        return ChamInvTileEntity.emptyInventory.func_70301_a(index);
    }
    
    @Nullable
    public ItemStack func_70298_a(final int index, final int count) {
        return ChamInvTileEntity.emptyInventory.func_70298_a(index, count);
    }
    
    @Nullable
    public ItemStack func_70304_b(final int index) {
        return ChamInvTileEntity.emptyInventory.func_70304_b(index);
    }
    
    public void func_70299_a(final int index, @Nullable final ItemStack stack) {
        ChamInvTileEntity.emptyInventory.func_70299_a(index, stack);
    }
    
    public int func_70297_j_() {
        return ChamInvTileEntity.emptyInventory.func_70297_j_();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return ChamInvTileEntity.emptyInventory.func_70300_a(player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        ChamInvTileEntity.emptyInventory.func_174889_b(player);
    }
    
    public void func_174886_c(final EntityPlayer player) {
        ChamInvTileEntity.emptyInventory.func_174886_c(player);
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return ChamInvTileEntity.emptyInventory.func_94041_b(index, stack);
    }
    
    public int func_174887_a_(final int id) {
        return ChamInvTileEntity.emptyInventory.func_174887_a_(id);
    }
    
    public void func_174885_b(final int id, final int value) {
        ChamInvTileEntity.emptyInventory.func_174885_b(id, value);
    }
    
    public int func_174890_g() {
        return ChamInvTileEntity.emptyInventory.func_174890_g();
    }
    
    public void func_174888_l() {
        ChamInvTileEntity.emptyInventory.func_174888_l();
    }
    
    public String func_70005_c_() {
        if (this.customNameData != null) {
            return this.customNameData.func_70005_c_();
        }
        return ChamInvTileEntity.emptyInventory.func_70005_c_();
    }
    
    public boolean func_145818_k_() {
        if (this.customNameData != null) {
            return this.customNameData.func_145818_k_();
        }
        return ChamInvTileEntity.emptyInventory.func_145818_k_();
    }
    
    @Nullable
    public ITextComponent func_145748_c_() {
        if (this.customNameData != null) {
            return this.customNameData.func_145748_c_();
        }
        return ChamInvTileEntity.emptyInventory.func_145748_c_();
    }
    
    public void setInventoryName(final String name) {
        if (this.customNameData != null) {
            this.customNameData.setName(name);
        }
    }
    
    static {
        emptyInventory = new InventoryBasic("[null]", true, 0);
    }
}
