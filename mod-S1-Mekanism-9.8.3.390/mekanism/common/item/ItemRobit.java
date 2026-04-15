// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import net.minecraft.nbt.NBTTagList;
import mekanism.common.util.ItemDataUtils;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.entity.EntityRobit;
import mekanism.common.tile.TileEntityChargepad;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import mekanism.common.base.ISustainedInventory;

public class ItemRobit extends ItemEnergized implements ISustainedInventory
{
    public ItemRobit() {
        super(100000.0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        list.add(EnumColor.INDIGO + LangUtils.localize("tooltip.name") + ": " + EnumColor.GREY + this.getName(itemstack));
        list.add(EnumColor.AQUA + LangUtils.localize("tooltip.inventory") + ": " + EnumColor.GREY + (this.getInventory(itemstack) != null && this.getInventory(itemstack).func_74745_c() != 0));
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer entityplayer, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float posX, final float posY, final float posZ) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        if (tileEntity instanceof TileEntityChargepad) {
            final TileEntityChargepad chargepad = (TileEntityChargepad)tileEntity;
            if (!chargepad.isActive) {
                if (!world.field_72995_K) {
                    final EntityRobit robit = new EntityRobit(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.1, pos.func_177952_p() + 0.5);
                    robit.setHome(Coord4D.get(chargepad));
                    robit.setEnergy(this.getEnergy(itemstack));
                    robit.setOwnerUUID(entityplayer.func_110124_au());
                    robit.setInventory(this.getInventory(itemstack), new Object[0]);
                    robit.func_96094_a(this.getName(itemstack));
                    world.func_72838_d((Entity)robit);
                }
                entityplayer.func_184611_a(hand, ItemStack.field_190927_a);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    public void setName(final ItemStack itemstack, final String name) {
        ItemDataUtils.setString(itemstack, "name", name);
    }
    
    public String getName(final ItemStack itemstack) {
        final String name = ItemDataUtils.getString(itemstack, "name");
        return name.isEmpty() ? "Robit" : name;
    }
    
    @Override
    public void setInventory(final NBTTagList nbtTags, final Object... data) {
        if (data[0] instanceof ItemStack) {
            ItemDataUtils.setList((ItemStack)data[0], "Items", nbtTags);
        }
    }
    
    @Override
    public NBTTagList getInventory(final Object... data) {
        if (data[0] instanceof ItemStack) {
            return ItemDataUtils.getList((ItemStack)data[0], "Items");
        }
        return null;
    }
}
