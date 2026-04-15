// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import scala.collection.mutable.Map$;
import scala.collection.TraversableOnce;
import scala.Function1;
import scala.collection.Set$;
import scala.collection.GenTraversableOnce;
import scala.collection.Set;
import scala.Predef;
import scala.collection.mutable.MapLike;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.minecraft.block.Block;
import scala.runtime.NonLocalReturnControl;
import scala.runtime.BoxesRunTime;
import scala.Function0;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.Item;
import scala.collection.mutable.Map;
import net.bdew.gendustry.fluids.FluidSourceRegistry;
import scala.reflect.ScalaSignature;
import net.bdew.gendustry.api.registries.IFluidSourceRegistry;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rb\u0001B\u0001\u0003\u0001-\u0011!C\u00127vS\u0012\u001cv.\u001e:dK^\u0013\u0018\r\u001d9fe*\u00111\u0001B\u0001\bCBL\u0017.\u001c9m\u0015\t)a!A\u0005hK:$Wo\u001d;ss*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001A\u0002\u0006\t\u0003\u001bIi\u0011A\u0004\u0006\u0003\u001fA\tA\u0001\\1oO*\t\u0011#\u0001\u0003kCZ\f\u0017BA\n\u000f\u0005\u0019y%M[3diB\u0011QCG\u0007\u0002-)\u0011q\u0003G\u0001\u000be\u0016<\u0017n\u001d;sS\u0016\u001c(BA\r\u0005\u0003\r\t\u0007/[\u0005\u00037Y\u0011A#\u0013$mk&$7k\\;sG\u0016\u0014VmZ5tiJL\b\u0002C\u000f\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0010\u0002\u000f\u0019dW/\u001b3JIB\u0011q$\n\b\u0003A\rj\u0011!\t\u0006\u0002E\u0005)1oY1mC&\u0011A%I\u0001\u0007!J,G-\u001a4\n\u0005\u0019:#AB*ue&twM\u0003\u0002%C!A\u0011\u0006\u0001B\u0001B\u0003%!&\u0001\u0005sK\u001eL7\u000f\u001e:z!\tYc&D\u0001-\u0015\tiC!\u0001\u0004gYVLGm]\u0005\u0003_1\u00121C\u00127vS\u0012\u001cv.\u001e:dKJ+w-[:uefDQ!\r\u0001\u0005\u0002I\na\u0001P5oSRtDcA\u001a6mA\u0011A\u0007A\u0007\u0002\u0005!)Q\u0004\ra\u0001=!)\u0011\u0006\ra\u0001U!9\u0001\b\u0001b\u0001\n\u0013I\u0014A\u0002<bYV,7/F\u0001;!\u0011Y\u0004I\u0011&\u000e\u0003qR!!\u0010 \u0002\u000f5,H/\u00192mK*\u0011q(I\u0001\u000bG>dG.Z2uS>t\u0017BA!=\u0005\ri\u0015\r\u001d\t\u0003\u0007\"k\u0011\u0001\u0012\u0006\u0003\u000b\u001a\u000bA!\u001b;f[*\u0011q\tC\u0001\n[&tWm\u0019:bMRL!!\u0013#\u0003\t%#X-\u001c\t\u0005w\u0001[5\n\u0005\u0002!\u0019&\u0011Q*\t\u0002\u0004\u0013:$\bBB(\u0001A\u0003%!(A\u0004wC2,Xm\u001d\u0011\t\u000fE\u0003\u0001\u0019!C\u0005%\u00061Q.\u001a:hK\u0012,\u0012a\u0015\t\u0003AQK!!V\u0011\u0003\u000f\t{w\u000e\\3b]\"9q\u000b\u0001a\u0001\n\u0013A\u0016AC7fe\u001e,Gm\u0018\u0013fcR\u0011\u0011\f\u0018\t\u0003AiK!aW\u0011\u0003\tUs\u0017\u000e\u001e\u0005\b;Z\u000b\t\u00111\u0001T\u0003\rAH%\r\u0005\u0007?\u0002\u0001\u000b\u0015B*\u0002\u000f5,'oZ3eA!)\u0011\r\u0001C!E\u0006Aq-\u001a;GYVLG\rF\u0001d!\t!\u0007.D\u0001f\u0015\ticM\u0003\u0002h\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA5f\u0005\u00151E.^5e\u0011\u0015Y\u0007\u0001\"\u0011m\u0003\u0019\u0019\u0017M\\!eIR\t1\u000bC\u0003o\u0001\u0011\u0005s.A\u0002hKR$\"a\u00139\t\u000b\u0015k\u0007\u0019A9\u0011\u0005\r\u0013\u0018BA:E\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003o\u0001\u0011\u0005S\u000f\u0006\u0002Lm\")Q\t\u001ea\u0001\u0005\")a\u000e\u0001C!qR\u00111*\u001f\u0005\u0006u^\u0004\ra_\u0001\u0006E2|7m\u001b\t\u0003yzl\u0011! \u0006\u0003u\u001aK!a`?\u0003\u000b\tcwnY6\t\u000f\u0005\r\u0001\u0001\"\u0011\u0002\u0006\u0005\u0019\u0011\r\u001a3\u0015\u000bM\u000b9!!\u0003\t\r\u0015\u000b\t\u00011\u0001r\u0011\u001d\tY!!\u0001A\u0002-\u000bQA^1mk\u0016Dq!a\u0001\u0001\t\u0003\ny\u0001F\u0003T\u0003#\t\u0019\u0002\u0003\u0004F\u0003\u001b\u0001\rA\u0011\u0005\b\u0003\u0017\ti\u00011\u0001L\u0011\u001d\t\u0019\u0001\u0001C!\u0003/!RaUA\r\u00037AaA_A\u000b\u0001\u0004Y\bbBA\u0006\u0003+\u0001\ra\u0013\u0005\b\u0003?\u0001A\u0011AA\u0011\u0003\u001d!w.T3sO\u0016$\u0012!\u0017")
public class FluidSourceWrapper implements IFluidSourceRegistry
{
    private final String fluidId;
    public final FluidSourceRegistry net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry;
    private final Map<Item, Map<Object, Object>> net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values;
    private boolean merged;
    
    public Map<Item, Map<Object, Object>> net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values() {
        return this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values;
    }
    
    private boolean merged() {
        return this.merged;
    }
    
    private void merged_$eq(final boolean x$1) {
        this.merged = x$1;
    }
    
    @Override
    public Fluid getFluid() {
        return FluidRegistry.getFluid(this.fluidId);
    }
    
    @Override
    public boolean canAdd() {
        return !this.merged();
    }
    
    @Override
    public int get(final ItemStack item) {
        final Object o = new Object();
        int n;
        try {
            if (this.merged()) {
                n = this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry.getValue(item);
            }
            else {
                final int v = this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry.getValue(item);
                if (v > 0) {
                    return v;
                }
                final Map sub = (Map)this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values().getOrElse((Object)item.func_77973_b(), (Function0)new FluidSourceWrapper$$anonfun.FluidSourceWrapper$$anonfun$1(this, o));
                n = (sub.contains((Object)BoxesRunTime.boxToInteger(item.func_77952_i())) ? BoxesRunTime.unboxToInt(sub.apply((Object)BoxesRunTime.boxToInteger(item.func_77952_i()))) : (sub.contains((Object)BoxesRunTime.boxToInteger(32767)) ? BoxesRunTime.unboxToInt(sub.apply((Object)BoxesRunTime.boxToInteger(32767))) : 0));
            }
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            n = nonLocalReturnControl.value$mcI$sp();
        }
        return n;
    }
    
    @Override
    public int get(final Item item) {
        return this.get(new ItemStack(item));
    }
    
    @Override
    public int get(final Block block) {
        return this.get(new ItemStack(block));
    }
    
    @Override
    public boolean add(final ItemStack item, final int value) {
        boolean b;
        if (item.func_190926_b()) {
            Gendustry$.MODULE$.logError("Ignoring invalid fluid source API call from %s - empty item", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getActiveModId() }));
            b = false;
        }
        else if (this.merged()) {
            Gendustry$.MODULE$.logError("Ignoring invalid fluid source API call from %s - registry cannot be modified after postInit", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getActiveModId() }));
            b = false;
        }
        else {
            Gendustry$.MODULE$.logInfo("Registering %s source from %s: %s (%s) -> %d mb", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.fluidId, Misc$.MODULE$.getActiveModId(), item.func_77977_a(), BoxesRunTime.boxToInteger(item.func_77952_i()), BoxesRunTime.boxToInteger(value) }));
            ((MapLike)this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values().getOrElseUpdate((Object)item.func_77973_b(), (Function0)new FluidSourceWrapper$$anonfun$add.FluidSourceWrapper$$anonfun$add$1(this))).$plus$eq(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToInteger(item.func_77952_i())), (Object)BoxesRunTime.boxToInteger(value)));
            b = true;
        }
        return b;
    }
    
    @Override
    public boolean add(final Item item, final int value) {
        return this.add(new ItemStack(item, 1, 32767), value);
    }
    
    @Override
    public boolean add(final Block block, final int value) {
        return this.add(new ItemStack(block, 1, 32767), value);
    }
    
    public void doMerge() {
        final Set tmp = (Set)this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry.values().keySet().$plus$plus((GenTraversableOnce)this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values().keySet()).map((Function1)new FluidSourceWrapper$$anonfun.FluidSourceWrapper$$anonfun$2(this), Set$.MODULE$.canBuildFrom());
        this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry.values().clear();
        this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values().clear();
        this.merged_$eq(true);
        this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry.values().$plus$plus$eq((TraversableOnce)tmp);
    }
    
    public FluidSourceWrapper(final String fluidId, final FluidSourceRegistry registry) {
        this.fluidId = fluidId;
        this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$registry = registry;
        this.net$bdew$gendustry$apiimpl$FluidSourceWrapper$$values = (Map<Item, Map<Object, Object>>)Map$.MODULE$.empty();
        this.merged = false;
    }
}
