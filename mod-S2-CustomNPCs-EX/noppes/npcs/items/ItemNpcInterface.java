// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.CustomItems;
import net.minecraft.item.Item;

public class ItemNpcInterface extends Item
{
    private boolean damageAble;
    
    public ItemNpcInterface(final int par1) {
        this();
    }
    
    public ItemNpcInterface() {
        this.damageAble = true;
        this.func_77637_a((CreativeTabs)CustomItems.tab);
    }
    
    public void setUnDamageable() {
        this.damageAble = false;
    }
    
    public void playSound(final EntityLivingBase entity, final SoundEvent sound, final float volume, final float pitch) {
        entity.field_70170_p.func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, sound, SoundCategory.NEUTRAL, volume, pitch);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        subItems.add((Object)new ItemStack((Item)this, 1, 0));
    }
    
    public int func_77619_b() {
        return super.func_77619_b();
    }
    
    public Item func_77655_b(final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return this;
    }
    
    public boolean func_77644_a(final ItemStack par1ItemStack, final EntityLivingBase par2EntityLiving, final EntityLivingBase par3EntityLiving) {
        if (par2EntityLiving.func_110143_aJ() <= 0.0f) {
            return false;
        }
        if (this.damageAble) {
            par1ItemStack.func_77972_a(1, par3EntityLiving);
        }
        return true;
    }
    
    public boolean hasItem(final EntityPlayer player, final Item item) {
        return this.getItemStack(player, item) != null;
    }
    
    public boolean consumeItem(final EntityPlayer player, final Item item) {
        final ItemStack itemstack = this.getItemStack(player, item);
        if (itemstack == null) {
            return false;
        }
        itemstack.func_190918_g(1);
        if (itemstack.func_190916_E() == 0) {
            player.field_71071_by.func_184437_d(itemstack);
        }
        return true;
    }
    
    private ItemStack getItemStack(final EntityPlayer player, final Item item) {
        if (player.func_184586_b(EnumHand.OFF_HAND) != null && player.func_184586_b(EnumHand.OFF_HAND).func_77973_b() == item) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (player.func_184586_b(EnumHand.MAIN_HAND) != null && player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == item) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (itemstack != null && itemstack.func_77973_b() == item) {
                return itemstack;
            }
        }
        return null;
    }
}
