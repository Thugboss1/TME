// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.PartialFunction$;
import scala.Function$;
import scala.Function1;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import scala.Predef$;
import scala.Predef;
import scala.PartialFunction;
import net.minecraftforge.common.capabilities.Capability;

public abstract class CapabilityProvider$class
{
    public static void addCapability(final CapabilityProvider $this, final Capability cap, final PartialFunction f) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<EnumFacing, ?>>)$this.caps().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)f.orElse((PartialFunction)$this.caps().apply((Object)cap)))));
    }
    
    public static void addCapability(final CapabilityProvider $this, final Capability cap, final Object handler) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<EnumFacing, ?>>)$this.caps().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)new CapabilityProvider$$anonfun$addCapability.CapabilityProvider$$anonfun$addCapability$1($this, handler))));
    }
    
    public static void addCapabilityOption(final CapabilityProvider $this, final Capability cap, final Function1 f) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<EnumFacing, ?>>)$this.caps().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)Function$.MODULE$.unlift(f).orElse((PartialFunction)$this.caps().apply((Object)cap)))));
    }
    
    public static void addCachedSidedCapability(final CapabilityProvider $this, final Capability cap, final Function1 factory) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<EnumFacing, ?>>)$this.caps().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)cap), (Object)new CachedSidedCapability((scala.Function1<EnumFacing, Object>)factory))));
    }
    
    public static final Object getCapability(final CapabilityProvider $this, final Capability capability, final EnumFacing facing) {
        return ($this.caps() == null) ? $this.net$bdew$lib$capabilities$CapabilityProvider$$super$getCapability(capability, facing) : ((PartialFunction)$this.caps().apply((Object)capability)).applyOrElse((Object)facing, (Function1)new CapabilityProvider$$anonfun$getCapability.CapabilityProvider$$anonfun$getCapability$1($this, capability));
    }
    
    public static final boolean hasCapability(final CapabilityProvider $this, final Capability capability, final EnumFacing facing) {
        return ($this.caps() == null) ? $this.net$bdew$lib$capabilities$CapabilityProvider$$super$hasCapability(capability, facing) : (((PartialFunction)$this.caps().apply((Object)capability)).isDefinedAt((Object)facing) || $this.net$bdew$lib$capabilities$CapabilityProvider$$super$hasCapability(capability, facing));
    }
    
    public static void $init$(final CapabilityProvider $this) {
        $this.caps_$eq((Map<Capability<?>, PartialFunction<EnumFacing, ?>>)Predef$.MODULE$.Map().empty().withDefaultValue((Object)PartialFunction$.MODULE$.empty()));
    }
}
