// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.minecraft.command.ICommand;
import scala.collection.mutable.StringBuilder;
import scala.math.Ordering;
import scala.Function1;
import scala.collection.mutable.Iterable$;
import forestry.api.genetics.AlleleManager;
import scala.collection.JavaConversions$;
import scala.collection.TraversableOnce;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import net.minecraftforge.fml.relauncher.FMLInjectionData;
import java.io.File;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import scala.reflect.ScalaSignature;
import net.minecraft.command.CommandBase;

@ScalaSignature(bytes = "\u0006\u0001=3A!\u0001\u0002\u0001\u0017\t\u00112i\\7nC:$G)^7q\u00032dW\r\\3t\u0015\t\u0019A!\u0001\u0003nSN\u001c'BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011C\u0001\u0001\r!\ti!#D\u0001\u000f\u0015\ty\u0001#A\u0004d_6l\u0017M\u001c3\u000b\u0005EA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0019bBA\u0006D_6l\u0017M\u001c3CCN,\u0007\"B\u000b\u0001\t\u00031\u0012A\u0002\u001fj]&$h\bF\u0001\u0018!\tA\u0002!D\u0001\u0003\u0011\u0015Q\u0002\u0001\"\u0011\u001c\u0003\u001d9W\r\u001e(b[\u0016$\u0012\u0001\b\t\u0003;\tj\u0011A\b\u0006\u0003?\u0001\nA\u0001\\1oO*\t\u0011%\u0001\u0003kCZ\f\u0017BA\u0012\u001f\u0005\u0019\u0019FO]5oO\")Q\u0005\u0001C!M\u0005Qr-\u001a;SKF,\u0018N]3e!\u0016\u0014X.[:tS>tG*\u001a<fYR\tq\u0005\u0005\u0002)W5\t\u0011FC\u0001+\u0003\u0015\u00198-\u00197b\u0013\ta\u0013FA\u0002J]RDQA\f\u0001\u0005B=\n\u0001bZ3u+N\fw-\u001a\u000b\u00039ABQ!M\u0017A\u0002I\n\u0011a\u0019\t\u0003\u001bMJ!\u0001\u000e\b\u0003\u001d%\u001bu.\\7b]\u0012\u001cVM\u001c3fe\")a\u0007\u0001C!o\u00059Q\r_3dkR,G\u0003\u0002\u001d<\u0005\u0012\u0003\"\u0001K\u001d\n\u0005iJ#\u0001B+oSRDQ\u0001P\u001bA\u0002u\naa]3sm\u0016\u0014\bC\u0001 A\u001b\u0005y$B\u0001\u001f\u0011\u0013\t\tuHA\bNS:,7M]1giN+'O^3s\u0011\u0015\u0019U\u00071\u00013\u0003\u0019\u0019XM\u001c3fe\")Q)\u000ea\u0001\r\u00061\u0001/\u0019:b[N\u00042\u0001K$J\u0013\tA\u0015FA\u0003BeJ\f\u0017\u0010\u0005\u0002K\u001b:\u0011\u0001fS\u0005\u0003\u0019&\na\u0001\u0015:fI\u00164\u0017BA\u0012O\u0015\ta\u0015\u0006")
public class CommandDumpAlleles extends CommandBase
{
    public String func_71517_b() {
        return "dumpalleles";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender c) {
        return "dumpalleles";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] params) {
        final File mcHome = (File)FMLInjectionData.data()[6];
        final File dumpFile = new File(mcHome, "alleles.dump");
        final BufferedWriter dumpWriter = new BufferedWriter(new FileWriter(dumpFile));
        try {
            try {
                dumpWriter.write("==== ALLELES ====\n");
                dumpWriter.write(((TraversableOnce)((TraversableOnce)JavaConversions$.MODULE$.mapAsScalaMap(AlleleManager.alleleRegistry.getRegisteredAlleles()).map((Function1)new CommandDumpAlleles$$anonfun$execute.CommandDumpAlleles$$anonfun$execute$1(this), Iterable$.MODULE$.canBuildFrom())).toList().sorted((Ordering)Ordering.Ordering$String$.MODULE$)).mkString("\n"));
                dumpWriter.write("\n\n");
                CommandBase.func_152373_a(sender, (ICommand)this, new StringBuilder().append((Object)"Alleles dumped to ").append((Object)dumpFile.getCanonicalPath()).toString(), new Object[0]);
            }
            finally {
                final Throwable t;
                CommandBase.func_152373_a(sender, (ICommand)this, new StringBuilder().append((Object)"Failed to save registry dump: ").append((Object)t).toString(), new Object[0]);
                Gendustry$.MODULE$.logErrorException("Failed to save registry dump", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            }
        }
        finally {
            dumpWriter.close();
        }
        dumpWriter.close();
    }
}
