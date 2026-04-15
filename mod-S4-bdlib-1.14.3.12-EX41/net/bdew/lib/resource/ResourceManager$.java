// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.runtime.BoxedUnit;
import net.bdew.lib.nbt.NBT$;
import scala.None$;
import scala.Function1;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;
import scala.Predef$;
import scala.Predef;
import scala.collection.immutable.Map;

public final class ResourceManager$
{
    public static final ResourceManager$ MODULE$;
    private Map<String, ResourceHelper<? extends ResourceKind>> resourceHelpers;
    
    static {
        new ResourceManager$();
    }
    
    public Map<String, ResourceHelper<? extends ResourceKind>> resourceHelpers() {
        return this.resourceHelpers;
    }
    
    public void resourceHelpers_$eq(final Map<String, ResourceHelper<? extends ResourceKind>> x$1) {
        this.resourceHelpers = x$1;
    }
    
    public <T extends ResourceKind> void register(final ResourceHelper<T> helper) {
        this.resourceHelpers_$eq((Map<String, ResourceHelper<? extends ResourceKind>>)this.resourceHelpers().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)helper.id()), (Object)helper)));
    }
    
    public Option<Resource> loadFromNBT(final NBTTagCompound tag) {
        final Option rKind = (Option)(tag.func_74764_b("kind") ? this.resourceHelpers().get((Object)tag.func_74779_i("kind")).flatMap((Function1)new ResourceManager$$anonfun.ResourceManager$$anonfun$1(tag)) : None$.MODULE$);
        return (Option<Resource>)rKind.map((Function1)new ResourceManager$$anonfun$loadFromNBT.ResourceManager$$anonfun$loadFromNBT$1(tag));
    }
    
    public NBTTagCompound saveToNBT(final Resource r) {
        return NBT$.MODULE$.from((Function1<NBTTagCompound, BoxedUnit>)new ResourceManager$$anonfun$saveToNBT.ResourceManager$$anonfun$saveToNBT$1(r));
    }
    
    private ResourceManager$() {
        MODULE$ = this;
        this.resourceHelpers = (Map<String, ResourceHelper<? extends ResourceKind>>)Predef$.MODULE$.Map().empty();
        this.register((ResourceHelper<ResourceKind>)FluidResourceHelper$.MODULE$);
        this.register((ResourceHelper<ResourceKind>)ItemResourceHelper$.MODULE$);
    }
}
