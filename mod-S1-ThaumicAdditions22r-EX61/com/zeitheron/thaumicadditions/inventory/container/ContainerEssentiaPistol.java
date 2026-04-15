// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.api.items.EssentiaJarManager;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import com.zeitheron.thaumicadditions.items.weapons.ItemEssentiaPistol;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class ContainerEssentiaPistol extends Container
{
    EntityPlayer player;
    EnumHand hand;
    final InventoryDummy inventory;
    
    public ContainerEssentiaPistol(final EntityPlayer player, final EnumHand hand) {
        this.inventory = new InventoryDummy(1);
        this.player = player;
        this.hand = hand;
        this.inventory.inventoryStackLimit = 1;
        final ItemStack held = player.func_184586_b(hand);
        this.inventory.func_70299_a(0, ItemEssentiaPistol.getJar(held));
        this.func_75146_a((Slot)new Slot(this.inventory, 0, 80, 47) {
            public boolean func_75214_a(final ItemStack stack) {
                return EssentiaJarManager.fromStack(stack) != null;
            }
            
            public void func_75220_a(final ItemStack p_75220_1_, final ItemStack p_75220_2_) {
                ContainerEssentiaPistol.this.setJar();
                super.func_75220_a(p_75220_1_, p_75220_2_);
            }
        });
        for (int l = 0; l < 9; ++l) {
            this.func_75146_a((Slot)new Slot(player.field_71071_by, l, 8 + l * 18, 168) {
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    return super.func_82869_a(playerIn) && !(this.func_75211_c().func_77973_b() instanceof ItemEssentiaPistol);
                }
            });
        }
        for (int k = 0; k < 3; ++k) {
            for (int j1 = 0; j1 < 9; ++j1) {
                this.func_75146_a((Slot)new Slot(player.field_71071_by, j1 + k * 9 + 9, 8 + j1 * 18, 110 + k * 18) {
                    public boolean func_82869_a(final EntityPlayer playerIn) {
                        return super.func_82869_a(playerIn) && !(this.func_75211_c().func_77973_b() instanceof ItemEssentiaPistol);
                    }
                });
            }
        }
    }
    
    public void setJar() {
        final ItemStack held = this.player.func_184586_b(this.hand);
        ItemEssentiaPistol.setJar(held, this.inventory.func_70301_a(0));
        this.player.func_184611_a(this.hand, held);
    }
    
    public int getAmount() {
        final ItemStack held = this.player.func_184586_b(this.hand);
        if (!held.func_77942_o()) {
            return 1;
        }
        return Math.max(1, held.func_77978_p().func_74762_e("Count"));
    }
    
    public boolean func_75140_a(final EntityPlayer playerIn, final int id) {
        if (id >= 1 && id <= 32) {
            final ItemStack held = this.player.func_184586_b(this.hand);
            if (!held.func_77942_o()) {
                held.func_77982_d(new NBTTagCompound());
            }
            held.func_77978_p().func_74768_a("Count", id);
        }
        return super.func_75140_a(playerIn, id);
    }
    
    public void func_75142_b() {
        final ItemStack current = ItemEssentiaPistol.getJar(this.player.func_184586_b(this.hand));
        if (!current.func_77969_a(this.inventory.func_70301_a(0))) {
            this.setJar();
        }
        super.func_75142_b();
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        this.setJar();
        super.func_75130_a(inventoryIn);
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        this.setJar();
        super.func_75134_a(playerIn);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        final ItemStack s = this.player.func_184586_b(this.hand);
        return !s.func_190926_b() && s.func_77973_b() instanceof ItemEssentiaPistol;
    }
}
