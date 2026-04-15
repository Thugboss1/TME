// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import scala.collection.immutable.Nil$;
import scala.collection.Seq;
import scala.collection.mutable.Set$;
import scala.Function1;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import java.io.ObjectStreamClass;
import scala.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import scala.collection.mutable.Set;

public final class SerializedMessageCodec$
{
    public static final SerializedMessageCodec$ MODULE$;
    private final Set<String> validClasses;
    private final Set<String> validClassPrefixes;
    private final ConcurrentHashMap<String, Boolean> validClassCache;
    private boolean enforceFilter;
    
    static {
        new SerializedMessageCodec$();
    }
    
    public Set<String> validClasses() {
        return this.validClasses;
    }
    
    public Set<String> validClassPrefixes() {
        return this.validClassPrefixes;
    }
    
    public ConcurrentHashMap<String, Boolean> validClassCache() {
        return this.validClassCache;
    }
    
    public boolean enforceFilter() {
        return this.enforceFilter;
    }
    
    public void enforceFilter_$eq(final boolean x$1) {
        this.enforceFilter = x$1;
    }
    
    public void addValidClass(final Class<?> clazz) {
        if (Serializable.class.isAssignableFrom(clazz) && this.validClasses().add((Object)clazz.getName())) {
            this.addValidClass(clazz.getSuperclass());
            final ObjectStreamClass desc = ObjectStreamClass.lookup(clazz);
            if (desc != null) {
                Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])desc.getFields()).map((Function1)new SerializedMessageCodec$$anonfun$addValidClass.SerializedMessageCodec$$anonfun$addValidClass$1(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Class.class)))).foreach((Function1)new SerializedMessageCodec$$anonfun$addValidClass.SerializedMessageCodec$$anonfun$addValidClass$2());
            }
        }
    }
    
    private SerializedMessageCodec$() {
        MODULE$ = this;
        this.validClasses = (Set<String>)Set$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { "scala.Enumeration", "scala.Enumeration$Val", "scala.Enumeration$Value", "scala.collection.mutable.HashMap", "scala.Enumeration$ValueSet", "scala.Enumeration$ValueSet$", "scala.collection.immutable.BitSet", "scala.collection.immutable.BitSet$BitSet1", "java.lang.Float", "java.lang.Double", "java.lang.Integer", "java.lang.Number", "net.bdew.lib.multiblock.data.RSMode$", "[B", "net.bdew.lib.network.NBTTagCompoundSerialize", "net.bdew.lib.network.ItemStackSerialize", "net.bdew.lib.network.BaseMessage", "net.bdew.lib.multiblock.data.MsgOutputCfgRSMode", "net.bdew.lib.multiblock.network.MsgOutputCfg", "net.bdew.lib.multiblock.network.MsgOutputCfgSlot", "net.bdew.ae2stuff.items.visualiser.VisualisationData", "net.bdew.ae2stuff.items.visualiser.VisualisationModes$", "net.bdew.ae2stuff.network.MsgSetLock", "net.bdew.ae2stuff.network.MsgSetRecipe", "net.bdew.ae2stuff.network.MsgSetRecipe2", "net.bdew.ae2stuff.network.MsgSetRecipe3", "net.bdew.ae2stuff.network.MsgVisualisationData", "net.bdew.ae2stuff.network.MsgVisualisationMode", "net.minecraftforge.common.util.ForgeDirection", "net.bdew.pressure.blocks.router.gui.MsgSetRouterSideControl", "net.bdew.pressure.items.configurator.MsgSetFluidFilter", "net.bdew.pressure.items.configurator.MsgUnsetFluidFilter", "net.bdew.pressure.network.MsgTankUpdate", "net.bdew.generators.network.PktDumpBuffers", "net.bdew.compacter.network.MsgSetRecurseMode", "net.bdew.compacter.network.MsgSetCraftMode", "net.bdew.compacter.network.MsgSetRsMode", "net.bdew.compacter.blocks.compacter.RecurseMode$", "net.bdew.compacter.blocks.compacter.CraftMode", "net.bdew.compacter.blocks.compacter.CraftMode$" }));
        this.validClassPrefixes = (Set<String>)Set$.MODULE$.apply((Seq)Nil$.MODULE$);
        this.validClassCache = new ConcurrentHashMap<String, Boolean>();
        this.enforceFilter = true;
    }
}
