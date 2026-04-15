// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import scala.Option;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rq!B\u0001\u0003\u0011\u0003i\u0011a\u0003$mk&$\u0007*\u001a7qKJT!a\u0001\u0003\u0002\u000f!,G\u000e]3sg*\u0011QAB\u0001\rG\u0006\u0004\u0018MY5mSRLWm\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0011\u00059yQ\"\u0001\u0002\u0007\u000bA\u0011\u0001\u0012A\t\u0003\u0017\u0019cW/\u001b3IK2\u0004XM]\n\u0003\u001fI\u0001\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u0011a!\u00118z%\u00164\u0007\"B\r\u0010\t\u0003Q\u0012A\u0002\u001fj]&$h\bF\u0001\u000e\u0011\u0015ar\u0002\"\u0001\u001e\u0003=A\u0017m\u001d$mk&$\u0007*\u00198eY\u0016\u0014H\u0003\u0002\u0010\"UQ\u0002\"aE\u0010\n\u0005\u0001\"\"a\u0002\"p_2,\u0017M\u001c\u0005\u0006Em\u0001\raI\u0001\u0006o>\u0014H\u000e\u001a\t\u0003I!j\u0011!\n\u0006\u0003E\u0019R!a\n\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0015&\u0005\u00159vN\u001d7e\u0011\u0015Y3\u00041\u0001-\u0003\r\u0001xn\u001d\t\u0003[Ij\u0011A\f\u0006\u0003_A\nA!\\1uQ*\u0011\u0011GJ\u0001\u0005kRLG.\u0003\u00024]\tA!\t\\8dWB{7\u000fC\u000367\u0001\u0007a'\u0001\u0003tS\u0012,\u0007CA\u001c9\u001b\u0005\u0001\u0014BA\u001d1\u0005))e.^7GC\u000eLgn\u001a\u0005\u00069=!\ta\u000f\u000b\u0003=qBQ!\u0010\u001eA\u0002y\nQa\u001d;bG.\u0004\"a\u0010\"\u000e\u0003\u0001S!!\u0011\u0014\u0002\t%$X-\\\u0005\u0003\u0007\u0002\u0013\u0011\"\u0013;f[N#\u0018mY6\t\u000b\u0015{A\u0011\u0001$\u0002\u001f\u001d,GO\u00127vS\u0012D\u0015M\u001c3mKJ$Ba\u0012+V-B\u00191\u0003\u0013&\n\u0005%#\"AB(qi&|g\u000e\u0005\u0002L%6\tAJ\u0003\u0002N\u001d\u0006Q1-\u00199bE&d\u0017\u000e^=\u000b\u0005=\u0003\u0016A\u00024mk&$7O\u0003\u0002R\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA*M\u00055Ie\t\\;jI\"\u000bg\u000e\u001a7fe\")!\u0005\u0012a\u0001G!)1\u0006\u0012a\u0001Y!)Q\u0007\u0012a\u0001m!)Qi\u0004C\u00011R\u0011\u0011,\u0018\t\u0004'!S\u0006CA&\\\u0013\taFJA\tJ\r2,\u0018\u000e\u001a%b]\u0012dWM]%uK6DQ!P,A\u0002yBQaX\b\u0005\u0002\u0001\f\u0011\u0002];tQ\u001acW/\u001b3\u0015\u000b\u0005,w-[6\u0011\u0005\t\u001cW\"\u0001(\n\u0005\u0011t%A\u0003$mk&$7\u000b^1dW\")aM\u0018a\u0001\u0015\u0006!aM]8n\u0011\u0015Ag\f1\u0001K\u0003\t!x\u000eC\u0004k=B\u0005\t\u0019\u0001\u0010\u0002\r\u0011|\u0007+^:i\u0011\u001dag\f%AA\u00025\f1!\\1y!\t\u0019b.\u0003\u0002p)\t\u0019\u0011J\u001c;\t\u000fE|\u0011\u0013!C\u0001e\u0006\u0019\u0002/^:i\r2,\u0018\u000e\u001a\u0013eK\u001a\fW\u000f\u001c;%gU\t1O\u000b\u0002\u001fi.\nQ\u000f\u0005\u0002ww6\tqO\u0003\u0002ys\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003uR\t!\"\u00198o_R\fG/[8o\u0013\taxOA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016DqA`\b\u0012\u0002\u0013\u0005q0A\nqkNDg\t\\;jI\u0012\"WMZ1vYR$C'\u0006\u0002\u0002\u0002)\u0012Q\u000e\u001e")
public final class FluidHelper
{
    public static int pushFluid$default$4() {
        return FluidHelper$.MODULE$.pushFluid$default$4();
    }
    
    public static boolean pushFluid$default$3() {
        return FluidHelper$.MODULE$.pushFluid$default$3();
    }
    
    public static FluidStack pushFluid(final IFluidHandler from, final IFluidHandler to, final boolean doPush, final int max) {
        return FluidHelper$.MODULE$.pushFluid(from, to, doPush, max);
    }
    
    public static Option<IFluidHandlerItem> getFluidHandler(final ItemStack stack) {
        return FluidHelper$.MODULE$.getFluidHandler(stack);
    }
    
    public static Option<IFluidHandler> getFluidHandler(final World world, final BlockPos pos, final EnumFacing side) {
        return FluidHelper$.MODULE$.getFluidHandler(world, pos, side);
    }
    
    public static boolean hasFluidHandler(final ItemStack stack) {
        return FluidHelper$.MODULE$.hasFluidHandler(stack);
    }
    
    public static boolean hasFluidHandler(final World world, final BlockPos pos, final EnumFacing side) {
        return FluidHelper$.MODULE$.hasFluidHandler(world, pos, side);
    }
}
