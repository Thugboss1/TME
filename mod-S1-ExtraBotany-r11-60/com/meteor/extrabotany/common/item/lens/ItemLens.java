// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import vazkii.botania.api.BotaniaAPI;
import com.meteor.extrabotany.client.core.handler.ModelHandler;
import vazkii.botania.api.mana.IManaSpreader;
import vazkii.botania.api.mana.IManaReceiver;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.EnumDyeColor;
import java.awt.Color;
import vazkii.botania.common.Botania;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.ILens;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import vazkii.botania.api.brew.Brew;
import net.minecraft.potion.Potion;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.potion.PotionEffect;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import com.meteor.extrabotany.common.lib.LibItemsName;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.item.lens.Lens;
import vazkii.botania.api.brew.IBrewItem;
import vazkii.botania.api.mana.ITinyPlanetExcempt;
import vazkii.botania.api.mana.ICompositableLens;
import vazkii.botania.api.mana.ILensControl;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemLens extends ItemMod implements ILensControl, ICompositableLens, ITinyPlanetExcempt, IBrewItem
{
    public static final int SUBTYPES = 7;
    public static final int PUSH = 0;
    public static final int SMELT = 1;
    public static final int MANA = 2;
    public static final int POTION = 3;
    public static final int CLOUD = 4;
    public static final int SEXPISTOL = 5;
    public static final int SUPERCONDUCTOR = 6;
    private static final int PROP_NONE = 0;
    private static final int PROP_POWER = 1;
    private static final int PROP_ORIENTATION = 2;
    private static final int PROP_TOUCH = 4;
    private static final int PROP_INTERACTION = 8;
    private static final int PROP_DAMAGE = 16;
    private static final int PROP_CONTROL = 32;
    private static final int[] props;
    private static final Lens[] lenses;
    private static final Lens fallbackLens;
    private static final String TAG_COLOR = "color";
    private static final String TAG_COMPOSITE_LENS = "compositeLens";
    private static final String TAG_BREW_KEY = "brewKey";
    
    public ItemLens() {
        super("lens");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 7; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return "item." + LibItemsName.LENSES[Math.min(6, stack.func_77952_i())];
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final int storedColor = getStoredColor(stack);
        if (storedColor != -1) {
            stacks.add(I18n.func_135052_a("botaniamisc.color", new Object[] { I18n.func_135052_a("botania.color" + storedColor, new Object[0]) }));
        }
        final Brew brew = this.getBrew(stack);
        if (brew != null) {
            for (final PotionEffect effect : brew.getPotionEffects(stack)) {
                final TextFormatting format = effect.func_188419_a().func_76398_f() ? TextFormatting.RED : TextFormatting.GRAY;
                stacks.add(format + I18n.func_135052_a(effect.func_76453_d(), new Object[0]) + ((effect.func_76458_c() == 0) ? "" : (" " + I18n.func_135052_a("botania.roman" + (effect.func_76458_c() + 1), new Object[0]))) + TextFormatting.GRAY + (effect.func_188419_a().func_76403_b() ? "" : (" (" + Potion.func_188410_a(effect, 1.0f) + ")")));
            }
        }
    }
    
    private String getItemShortTermName(final ItemStack stack) {
        return I18n.func_135052_a(stack.func_77977_a().replaceAll("item.", "item.botania:") + ".short", new Object[0]);
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final ItemStack compositeLens = this.getCompositeLens(stack);
        if (compositeLens.func_190926_b()) {
            return super.func_77653_i(stack);
        }
        return String.format(I18n.func_135052_a("item.botania:compositeLens.name", new Object[] { this.getItemShortTermName(stack), this.getItemShortTermName(compositeLens) }), new Object[0]);
    }
    
    public void apply(final ItemStack stack, final BurstProperties props) {
        final int storedColor = getStoredColor(stack);
        if (storedColor != -1) {
            props.color = this.getLensColor(stack);
        }
        getLens(stack.func_77952_i()).apply(stack, props);
        final ItemStack compositeLens = this.getCompositeLens(stack);
        if (!compositeLens.func_190926_b() && compositeLens.func_77973_b() instanceof ILens) {
            ((ILens)compositeLens.func_77973_b()).apply(compositeLens, props);
        }
    }
    
    public boolean collideBurst(final IManaBurst burst, final RayTraceResult pos, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        final EntityThrowable entity = (EntityThrowable)burst;
        dead = getLens(stack.func_77952_i()).collideBurst(burst, entity, pos, isManaBlock, dead, stack);
        final ItemStack compositeLens = this.getCompositeLens(stack);
        if (!compositeLens.func_190926_b() && compositeLens.func_77973_b() instanceof ILens) {
            dead = ((ILens)compositeLens.func_77973_b()).collideBurst(burst, pos, isManaBlock, dead, compositeLens);
        }
        return dead;
    }
    
    public void updateBurst(final IManaBurst burst, final ItemStack stack) {
        final EntityThrowable entity = (EntityThrowable)burst;
        final int storedColor = getStoredColor(stack);
        if (storedColor == 16 && entity.field_70170_p.field_72995_K) {
            burst.setColor(this.getLensColor(stack));
        }
        getLens(stack.func_77952_i()).updateBurst(burst, entity, stack);
        final ItemStack compositeLens = this.getCompositeLens(stack);
        if (!compositeLens.func_190926_b() && compositeLens.func_77973_b() instanceof ILens) {
            ((ILens)compositeLens.func_77973_b()).updateBurst(burst, compositeLens);
        }
    }
    
    public int getLensColor(final ItemStack stack) {
        final int storedColor = getStoredColor(stack);
        if (storedColor == -1) {
            return 16777215;
        }
        if (storedColor == 16) {
            return Color.HSBtoRGB(Botania.proxy.getWorldElapsedTicks() * 2L % 360L / 360.0f, 1.0f, 1.0f);
        }
        return EnumDyeColor.func_176764_b(storedColor).field_193351_w;
    }
    
    public static int getStoredColor(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "color", -1);
    }
    
    public static void setLensColor(final ItemStack stack, final int color) {
        ItemNBTHelper.setInt(stack, "color", color);
    }
    
    public boolean doParticles(final IManaBurst burst, final ItemStack stack) {
        return true;
    }
    
    public static void setProps(final int lens, final int props_) {
        ItemLens.props[lens] = props_;
    }
    
    public static void setLens(final int index, final Lens lens) {
        ItemLens.lenses[index] = lens;
    }
    
    public static boolean isBlacklisted(final ItemStack lens1, final ItemStack lens2) {
        final ICompositableLens item1 = (ICompositableLens)lens1.func_77973_b();
        final ICompositableLens item2 = (ICompositableLens)lens2.func_77973_b();
        return (item1.getProps(lens1) & item2.getProps(lens2)) != 0x0;
    }
    
    public static Lens getLens(final int index) {
        if (index < 0 || index >= ItemLens.lenses.length) {
            return ItemLens.fallbackLens;
        }
        final Lens lens = ItemLens.lenses[index];
        return (lens == null) ? ItemLens.fallbackLens : lens;
    }
    
    public boolean canCombineLenses(final ItemStack sourceLens, final ItemStack compositeLens) {
        final ICompositableLens sourceItem = (ICompositableLens)sourceLens.func_77973_b();
        final ICompositableLens compositeItem = (ICompositableLens)compositeLens.func_77973_b();
        return (sourceItem != compositeItem || sourceLens.func_77952_i() != compositeLens.func_77952_i()) && sourceItem.isCombinable(sourceLens) && compositeItem.isCombinable(compositeLens) && !isBlacklisted(sourceLens, compositeLens);
    }
    
    public ItemStack getCompositeLens(final ItemStack stack) {
        final NBTTagCompound cmp = ItemNBTHelper.getCompound(stack, "compositeLens", true);
        if (cmp == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(cmp);
    }
    
    public ItemStack setCompositeLens(final ItemStack sourceLens, final ItemStack compositeLens) {
        if (!compositeLens.func_190926_b()) {
            final NBTTagCompound cmp = compositeLens.func_77955_b(new NBTTagCompound());
            ItemNBTHelper.setCompound(sourceLens, "compositeLens", cmp);
        }
        return sourceLens;
    }
    
    public int getManaToTransfer(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack, final IManaReceiver receiver) {
        return getLens(stack.func_77952_i()).getManaToTransfer(burst, entity, stack, receiver);
    }
    
    public boolean shouldPull(final ItemStack stack) {
        return true;
    }
    
    public boolean isControlLens(final ItemStack stack) {
        return this.getProps(stack) != 0;
    }
    
    public boolean allowBurstShooting(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        return getLens(stack.func_77952_i()).allowBurstShooting(stack, spreader, redstone);
    }
    
    public void onControlledSpreaderTick(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        getLens(stack.func_77952_i()).onControlledSpreaderTick(stack, spreader, redstone);
    }
    
    public void onControlledSpreaderPulse(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        getLens(stack.func_77952_i()).onControlledSpreaderPulse(stack, spreader, redstone);
    }
    
    public int getProps(final ItemStack stack) {
        return ItemLens.props[stack.func_77952_i()];
    }
    
    public boolean isCombinable(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemMetas(this, LibItemsName.LENSES.length, i -> LibItemsName.LENSES[i]);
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
    
    static {
        props = new int[7];
        lenses = new Lens[7];
        fallbackLens = new Lens();
        setProps(0, 0);
        setProps(1, 0);
        setProps(2, 0);
        setProps(3, 0);
        setProps(4, 0);
        setProps(5, 32);
        setProps(6, 0);
        setLens(0, new LensPush());
        setLens(1, new LensSmelt());
        setLens(2, new LensMana());
        setLens(3, new LensPotion());
        setLens(4, new LensCloud());
        setLens(5, new LensSexpistol());
        setLens(6, new LensSuperconductor());
    }
}
