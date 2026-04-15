// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import net.minecraft.util.EnumFacing;
import scala.Function1;
import scala.runtime.TraitSetter;
import scala.PartialFunction;
import net.minecraftforge.common.capabilities.Capability;
import scala.collection.immutable.Map;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005daB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0017\u0007\u0006\u0004\u0018MY5mSRL\bK]8wS\u0012,'/\u0013;f[*\u00111\u0001B\u0001\rG\u0006\u0004\u0018MY5mSRLWm\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0013\u001b\u0005q!BA\b\u0011\u0003\u0011IG/Z7\u000b\u0005EA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0019bB\u0001\u0003Ji\u0016l\u0007\"B\u000b\u0001\t\u00031\u0012A\u0002\u0013j]&$H\u0005F\u0001\u0018!\tA2$D\u0001\u001a\u0015\u0005Q\u0012!B:dC2\f\u0017B\u0001\u000f\u001a\u0005\u0011)f.\u001b;\t\u0011y\u0001\u0001\u0019!C\u0001\u0005}\tAaY1qgV\t\u0001\u0005\u0005\u0003\"M!zT\"\u0001\u0012\u000b\u0005\r\"\u0013!C5n[V$\u0018M\u00197f\u0015\t)\u0013$\u0001\u0006d_2dWm\u0019;j_:L!a\n\u0012\u0003\u00075\u000b\u0007\u000f\r\u0002*iA\u0019!\u0006\r\u001a\u000e\u0003-R!a\u0001\u0017\u000b\u00055r\u0013AB2p[6|gN\u0003\u00020\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA\u0019,\u0005)\u0019\u0015\r]1cS2LG/\u001f\t\u0003gQb\u0001\u0001B\u00056m\u0005\u0005\t\u0011!B\u0001q\t\u0019q\fJ\u0019\t\r]\u0002\u0001\u0015)\u0003!\u0003\u0015\u0019\u0017\r]:!#\tID\b\u0005\u0002\u0019u%\u00111(\u0007\u0002\b\u001d>$\b.\u001b8h!\tAR(\u0003\u0002?3\t\u0019\u0011I\\=1\u0005\u0001;\u0005\u0003\u0002\rB\u0007\u001aK!AQ\r\u0003\u001fA\u000b'\u000f^5bY\u001a+hn\u0019;j_:\u0004\"!\u0004#\n\u0005\u0015s!!C%uK6\u001cF/Y2l!\t\u0019t\tB\u0005Im\u0005\u0005\t\u0011!B\u0001q\t\u0019q\f\n\u001a\t\u0011)\u0003\u0001\u0019!C\u0001\u0005-\u000b\u0001bY1qg~#S-\u001d\u000b\u0003/1Cq!T%\u0002\u0002\u0003\u0007\u0001%A\u0002yIEBQa\u0014\u0001\u0005\u0002A\u000bQ\"\u00193e\u0007\u0006\u0004\u0018MY5mSRLXCA)X)\t\u0011\u0016\f\u0006\u0002\u0018'\")AK\u0014a\u0001+\u0006\ta\r\u0005\u0003\u0019\u0003\u000e3\u0006CA\u001aX\t\u0015AfJ1\u00019\u0005\u0005!\u0006\"\u0002.O\u0001\u0004Y\u0016aA2baB\u0019!\u0006\r,\t\u000b=\u0003A\u0011A/\u0016\u0005y\u0013GcA\f`G\")!\f\u0018a\u0001AB\u0019!\u0006M1\u0011\u0005M\u0012G!\u0002-]\u0005\u0004A\u0004\"\u0002+]\u0001\u0004!\u0007\u0003\u0002\rf\u0007\u0006L!AZ\r\u0003\u0013\u0019+hn\u0019;j_:\f\u0004\"\u00025\u0001\t\u0003J\u0017\u0001E5oSR\u001c\u0015\r]1cS2LG/[3t)\rQWn\u001c\t\u0003U-L!\u0001\\\u0016\u0003'%\u001b\u0015\r]1cS2LG/\u001f)s_ZLG-\u001a:\t\u000b9<\u0007\u0019A\"\u0002\u000bM$\u0018mY6\t\u000bA<\u0007\u0019A9\u0002\u00079\u0014G\u000f\u0005\u0002si6\t1O\u0003\u0002q!%\u0011Qo\u001d\u0002\u000f\u001d\n#F+Y4D_6\u0004x.\u001e8e\r\u00119\b\u0001\u0002=\u0003)\r\u000b\u0007/\u00192jY&$\u0018p\u0015;bG.\u0004&o\u001c=z'\r1\u0018P\u001b\t\u0003u~l\u0011a\u001f\u0006\u0003yv\fA\u0001\\1oO*\ta0\u0001\u0003kCZ\f\u0017bAA\u0001w\n1qJ\u00196fGRD\u0001B\u001c<\u0003\u0002\u0003\u0006Ia\u0011\u0005\n\u0003\u000f1(\u0011!Q\u0001\n)\fA\u0001\u001d:fm\"9\u00111\u0002<\u0005\u0002\u00055\u0011A\u0002\u001fj]&$h\b\u0006\u0004\u0002\u0010\u0005M\u0011Q\u0003\t\u0004\u0003#1X\"\u0001\u0001\t\r9\fI\u00011\u0001D\u0011\u001d\t9!!\u0003A\u0002)Dq!!\u0007w\t\u000b\nY\"A\u0007hKR\u001c\u0015\r]1cS2LG/_\u000b\u0005\u0003;\t\t\u0003\u0006\u0004\u0002 \u0005\r\u0012\u0011\u0006\t\u0004g\u0005\u0005BA\u0002-\u0002\u0018\t\u0007\u0001\b\u0003\u0005\u0002&\u0005]\u0001\u0019AA\u0014\u0003)\u0019\u0017\r]1cS2LG/\u001f\t\u0005UA\ny\u0002\u0003\u0005\u0002,\u0005]\u0001\u0019AA\u0017\u0003\u00191\u0017mY5oOB!\u0011qFA\u001b\u001b\t\t\tDC\u0002\u00024A\tA!\u001e;jY&!\u0011qGA\u0019\u0005))e.^7GC\u000eLgn\u001a\u0005\b\u0003w1HQIA\u001f\u00035A\u0017m]\"ba\u0006\u0014\u0017\u000e\\5usR1\u0011qHA#\u0003#\u00022\u0001GA!\u0013\r\t\u0019%\u0007\u0002\b\u0005>|G.Z1o\u0011!\t)#!\u000fA\u0002\u0005\u001d\u0003\u0007BA%\u0003\u001b\u0002BA\u000b\u0019\u0002LA\u00191'!\u0014\u0005\u0017\u0005=\u0013QIA\u0001\u0002\u0003\u0015\t\u0001\u000f\u0002\u0004?\u0012\u001a\u0004\u0002CA\u0016\u0003s\u0001\r!!\f\t\u001d\u0005U\u0003\u0001%A\u0002\u0002\u0003%I!a\u0016\u0002`\u000512/\u001e9fe\u0012Jg.\u001b;DCB\f'-\u001b7ji&,7\u000fF\u0003k\u00033\nY\u0006\u0003\u0005N\u0003'\n\t\u00111\u0001D\u0011%\ti&a\u0015\u0002\u0002\u0003\u0007\u0011/A\u0002yIIJ!\u0001\u001b\n")
public interface CapabilityProviderItem
{
    Map<Capability<?>, PartialFunction<ItemStack, ?>> caps();
    
    @TraitSetter
    void caps_$eq(final Map<Capability<?>, PartialFunction<ItemStack, ?>> p0);
    
     <T> void addCapability(final Capability<T> p0, final PartialFunction<ItemStack, T> p1);
    
     <T> void addCapability(final Capability<T> p0, final Function1<ItemStack, T> p1);
    
    ICapabilityProvider initCapabilities(final ItemStack p0, final NBTTagCompound p1);
    
    public class CapabilityStackProxy implements ICapabilityProvider
    {
        private final ItemStack stack;
        public final ICapabilityProvider net$bdew$lib$capabilities$CapabilityProviderItem$CapabilityStackProxy$$prev;
        
        public final <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
            return (T)((PartialFunction)this.net$bdew$lib$capabilities$CapabilityProviderItem$CapabilityStackProxy$$$outer().caps().apply((Object)capability)).applyOrElse((Object)this.stack, (Function1)new CapabilityProviderItem$CapabilityStackProxy$$anonfun$getCapability.CapabilityProviderItem$CapabilityStackProxy$$anonfun$getCapability$1(this, (Capability)capability, facing));
        }
        
        public final boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
            return ((PartialFunction)this.net$bdew$lib$capabilities$CapabilityProviderItem$CapabilityStackProxy$$$outer().caps().apply((Object)capability)).isDefinedAt((Object)this.stack) || this.net$bdew$lib$capabilities$CapabilityProviderItem$CapabilityStackProxy$$prev.hasCapability((Capability)capability, facing);
        }
        
        public /* synthetic */ CapabilityProviderItem net$bdew$lib$capabilities$CapabilityProviderItem$CapabilityStackProxy$$$outer() {
            return CapabilityProviderItem.this;
        }
        
        public CapabilityStackProxy(final ItemStack stack, final ICapabilityProvider prev) {
            this.stack = stack;
            this.net$bdew$lib$capabilities$CapabilityProviderItem$CapabilityStackProxy$$prev = prev;
            if (CapabilityProviderItem.this == null) {
                throw null;
            }
        }
    }
}
