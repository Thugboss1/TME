// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemBinder extends ItemMod
{
    private static final String TAG_X = "posx";
    private static final String TAG_Y = "posy";
    private static final String TAG_Z = "posz";
    private static final String TAG_DIM = "dim";
    
    public ItemBinder() {
        super("binder");
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final String x = I18n.func_135052_a("extrabotany.bindx", new Object[0]);
        final String y = I18n.func_135052_a("extrabotany.bindy", new Object[0]);
        final String z = I18n.func_135052_a("extrabotany.bindz", new Object[0]);
        final String dim = I18n.func_135052_a("extrabotany.binddim", new Object[0]);
        final String posx = x + this.getPosX(stack);
        final String posy = y + this.getPosY(stack);
        final String posz = z + this.getPosZ(stack);
        final String adim = dim + this.getDim(stack);
        stacks.add(posx);
        stacks.add(posy);
        stacks.add(posz);
        stacks.add(adim);
    }
    
    public static void setPosX(final ItemStack stack, final int x) {
        ItemNBTHelper.setInt(stack, "posx", x);
    }
    
    public int getPosX(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "posx", 0);
    }
    
    public static void setPosY(final ItemStack stack, final int y) {
        ItemNBTHelper.setInt(stack, "posy", y);
    }
    
    public int getPosY(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "posy", -1);
    }
    
    public static void setPosZ(final ItemStack stack, final int z) {
        ItemNBTHelper.setInt(stack, "posz", z);
    }
    
    public int getPosZ(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "posz", 0);
    }
    
    public static void setDim(final ItemStack stack, final int z) {
        ItemNBTHelper.setInt(stack, "dim", z);
    }
    
    public int getDim(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "dim", 0);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            setPosX(player.func_184586_b(hand), pos.func_177958_n());
            setPosY(player.func_184586_b(hand), pos.func_177956_o());
            setPosZ(player.func_184586_b(hand), pos.func_177952_p());
            setDim(player.func_184586_b(hand), player.field_71093_bK);
        }
        return EnumActionResult.SUCCESS;
    }
}
