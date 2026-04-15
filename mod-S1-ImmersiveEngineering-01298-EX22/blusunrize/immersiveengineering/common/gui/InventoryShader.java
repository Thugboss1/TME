// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraft.inventory.IInventory;

public class InventoryShader implements IInventory
{
    private CapabilityShader.ShaderWrapper wrapper;
    private Container container;
    @Nonnull
    public ItemStack shader;
    private String name;
    
    public InventoryShader(final Container par1Container, final CapabilityShader.ShaderWrapper wrapper) {
        this.container = par1Container;
        this.wrapper = wrapper;
        this.shader = wrapper.getShaderItem();
        this.name = wrapper.getShaderType();
    }
    
    public int func_70302_i_() {
        return 1;
    }
    
    public boolean func_191420_l() {
        return this.shader.func_190926_b();
    }
    
    public ItemStack func_70301_a(final int i) {
        return this.shader;
    }
    
    public ItemStack func_70304_b(final int i) {
        if (!this.shader.func_190926_b()) {
            final ItemStack itemstack = this.shader.func_77946_l();
            this.shader = ItemStack.field_190927_a;
            return itemstack;
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70298_a(final int i, final int j) {
        if (this.shader.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.shader.func_190916_E() <= j) {
            final ItemStack itemstack = this.shader.func_77946_l();
            this.shader = ItemStack.field_190927_a;
            this.func_70296_d();
            this.container.func_75130_a((IInventory)this);
            return itemstack;
        }
        final ItemStack itemstack = this.shader.func_77979_a(j);
        if (this.shader.func_190916_E() == 0) {
            this.shader = ItemStack.field_190927_a;
        }
        this.container.func_75130_a((IInventory)this);
        return itemstack;
    }
    
    public void func_70299_a(final int i, final ItemStack stack) {
        this.shader = stack;
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.container.func_75130_a((IInventory)this);
    }
    
    public String func_70005_c_() {
        return "container." + this.name;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)(this.func_145818_k_() ? new TextComponentString(this.func_70005_c_()) : new TextComponentTranslation(this.func_70005_c_(), new Object[0]));
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        if (this.wrapper != null) {
            this.wrapper.setShaderItem(this.shader);
        }
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return true;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
}
