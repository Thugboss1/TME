// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.bdew.lib.nbt.converters.TBlockPos$;
import net.bdew.lib.nbt.converters.TBoolean$;
import net.bdew.lib.nbt.converters.TFluid$;
import net.bdew.lib.nbt.converters.TFluidStack$;
import net.bdew.lib.nbt.converters.TItemStack$;
import net.bdew.lib.nbt.converters.TEnumFacing$;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005%s!B\u0001\u0003\u0011\u0003I\u0011a\u0003)j[B4\u0016M\\5mY\u0006T!a\u0001\u0003\u0002\u00071L'M\u0003\u0002\u0006\r\u0005!!\rZ3x\u0015\u00059\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0006\f\u001b\u0005\u0011a!\u0002\u0007\u0003\u0011\u0003i!a\u0003)j[B4\u0016M\\5mY\u0006\u001c\"a\u0003\b\u0011\u0005=\u0011R\"\u0001\t\u000b\u0003E\tQa]2bY\u0006L!a\u0005\t\u0003\r\u0005s\u0017PU3g\u0011\u0015)2\u0002\"\u0001\u0017\u0003\u0019a\u0014N\\5u}Q\t\u0011\u0002C\u0003\u0019\u0017\u0011\r\u0011$\u0001\u0007qS6\u0004(\t\\8dWB{7\u000f\u0006\u0002\u001bAA\u00111DH\u0007\u00029)\u0011QDA\u0001\u0005e&\u001c\u0007.\u0003\u0002 9\ta!+[2i\u00052|7m\u001b)pg\")\u0011e\u0006a\u0001E\u0005\t\u0001\u000f\u0005\u0002$U5\tAE\u0003\u0002&M\u0005!Q.\u0019;i\u0015\t9\u0003&\u0001\u0003vi&d'BA\u0015\u0007\u0003%i\u0017N\\3de\u00064G/\u0003\u0002,I\tA!\t\\8dWB{7\u000fC\u0003.\u0017\u0011\ra&A\u0005qS6\u0004xk\u001c:mIR\u0011qF\r\t\u00037AJ!!\r\u000f\u0003\u0013IK7\r[,pe2$\u0007\"B\u0011-\u0001\u0004\u0019\u0004C\u0001\u001b8\u001b\u0005)$B\u0001\u001c)\u0003\u00159xN\u001d7e\u0013\tATGA\u0003X_JdG\rC\u0003;\u0017\u0011\r1(A\bqS6\u0004(\t\\8dW\u0006\u001b7-Z:t)\tat\b\u0005\u0002\u001c{%\u0011a\b\b\u0002\u0010%&\u001c\u0007N\u00117pG.\f5mY3tg\")\u0011%\u000fa\u0001\u0001B\u0011A'Q\u0005\u0003\u0005V\u0012A\"\u0013\"m_\u000e\\\u0017iY2fgNDQ\u0001R\u0006\u0005\u0004\u0015\u000bq\u0001]5na:\u0013E\u000b\u0006\u0002G\u0013B\u00111dR\u0005\u0003\u0011r\u0011!CU5dQ:\u0013E\u000bV1h\u0007>l\u0007o\\;oI\")\u0011e\u0011a\u0001\u0015B\u00111JT\u0007\u0002\u0019*\u0011Q\nK\u0001\u0004]\n$\u0018BA(M\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012DQ!U\u0006\u0005\u0004I\u000bq\u0002]5na&\u0013En\\2l'R\u000bG/\u001a\u000b\u0003'Z\u0003\"a\u0007+\n\u0005Uc\"A\u0004*jG\"\u0014En\\2l'R\fG/\u001a\u0005\u0006CA\u0003\ra\u0016\t\u00031vk\u0011!\u0017\u0006\u00035n\u000bQa\u001d;bi\u0016T!\u0001\u0018\u0015\u0002\u000b\tdwnY6\n\u0005yK&aC%CY>\u001c7n\u0015;bi\u0016DQ\u0001Y\u0006\u0005\u0004\u0005\f\u0011\u0003]5na&+\u0005P\u00117pG.\u001cF+\u0019;f)\t\u0011W\r\u0005\u0002\u001cG&\u0011A\r\b\u0002\u0017%&\u001c\u0007.\u0012=uK:$W\r\u001a\"m_\u000e\\7\u000b^1uK\")\u0011e\u0018a\u0001MB\u0011qM\\\u0007\u0002Q*\u0011\u0011N[\u0001\taJ|\u0007/\u001a:us*\u00111\u000e\\\u0001\u0007G>lWn\u001c8\u000b\u000554\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003_\"\u00141#S#yi\u0016tG-\u001a3CY>\u001c7n\u0015;bi\u0016Dq!]\u0006C\u0002\u0013\r!/A\u0005u\u00052|7m\u001b)pgV\t1O\u0004\u0002uq6\tQO\u0003\u0002wo\u0006Q1m\u001c8wKJ$XM]:\u000b\u00055\u0013\u0011BA=v\u0003%!&\t\\8dWB{7\u000f\u0003\u0004|\u0017\u0001\u0006Ia]\u0001\u000bi\ncwnY6Q_N\u0004\u0003bB?\f\u0005\u0004%\u0019A`\u0001\ti\n{w\u000e\\3b]V\tqPD\u0002u\u0003\u0003I1!a\u0001v\u0003!!&i\\8mK\u0006t\u0007bBA\u0004\u0017\u0001\u0006Ia`\u0001\ni\n{w\u000e\\3b]\u0002B\u0011\"a\u0003\f\u0005\u0004%\u0019!!\u0004\u0002\rQ4E.^5e+\t\tyAD\u0002u\u0003#I1!a\u0005v\u0003\u0019!f\t\\;jI\"A\u0011qC\u0006!\u0002\u0013\ty!A\u0004u\r2,\u0018\u000e\u001a\u0011\t\u0013\u0005m1B1A\u0005\u0004\u0005u\u0011a\u0003;GYVLGm\u0015;bG.,\"!a\b\u000f\u0007Q\f\t#C\u0002\u0002$U\f1\u0002\u0016$mk&$7\u000b^1dW\"A\u0011qE\u0006!\u0002\u0013\ty\"\u0001\u0007u\r2,\u0018\u000eZ*uC\u000e\\\u0007\u0005C\u0005\u0002,-\u0011\r\u0011b\u0001\u0002.\u0005QA/\u0013;f[N#\u0018mY6\u0016\u0005\u0005=bb\u0001;\u00022%\u0019\u00111G;\u0002\u0015QKE/Z7Ti\u0006\u001c7\u000e\u0003\u0005\u00028-\u0001\u000b\u0011BA\u0018\u0003-!\u0018\n^3n'R\f7m\u001b\u0011\t\u0013\u0005m2B1A\u0005\u0004\u0005u\u0012a\u0003;F]Vlg)Y2j]\u001e,\"!a\u0010\u000f\u0007Q\f\t%C\u0002\u0002DU\f1\u0002V#ok64\u0015mY5oO\"A\u0011qI\u0006!\u0002\u0013\ty$\u0001\u0007u\u000b:,XNR1dS:<\u0007\u0005")
public final class PimpVanilla
{
    public static TEnumFacing$ tEnumFacing() {
        return PimpVanilla$.MODULE$.tEnumFacing();
    }
    
    public static TItemStack$ tItemStack() {
        return PimpVanilla$.MODULE$.tItemStack();
    }
    
    public static TFluidStack$ tFluidStack() {
        return PimpVanilla$.MODULE$.tFluidStack();
    }
    
    public static TFluid$ tFluid() {
        return PimpVanilla$.MODULE$.tFluid();
    }
    
    public static TBoolean$ tBoolean() {
        return PimpVanilla$.MODULE$.tBoolean();
    }
    
    public static TBlockPos$ tBlockPos() {
        return PimpVanilla$.MODULE$.tBlockPos();
    }
    
    public static IExtendedBlockState pimpIExBlockSTate(final IExtendedBlockState p) {
        return PimpVanilla$.MODULE$.pimpIExBlockSTate(p);
    }
    
    public static IBlockState pimpIBlockSTate(final IBlockState p) {
        return PimpVanilla$.MODULE$.pimpIBlockSTate(p);
    }
    
    public static NBTTagCompound pimpNBT(final NBTTagCompound p) {
        return PimpVanilla$.MODULE$.pimpNBT(p);
    }
    
    public static IBlockAccess pimpBlockAccess(final IBlockAccess p) {
        return PimpVanilla$.MODULE$.pimpBlockAccess(p);
    }
    
    public static World pimpWorld(final World p) {
        return PimpVanilla$.MODULE$.pimpWorld(p);
    }
    
    public static BlockPos pimpBlockPos(final BlockPos p) {
        return PimpVanilla$.MODULE$.pimpBlockPos(p);
    }
}
