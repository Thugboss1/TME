// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.brew;

import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.brew.Brew;
import net.minecraft.potion.Potion;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.item.Item;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.brew.IBrewItem;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemBrewBase extends ItemMod implements IBrewItem
{
    private static final String TAG_BREW_KEY = "brewKey";
    private static final String TAG_SWIGS_LEFT = "swigsLeft";
    private final int swigs;
    private final int drinkSpeed;
    private final ItemStack baseItem;
    private final float mutilplier;
    private final int amplifier;
    
    public ItemBrewBase(final String name, final int swigs, final int drinkSpeed, final int amplifier, final float mutilplier, final ItemStack baseItem) {
        super(name);
        this.swigs = swigs;
        this.drinkSpeed = drinkSpeed;
        this.baseItem = baseItem;
        this.mutilplier = mutilplier;
        this.amplifier = amplifier;
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("extrabotany", "swigs_taken"), (stack, world, entity) -> (float)(swigs - this.getSwigsLeft(stack)));
    }
    
    public int func_77626_a(final ItemStack stack) {
        return this.drinkSpeed;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @Nonnull
    public ItemStack func_77654_b(@Nonnull final ItemStack stack, final World world, final EntityLivingBase living) {
        if (!world.field_72995_K) {
            for (final PotionEffect effect : this.getBrew(stack).getPotionEffects(stack)) {
                final PotionEffect newEffect = new PotionEffect(effect.func_188419_a(), (int)(effect.func_76459_b() * this.mutilplier), effect.func_76458_c() + this.amplifier, true, true);
                if (effect.func_188419_a().func_76403_b()) {
                    effect.func_188419_a().func_180793_a((Entity)living, (Entity)living, living, newEffect.func_76458_c(), 1.0);
                }
                else {
                    living.func_70690_d(newEffect);
                }
            }
            if (world.field_73012_v.nextBoolean()) {
                world.func_184148_a((EntityPlayer)null, living.field_70165_t, living.field_70163_u, living.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
            final int swigs = this.getSwigsLeft(stack);
            if (living instanceof EntityPlayer && !((EntityPlayer)living).field_71075_bZ.field_75098_d) {
                if (swigs == 1) {
                    if (!((EntityPlayer)living).field_71071_by.func_70441_a(this.baseItem.func_77946_l())) {
                        return this.baseItem.func_77946_l();
                    }
                    return ItemStack.field_190927_a;
                }
                else {
                    this.setSwigsLeft(stack, swigs - 1);
                }
            }
        }
        return stack;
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
        return String.format(I18n.func_74838_a(this.func_77657_g(stack) + ".name"), I18n.func_74838_a(this.getBrew(stack).getUnlocalizedName(stack)), "" + this.getSwigsLeft(stack));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        final Brew brew = this.getBrew(stack);
        for (final PotionEffect effect : brew.getPotionEffects(stack)) {
            final TextFormatting format = effect.func_188419_a().func_76398_f() ? TextFormatting.RED : TextFormatting.GRAY;
            list.add(format + net.minecraft.client.resources.I18n.func_135052_a(effect.func_76453_d(), new Object[0]) + ((effect.func_76458_c() == 0) ? "" : (" " + net.minecraft.client.resources.I18n.func_135052_a("botania.roman" + (effect.func_76458_c() + 1 + this.amplifier), new Object[0]))) + TextFormatting.GRAY + (effect.func_188419_a().func_76403_b() ? "" : (" (" + Potion.func_188410_a(effect, this.mutilplier) + ")")));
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
    
    public int getSwigsLeft(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "swigsLeft", this.swigs);
    }
    
    public void setSwigsLeft(final ItemStack stack, final int swigs) {
        ItemNBTHelper.setInt(stack, "swigsLeft", swigs);
    }
}
