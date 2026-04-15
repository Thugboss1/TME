// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.items.casters;

import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;
import thaumcraft.Thaumcraft;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import baubles.api.IBauble;
import thaumcraft.common.items.ItemTCBase;

public class ItemFocusPouch extends ItemTCBase implements IBauble
{
    public ItemFocusPouch() {
        super("focus_pouch", new String[0]);
        this.func_77625_d(1);
        this.func_77627_a(false);
        this.func_77656_e(0);
    }
    
    public boolean func_77651_p() {
        return true;
    }
    
    public EnumRarity func_77613_e(final ItemStack itemstack) {
        return EnumRarity.UNCOMMON;
    }
    
    public boolean func_77636_d(final ItemStack stack1) {
        return false;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (!worldIn.field_72995_K) {
            playerIn.openGui((Object)Thaumcraft.instance, 5, worldIn, MathHelper.func_76128_c(playerIn.field_70165_t), MathHelper.func_76128_c(playerIn.field_70163_u), MathHelper.func_76128_c(playerIn.field_70161_v));
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, hand);
    }
    
    public NonNullList<ItemStack> getInventory(final ItemStack item) {
        final NonNullList<ItemStack> stackList = (NonNullList<ItemStack>)NonNullList.func_191197_a(18, (Object)ItemStack.field_190927_a);
        if (item.func_77942_o()) {
            ItemStackHelper.func_191283_b(item.func_77978_p(), (NonNullList)stackList);
        }
        return stackList;
    }
    
    public void setInventory(final ItemStack item, final NonNullList<ItemStack> stackList) {
        if (item.func_77978_p() == null) {
            item.func_77982_d(new NBTTagCompound());
        }
        ItemStackHelper.func_191282_a(item.func_77978_p(), (NonNullList)stackList);
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BELT;
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public void onEquipped(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public void onUnequipped(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public boolean canEquip(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean canUnequip(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
}
