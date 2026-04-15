// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.waila;

import net.minecraft.util.text.TextFormatting;
import scala.collection.immutable.StringOps;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import java.util.Collection;
import scala.collection.JavaConversions$;
import java.util.List;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import scala.Option;
import scala.None$;
import scala.Option$;
import scala.collection.Iterable;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;
import mcp.mobius.waila.api.IWailaDataProvider;

@ScalaSignature(bytes = "\u0006\u0001\u0005]e\u0001B\u0001\u0003\u0001-\u0011\u0001CQ1tK\u0012\u000bG/\u0019)s_ZLG-\u001a:\u000b\u0005\r!\u0011!B<bS2\f'BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001QC\u0001\u0007/'\r\u0001Q\"\u0006\t\u0003\u001dMi\u0011a\u0004\u0006\u0003!E\tA\u0001\\1oO*\t!#\u0001\u0003kCZ\f\u0017B\u0001\u000b\u0010\u0005\u0019y%M[3diB\u0011aCH\u0007\u0002/)\u0011\u0001$G\u0001\u0004CBL'BA\u0002\u001b\u0015\tYB$\u0001\u0004n_\nLWo\u001d\u0006\u0002;\u0005\u0019Qn\u00199\n\u0005}9\"AE%XC&d\u0017\rR1uCB\u0013xN^5eKJD\u0001\"\t\u0001\u0003\u0002\u0003\u0006IAI\u0001\u0004G2\u001c\bcA\u0012*Y9\u0011AeJ\u0007\u0002K)\ta%A\u0003tG\u0006d\u0017-\u0003\u0002)K\u00051\u0001K]3eK\u001aL!AK\u0016\u0003\u000b\rc\u0017m]:\u000b\u0005!*\u0003CA\u0017/\u0019\u0001!Qa\f\u0001C\u0002A\u0012\u0011\u0001V\t\u0003cQ\u0002\"\u0001\n\u001a\n\u0005M*#a\u0002(pi\"Lgn\u001a\t\u0003IUJ!AN\u0013\u0003\u0007\u0005s\u0017\u0010C\u00039\u0001\u0011\u0005\u0011(\u0001\u0004=S:LGO\u0010\u000b\u0003uq\u00022a\u000f\u0001-\u001b\u0005\u0011\u0001\"B\u00118\u0001\u0004\u0011\u0003\"\u0002 \u0001\t\u0003y\u0014AD4fiR\u000b\u0017\u000e\\*ue&twm\u001d\u000b\u0006\u0001>\u000b6\f\u0019\t\u0004\u0003&ceB\u0001\"H\u001d\t\u0019e)D\u0001E\u0015\t)%\"\u0001\u0004=e>|GOP\u0005\u0002M%\u0011\u0001*J\u0001\ba\u0006\u001c7.Y4f\u0013\tQ5J\u0001\u0005Ji\u0016\u0014\u0018M\u00197f\u0015\tAU\u0005\u0005\u0002$\u001b&\u0011aj\u000b\u0002\u0007'R\u0014\u0018N\\4\t\u000bAk\u0004\u0019\u0001\u0017\u0002\rQ\f'oZ3u\u0011\u0015\u0011V\b1\u0001T\u0003\u0015\u0019H/Y2l!\t!\u0016,D\u0001V\u0015\t1v+\u0001\u0003ji\u0016l'B\u0001-\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002[+\nI\u0011\n^3n'R\f7m\u001b\u0005\u00069v\u0002\r!X\u0001\u0004C\u000e\u001c\u0007C\u0001\f_\u0013\tyvC\u0001\nJ/\u0006LG.\u0019#bi\u0006\f5mY3tg>\u0014\b\"B1>\u0001\u0004\u0011\u0017aA2gOB\u0011acY\u0005\u0003I^\u00111#S,bS2\f7i\u001c8gS\u001eD\u0015M\u001c3mKJDQA\u001a\u0001\u0005\u0002\u001d\fabZ3u\u0011\u0016\fGm\u0015;sS:<7\u000fF\u0003AQ&T7\u000eC\u0003QK\u0002\u0007A\u0006C\u0003SK\u0002\u00071\u000bC\u0003]K\u0002\u0007Q\fC\u0003bK\u0002\u0007!\rC\u0003n\u0001\u0011\u0005a.\u0001\bhKR\u0014u\u000eZ=TiJLgnZ:\u0015\u000b\u0001{\u0007/\u001d:\t\u000bAc\u0007\u0019\u0001\u0017\t\u000bIc\u0007\u0019A*\t\u000bqc\u0007\u0019A/\t\u000b\u0005d\u0007\u0019\u00012\t\u000bQ\u0004A\u0011A;\u0002\u0013\u001d,GO\u0014\"U)\u0006<GC\u0003<}\u0003\u0017\ty!a\u0005\u0002\"A\u0011qO_\u0007\u0002q*\u0011\u0011pV\u0001\u0004]\n$\u0018BA>y\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012DQ!`:A\u0002y\fa\u0001\u001d7bs\u0016\u0014\bcA@\u0002\b5\u0011\u0011\u0011\u0001\u0006\u0004{\u0006\r!bAA\u0003/\u00061QM\u001c;jifLA!!\u0003\u0002\u0002\tqQI\u001c;jif\u0004F.Y=fe6\u0003\u0006BBA\u0007g\u0002\u0007A&\u0001\u0002uK\"1\u0011\u0011C:A\u0002Y\f1\u0001^1h\u0011\u001d\t)b\u001da\u0001\u0003/\tQa^8sY\u0012\u0004B!!\u0007\u0002\u001e5\u0011\u00111\u0004\u0006\u0004\u0003+9\u0016\u0002BA\u0010\u00037\u0011QaV8sY\u0012Dq!a\tt\u0001\u0004\t)#A\u0002q_N\u0004B!a\n\u000225\u0011\u0011\u0011\u0006\u0006\u0005\u0003W\ti#\u0001\u0003nCRD'bAA\u0018/\u0006!Q\u000f^5m\u0013\u0011\t\u0019$!\u000b\u0003\u0011\tcwnY6Q_NDq!a\u000e\u0001\t\u000b\nI$\u0001\u0006hKRt%\t\u0016#bi\u0006$2B^A\u001e\u0003{\tY%!\u0014\u0002P!1Q0!\u000eA\u0002yD\u0001\"!\u0004\u00026\u0001\u0007\u0011q\b\t\u0005\u0003\u0003\n9%\u0004\u0002\u0002D)\u0019\u0011QI,\u0002\u0015QLG.Z3oi&$\u00180\u0003\u0003\u0002J\u0005\r#A\u0003+jY\u0016,e\u000e^5us\"9\u0011\u0011CA\u001b\u0001\u00041\b\u0002CA\u000b\u0003k\u0001\r!a\u0006\t\u0011\u0005\r\u0012Q\u0007a\u0001\u0003KAq!a\u0015\u0001\t\u000b\n)&\u0001\u0007hKR<\u0016-\u001b7b)\u0006LG\u000e\u0006\u0006\u0002X\u0005\u0005\u0014QMA5\u0003[\u0002R!!\u0017\u0002^1k!!a\u0017\u000b\u0007\u0005=\u0012#\u0003\u0003\u0002`\u0005m#\u0001\u0002'jgRDq!a\u0019\u0002R\u0001\u00071+A\u0005ji\u0016l7\u000b^1dW\"A\u0011qMA)\u0001\u0004\t9&A\u0002uSBDq!a\u001b\u0002R\u0001\u0007Q,\u0001\u0005bG\u000e,7o]8s\u0011\u001d\ty'!\u0015A\u0002\t\faaY8oM&<\u0007bBA:\u0001\u0011\u0015\u0013QO\u0001\rO\u0016$x+Y5mC\"+\u0017\r\u001a\u000b\u000b\u0003/\n9(!\u001f\u0002|\u0005u\u0004bBA2\u0003c\u0002\ra\u0015\u0005\t\u0003O\n\t\b1\u0001\u0002X!9\u00111NA9\u0001\u0004i\u0006bBA8\u0003c\u0002\rA\u0019\u0005\b\u0003\u0003\u0003AQIAB\u000319W\r^,bS2\f'i\u001c3z))\t9&!\"\u0002\b\u0006%\u00151\u0012\u0005\b\u0003G\ny\b1\u0001T\u0011!\t9'a A\u0002\u0005]\u0003bBA6\u0003\u007f\u0002\r!\u0018\u0005\b\u0003_\ny\b1\u0001c\u0011\u001d\ty\t\u0001C!\u0003#\u000bQbZ3u/\u0006LG.Y*uC\u000e\\G#B*\u0002\u0014\u0006U\u0005bBA6\u0003\u001b\u0003\r!\u0018\u0005\b\u0003_\ni\t1\u0001c\u0001")
public class BaseDataProvider<T> implements IWailaDataProvider
{
    private final Class<T> cls;
    
    public Iterable<String> getTailStrings(final T target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return (Iterable<String>)Option$.MODULE$.option2Iterable((Option)None$.MODULE$);
    }
    
    public Iterable<String> getHeadStrings(final T target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return (Iterable<String>)Option$.MODULE$.option2Iterable((Option)None$.MODULE$);
    }
    
    public Iterable<String> getBodyStrings(final T target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return (Iterable<String>)Option$.MODULE$.option2Iterable((Option)None$.MODULE$);
    }
    
    public NBTTagCompound getNBTTag(final EntityPlayerMP player, final T te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return tag;
    }
    
    public final NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        try {
            if (this.cls.isInstance(te)) {
                this.getNBTTag(player, te, tag, world, pos);
            }
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logWarnException("Error in waila handler", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        }
        return tag;
    }
    
    public final List<String> getWailaTail(final ItemStack itemStack, final List<String> tip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        try {
            if (this.cls.isInstance(accessor.getTileEntity())) {
                BoxesRunTime.boxToBoolean(tip.addAll(JavaConversions$.MODULE$.asJavaCollection((Iterable)this.getTailStrings(accessor.getTileEntity(), itemStack, accessor, config))));
            }
            else if (this.cls.isInstance(accessor.getBlock())) {
                BoxesRunTime.boxToBoolean(tip.addAll(JavaConversions$.MODULE$.asJavaCollection((Iterable)this.getTailStrings(accessor.getBlock(), itemStack, accessor, config))));
            }
            else {
                BoxedUnit.UNIT;
            }
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logWarn("Error in waila handler: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { t.toString() }));
            t.printStackTrace();
            BoxesRunTime.boxToBoolean(tip.add(new StringOps(Predef$.MODULE$.augmentString("[%s%s%s]")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { TextFormatting.RED, t.toString(), TextFormatting.RESET }))));
        }
        return tip;
    }
    
    public final List<String> getWailaHead(final ItemStack itemStack, final List<String> tip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        try {
            if (this.cls.isInstance(accessor.getTileEntity())) {
                BoxesRunTime.boxToBoolean(tip.addAll(JavaConversions$.MODULE$.asJavaCollection((Iterable)this.getHeadStrings(accessor.getTileEntity(), itemStack, accessor, config))));
            }
            else if (this.cls.isInstance(accessor.getBlock())) {
                BoxesRunTime.boxToBoolean(tip.addAll(JavaConversions$.MODULE$.asJavaCollection((Iterable)this.getHeadStrings(accessor.getBlock(), itemStack, accessor, config))));
            }
            else {
                BoxedUnit.UNIT;
            }
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logWarn("Error in waila handler: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { t.toString() }));
            t.printStackTrace();
            BoxesRunTime.boxToBoolean(tip.add(new StringOps(Predef$.MODULE$.augmentString("[%s%s%s]")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { TextFormatting.RED, t.toString(), TextFormatting.RESET }))));
        }
        return tip;
    }
    
    public final List<String> getWailaBody(final ItemStack itemStack, final List<String> tip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        try {
            if (this.cls.isInstance(accessor.getTileEntity())) {
                BoxesRunTime.boxToBoolean(tip.addAll(JavaConversions$.MODULE$.asJavaCollection((Iterable)this.getBodyStrings(accessor.getTileEntity(), itemStack, accessor, config))));
            }
            else if (this.cls.isInstance(accessor.getBlock())) {
                BoxesRunTime.boxToBoolean(tip.addAll(JavaConversions$.MODULE$.asJavaCollection((Iterable)this.getBodyStrings(accessor.getBlock(), itemStack, accessor, config))));
            }
            else {
                BoxedUnit.UNIT;
            }
        }
        finally {
            final Throwable t;
            Gendustry$.MODULE$.logWarn("Error in waila handler: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { t.toString() }));
            t.printStackTrace();
            BoxesRunTime.boxToBoolean(tip.add(new StringOps(Predef$.MODULE$.augmentString("[%s%s%s]")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { TextFormatting.RED, t.toString(), TextFormatting.RESET }))));
        }
        return tip;
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return null;
    }
    
    public BaseDataProvider(final Class<T> cls) {
        this.cls = cls;
    }
}
