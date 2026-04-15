// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.ISealable;
import com.jaquadro.minecraft.storagedrawers.security.SecurityManager;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;
import net.minecraft.item.Item;

public class ItemTape extends Item
{
    public ItemTape(final String registryName, final String unlocalizedName) {
        this.setRegistryName(registryName);
        this.func_77655_b(unlocalizedName);
        this.func_77625_d(1);
        this.func_77656_e(8);
        this.func_77637_a(ModCreativeTabs.tabStorageDrawers);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack itemStack, @Nullable final World world, final List<String> list, final ITooltipFlag advanced) {
        final String name = this.func_77667_c(itemStack);
        list.add(I18n.func_135052_a(name + ".description", new Object[0]));
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos, side, stack)) {
            return EnumActionResult.FAIL;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IProtectable && !SecurityManager.hasOwnership(player.func_146103_bH(), (IProtectable)tile)) {
            return EnumActionResult.FAIL;
        }
        if (!(tile instanceof ISealable)) {
            return EnumActionResult.FAIL;
        }
        final ISealable tileseal = (ISealable)tile;
        if (tileseal.isSealed()) {
            return EnumActionResult.FAIL;
        }
        tileseal.setIsSealed(true);
        stack.func_77972_a(1, (EntityLivingBase)player);
        return EnumActionResult.SUCCESS;
    }
}
