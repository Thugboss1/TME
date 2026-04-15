// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile;

import net.bdew.lib.Event$;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.Event1;
import scala.reflect.ScalaSignature;
import net.minecraft.tileentity.TileEntity;

@ScalaSignature(bytes = "\u0006\u0001q4A!\u0001\u0002\u0001\u0017\taA+\u001b7f\u000bb$XM\u001c3fI*\u00111\u0001B\u0001\u0005i&dWM\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\n\u000e\u00039Q!a\u0004\t\u0002\u0015QLG.Z3oi&$\u0018P\u0003\u0002\u0012\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003'9\u0011!\u0002V5mK\u0016sG/\u001b;z\u0011\u0015)\u0002\u0001\"\u0001\u0017\u0003\u0019a\u0014N\\5u}Q\tq\u0003\u0005\u0002\u0019\u00015\t!\u0001C\u0004\u001b\u0001\t\u0007IQA\u000e\u0002\u0015\u0005\u001bEkX\"M\u0013\u0016sE+F\u0001\u001d\u001f\u0005iR$A\u0001\t\r}\u0001\u0001\u0015!\u0004\u001d\u0003-\t5\tV0D\u0019&+e\n\u0016\u0011\t\u000f\u0005\u0002!\u0019!C\u0003E\u00059\u0011i\u0011+`\u000fVKU#A\u0012\u0010\u0003\u0011j\u0012A\u0001\u0005\u0007M\u0001\u0001\u000bQB\u0012\u0002\u0011\u0005\u001bEkX$V\u0013\u0002Bq\u0001\u000b\u0001C\u0002\u0013\u0005\u0011&A\u0006qKJ\u001c\u0018n\u001d;TCZ,W#\u0001\u0016\u0011\u0007-bc&D\u0001\u0005\u0013\tiCA\u0001\u0004Fm\u0016tG/\r\t\u0003_Ij\u0011\u0001\r\u0006\u0003cA\t1A\u001c2u\u0013\t\u0019\u0004G\u0001\bO\u0005R#\u0016mZ\"p[B|WO\u001c3\t\rU\u0002\u0001\u0015!\u0003+\u00031\u0001XM]:jgR\u001c\u0016M^3!\u0011\u001d9\u0004A1A\u0005\u0002%\n1\u0002]3sg&\u001cH\u000fT8bI\"1\u0011\b\u0001Q\u0001\n)\nA\u0002]3sg&\u001cH\u000fT8bI\u0002Bqa\u000f\u0001C\u0002\u0013\u0005\u0011&\u0001\ttK:$7\t\\5f]R,\u0006\u000fZ1uK\"1Q\b\u0001Q\u0001\n)\n\u0011c]3oI\u000ec\u0017.\u001a8u+B$\u0017\r^3!\u0011\u001dy\u0004A1A\u0005\u0002%\n!\u0003[1oI2,7\t\\5f]R,\u0006\u000fZ1uK\"1\u0011\t\u0001Q\u0001\n)\n1\u0003[1oI2,7\t\\5f]R,\u0006\u000fZ1uK\u0002BQa\u0011\u0001\u0005F\u0011\u000b!b\u001e:ji\u0016$vN\u0014\"U)\tqS\tC\u0003G\u0005\u0002\u0007a&A\u0002uC\u001eDQ\u0001\u0013\u0001\u0005F%\u000b1B]3bI\u001a\u0013x.\u001c(C)R\u0011!\n\u0015\t\u0003\u0017:k\u0011\u0001\u0014\u0006\u0002\u001b\u0006)1oY1mC&\u0011q\n\u0014\u0002\u0005+:LG\u000fC\u0003G\u000f\u0002\u0007a\u0006C\u0003S\u0001\u0011\u00051+A\ntK:$W\u000b\u001d3bi\u0016$vn\u00117jK:$8\u000fF\u0001K\u0011\u0015)\u0006\u0001\"\u0012W\u0003=9W\r^+qI\u0006$X\rU1dW\u0016$H#A,\u0011\u0005a{V\"A-\u000b\u0005i[\u0016AB:feZ,'O\u0003\u0002];\u0006!\u0001\u000f\\1z\u0015\tq\u0006#A\u0004oKR<xN]6\n\u0005\u0001L&aF*QC\u000e\\W\r^+qI\u0006$X\rV5mK\u0016sG/\u001b;z\u0011\u0015\u0011\u0007\u0001\"\u0011d\u000319W\r^+qI\u0006$X\rV1h)\u0005q\u0003\"B3\u0001\t\u000b2\u0017\u0001D8o\t\u0006$\u0018\rU1dW\u0016$Hc\u0001&hY\")\u0011\u0002\u001aa\u0001QB\u0011\u0011N[\u0007\u0002;&\u00111.\u0018\u0002\u000f\u001d\u0016$xo\u001c:l\u001b\u0006t\u0017mZ3s\u0011\u0015iG\r1\u0001X\u0003\r\u00018\u000e\u001e\u0005\u0006_\u0002!\t\u0005]\u0001\u0010Q\u0006tG\r\\3Va\u0012\fG/\u001a+bOR\u0011!*\u001d\u0005\u0006\r:\u0004\rA\f\u0005\u0006g\u0002!\t\u0002^\u0001\u000eKb$H)\u0019;b!\u0006\u001c7.\u001a;\u0015\u0007)+(\u0010C\u0003we\u0002\u0007q/\u0001\u0002jIB\u00111\n_\u0005\u0003s2\u00131!\u00138u\u0011\u0015Y(\u000f1\u0001/\u0003\u0011!\u0017\r^1")
public class TileExtended extends TileEntity
{
    private final int ACT_CLIENT;
    private final int ACT_GUI;
    private final Event1<NBTTagCompound> persistSave;
    private final Event1<NBTTagCompound> persistLoad;
    private final Event1<NBTTagCompound> sendClientUpdate;
    private final Event1<NBTTagCompound> handleClientUpdate;
    
    public final int ACT_CLIENT() {
        return 1;
    }
    
    public final int ACT_GUI() {
        return 2;
    }
    
    public Event1<NBTTagCompound> persistSave() {
        return this.persistSave;
    }
    
    public Event1<NBTTagCompound> persistLoad() {
        return this.persistLoad;
    }
    
    public Event1<NBTTagCompound> sendClientUpdate() {
        return this.sendClientUpdate;
    }
    
    public Event1<NBTTagCompound> handleClientUpdate() {
        return this.handleClientUpdate;
    }
    
    public final NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        super.func_189515_b(tag);
        this.persistSave().trigger(tag);
        return tag;
    }
    
    public final void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.persistLoad().trigger(tag);
    }
    
    public void sendUpdateToClients() {
        final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
        this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
    }
    
    public final SPacketUpdateTileEntity func_189518_D_() {
        return this.sendClientUpdate().hasListeners() ? new SPacketUpdateTileEntity(this.field_174879_c, 1, this.func_189517_E_()) : null;
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        this.sendClientUpdate().trigger(tag);
        return tag;
    }
    
    public final void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        if (pkt.func_148853_f() == 1) {
            this.handleClientUpdate().trigger(pkt.func_148857_g());
        }
        else {
            this.extDataPacket(pkt.func_148853_f(), pkt.func_148857_g());
        }
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        this.handleClientUpdate().trigger(tag);
    }
    
    public void extDataPacket(final int id, final NBTTagCompound data) {
    }
    
    public TileExtended() {
        this.persistSave = Event$.MODULE$.apply();
        this.persistLoad = Event$.MODULE$.apply();
        this.sendClientUpdate = Event$.MODULE$.apply();
        this.handleClientUpdate = Event$.MODULE$.apply();
    }
}
