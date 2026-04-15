// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.collection.Seq;
import net.minecraft.command.ICommand;
import scala.collection.mutable.StringBuilder;
import net.minecraftforge.fluids.FluidRegistry;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraftforge.oredict.OreDictionary;
import scala.Predef$;
import net.minecraft.item.Item;
import scala.math.Ordering;
import scala.collection.Iterable$;
import net.minecraft.block.Block;
import scala.collection.JavaConversions$;
import scala.collection.TraversableOnce;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import net.minecraftforge.fml.relauncher.FMLInjectionData;
import java.io.File;
import net.minecraft.server.MinecraftServer;
import scala.Function1;
import scala.Function0;
import scala.Option$;
import scala.Option;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public final class CommandDumpRegistry$ extends CommandBase
{
    public static final CommandDumpRegistry$ MODULE$;
    
    static {
        new CommandDumpRegistry$();
    }
    
    public String func_71517_b() {
        return "dumpregistry";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender c) {
        return "dumpregistry";
    }
    
    public Option<String> sanitize(final IForgeRegistryEntry<?> x) {
        return (Option<String>)Option$.MODULE$.apply((Object)x.getRegistryName()).orElse((Function0)new CommandDumpRegistry$$anonfun$sanitize.CommandDumpRegistry$$anonfun$sanitize$1((IForgeRegistryEntry)x)).map((Function1)new CommandDumpRegistry$$anonfun$sanitize.CommandDumpRegistry$$anonfun$sanitize$2());
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] params) {
        final File mcHome = (File)FMLInjectionData.data()[6];
        final File dumpFile = new File(mcHome, "registry.dump");
        final BufferedWriter dumpWriter = new BufferedWriter(new FileWriter(dumpFile));
        try {
            try {
                dumpWriter.write("==== BLOCKS ====\n");
                dumpWriter.write(((TraversableOnce)((TraversableOnce)JavaConversions$.MODULE$.iterableAsScalaIterable((Iterable)Block.field_149771_c).flatMap((Function1)new CommandDumpRegistry$$anonfun$execute.CommandDumpRegistry$$anonfun$execute$1(), Iterable$.MODULE$.canBuildFrom())).toList().sorted((Ordering)Ordering.Ordering$String$.MODULE$)).mkString("\n"));
                dumpWriter.write("\n\n");
                dumpWriter.write("==== ITEMS ====\n");
                dumpWriter.write(((TraversableOnce)((TraversableOnce)JavaConversions$.MODULE$.iterableAsScalaIterable((Iterable)Item.field_150901_e).flatMap((Function1)new CommandDumpRegistry$$anonfun$execute.CommandDumpRegistry$$anonfun$execute$2(), Iterable$.MODULE$.canBuildFrom())).toList().sorted((Ordering)Ordering.Ordering$String$.MODULE$)).mkString("\n"));
                dumpWriter.write("\n\n");
                dumpWriter.write("==== ORE DICT ====\n");
                dumpWriter.write(Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])OreDictionary.getOreNames()).sorted((Ordering)Ordering.Ordering$String$.MODULE$)).flatMap((Function1)new CommandDumpRegistry$$anonfun$execute.CommandDumpRegistry$$anonfun$execute$3(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)String.class)))).mkString("\n"));
                dumpWriter.write("\n\n");
                dumpWriter.write("==== FLUIDS ====\n");
                dumpWriter.write(((TraversableOnce)((TraversableOnce)JavaConversions$.MODULE$.mapAsScalaMap(FluidRegistry.getRegisteredFluids()).map((Function1)new CommandDumpRegistry$$anonfun$execute.CommandDumpRegistry$$anonfun$execute$4(), scala.collection.mutable.Iterable$.MODULE$.canBuildFrom())).toList().sorted((Ordering)Ordering.Ordering$String$.MODULE$)).mkString("\n"));
                dumpWriter.write("\n\n");
                CommandBase.func_152373_a(sender, (ICommand)this, new StringBuilder().append((Object)"Registry dumped to ").append((Object)dumpFile.getCanonicalPath()).toString(), new Object[0]);
            }
            finally {
                final Throwable t;
                CommandBase.func_152373_a(sender, (ICommand)this, new StringBuilder().append((Object)"Failed to save registry dump: ").append((Object)t).toString(), new Object[0]);
                BdLib$.MODULE$.logErrorException("Failed to save registry dump", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            }
        }
        finally {
            dumpWriter.close();
        }
        dumpWriter.close();
    }
    
    private CommandDumpRegistry$() {
        MODULE$ = this;
    }
}
