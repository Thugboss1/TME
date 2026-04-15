// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.MatchError;
import scala.collection.TraversableOnce;
import scala.math.Ordering;
import scala.collection.TraversableLike;
import scala.collection.Seq;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import net.minecraftforge.fml.relauncher.FMLInjectionData;
import java.io.File;
import scala.collection.mutable.Map;
import scala.math.Numeric;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.rich.RichBlockPos$;
import scala.collection.mutable.Map$;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.command.ICommand;
import net.minecraft.world.World;
import scala.Tuple3;
import net.minecraft.entity.player.EntityPlayerMP;
import scala.Tuple2;
import scala.Function1;
import scala.runtime.BoxesRunTime;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.minecraft.server.MinecraftServer;
import scala.Predef;
import scala.collection.mutable.StringBuilder;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.WrongUsageException;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public final class CommandOreDistribution$ extends CommandBase
{
    public static final CommandOreDistribution$ MODULE$;
    
    static {
        new CommandOreDistribution$();
    }
    
    public String func_71517_b() {
        return "oredistribution";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender c) {
        return "bdlib.oredistribution.usage";
    }
    
    public int safeInt(final String s) {
        try {
            return new StringOps(Predef$.MODULE$.augmentString(s)).toInt();
        }
        catch (final NumberFormatException ex) {
            throw new WrongUsageException("bdlib.oredistribution.usage", new Object[0]);
        }
    }
    
    public String wrapColor(final String s, final TextFormatting c) {
        return new StringBuilder().append((Object)Predef.Predef$any2stringadd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd((Object)c), s)).append((Object)TextFormatting.RESET).toString();
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] baseParams) {
        final Tuple2 partition = Predef$.MODULE$.refArrayOps((Object[])baseParams).partition((Function1)new Serializable() {
            public final boolean apply(final String x$1) {
                return x$1.startsWith("--");
            }
        });
        final BufferedWriter dumpWriter;
        Label_1257: {
            if (partition == null) {
                break Label_1257;
            }
            final String[] flags = (String[])partition._1();
            final String[] params = (String[])partition._2();
            final Tuple2 tuple2 = new Tuple2((Object)flags, (Object)params);
            final String[] flags2 = (String[])tuple2._1();
            final String[] params2 = (String[])tuple2._2();
            if (params2.length < 1 || params2.length > 3) {
                throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
            }
            Tuple3 tuple3;
            if (sender instanceof EntityPlayerMP) {
                final EntityPlayerMP entityPlayerMP = (EntityPlayerMP)sender;
                tuple3 = new Tuple3((Object)BoxesRunTime.boxToInteger((int)entityPlayerMP.field_70165_t), (Object)BoxesRunTime.boxToInteger((int)entityPlayerMP.field_70161_v), (Object)entityPlayerMP.field_70170_p);
            }
            else {
                tuple3 = new Tuple3((Object)BoxesRunTime.boxToInteger(0), (Object)BoxesRunTime.boxToInteger(0), (Object)sender.func_130014_f_());
            }
            final Tuple3 tuple4 = tuple3;
            Label_1247: {
                if (tuple4 == null) {
                    break Label_1247;
                }
                final int startX = BoxesRunTime.unboxToInt(tuple4._1());
                final int startZ = BoxesRunTime.unboxToInt(tuple4._2());
                final World world = (World)tuple4._3();
                final Tuple3 tuple5 = new Tuple3((Object)BoxesRunTime.boxToInteger(startX), (Object)BoxesRunTime.boxToInteger(startZ), (Object)world);
                final int startX2 = BoxesRunTime.unboxToInt(tuple5._1());
                final int startZ2 = BoxesRunTime.unboxToInt(tuple5._2());
                final World world2 = (World)tuple5._3();
                final int radius = this.safeInt((String)Predef$.MODULE$.refArrayOps((Object[])params2).head());
                final int minY = (params2.length >= 2) ? this.safeInt(params2[1]) : 0;
                final int maxY = (params2.length >= 3) ? this.safeInt(params2[2]) : (world2.func_72800_K() - 1);
                if (minY < 0 || radius <= 0 || minY > maxY || maxY > world2.func_72800_K() - 1) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                final boolean toFile = Predef$.MODULE$.refArrayOps((Object[])flags2).contains((Object)"--file");
                CommandBase.func_152373_a(sender, (ICommand)this, "bdlib.oredistribution.start1", (Object[])new Integer[] { Predef$.MODULE$.int2Integer(startX2 - radius), Predef$.MODULE$.int2Integer(minY), Predef$.MODULE$.int2Integer(startZ2 - radius), Predef$.MODULE$.int2Integer(startX2 + radius), Predef$.MODULE$.int2Integer(maxY), Predef$.MODULE$.int2Integer(startZ2 + radius), Predef$.MODULE$.int2Integer(world2.field_73011_w.getDimension()) });
                CommandBase.func_152373_a(sender, (ICommand)this, "bdlib.oredistribution.start2", new Object[0]);
                final scala.collection.immutable.Map ores = Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])OreDictionary.getOreNames()).filter((Function1)new CommandOreDistribution$$anonfun.CommandOreDistribution$$anonfun$2())).flatMap((Function1)new CommandOreDistribution$$anonfun.CommandOreDistribution$$anonfun$3(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                final Map distribution = Map$.MODULE$.empty().withDefaultValue((Object)BoxesRunTime.boxToInteger(0));
                final Map kinds = Map$.MODULE$.empty().withDefaultValue((Object)Predef$.MODULE$.Set().empty());
                RichBlockPos$.MODULE$.to$extension(PimpVanilla$.MODULE$.pimpBlockPos(new BlockPos(startX2 - radius, minY, startZ2 - radius)), new BlockPos(startX2 + radius, maxY, startZ2 + radius)).withFilter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$1(world2)).foreach((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$2(world2, ores, distribution, kinds));
                final int total = BoxesRunTime.unboxToInt(distribution.values().sum((Numeric)Numeric.Numeric$IntIsIntegral$.MODULE$));
                final Map warnings = (Map)kinds.filter((Function1)new CommandOreDistribution$$anonfun.CommandOreDistribution$$anonfun$4());
                Label_1131: {
                    if (!toFile) {
                        break Label_1131;
                    }
                    final File mcHome = (File)FMLInjectionData.data()[6];
                    final File dumpFile = new File(mcHome, "ore_distribution.txt");
                    dumpWriter = new BufferedWriter(new FileWriter(dumpFile));
                    try {
                        try {
                            dumpWriter.write(new StringOps(Predef$.MODULE$.augmentString("Ore distribution report - (%d,%d,%d) to (%d,%d,%d) dim %d")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(startX2 - radius), BoxesRunTime.boxToInteger(minY), BoxesRunTime.boxToInteger(startZ2 - radius), BoxesRunTime.boxToInteger(startX2 + radius), BoxesRunTime.boxToInteger(maxY), BoxesRunTime.boxToInteger(startZ2 + radius), BoxesRunTime.boxToInteger(world2.field_73011_w.getDimension()) })));
                            dumpWriter.newLine();
                            dumpWriter.newLine();
                            if (warnings.nonEmpty()) {
                                ((TraversableLike)warnings.toList().sortBy((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$3(), (Ordering)Ordering.Ordering$String$.MODULE$)).withFilter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$4()).foreach((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$5(dumpWriter));
                                dumpWriter.write("=================");
                                dumpWriter.newLine();
                                dumpWriter.newLine();
                            }
                            ((TraversableLike)((TraversableOnce)distribution.filter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$6())).toList().sortBy((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$7(), (Ordering)Ordering.Ordering$Int$.MODULE$)).withFilter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$8()).foreach((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$9(total, dumpWriter));
                            CommandBase.func_152373_a(sender, (ICommand)this, "bdlib.oredistribution.saved", new Object[] { dumpFile.getCanonicalPath() });
                            break Label_1257;
                            ((TraversableLike)warnings.toList().sortBy((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$10(), (Ordering)Ordering.Ordering$String$.MODULE$)).withFilter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$11()).foreach((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$12(sender));
                            ((TraversableLike)((TraversableOnce)distribution.filter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$13())).toList().sortBy((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$14(), (Ordering)Ordering.Ordering$Int$.MODULE$)).withFilter((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$15()).foreach((Function1)new CommandOreDistribution$$anonfun$execute.CommandOreDistribution$$anonfun$execute$16(sender, total));
                            return;
                            throw new MatchError((Object)partition);
                            throw new MatchError((Object)tuple4);
                        }
                        finally {
                            final Throwable t;
                            CommandBase.func_152373_a(sender, (ICommand)this, "bdlib.oredistribution.error", new Object[] { t.toString() });
                            BdLib$.MODULE$.logErrorException("Failed to save ore distribution dump", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                        }
                    }
                    finally {
                        dumpWriter.close();
                    }
                }
            }
        }
        dumpWriter.close();
    }
    
    private CommandOreDistribution$() {
        MODULE$ = this;
    }
}
