// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary.upgrades;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.Function1;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import scala.math.Ordering;
import java.util.Collection;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import scala.runtime.BoxedUnit;
import net.bdew.gendustry.api.ApiaryModifiers;
import java.util.ArrayList;
import net.bdew.lib.Misc$;
import net.minecraft.item.ItemStack;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.mutable.StringBuilder;
import net.bdew.gendustry.api.items.IApiaryUpgrade;
import net.bdew.lib.items.BaseItem;

public final class ItemApiaryUpgrade$ extends BaseItem implements IApiaryUpgrade
{
    public static final ItemApiaryUpgrade$ MODULE$;
    
    static {
        new ItemApiaryUpgrade$();
    }
    
    public String formatModifier(final float f, final float base) {
        return new StringBuilder().append((Object)((f > base) ? "+" : "")).append((Object)new StringOps(Predef$.MODULE$.augmentString("%.0f")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToFloat((f - base) * 100) }))).append((Object)"%").toString();
    }
    
    public String getDisplayName(final ItemStack stack) {
        return Misc$.MODULE$.toLocal(this.func_77667_c(stack));
    }
    
    public ArrayList<String> getDisplayDetails(final ItemStack stack) {
        final ArrayList list = new ArrayList();
        if (Upgrades$.MODULE$.map().contains((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()))) {
            final Upgrades.Upgrade upgrade = (Upgrades.Upgrade)Upgrades$.MODULE$.map().apply((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()));
            final ApiaryModifiers mods = new ApiaryModifiers();
            upgrade.mod(mods, 1);
            list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.maxinstall")).append((Object)" ").append((Object)BoxesRunTime.boxToInteger(upgrade.maxNum()).toString()).toString());
            if (mods.isAutomated) {
                BoxesRunTime.boxToBoolean(list.add(Misc$.MODULE$.toLocal("gendustry.label.mod.automated")));
            }
            else {
                final BoxedUnit unit = BoxedUnit.UNIT;
            }
            if (mods.biomeOverride == null) {
                final BoxedUnit unit2 = BoxedUnit.UNIT;
            }
            else {
                BoxesRunTime.boxToBoolean(list.add(Misc$.MODULE$.toLocalF("gendustry.label.mod.biome", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { mods.biomeOverride.func_185359_l() }))));
            }
            if (mods.isSealed) {
                BoxesRunTime.boxToBoolean(list.add(Misc$.MODULE$.toLocal("gendustry.label.mod.sealed")));
            }
            else {
                final BoxedUnit unit3 = BoxedUnit.UNIT;
            }
            if (mods.isSelfLighted) {
                BoxesRunTime.boxToBoolean(list.add(Misc$.MODULE$.toLocal("gendustry.label.mod.selflighted")));
            }
            else {
                final BoxedUnit unit4 = BoxedUnit.UNIT;
            }
            if (mods.isSunlightSimulated) {
                BoxesRunTime.boxToBoolean(list.add(Misc$.MODULE$.toLocal("gendustry.label.mod.sky")));
            }
            else {
                final BoxedUnit unit5 = BoxedUnit.UNIT;
            }
            if (mods.isCollectingPollen) {
                BoxesRunTime.boxToBoolean(list.add(Misc$.MODULE$.toLocal("gendustry.label.mod.sieve")));
            }
            else {
                final BoxedUnit unit6 = BoxedUnit.UNIT;
            }
            if (mods.lifespan != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.lifespan")).append((Object)" ").append((Object)this.formatModifier(mods.lifespan, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit7 = BoxedUnit.UNIT;
            }
            if (mods.flowering != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.flowering")).append((Object)" ").append((Object)this.formatModifier(mods.flowering, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit8 = BoxedUnit.UNIT;
            }
            if (mods.geneticDecay != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.geneticDecay")).append((Object)" ").append((Object)this.formatModifier(mods.geneticDecay, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit9 = BoxedUnit.UNIT;
            }
            if (mods.mutation != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.mutation")).append((Object)" ").append((Object)this.formatModifier(mods.mutation, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit10 = BoxedUnit.UNIT;
            }
            if (mods.production != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.production")).append((Object)" ").append((Object)this.formatModifier(mods.production, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit11 = BoxedUnit.UNIT;
            }
            if (mods.territory != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.territory")).append((Object)" ").append((Object)this.formatModifier(mods.territory, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit12 = BoxedUnit.UNIT;
            }
            if (mods.humidity != 0) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.humidity")).append((Object)" ").append((Object)this.formatModifier(mods.humidity, 0.0f)).toString()));
            }
            else {
                final BoxedUnit unit13 = BoxedUnit.UNIT;
            }
            if (mods.temperature != 0) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.temperature")).append((Object)" ").append((Object)this.formatModifier(mods.temperature, 0.0f)).toString()));
            }
            else {
                final BoxedUnit unit14 = BoxedUnit.UNIT;
            }
            if (mods.energy != 1) {
                BoxesRunTime.boxToBoolean(list.add(new StringBuilder().append((Object)Misc$.MODULE$.toLocal("gendustry.label.mod.energy")).append((Object)" ").append((Object)this.formatModifier(mods.energy, 1.0f)).toString()));
            }
            else {
                final BoxedUnit unit15 = BoxedUnit.UNIT;
            }
            return list;
        }
        return list;
    }
    
    public long getStackingId(final ItemStack stack) {
        return Item.func_150891_b((Item)this) * Integer.MAX_VALUE + stack.func_77952_i();
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        tooltip.addAll(this.getDisplayDetails(stack));
    }
    
    public int getMaxNumber(final ItemStack stack) {
        if (Upgrades$.MODULE$.map().contains((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()))) {
            return ((Upgrades.Upgrade)Upgrades$.MODULE$.map().apply((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()))).maxNum();
        }
        return 0;
    }
    
    public void applyModifiers(final ApiaryModifiers mods, final ItemStack stack) {
        if (Upgrades$.MODULE$.map().contains((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()))) {
            final Upgrades.Upgrade upg = (Upgrades.Upgrade)Upgrades$.MODULE$.map().apply((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()));
            upg.mod(mods, BoxesRunTime.unboxToInt(Misc$.MODULE$.min((Seq)Predef$.MODULE$.wrapIntArray(new int[] { upg.maxNum(), stack.func_190916_E() }), (Ordering)Ordering.Ordering$Int$.MODULE$)));
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (Upgrades$.MODULE$.map().contains((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()))) {
            return new StringOps(Predef$.MODULE$.augmentString("%s.upgrades.%s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { "gendustry", ((Upgrades.Upgrade)Upgrades$.MODULE$.map().apply((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()))).name() }));
        }
        return "invalid";
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            Upgrades$.MODULE$.map().withFilter((Function1)new ItemApiaryUpgrade$$anonfun$getSubItems.ItemApiaryUpgrade$$anonfun$getSubItems$1()).foreach((Function1)new ItemApiaryUpgrade$$anonfun$getSubItems.ItemApiaryUpgrade$$anonfun$getSubItems$2((NonNullList)subItems));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
    }
    
    @SideOnly(Side.CLIENT)
    public void registerUpgradeModels() {
        Upgrades$.MODULE$.map().withFilter((Function1)new ItemApiaryUpgrade$$anonfun$registerUpgradeModels.ItemApiaryUpgrade$$anonfun$registerUpgradeModels$1()).foreach((Function1)new ItemApiaryUpgrade$$anonfun$registerUpgradeModels.ItemApiaryUpgrade$$anonfun$registerUpgradeModels$2());
    }
    
    private ItemApiaryUpgrade$() {
        super("apiary.upgrade");
        (MODULE$ = this).func_77627_a(true);
        this.func_77656_e(-1);
    }
}
