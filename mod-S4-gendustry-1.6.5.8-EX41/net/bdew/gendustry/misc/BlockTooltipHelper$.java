// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import scala.Function1;
import scala.collection.Iterable$;
import scala.collection.TraversableOnce;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.Map;
import scala.collection.immutable.StringOps;
import net.minecraftforge.fluids.FluidTank;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import net.bdew.lib.Misc$;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.None$;
import scala.Some;
import net.bdew.gendustry.config.Config$;
import net.bdew.lib.DecFormat$;
import scala.collection.mutable.StringBuilder;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;

public final class BlockTooltipHelper$
{
    public static final BlockTooltipHelper$ MODULE$;
    
    static {
        new BlockTooltipHelper$();
    }
    
    public Option<String> getPowerTooltip(final NBTTagCompound tag, final String name) {
        return (Option<String>)(tag.func_74764_b(name) ? new Some((Object)new StringBuilder().append((Object)DecFormat$.MODULE$.round(tag.func_74775_l(name).func_74760_g("stored") * Config$.MODULE$.powerShowMultiplier())).append((Object)" ").append((Object)Config$.MODULE$.powerShowUnits()).toString()) : None$.MODULE$);
    }
    
    public Option<String> getItemsTooltip(final NBTTagCompound tag) {
        final int sz = RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(tag), "Items", Type$.MODULE$.TCompound()).size();
        return (Option<String>)((sz > 0) ? new Some((Object)Misc$.MODULE$.toLocalF("gendustry.label.items", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(sz) }))) : None$.MODULE$);
    }
    
    public Option<String> getTankTooltip(final NBTTagCompound tag, final String name) {
        Object module$;
        if (tag.func_74764_b(name)) {
            final FluidTank tank = new FluidTank(Integer.MAX_VALUE).readFromNBT(tag.func_74775_l(name));
            module$ = ((tank.getFluid() != null && tank.getFluid().getFluid() != null && tank.getFluid().amount > 0) ? new Some((Object)new StringOps(Predef$.MODULE$.augmentString("%s mB %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { DecFormat$.MODULE$.round(tank.getFluidAmount()), tank.getFluid().getLocalizedName() }))) : None$.MODULE$);
        }
        else {
            module$ = None$.MODULE$;
        }
        return (Option<String>)module$;
    }
    
    public Map<Object, ItemStack> getInventory(final NBTTagCompound tag) {
        return (Map<Object, ItemStack>)(tag.func_74764_b("Items") ? ((TraversableOnce)RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(tag), "Items", Type$.MODULE$.TCompound()).flatMap((Function1)new BlockTooltipHelper$$anonfun$getInventory.BlockTooltipHelper$$anonfun$getInventory$1(), Iterable$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms()) : Predef$.MODULE$.Map().empty());
    }
    
    private BlockTooltipHelper$() {
        MODULE$ = this;
    }
}
