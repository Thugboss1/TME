// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.collection.mutable.Map$;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import scala.Predef;
import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.sys.package$;
import scala.runtime.BoxesRunTime;
import scala.collection.mutable.Map;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.network.IGuiHandler;

@ScalaSignature(bytes = "\u0006\u0001%4A!\u0001\u0002\u0001\u0017\tQq)^5IC:$G.\u001a:\u000b\u0005\r!\u0011aA4vS*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u00192\u0001\u0001\u0007\u0015!\ti!#D\u0001\u000f\u0015\ty\u0001#\u0001\u0003mC:<'\"A\t\u0002\t)\fg/Y\u0005\u0003'9\u0011aa\u00142kK\u000e$\bCA\u000b\u001f\u001b\u00051\"BA\f\u0019\u0003\u001dqW\r^<pe.T!!\u0007\u000e\u0002\r\r|W.\\8o\u0015\tYB$A\u0002g[2T!!\b\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011qD\u0006\u0002\f\u0013\u001e+\u0018\u000eS1oI2,'\u000fC\u0003\"\u0001\u0011\u0005!%\u0001\u0004=S:LGO\u0010\u000b\u0002GA\u0011A\u0005A\u0007\u0002\u0005!9a\u0005\u0001b\u0001\n\u00039\u0013\u0001B$V\u0013N,\u0012\u0001\u000b\t\u0005SA\u0012d'D\u0001+\u0015\tYC&A\u0004nkR\f'\r\\3\u000b\u00055r\u0013AC2pY2,7\r^5p]*\tq&A\u0003tG\u0006d\u0017-\u0003\u00022U\t\u0019Q*\u00199\u0011\u0005M\"T\"\u0001\u0018\n\u0005Ur#aA%oiB\u0011AeN\u0005\u0003q\t\u00111bR;j!J|g/\u001b3fe\"1!\b\u0001Q\u0001\n!\nQaR+Jg\u0002BQ\u0001\u0010\u0001\u0005\u0002u\n\u0001B]3hSN$XM\u001d\u000b\u0003QyBQaP\u001eA\u0002Y\n\u0011\u0001\u001d\u0005\u0006\u0003\u0002!\tAQ\u0001\u0014O\u0016$8+\u001a:wKJ<U/[#mK6,g\u000e\u001e\u000b\b\u0007\u001aC5K\u0017/_!\t\u0019D)\u0003\u0002F]\t1\u0011I\\=SK\u001aDQa\u0012!A\u0002I\n!!\u0013#\t\u000b%\u0003\u0005\u0019\u0001&\u0002\rAd\u0017-_3s!\tY\u0015+D\u0001M\u0015\tIUJ\u0003\u0002O\u001f\u00061QM\u001c;jifT!\u0001\u0015\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001*M\u00051)e\u000e^5usBc\u0017-_3s\u0011\u0015!\u0006\t1\u0001V\u0003\u00159xN\u001d7e!\t1\u0006,D\u0001X\u0015\t!v*\u0003\u0002Z/\n)qk\u001c:mI\")1\f\u0011a\u0001e\u0005\t\u0001\u0010C\u0003^\u0001\u0002\u0007!'A\u0001z\u0011\u0015y\u0006\t1\u00013\u0003\u0005Q\b\"B1\u0001\t\u0003\u0011\u0017aE4fi\u000ec\u0017.\u001a8u\u000fVLW\t\\3nK:$HcB\"dI\u00164w\r\u001b\u0005\u0006\u000f\u0002\u0004\rA\r\u0005\u0006\u0013\u0002\u0004\rA\u0013\u0005\u0006)\u0002\u0004\r!\u0016\u0005\u00067\u0002\u0004\rA\r\u0005\u0006;\u0002\u0004\rA\r\u0005\u0006?\u0002\u0004\rA\r")
public class GuiHandler implements IGuiHandler
{
    private final Map<Object, GuiProvider> GUIs;
    
    public Map<Object, GuiProvider> GUIs() {
        return this.GUIs;
    }
    
    public Map<Object, GuiProvider> register(final GuiProvider p) {
        if (this.GUIs().isDefinedAt((Object)BoxesRunTime.boxToInteger(p.guiId()))) {
            throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("GUI ID Collision - %d was registered for %s and attempted to register by %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(p.guiId()), this.GUIs().apply((Object)BoxesRunTime.boxToInteger(p.guiId())), p })));
        }
        return (Map<Object, GuiProvider>)this.GUIs().$plus$eq(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToInteger(p.guiId())), (Object)p));
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return ((GuiProvider)this.GUIs().apply((Object)BoxesRunTime.boxToInteger(ID))).getContainer(world.func_175625_s(new BlockPos(x, y, z)), player);
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return ((GuiProvider)this.GUIs().apply((Object)BoxesRunTime.boxToInteger(ID))).getGui(world.func_175625_s(new BlockPos(x, y, z)), player);
    }
    
    public GuiHandler() {
        this.GUIs = (Map<Object, GuiProvider>)Map$.MODULE$.empty();
    }
}
