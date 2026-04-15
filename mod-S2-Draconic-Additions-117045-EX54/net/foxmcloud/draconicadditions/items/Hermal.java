// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.EnumAction;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.foxmcloud.draconicadditions.DAConfig;
import com.brandon3055.brandonscore.items.ItemEnergyBase;

public class Hermal extends ItemEnergyBase
{
    public Hermal() {
        this.setEnergyStats(DAConfig.HERMAL_RF, 0, DAConfig.HERMAL_RF);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (RecipeManager.isEnabled((Object)DAFeatures.hermal) && this.func_194125_a(tab)) {
            final ItemStack stack = new ItemStack((Item)this);
            this.setEnergy(stack, this.getCapacity(stack));
            subItems.add((Object)stack);
        }
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!(entity instanceof EntityPlayer) || world.field_72995_K) {
            return;
        }
        stack.func_77982_d((NBTTagCompound)null);
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase entityLiving) {
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            player.func_146105_b((ITextComponent)new TextComponentString("No one contests the power of hermal."), true);
            world.func_72838_d((Entity)new EntityLightningBolt(world, player.field_70165_t, player.field_70163_u + 1.0, player.field_70161_v, false));
            player.func_70097_a(new DamageSource("administrative.kill").func_76359_i().func_76348_h().func_151518_m(), Float.MAX_VALUE);
        }
        stack.func_190918_g(1);
        return stack;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.EAT;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    public int getMaxReceive(final ItemStack stack) {
        return 0;
    }
    
    public int receiveEnergy(final ItemStack stack, final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final ItemStack stack, final int maxExtract, final boolean simulate) {
        return this.getCapacity(stack);
    }
    
    public int getEnergyStored(final ItemStack stack) {
        return this.getCapacity(stack);
    }
    
    public int getMaxEnergyStored(final ItemStack stack) {
        return this.getCapacity(stack);
    }
    
    public void setEnergy(final ItemStack stack, final int energy) {
    }
    
    public void modifyEnergy(final ItemStack container, final int modify) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        player.func_146105_b((ITextComponent)new TextComponentString("This seems like a bad idea..."), true);
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
}
