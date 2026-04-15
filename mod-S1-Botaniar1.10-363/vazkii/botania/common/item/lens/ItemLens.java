// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.client.core.handler.ModelHandler;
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
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import vazkii.botania.common.lib.LibItemNames;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.mana.ITinyPlanetExcempt;
import vazkii.botania.api.mana.ICompositableLens;
import vazkii.botania.api.mana.ILensControl;
import vazkii.botania.common.item.ItemMod;

public class ItemLens extends ItemMod implements ILensControl, ICompositableLens, ITinyPlanetExcempt
{
    public static final int SUBTYPES = 24;
    public static final int NORMAL = 0;
    public static final int SPEED = 1;
    public static final int POWER = 2;
    public static final int TIME = 3;
    public static final int EFFICIENCY = 4;
    public static final int BOUNCE = 5;
    public static final int GRAVITY = 6;
    public static final int MINE = 7;
    public static final int DAMAGE = 8;
    public static final int PHANTOM = 9;
    public static final int MAGNET = 10;
    public static final int EXPLOSIVE = 11;
    public static final int INFLUENCE = 12;
    public static final int WEIGHT = 13;
    public static final int PAINT = 14;
    public static final int FIRE = 15;
    public static final int PISTON = 16;
    public static final int LIGHT = 17;
    public static final int WARP = 18;
    public static final int REDIRECT = 19;
    public static final int FIREWORK = 20;
    public static final int FLARE = 21;
    public static final int MESSENGER = 22;
    public static final int TRIPWIRE = 23;
    public static final int STORM = 5000;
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
    private static final Lens stormLens;
    private static final String TAG_COLOR = "color";
    private static final String TAG_COMPOSITE_LENS = "compositeLens";
    
    public ItemLens() {
        super("lens");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 24; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return "item." + LibItemNames.LENS_NAMES[Math.min(23, stack.func_77952_i())];
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final int storedColor = getStoredColor(par1ItemStack);
        if (storedColor != -1) {
            stacks.add(I18n.func_135052_a("botaniamisc.color", new Object[] { I18n.func_135052_a("botania.color" + storedColor, new Object[0]) }));
        }
    }
    
    private String getItemShortTermName(final ItemStack stack) {
        return net.minecraft.util.text.translation.I18n.func_74838_a(stack.func_77977_a().replaceAll("item.", "item.botania:") + ".short");
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final ItemStack compositeLens = this.getCompositeLens(stack);
        if (compositeLens.func_190926_b()) {
            return super.func_77653_i(stack);
        }
        return String.format(net.minecraft.util.text.translation.I18n.func_74838_a("item.botania:compositeLens.name"), this.getItemShortTermName(stack), this.getItemShortTermName(compositeLens));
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
        if (index == 5000) {
            return ItemLens.stormLens;
        }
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
    
    @Override
    public boolean shouldPull(final ItemStack stack) {
        return stack.func_77952_i() != 5000;
    }
    
    @Override
    public boolean isControlLens(final ItemStack stack) {
        return (this.getProps(stack) & 0x20) != 0x0;
    }
    
    @Override
    public boolean allowBurstShooting(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        return getLens(stack.func_77952_i()).allowBurstShooting(stack, spreader, redstone);
    }
    
    @Override
    public void onControlledSpreaderTick(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        getLens(stack.func_77952_i()).onControlledSpreaderTick(stack, spreader, redstone);
    }
    
    @Override
    public void onControlledSpreaderPulse(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        getLens(stack.func_77952_i()).onControlledSpreaderPulse(stack, spreader, redstone);
    }
    
    @Override
    public int getProps(final ItemStack stack) {
        return ItemLens.props[stack.func_77952_i()];
    }
    
    @Override
    public boolean isCombinable(final ItemStack stack) {
        return stack.func_77952_i() != 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemMetas(this, LibItemNames.LENS_NAMES.length, i -> LibItemNames.LENS_NAMES[i]);
    }
    
    static {
        props = new int[24];
        lenses = new Lens[24];
        fallbackLens = new Lens();
        stormLens = new LensStorm();
        setProps(0, 0);
        setProps(1, 0);
        setProps(2, 1);
        setProps(3, 0);
        setProps(4, 0);
        setProps(5, 4);
        setProps(6, 2);
        setProps(7, 12);
        setProps(8, 16);
        setProps(9, 4);
        setProps(10, 2);
        setProps(11, 28);
        setProps(12, 0);
        setProps(13, 12);
        setProps(14, 12);
        setProps(15, 28);
        setProps(16, 12);
        setProps(17, 12);
        setProps(18, 0);
        setProps(19, 12);
        setProps(20, 4);
        setProps(21, 32);
        setProps(22, 1);
        setProps(23, 32);
        setLens(0, ItemLens.fallbackLens);
        setLens(1, new LensSpeed());
        setLens(2, new LensPower());
        setLens(3, new LensTime());
        setLens(4, new LensEfficiency());
        setLens(5, new LensBounce());
        setLens(6, new LensGravity());
        setLens(7, new LensMine());
        setLens(8, new LensDamage());
        setLens(9, new LensPhantom());
        setLens(10, new LensMagnet());
        setLens(11, new LensExplosive());
        setLens(12, new LensInfluence());
        setLens(13, new LensWeight());
        setLens(14, new LensPaint());
        setLens(15, new LensFire());
        setLens(16, new LensPiston());
        setLens(17, new LensLight());
        setLens(18, new LensWarp());
        setLens(19, new LensRedirect());
        setLens(20, new LensFirework());
        setLens(21, new LensFlare());
        setLens(22, new LensMessenger());
        setLens(23, new LensTripwire());
    }
}
