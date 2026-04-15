// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import forestry.api.genetics.ISpeciesRoot;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.apiculture.EnumBeeType;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rq!B\u0001\u0003\u0011\u0003Y\u0011\u0001\u0005\"fK6{G-\u001a7Qe>4\u0018\u000eZ3s\u0015\t\u0019A!\u0001\u0004dkN$x.\u001c\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u0011\u0005\u0016,Wj\u001c3fYB\u0013xN^5eKJ\u001c2!\u0004\t\u0019!\t\tb#D\u0001\u0013\u0015\t\u0019B#\u0001\u0003mC:<'\"A\u000b\u0002\t)\fg/Y\u0005\u0003/I\u0011aa\u00142kK\u000e$\bCA\r!\u001b\u0005Q\"BA\u000e\u001d\u0003)\t\u0007/[2vYR,(/\u001a\u0006\u0003;y\t1!\u00199j\u0015\u0005y\u0012\u0001\u00034pe\u0016\u001cHO]=\n\u0005\u0005R\"!E%CK\u0016lu\u000eZ3m!J|g/\u001b3fe\")1%\u0004C\u0001I\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\tM5A)\u0019!C\u0001O\u00059!-Z3S_>$X#\u0001\u0015\u0011\u0005%bS\"\u0001\u0016\u000b\u0005-b\u0012\u0001C4f]\u0016$\u0018nY:\n\u00055R#\u0001D%Ta\u0016\u001c\u0017.Z:S_>$\b\u0002C\u0018\u000e\u0011\u0003\u0005\u000b\u0015\u0002\u0015\u0002\u0011\t,WMU8pi\u0002Bq!M\u0007A\u0002\u0013%!'\u0001\u0004n_\u0012,Gn]\u000b\u0002gA\u0019AgN\u001d\u000e\u0003UR\u0011AN\u0001\u0006g\u000e\fG.Y\u0005\u0003qU\u0012Q!\u0011:sCf\u0004\"AO#\u000e\u0003mR!\u0001P\u001f\u0002\u000b5|G-\u001a7\u000b\u0005yz\u0014!\u00022m_\u000e\\'B\u0001!B\u0003!\u0011XM\u001c3fe\u0016\u0014(B\u0001\"D\u0003\u0019\u0019G.[3oi*\u0011A\tC\u0001\n[&tWm\u0019:bMRL!AR\u001e\u0003+5{G-\u001a7SKN|WO]2f\u0019>\u001c\u0017\r^5p]\"9\u0001*\u0004a\u0001\n\u0013I\u0015AC7pI\u0016d7o\u0018\u0013fcR\u0011!*\u0014\t\u0003i-K!\u0001T\u001b\u0003\tUs\u0017\u000e\u001e\u0005\b\u001d\u001e\u000b\t\u00111\u00014\u0003\rAH%\r\u0005\u0007!6\u0001\u000b\u0015B\u001a\u0002\u000f5|G-\u001a7tA!\"qJ\u0015/^!\t\u0019&,D\u0001U\u0015\t)f+\u0001\u0006sK2\fWO\\2iKJT!a\u0016-\u0002\u0007\u0019lGN\u0003\u0002Z\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA.U\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,G%\u00010\n\u0005}\u0003\u0017AB\"M\u0013\u0016sEK\u0003\u0002b)\u0006!1+\u001b3f\u0011\u0015\u0019W\u0002\"\u0001e\u0003Q\u0011XmZ5ti\u0016\u0014Xj\u001c3fYNl\u0015M\\;bYR\t!\nC\u0003g\u001b\u0011\u0005s-\u0001\bsK\u001eL7\u000f^3s\u001b>$W\r\\:\u0015\u0007)Cw\u000eC\u0003jK\u0002\u0007!.\u0001\u0003ji\u0016l\u0007CA6n\u001b\u0005a'BA5D\u0013\tqGN\u0001\u0003Ji\u0016l\u0007\"\u00029f\u0001\u0004\t\u0018aB7b]\u0006<WM\u001d\t\u0003eVl\u0011a\u001d\u0006\u0003ir\tAaY8sK&\u0011ao\u001d\u0002\u000e\u00136{G-\u001a7NC:\fw-\u001a:)\t\u0015\u0014F,\u0018\u0005\u0006s6!\tE_\u0001\tO\u0016$Xj\u001c3fYR\u0011\u0011h\u001f\u0005\u0006yb\u0004\r!`\u0001\u0005W&tG\r\u0005\u0002\u001a}&\u0011qP\u0007\u0002\f\u000b:,XNQ3f)f\u0004X\r\u000b\u0003y%rk\u0006")
public final class BeeModelProvider
{
    @SideOnly(Side.CLIENT)
    public static ModelResourceLocation getModel(final EnumBeeType kind) {
        return BeeModelProvider$.MODULE$.getModel(kind);
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerModels(final Item item, final IModelManager manager) {
        BeeModelProvider$.MODULE$.registerModels(item, manager);
    }
    
    public static void registerModelsManual() {
        BeeModelProvider$.MODULE$.registerModelsManual();
    }
    
    public static ISpeciesRoot beeRoot() {
        return BeeModelProvider$.MODULE$.beeRoot();
    }
}
