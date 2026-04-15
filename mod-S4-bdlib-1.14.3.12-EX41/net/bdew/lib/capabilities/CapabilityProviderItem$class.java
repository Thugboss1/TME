// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.Function0;
import scala.Option$;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import scala.PartialFunction$;
import scala.Function1;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.Map;
import scala.Predef$;
import scala.Predef;
import scala.PartialFunction;
import net.minecraftforge.common.capabilities.Capability;

public abstract class CapabilityProviderItem$class
{
    public static void addCapability(final CapabilityProviderItem $this, final Capability cap, final PartialFunction f) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<ItemStack, ?>>)$this.caps().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)f.orElse((PartialFunction)$this.caps().apply((Object)cap)))));
    }
    
    public static void addCapability(final CapabilityProviderItem $this, final Capability cap, final Function1 f) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<ItemStack, ?>>)$this.caps().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)PartialFunction$.MODULE$.apply(f).orElse((PartialFunction)$this.caps().apply((Object)cap)))));
    }
    
    public static ICapabilityProvider initCapabilities(final CapabilityProviderItem $this, final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)$this.new CapabilityStackProxy(stack, (ICapabilityProvider)Option$.MODULE$.apply((Object)$this.net$bdew$lib$capabilities$CapabilityProviderItem$$super$initCapabilities(stack, nbt)).getOrElse((Function0)new CapabilityProviderItem$$anonfun$initCapabilities.CapabilityProviderItem$$anonfun$initCapabilities$1($this)));
    }
    
    public static void $init$(final CapabilityProviderItem $this) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<ItemStack, ?>>)Predef$.MODULE$.Map().empty().withDefaultValue((Object)PartialFunction$.MODULE$.empty()));
    }
}
