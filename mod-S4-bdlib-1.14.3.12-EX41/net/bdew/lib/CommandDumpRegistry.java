// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommand;
import scala.Option;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015r!B\u0001\u0003\u0011\u0003I\u0011aE\"p[6\fg\u000e\u001a#v[B\u0014VmZ5tiJL(BA\u0002\u0005\u0003\ra\u0017N\u0019\u0006\u0003\u000b\u0019\tAA\u00193fo*\tq!A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000b\u00175\t!AB\u0003\r\u0005!\u0005QBA\nD_6l\u0017M\u001c3Ek6\u0004(+Z4jgR\u0014\u0018p\u0005\u0002\f\u001dA\u0011q\u0002F\u0007\u0002!)\u0011\u0011CE\u0001\bG>lW.\u00198e\u0015\t\u0019b!A\u0005nS:,7M]1gi&\u0011Q\u0003\u0005\u0002\f\u0007>lW.\u00198e\u0005\u0006\u001cX\rC\u0003\u0018\u0017\u0011\u0005\u0001$\u0001\u0004=S:LGO\u0010\u000b\u0002\u0013!)!d\u0003C!7\u00059q-\u001a;OC6,G#\u0001\u000f\u0011\u0005u\u0011S\"\u0001\u0010\u000b\u0005}\u0001\u0013\u0001\u00027b]\u001eT\u0011!I\u0001\u0005U\u00064\u0018-\u0003\u0002$=\t11\u000b\u001e:j]\u001eDQ!J\u0006\u0005B\u0019\n!dZ3u%\u0016\fX/\u001b:fIB+'/\\5tg&|g\u000eT3wK2$\u0012a\n\t\u0003Q-j\u0011!\u000b\u0006\u0002U\u0005)1oY1mC&\u0011A&\u000b\u0002\u0004\u0013:$\b\"\u0002\u0018\f\t\u0003z\u0013\u0001C4fiV\u001b\u0018mZ3\u0015\u0005q\u0001\u0004\"B\u0019.\u0001\u0004\u0011\u0014!A2\u0011\u0005=\u0019\u0014B\u0001\u001b\u0011\u00059I5i\\7nC:$7+\u001a8eKJ<QAN\u0006\t\u0004]\n\u0001DU3t_V\u00148-\u001a'pG\u0006$\u0018n\u001c8Pe\u0012,'/\u001b8h!\tA\u0014(D\u0001\f\r\u0015Q4\u0002#\u0001<\u0005a\u0011Vm]8ve\u000e,Gj\\2bi&|gn\u0014:eKJLgnZ\n\u0004sqz\u0004CA\u000f>\u0013\tqdD\u0001\u0004PE*,7\r\u001e\t\u0004\u0001\"[eBA!G\u001d\t\u0011U)D\u0001D\u0015\t!\u0005\"\u0001\u0004=e>|GOP\u0005\u0002U%\u0011q)K\u0001\ba\u0006\u001c7.Y4f\u0013\tI%J\u0001\u0005Pe\u0012,'/\u001b8h\u0015\t9\u0015\u0006\u0005\u0002M\u001f6\tQJ\u0003\u0002O%\u0005!Q\u000f^5m\u0013\t\u0001VJ\u0001\tSKN|WO]2f\u0019>\u001c\u0017\r^5p]\")q#\u000fC\u0001%R\tq\u0007C\u0003Us\u0011\u0005S+A\u0004d_6\u0004\u0018M]3\u0015\u0007\u001d2\u0006\fC\u0003X'\u0002\u00071*A\u0001y\u0011\u0015I6\u000b1\u0001L\u0003\u0005I\bbB.:\u0003\u0003%I\u0001X\u0001\fe\u0016\fGMU3t_24X\rF\u0001=\u0011\u0015q6\u0002\"\u0001`\u0003!\u0019\u0018M\\5uSj,GC\u00011j!\rA\u0013mY\u0005\u0003E&\u0012aa\u00149uS>t\u0007C\u00013h\u001d\tAS-\u0003\u0002gS\u00051\u0001K]3eK\u001aL!a\t5\u000b\u0005\u0019L\u0003\"B,^\u0001\u0004Q\u0007GA6v!\ra\u0017o]\u0007\u0002[*\u0011an\\\u0001\u000be\u0016<\u0017n\u001d;sS\u0016\u001c(B\u00019\u0007\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!A]7\u0003'%3uN]4f%\u0016<\u0017n\u001d;ss\u0016sGO]=\u0011\u0005Q,H\u0002\u0001\u0003\nm&\f\t\u0011!A\u0003\u0002]\u00141a\u0018\u00132#\tA8\u0010\u0005\u0002)s&\u0011!0\u000b\u0002\b\u001d>$\b.\u001b8h!\tAC0\u0003\u0002~S\t\u0019\u0011I\\=\t\r}\\A\u0011IA\u0001\u0003\u001d)\u00070Z2vi\u0016$\u0002\"a\u0001\u0002\n\u0005]\u00111\u0004\t\u0004Q\u0005\u0015\u0011bAA\u0004S\t!QK\\5u\u0011\u001d\tYA a\u0001\u0003\u001b\taa]3sm\u0016\u0014\b\u0003BA\b\u0003'i!!!\u0005\u000b\u0007\u0005-!#\u0003\u0003\u0002\u0016\u0005E!aD'j]\u0016\u001c'/\u00194u'\u0016\u0014h/\u001a:\t\r\u0005ea\u00101\u00013\u0003\u0019\u0019XM\u001c3fe\"9\u0011Q\u0004@A\u0002\u0005}\u0011A\u00029be\u0006l7\u000f\u0005\u0003)\u0003C\u0019\u0017bAA\u0012S\t)\u0011I\u001d:bs\u0002")
public final class CommandDumpRegistry
{
    public static void execute(final MinecraftServer server, final ICommandSender sender, final String[] params) {
        CommandDumpRegistry$.MODULE$.func_184881_a(server, sender, params);
    }
    
    public static Option<String> sanitize(final IForgeRegistryEntry<?> x) {
        return CommandDumpRegistry$.MODULE$.sanitize(x);
    }
    
    public static String getUsage(final ICommandSender c) {
        return CommandDumpRegistry$.MODULE$.func_71518_a(c);
    }
    
    public static int getRequiredPermissionLevel() {
        return CommandDumpRegistry$.MODULE$.func_82362_a();
    }
    
    public static String getName() {
        return CommandDumpRegistry$.MODULE$.func_71517_b();
    }
    
    public static int compareTo(final ICommand command) {
        return CommandDumpRegistry$.MODULE$.compareTo(command);
    }
    
    public static boolean isUsernameIndex(final String[] array, final int n) {
        return CommandDumpRegistry$.MODULE$.func_82358_a(array, n);
    }
    
    public static List<String> getTabCompletions(final MinecraftServer minecraftServer, final ICommandSender commandSender, final String[] array, final BlockPos blockPos) {
        return CommandDumpRegistry$.MODULE$.func_184883_a(minecraftServer, commandSender, array, blockPos);
    }
    
    public static boolean checkPermission(final MinecraftServer minecraftServer, final ICommandSender commandSender) {
        return CommandDumpRegistry$.MODULE$.func_184882_a(minecraftServer, commandSender);
    }
    
    public static List<String> getAliases() {
        return CommandDumpRegistry$.MODULE$.func_71514_a();
    }
}
