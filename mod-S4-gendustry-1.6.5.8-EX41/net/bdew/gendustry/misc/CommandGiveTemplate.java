// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import scala.reflect.ClassTag$;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommand;
import net.bdew.gendustry.forestry.GeneticsHelper$;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.collection.Iterable$;
import java.util.Collection;
import forestry.api.genetics.AlleleManager;
import scala.collection.JavaConversions$;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import net.minecraft.command.CommandBase;

@ScalaSignature(bytes = "\u0006\u0001=4A!\u0001\u0002\u0001\u0017\t\u00192i\\7nC:$w)\u001b<f)\u0016l\u0007\u000f\\1uK*\u00111\u0001B\u0001\u0005[&\u001c8M\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u0019A\u0011QBE\u0007\u0002\u001d)\u0011q\u0002E\u0001\bG>lW.\u00198e\u0015\t\t\u0002\"A\u0005nS:,7M]1gi&\u00111C\u0004\u0002\f\u0007>lW.\u00198e\u0005\u0006\u001cX\rC\u0003\u0016\u0001\u0011\u0005a#\u0001\u0004=S:LGO\u0010\u000b\u0002/A\u0011\u0001\u0004A\u0007\u0002\u0005!)!\u0004\u0001C!7\u00059q-\u001a;OC6,G#\u0001\u000f\u0011\u0005u\u0011S\"\u0001\u0010\u000b\u0005}\u0001\u0013\u0001\u00027b]\u001eT\u0011!I\u0001\u0005U\u00064\u0018-\u0003\u0002$=\t11\u000b\u001e:j]\u001eDQ!\n\u0001\u0005B\u0019\n!dZ3u%\u0016\fX/\u001b:fIB+'/\\5tg&|g\u000eT3wK2$\u0012a\n\t\u0003Q-j\u0011!\u000b\u0006\u0002U\u0005)1oY1mC&\u0011A&\u000b\u0002\u0004\u0013:$\b\"\u0002\u0018\u0001\t\u0003z\u0013\u0001C4fiV\u001b\u0018mZ3\u0015\u0005q\u0001\u0004\"B\u0019.\u0001\u0004\u0011\u0014!A2\u0011\u00055\u0019\u0014B\u0001\u001b\u000f\u00059I5i\\7nC:$7+\u001a8eKJD\u0001B\u000e\u0001\t\u0006\u0004%\taN\u0001\rm\u0006d\u0017\u000eZ*qK\u000eLWm]\u000b\u0002qA\u0019\u0011\b\u0010\u000f\u000f\u0005!R\u0014BA\u001e*\u0003\u001d\u0001\u0018mY6bO\u0016L!!\u0010 \u0003\t1K7\u000f\u001e\u0006\u0003w%B\u0001\u0002\u0011\u0001\t\u0002\u0003\u0006K\u0001O\u0001\u000em\u0006d\u0017\u000eZ*qK\u000eLWm\u001d\u0011\t\u000b\t\u0003A\u0011I\"\u0002\u000f\u0015DXmY;uKR!Ai\u0012(Q!\tAS)\u0003\u0002GS\t!QK\\5u\u0011\u0015A\u0015\t1\u0001J\u0003\u0019\u0019XM\u001d<feB\u0011!\nT\u0007\u0002\u0017*\u0011\u0001\nE\u0005\u0003\u001b.\u0013q\"T5oK\u000e\u0014\u0018M\u001a;TKJ4XM\u001d\u0005\u0006\u001f\u0006\u0003\rAM\u0001\u0007g\u0016tG-\u001a:\t\u000bE\u000b\u0005\u0019\u0001*\u0002\rA\f'/Y7t!\rA3+V\u0005\u0003)&\u0012Q!\u0011:sCf\u0004\"AV-\u000f\u0005!:\u0016B\u0001-*\u0003\u0019\u0001&/\u001a3fM&\u00111E\u0017\u0006\u00031&BQ\u0001\u0018\u0001\u0005Bu\u000b\u0011cZ3u)\u0006\u00147i\\7qY\u0016$\u0018n\u001c8t)\u0015q6\rZ3g!\ry&-V\u0007\u0002A*\u0011\u0011\rI\u0001\u0005kRLG.\u0003\u0002>A\")\u0001j\u0017a\u0001\u0013\")qj\u0017a\u0001e!)\u0011k\u0017a\u0001%\")qm\u0017a\u0001Q\u0006\u0019\u0001o\\:\u0011\u0005%lW\"\u00016\u000b\u0005-d\u0017\u0001B7bi\"T!!\u0019\t\n\u00059T'\u0001\u0003\"m_\u000e\\\u0007k\\:")
public class CommandGiveTemplate extends CommandBase
{
    private List<String> validSpecies;
    private volatile boolean bitmap$0;
    
    private List validSpecies$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.validSpecies = (List<String>)((TraversableOnce)((TraversableLike)((TraversableLike)JavaConversions$.MODULE$.collectionAsScalaIterable((Collection)AlleleManager.alleleRegistry.getRegisteredAlleles().values()).flatMap((Function1)new CommandGiveTemplate$$anonfun$validSpecies.CommandGiveTemplate$$anonfun$validSpecies$1(this), Iterable$.MODULE$.canBuildFrom())).filter((Function1)new CommandGiveTemplate$$anonfun$validSpecies.CommandGiveTemplate$$anonfun$validSpecies$2(this))).map((Function1)new CommandGiveTemplate$$anonfun$validSpecies.CommandGiveTemplate$$anonfun$validSpecies$3(this), Iterable$.MODULE$.canBuildFrom())).toList();
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.validSpecies;
        }
    }
    
    public String func_71517_b() {
        return "givetemplate";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender c) {
        return "gendustry.givetemplate.usage";
    }
    
    public List<String> validSpecies() {
        return (List<String>)(this.bitmap$0 ? this.validSpecies : this.validSpecies$lzycompute());
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] params) {
        if (params.length != 1) {
            throw new WrongUsageException("gendustry.givetemplate.usage", new Object[0]);
        }
        final EntityPlayerMP player = CommandBase.func_71521_c(sender);
        final String uid = params[0];
        if (this.validSpecies().contains((Object)uid)) {
            final EntityItem entity = player.func_70099_a(GeneticsHelper$.MODULE$.templateFromSpeciesUID(uid), 0.0f);
            entity.func_174867_a(0);
            CommandBase.func_152373_a(sender, (ICommand)this, "gendustry.givetemplate.success", new Object[] { uid, player.func_145748_c_() });
            return;
        }
        throw new WrongUsageException("gendustry.givetemplate.usage", new Object[0]);
    }
    
    public java.util.List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] params, final BlockPos pos) {
        if (params.length == 1) {
            return CommandBase.func_71530_a(params, (String[])this.validSpecies().toArray(ClassTag$.MODULE$.apply((Class)String.class)));
        }
        return null;
    }
}
