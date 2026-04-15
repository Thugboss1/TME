// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.brew;

import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.brew.Brew;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.item.Item;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntitySplashGrenade;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import vazkii.botania.api.brew.IBrewItem;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemBrewSplashGrenade extends ItemMod implements IBrewItem
{
    private static final String TAG_BREW_KEY = "brewKey";
    
    public ItemBrewSplashGrenade() {
        super("splashgrenade");
        this.func_77625_d(32);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand handIn) {
        final ItemStack stack = player.func_184586_b(handIn);
        final ItemStack itemstack1 = player.field_71075_bZ.field_75098_d ? stack.func_77946_l() : stack.func_77979_a(1);
        final EntitySplashGrenade sg = new EntitySplashGrenade(world, (EntityLivingBase)player);
        sg.setItem(itemstack1);
        sg.shoot((Entity)player, player.field_70125_A, player.field_70177_z, -5.0f, 0.8f, 1.0f);
        if (!world.field_72995_K) {
            world.func_72838_d((Entity)sg);
        }
        world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187827_fP, SoundCategory.PLAYERS, 0.5f, 0.4f / (ItemBrewSplashGrenade.field_77697_d.nextFloat() * 0.4f + 0.8f));
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (final String s : BotaniaAPI.brewMap.keySet()) {
                final ItemStack stack = new ItemStack((Item)this);
                setBrew(stack, s);
                list.add((Object)stack);
            }
        }
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        return String.format(I18n.func_74838_a(this.func_77657_g(stack) + ".name"), I18n.func_74838_a(this.getBrew(stack).getUnlocalizedName(stack)), TextFormatting.BOLD + "" + TextFormatting.RESET);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        final Brew brew = this.getBrew(stack);
        for (final PotionEffect effect : brew.getPotionEffects(stack)) {
            final TextFormatting format = effect.func_188419_a().func_76398_f() ? TextFormatting.RED : TextFormatting.GRAY;
            list.add(format + net.minecraft.client.resources.I18n.func_135052_a(effect.func_76453_d(), new Object[0]) + ((effect.func_76458_c() == 0) ? "" : (" " + net.minecraft.client.resources.I18n.func_135052_a("botania.roman" + (effect.func_76458_c() + 1), new Object[0]))) + TextFormatting.GRAY + (effect.func_188419_a().func_76403_b() ? "" : (" (" + Potion.func_188410_a(effect, 0.6f) + ")")));
        }
    }
    
    public Brew getBrew(final ItemStack stack) {
        final String key = ItemNBTHelper.getString(stack, "brewKey", "");
        return BotaniaAPI.getBrewFromKey(key);
    }
    
    public static void setBrew(final ItemStack stack, final Brew brew) {
        setBrew(stack, ((brew == null) ? BotaniaAPI.fallbackBrew : brew).getKey());
    }
    
    public static void setBrew(final ItemStack stack, final String brew) {
        ItemNBTHelper.setString(stack, "brewKey", brew);
    }
}
