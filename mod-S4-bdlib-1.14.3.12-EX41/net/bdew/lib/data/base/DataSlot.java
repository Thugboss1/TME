// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.collection.Seq;
import scala.Function1;
import scala.Function0;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.TraitSetter;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00055aaB\u0001\u0003!\u0003\r\t!\u0004\u0002\t\t\u0006$\u0018m\u00157pi*\u00111\u0001B\u0001\u0005E\u0006\u001cXM\u0003\u0002\u0006\r\u0005!A-\u0019;b\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\t\u000bU\u0001A\u0011\u0001\f\u0002\r\u0011Jg.\u001b;%)\u00059\u0002CA\b\u0019\u0013\tI\u0002C\u0001\u0003V]&$\bbB\u000e\u0001\u0005\u00045\t\u0001H\u0001\u0007a\u0006\u0014XM\u001c;\u0016\u0003u\u0001\"AH\u0010\u000e\u0003\tI!\u0001\t\u0002\u0003#\u0011\u000bG/Y*m_R\u001cuN\u001c;bS:,'\u000fC\u0004#\u0001\t\u0007i\u0011A\u0012\u0002\t9\fW.Z\u000b\u0002IA\u0011Q\u0005\u000b\b\u0003\u001f\u0019J!a\n\t\u0002\rA\u0013X\rZ3g\u0013\tI#F\u0001\u0004TiJLgn\u001a\u0006\u0003OAAq\u0001\f\u0001A\u0002\u0013\u0005Q&\u0001\u0006va\u0012\fG/Z&j]\u0012,\u0012A\f\t\u0004_Q2T\"\u0001\u0019\u000b\u0005E\u0012\u0014!C5n[V$\u0018M\u00197f\u0015\t\u0019\u0004#\u0001\u0006d_2dWm\u0019;j_:L!!\u000e\u0019\u0003\u0007M+G\u000f\u0005\u00028u9\u0011a\u0004O\u0005\u0003s\t\t!\"\u00169eCR,7*\u001b8e\u0013\tYDHA\u0003WC2,X-\u0003\u0002>!\tYQI\\;nKJ\fG/[8o\u0011\u001dy\u0004\u00011A\u0005\u0002\u0001\u000ba\"\u001e9eCR,7*\u001b8e?\u0012*\u0017\u000f\u0006\u0002\u0018\u0003\"9!IPA\u0001\u0002\u0004q\u0013a\u0001=%c!1A\t\u0001Q!\n9\n1\"\u001e9eCR,7*\u001b8eA!)a\t\u0001D\u0001\u000f\u0006!1/\u0019<f)\r9\u0002J\u0015\u0005\u0006\u0013\u0016\u0003\rAS\u0001\u0002iB\u00111\nU\u0007\u0002\u0019*\u0011QJT\u0001\u0004]\n$(BA(\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002R\u0019\nqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007\"B*F\u0001\u00041\u0014\u0001B6j]\u0012DQ!\u0016\u0001\u0007\u0002Y\u000bA\u0001\\8bIR\u0019qc\u0016-\t\u000b%#\u0006\u0019\u0001&\t\u000bM#\u0006\u0019\u0001\u001c\t\u000bi\u0003A\u0011A.\u0002)\u0015DXmY,ji\"\u001c\u0005.\u00198hK:{G/\u001b4z+\tav\f\u0006\u0002^QB\u0011al\u0018\u0007\u0001\t\u0015\u0001\u0017L1\u0001b\u0005\u0005!\u0016C\u00012f!\ty1-\u0003\u0002e!\t9aj\u001c;iS:<\u0007CA\bg\u0013\t9\u0007CA\u0002B]fDa![-\u0005\u0002\u0004Q\u0017!\u00014\u0011\u0007=YW,\u0003\u0002m!\tAAHY=oC6,g\bC\u0003o\u0001\u0011\u0005q.A\u0010fq\u0016\u001cw+\u001b;i\u0007\"\fgnZ3O_RLg-_\"p]\u0012LG/[8oC2,\"\u0001\u001d:\u0015\u0007E\u001cX\u000f\u0005\u0002_e\u0012)\u0001-\u001cb\u0001C\"1\u0011.\u001cCA\u0002Q\u00042aD6r\u0011\u00151X\u000e1\u0001x\u0003%\u0019wN\u001c3ji&|g\u000e\u0005\u0003\u0010qFT\u0018BA=\u0011\u0005%1UO\\2uS>t\u0017\u0007\u0005\u0002\u0010w&\u0011A\u0010\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015q\b\u0001\"\u0001\u0000\u0003%\u0019X\r^+qI\u0006$X\r\u0006\u0003\u0002\u0002\u0005\rQ\"\u0001\u0001\t\u000f\u0005\u0015Q\u00101\u0001\u0002\b\u0005!a/\u00197t!\u0011y\u0011\u0011\u0002\u001c\n\u0007\u0005-\u0001C\u0001\u0006=e\u0016\u0004X-\u0019;fIz\u0002")
public interface DataSlot
{
    DataSlotContainer parent();
    
    String name();
    
    Set<Enumeration.Value> updateKind();
    
    @TraitSetter
    void updateKind_$eq(final Set<Enumeration.Value> p0);
    
    void save(final NBTTagCompound p0, final Enumeration.Value p1);
    
    void load(final NBTTagCompound p0, final Enumeration.Value p1);
    
     <T> T execWithChangeNotify(final Function0<T> p0);
    
     <T> T execWithChangeNotifyConditional(final Function0<T> p0, final Function1<T, Object> p1);
    
    DataSlot setUpdate(final Seq<Enumeration.Value> p0);
}
