// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.thaumicadditions.net.PacketCrystalBagAspects;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.util.math.MathHelper;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.items.resources.ItemCrystalEssence;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.thaumicadditions.items.ItemCrystalBag;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import com.zeitheron.thaumicadditions.api.items.IAspectChargableItem;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.hammercore.client.gui.impl.container.ItemTransferHelper;

public class ContainerCrystalBag extends ItemTransferHelper.TransferableContainer<Object>
{
    public AspectList aspects;
    public EntityPlayer player;
    public EnumHand hand;
    
    public ContainerCrystalBag(final EntityPlayer player, final EnumHand hand) {
        super(player, (Object)player, 8, 104);
        this.player = player;
        this.hand = hand;
        this.aspects = IAspectChargableItem.AspectChargableItemHelper.getAspects(player.func_184586_b(hand));
    }
    
    protected void addInventorySlots(final EntityPlayer player, final int x, final int y) {
        final int start = this.field_75151_b.size();
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a((Slot)new Slot(player.field_71071_by, i, x + i * 18, 58 + y) {
                public boolean func_82869_a(final EntityPlayer playerIn) {
                    return super.func_82869_a(playerIn) && !(this.func_75211_c().func_77973_b() instanceof ItemCrystalBag);
                }
            });
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a((Slot)new Slot(player.field_71071_by, 9 + j + i * 9, x + 18 * j, y + i * 18) {
                    public boolean func_82869_a(final EntityPlayer playerIn) {
                        return super.func_82869_a(playerIn) && !(this.func_75211_c().func_77973_b() instanceof ItemCrystalBag);
                    }
                });
            }
        }
        this.transfer.setInventorySlots(start, this.field_75151_b.size());
    }
    
    public void onAspectClick(final EntityPlayer player, final Aspect aspect, final boolean shift, final int btn) {
        final ItemStack mouse = player.field_71071_by.func_70445_o();
        if (aspect != null) {
            if (mouse.func_190926_b()) {
                final ItemCrystalEssence ice = (ItemCrystalEssence)ItemsTC.crystalEssence;
                int reduce = Math.min((shift && btn == 1) ? 1 : 64, this.aspects.getAmount(aspect));
                if (btn == 1) {
                    reduce = MathHelper.func_76123_f(reduce / 2.0f);
                }
                this.aspects.remove(aspect, reduce);
                final ItemStack stack = AspectUtil.crystalEssence(aspect, reduce);
                player.field_71071_by.func_70437_b(stack);
                HCNet.setMouseStack(player, stack);
                this.setBag();
            }
            else if (!mouse.func_190926_b() && mouse.func_77973_b() == ItemsTC.crystalEssence) {
                final ItemCrystalEssence ice = (ItemCrystalEssence)ItemsTC.crystalEssence;
                final AspectList aspects = ice.getAspects(mouse);
                if (aspects.size() == 1) {
                    final Aspect a = aspects.getAspects()[0];
                    if (btn == 0) {
                        final int accept = Math.min(shift ? 1 : mouse.func_190916_E(), 32768 - this.aspects.getAmount(a));
                        mouse.func_190918_g(accept);
                        this.aspects.add(a, accept);
                    }
                    else if (btn == 1 && aspect == a) {
                        final int accept = Math.min(this.aspects.getAmount(a), 64 - Math.max(mouse.func_190916_E(), shift ? 63 : 0));
                        mouse.func_190917_f(accept);
                        this.aspects.remove(a, accept);
                    }
                    player.field_71071_by.func_70437_b(mouse);
                    HCNet.setMouseStack(player, mouse);
                    this.setBag();
                }
            }
        }
        else if (!mouse.func_190926_b() && mouse.func_77973_b() == ItemsTC.crystalEssence) {
            final ItemCrystalEssence ice = (ItemCrystalEssence)ItemsTC.crystalEssence;
            final AspectList aspects = ice.getAspects(mouse);
            if (aspects.size() == 1) {
                final Aspect a = aspects.getAspects()[0];
                if (btn == 0) {
                    final int accept = Math.min(shift ? 1 : mouse.func_190916_E(), 32768 - this.aspects.getAmount(a));
                    mouse.func_190918_g(accept);
                    this.aspects.add(a, accept);
                }
                player.field_71071_by.func_70437_b(mouse);
                HCNet.setMouseStack(player, mouse);
                this.setBag();
            }
        }
    }
    
    public boolean func_75140_a(final EntityPlayer playerIn, final int id) {
        if (id == 1) {
            final ItemStack mouse = playerIn.field_71071_by.func_70445_o();
            if (!mouse.func_190926_b() && mouse.func_77973_b() == ItemsTC.crystalEssence) {
                final ItemCrystalEssence ice = (ItemCrystalEssence)ItemsTC.crystalEssence;
                final AspectList aspects = ice.getAspects(mouse);
                if (aspects.size() == 1) {
                    final Aspect a = aspects.getAspects()[0];
                    final int accept = Math.min(mouse.func_190916_E(), 32768 - this.aspects.getAmount(a));
                    mouse.func_190918_g(accept);
                    this.aspects.add(a, accept);
                    this.player.field_71071_by.func_70437_b(mouse);
                    HCNet.setMouseStack(this.player, mouse);
                    this.setBag();
                }
            }
            return true;
        }
        return true;
    }
    
    private void setBag() {
        IAspectChargableItem.AspectChargableItemHelper.setAspects(this.player.func_184586_b(this.hand), this.aspects);
        if (this.player instanceof EntityPlayerMP) {
            HCNet.INSTANCE.sendTo((IPacket)PacketCrystalBagAspects.create(this.aspects), (EntityPlayerMP)Cast.cast((Object)this.player, (Class)EntityPlayerMP.class));
        }
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        this.setBag();
        super.func_75130_a(inventoryIn);
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        this.setBag();
        super.func_75134_a(playerIn);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        final Slot slot = this.field_75151_b.get(index);
        if (slot.func_75216_d() && slot.func_75211_c().func_77973_b() == ItemsTC.crystalEssence) {
            final ItemCrystalEssence ice = (ItemCrystalEssence)ItemsTC.crystalEssence;
            final AspectList al = ice.getAspects(slot.func_75211_c());
            if (al.size() == 1) {
                final Aspect a = al.getAspects()[0];
                final int accept = Math.min(32768 - this.aspects.getAmount(a), slot.func_75211_c().func_190916_E());
                this.aspects.add(a, accept);
                slot.func_75211_c().func_190918_g(accept);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        final ItemStack s = this.player.func_184586_b(this.hand);
        return !s.func_190926_b() && s.func_77973_b() instanceof ItemCrystalBag;
    }
}
