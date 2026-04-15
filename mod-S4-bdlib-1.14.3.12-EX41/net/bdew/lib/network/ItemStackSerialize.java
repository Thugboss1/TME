// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import java.io.ObjectInputStream;
import net.minecraft.item.Item;
import java.io.ObjectOutputStream;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;
import scala.Serializable;

@ScalaSignature(bytes = "\u0006\u0001y3A!\u0001\u0002\u0001\u0017\t\u0011\u0012\n^3n'R\f7m[*fe&\fG.\u001b>f\u0015\t\u0019A!A\u0004oKR<xN]6\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001AB\u0005\t\u0003\u001bAi\u0011A\u0004\u0006\u0002\u001f\u0005)1oY1mC&\u0011\u0011C\u0004\u0002\u0007\u0003:L(+\u001a4\u0011\u00055\u0019\u0012B\u0001\u000b\u000f\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!1\u0002A!a\u0001\n\u00039\u0012!B:uC\u000e\\W#\u0001\r\u0011\u0005eqR\"\u0001\u000e\u000b\u0005ma\u0012\u0001B5uK6T!!\b\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0010\u001b\u0005%IE/Z7Ti\u0006\u001c7\u000e\u0003\u0005\"\u0001\t\u0005\r\u0011\"\u0001#\u0003%\u0019H/Y2l?\u0012*\u0017\u000f\u0006\u0002$MA\u0011Q\u0002J\u0005\u0003K9\u0011A!\u00168ji\"9q\u0005IA\u0001\u0002\u0004A\u0012a\u0001=%c!A\u0011\u0006\u0001B\u0001B\u0003&\u0001$\u0001\u0004ti\u0006\u001c7\u000e\t\u0005\u0006W\u0001!\t\u0001L\u0001\u0007y%t\u0017\u000e\u001e \u0015\u00055z\u0003C\u0001\u0018\u0001\u001b\u0005\u0011\u0001\"\u0002\f+\u0001\u0004A\u0002\"B\u0019\u0001\t\u0013\u0011\u0014aC<sSR,wJ\u00196fGR$\"aI\u001a\t\u000bQ\u0002\u0004\u0019A\u001b\u0002\u0007=,H\u000f\u0005\u00027w5\tqG\u0003\u00029s\u0005\u0011\u0011n\u001c\u0006\u0002u\u0005!!.\u0019<b\u0013\tatG\u0001\nPE*,7\r^(viB,Ho\u0015;sK\u0006l\u0007\"\u0002 \u0001\t\u0013y\u0014A\u0003:fC\u0012|%M[3diR\u00111\u0005\u0011\u0005\u0006\u0003v\u0002\rAQ\u0001\u0003S:\u0004\"AN\"\n\u0005\u0011;$!E(cU\u0016\u001cG/\u00138qkR\u001cFO]3b[\u001e)aI\u0001E\u0001\u000f\u0006\u0011\u0012\n^3n'R\f7m[*fe&\fG.\u001b>f!\tq\u0003JB\u0003\u0002\u0005!\u0005\u0011jE\u0002I\u0019IAQa\u000b%\u0005\u0002-#\u0012a\u0012\u0005\u0006\u001b\"#\u0019AT\u0001\fg\u0016\u0014(gY8oi\u0016tG\u000f\u0006\u0002\u0019\u001f\")\u0001\u000b\u0014a\u0001[\u0005\ta\u000fC\u0003S\u0011\u0012\r1+A\u0006d_:$XM\u001c;3g\u0016\u0014HCA\u0017U\u0011\u0015\u0001\u0016\u000b1\u0001\u0019\u0011\u001d1\u0006*!A\u0005\n]\u000b1B]3bIJ+7o\u001c7wKR\t\u0001\f\u0005\u0002Z96\t!L\u0003\u0002\\s\u0005!A.\u00198h\u0013\ti&L\u0001\u0004PE*,7\r\u001e")
public class ItemStackSerialize implements Serializable
{
    private ItemStack stack;
    
    public static ItemStackSerialize content2ser(final ItemStack v) {
        return ItemStackSerialize$.MODULE$.content2ser(v);
    }
    
    public static ItemStack ser2content(final ItemStackSerialize v) {
        return ItemStackSerialize$.MODULE$.ser2content(v);
    }
    
    public ItemStack stack() {
        return this.stack;
    }
    
    public void stack_$eq(final ItemStack x$1) {
        this.stack = x$1;
    }
    
    private void writeObject(final ObjectOutputStream out) {
        out.writeShort(Item.func_150891_b(this.stack().func_77973_b()));
        out.writeByte(this.stack().func_190916_E());
        out.writeShort(this.stack().func_77952_i());
        if (this.stack().func_77942_o()) {
            out.writeObject(NBTHelper$.MODULE$.toBytes(this.stack().func_77978_p()));
        }
        else {
            out.writeObject(null);
        }
    }
    
    private void readObject(final ObjectInputStream in) {
        final short id = in.readShort();
        final byte sz = in.readByte();
        final short dmg = in.readShort();
        this.stack_$eq(new ItemStack(Item.func_150899_d((int)id), (int)sz, (int)dmg));
        final byte[] obj = (byte[])in.readObject();
        if (obj != null) {
            this.stack().func_77982_d(NBTHelper$.MODULE$.fromBytes(obj, NBTHelper$.MODULE$.fromBytes$default$2()));
        }
    }
    
    public ItemStackSerialize(final ItemStack stack) {
        this.stack = stack;
    }
}
