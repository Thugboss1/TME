// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.brew;

import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.item.Item;
import vazkii.botania.api.brew.Brew;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.brew.IBrewContainer;
import vazkii.botania.api.brew.IBrewItem;
import vazkii.botania.common.item.ItemMod;

public class ItemIncenseStick extends ItemMod implements IBrewItem, IBrewContainer
{
    private static final String TAG_BREW_KEY = "brewKey";
    public static final int TIME_MULTIPLIER = 60;
    
    public ItemIncenseStick() {
        super("incenseStick");
        this.func_77625_d(1);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        super.func_150895_a(tab, (NonNullList)list);
        if (this.func_194125_a(tab)) {
            for (final String s : BotaniaAPI.brewMap.keySet()) {
                final ItemStack brewStack = this.getItemForBrew(BotaniaAPI.brewMap.get(s), new ItemStack((Item)this));
                if (!brewStack.func_190926_b()) {
                    list.add((Object)brewStack);
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        final Brew brew = this.getBrew(stack);
        if (brew == BotaniaAPI.fallbackBrew) {
            this.addStringToTooltip(TextFormatting.LIGHT_PURPLE + I18n.func_135052_a("botaniamisc.notInfused", new Object[0]), list);
            return;
        }
        this.addStringToTooltip(TextFormatting.LIGHT_PURPLE + I18n.func_135052_a("botaniamisc.brewOf", new Object[] { I18n.func_135052_a(brew.getUnlocalizedName(stack), new Object[0]) }), list);
        for (final PotionEffect effect : brew.getPotionEffects(stack)) {
            final TextFormatting format = effect.func_188419_a().func_76398_f() ? TextFormatting.RED : TextFormatting.GRAY;
            final PotionEffect longEffect = new PotionEffect(effect.func_188419_a(), effect.func_76459_b() * 60, effect.func_76458_c(), false, true);
            this.addStringToTooltip(" " + format + I18n.func_135052_a(effect.func_76453_d(), new Object[0]) + ((effect.func_76458_c() == 0) ? "" : (" " + I18n.func_135052_a("botania.roman" + (effect.func_76458_c() + 1), new Object[0]))) + TextFormatting.GRAY + (effect.func_188419_a().func_76403_b() ? "" : (" (" + Potion.func_188410_a(longEffect, 1.0f) + ")")), list);
        }
    }
    
    void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    @Override
    public Brew getBrew(final ItemStack stack) {
        final String key = ItemNBTHelper.getString(stack, "brewKey", "");
        return BotaniaAPI.getBrewFromKey(key);
    }
    
    public static void setBrew(final ItemStack stack, final Brew brew) {
        setBrew(stack, brew.getKey());
    }
    
    public static void setBrew(final ItemStack stack, final String brew) {
        ItemNBTHelper.setString(stack, "brewKey", brew);
    }
    
    @Override
    public ItemStack getItemForBrew(final Brew brew, final ItemStack stack) {
        if (!brew.canInfuseIncense() || brew.getPotionEffects(stack).size() != 1 || brew.getPotionEffects(stack).get(0).func_188419_a().func_76403_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack brewStack = new ItemStack((Item)this);
        setBrew(brewStack, brew);
        return brewStack;
    }
    
    @Override
    public int getManaCost(final Brew brew, final ItemStack stack) {
        return brew.getManaCost() * 10;
    }
}
