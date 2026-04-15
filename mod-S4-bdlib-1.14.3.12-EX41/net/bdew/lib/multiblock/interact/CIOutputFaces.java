// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.interact;

import net.bdew.lib.multiblock.data.OutputConfig;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.multiblock.tile.TileModule;
import net.bdew.lib.multiblock.data.DataSlotOutputConfig;
import net.bdew.lib.multiblock.data.DataSlotBlockFaceMap;
import scala.reflect.ScalaSignature;
import net.bdew.lib.multiblock.tile.TileController;

@ScalaSignature(bytes = "\u0006\u0001%4q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\u0007D\u0013>+H\u000f];u\r\u0006\u001cWm\u001d\u0006\u0003\u0007\u0011\t\u0001\"\u001b8uKJ\f7\r\u001e\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001A\u0004\u000b\u0011\u0005=\u0011R\"\u0001\t\u000b\u0005E1\u0011\u0001\u0002;jY\u0016L!a\u0005\t\u0003\u0019QKG.Z#yi\u0016tG-\u001a3\u0011\u0005U9R\"\u0001\f\u000b\u0005E!\u0011B\u0001\r\u0017\u00059!\u0016\u000e\\3D_:$(o\u001c7mKJDQA\u0007\u0001\u0005\u0002m\ta\u0001J5oSR$C#\u0001\u000f\u0011\u0005u\u0001S\"\u0001\u0010\u000b\u0003}\tQa]2bY\u0006L!!\t\u0010\u0003\tUs\u0017\u000e\u001e\u0005\bG\u0001\u0011\rQ\"\u0001%\u0003)i\u0017\r_(viB,Ho]\u000b\u0002KA\u0011QDJ\u0005\u0003Oy\u00111!\u00138u\u0011\u001dI\u0003A1A\u0005\u0002)\n1b\\;uaV$h)Y2fgV\t1\u0006\u0005\u0002-_5\tQF\u0003\u0002/\t\u0005!A-\u0019;b\u0013\t\u0001TF\u0001\u000bECR\f7\u000b\\8u\u00052|7m\u001b$bG\u0016l\u0015\r\u001d\u0005\u0007e\u0001\u0001\u000b\u0011B\u0016\u0002\u0019=,H\u000f];u\r\u0006\u001cWm\u001d\u0011\t\u000fQ\u0002!\u0019!C\u0001k\u0005aq.\u001e;qkR\u001cuN\u001c4jOV\ta\u0007\u0005\u0002-o%\u0011\u0001(\f\u0002\u0015\t\u0006$\u0018m\u00157pi>+H\u000f];u\u0007>tg-[4\t\ri\u0002\u0001\u0015!\u00037\u00035yW\u000f\u001e9vi\u000e{gNZ5hA!)A\b\u0001C\u0001{\u0005Ia.Z<PkR\u0004X\u000f\u001e\u000b\u0005KyR\u0005\u000bC\u0003@w\u0001\u0007\u0001)\u0001\u0002caB\u0011\u0011\tS\u0007\u0002\u0005*\u00111\tR\u0001\u0005[\u0006$\bN\u0003\u0002F\r\u0006!Q\u000f^5m\u0015\t9%\"A\u0005nS:,7M]1gi&\u0011\u0011J\u0011\u0002\t\u00052|7m\u001b)pg\")1j\u000fa\u0001\u0019\u0006!a-Y2f!\tie*D\u0001E\u0013\tyEI\u0001\u0006F]Vlg)Y2j]\u001eDQ!U\u001eA\u0002I\u000b1a\u00194h!\ta3+\u0003\u0002U[\taq*\u001e;qkR\u001cuN\u001c4jO\")a\u000b\u0001C!/\u0006iQn\u001c3vY\u0016\u0014V-\\8wK\u0012$\"\u0001\b-\t\u000be+\u0006\u0019\u0001.\u0002\r5|G-\u001e7f!\t)2,\u0003\u0002]-\tQA+\u001b7f\u001b>$W\u000f\\3\t\u000by\u0003A\u0011A\u000e\u0002\u0013\u0011|w*\u001e;qkR\u001c\b\"\u00021\u0001\t\u0003\t\u0017\u0001\u0004:f[>4XmT;uaV$Hc\u0001\u000fcG\")qh\u0018a\u0001\u0001\")1j\u0018a\u0001\u0019\"YQ\r\u0001I\u0001\u0004\u0003\u0005I\u0011\u00024i\u0003M\u0019X\u000f]3sI5|G-\u001e7f%\u0016lwN^3e)\tar\rC\u0003ZI\u0002\u0007!,\u0003\u0002W/\u0001")
public interface CIOutputFaces extends TileController
{
    void net$bdew$lib$multiblock$interact$CIOutputFaces$_setter_$outputFaces_$eq(final DataSlotBlockFaceMap p0);
    
    void net$bdew$lib$multiblock$interact$CIOutputFaces$_setter_$outputConfig_$eq(final DataSlotOutputConfig p0);
    
    int maxOutputs();
    
    DataSlotBlockFaceMap outputFaces();
    
    DataSlotOutputConfig outputConfig();
    
    int newOutput(final BlockPos p0, final EnumFacing p1, final OutputConfig p2);
    
    void moduleRemoved(final TileModule p0);
    
    void doOutputs();
    
    void removeOutput(final BlockPos p0, final EnumFacing p1);
}
