// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.bonus;

import vazkii.botania.common.core.helper.ItemNBTHelper;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.api.item.Bonus;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import com.meteor.extrabotany.api.item.WeightCategory;
import java.text.DecimalFormat;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Random;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemBonusBase extends ItemMod
{
    private static final String TAG_WEIGHT = "weight";
    private static Random random;
    
    public ItemBonusBase(final String name) {
        super(name);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        if (this.rollItem(stack, player) != null) {
            final ItemStack newstack = this.rollItem(stack, player).func_77946_l();
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 0.5f, 0.4f / (world.field_73012_v.nextFloat() * 0.4f + 0.8f));
            this.onBonusOpen(world, player, stack, newstack);
            player.func_70099_a(newstack, 0.0f).func_174868_q();
            stack.func_190918_g(1);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void onBonusOpen(final World world, final EntityPlayer player, final ItemStack stackold, final ItemStack stacknew) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final DecimalFormat df = new DecimalFormat("0.00%");
        int weightSum = 0;
        for (final WeightCategory wc : this.getWeightCategory(par1ItemStack)) {
            weightSum += wc.getWeight();
        }
        this.setSum(par1ItemStack, weightSum);
        if (GuiScreen.func_146272_n()) {
            this.addStringToTooltip(I18n.func_135052_a("extrabotany.bonusbase", new Object[0]), stacks);
            for (final WeightCategory wc : this.getWeightCategory(par1ItemStack)) {
                final String num = df.format(wc.getWeight() / (float)this.getSum(par1ItemStack));
                final String name = I18n.func_135052_a(wc.getCategory().func_77973_b().func_77657_g(wc.getCategory()) + ".name", new Object[0]);
                final TextFormatting text = (wc.getWeight() / (float)this.getSum(par1ItemStack) < 0.01f) ? TextFormatting.GOLD : TextFormatting.RESET;
                this.addStringToTooltip(text + name + " x" + wc.getCategory().func_190916_E() + " " + num, stacks);
            }
        }
        else {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), stacks);
        }
    }
    
    void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        super.func_77663_a(stack, world, entity, itemSlot, isSelected);
        this.setSum(stack, Bonus.sum(this.getWeightCategory(stack)));
    }
    
    public ItemStack rollItem(final ItemStack stack, final EntityPlayer player) {
        return this.rollItem(stack, player, this.getWeightCategory(stack));
    }
    
    public ItemStack rollItem(final ItemStack stack, final EntityPlayer player, final List<WeightCategory> weightcategory) {
        int weightSum = 0;
        for (final WeightCategory wc : weightcategory) {
            weightSum += wc.getWeight();
        }
        final int n = ItemBonusBase.random.nextInt(weightSum);
        int m = 0;
        for (final WeightCategory wc2 : weightcategory) {
            if (m <= n && n < m + wc2.getWeight()) {
                if (wc2.getWeight() <= 1) {
                    ExtraBotanyAPI.unlockAdvancement(player, "luckyDraw");
                }
                return wc2.getCategory();
            }
            m += wc2.getWeight();
        }
        return null;
    }
    
    public List<WeightCategory> getWeightCategory(final ItemStack stack) {
        return null;
    }
    
    public void setSum(final ItemStack stack, final int i) {
        ItemNBTHelper.setInt(stack, "weight", i);
    }
    
    public int getSum(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "weight", 0);
    }
    
    static {
        ItemBonusBase.random = new Random();
    }
}
