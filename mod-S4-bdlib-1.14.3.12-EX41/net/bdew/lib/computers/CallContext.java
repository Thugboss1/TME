// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Tuple20;
import scala.Tuple19;
import scala.Tuple18;
import scala.Tuple17;
import scala.Tuple16;
import scala.Tuple15;
import scala.Tuple14;
import scala.Tuple13;
import scala.Tuple12;
import scala.Tuple11;
import scala.Tuple10;
import scala.Tuple9;
import scala.Tuple8;
import scala.Tuple7;
import scala.Tuple6;
import scala.Tuple5;
import scala.Tuple4;
import scala.Tuple3;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.Array$;
import scala.reflect.ClassTag$;
import scala.Function1;
import scala.collection.immutable.IndexedSeq$;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.TraversableOnce;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.minecraft.tileentity.TileEntity;

@ScalaSignature(bytes = "\u0006\u0001%%c\u0001B\u0001\u0003\u0001.\u00111bQ1mY\u000e{g\u000e^3yi*\u00111\u0001B\u0001\nG>l\u0007/\u001e;feNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001QC\u0001\u0007\u001f'\u0011\u0001Qb\u0005\f\u0011\u00059\tR\"A\b\u000b\u0003A\tQa]2bY\u0006L!AE\b\u0003\r\u0005s\u0017PU3g!\tqA#\u0003\u0002\u0016\u001f\t9\u0001K]8ek\u000e$\bC\u0001\b\u0018\u0013\tArB\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\u0011!\u0018\u000e\\3\u0016\u0003q\u0001\"!\b\u0010\r\u0001\u0011)q\u0004\u0001b\u0001A\t\tA+\u0005\u0002\"IA\u0011aBI\u0005\u0003G=\u0011qAT8uQ&tw\r\u0005\u0002&U5\taE\u0003\u0002(Q\u0005QA/\u001b7fK:$\u0018\u000e^=\u000b\u0005%B\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tYcE\u0001\u0006US2,WI\u001c;jifD\u0001\"\f\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\u0006i&dW\r\t\u0005\t_\u0001\u0011)\u001a!C\u0001a\u0005I!/Y<QCJ\fWn]\u000b\u0002cA\u0019aBM\u0007\n\u0005Mz!!B!se\u0006L\b\u0002C\u001b\u0001\u0005#\u0005\u000b\u0011B\u0019\u0002\u0015I\fw\u000fU1sC6\u001c\b\u0005C\u00038\u0001\u0011\u0005\u0001(\u0001\u0004=S:LGO\u0010\u000b\u0004smb\u0004c\u0001\u001e\u000195\t!\u0001C\u0003\u001bm\u0001\u0007A\u0004C\u00030m\u0001\u0007\u0011\u0007C\u0003?\u0001\u0011%q(A\u0006paRLwN\\1mSj,Gc\u0001!E\rB\u0019aBM!\u0011\u00079\u0011U\"\u0003\u0002D\u001f\t1q\n\u001d;j_:DQ!R\u001fA\u0002E\n\u0011!\u0019\u0005\u0006\u000fv\u0002\r\u0001S\u0001\u0002]B\u0011a\"S\u0005\u0003\u0015>\u00111!\u00138u\u0011\u0015a\u0005\u0001\"\u0001N\u0003\u0019\u0001\u0018M]1ngV\u0011a\n\u0015\u000b\u0003\u001fZ\u0003\"!\b)\u0005\u000bE[%\u0019\u0001*\u0003\u0005A\u000b\u0014CA\u0011T!\tqA+\u0003\u0002V\u001f\t\u0019\u0011I\\=\t\u000b][\u0005\u0019\u0001-\u0002\u0005A\f\u0004c\u0001\u001eZ\u001f&\u0011!L\u0001\u0002\n\u0007\u0006dG\u000eU1sC6DQ\u0001\u0014\u0001\u0005\u0002q+2!\u00182e)\rqf\r\u001b\t\u0005\u001d}\u000b7-\u0003\u0002a\u001f\t1A+\u001e9mKJ\u0002\"!\b2\u0005\u000bE[&\u0019\u0001*\u0011\u0005u!G!B3\\\u0005\u0004\u0011&A\u0001)3\u0011\u001596\f1\u0001h!\rQ\u0014,\u0019\u0005\u0006Sn\u0003\rA[\u0001\u0003aJ\u00022AO-d\u0011\u0015a\u0005\u0001\"\u0001m+\u0011i'\u000f\u001e<\u0015\t9D(\u0010 \t\u0006\u001d=\f8/^\u0005\u0003a>\u0011a\u0001V;qY\u0016\u001c\u0004CA\u000fs\t\u0015\t6N1\u0001S!\tiB\u000fB\u0003fW\n\u0007!\u000b\u0005\u0002\u001em\u0012)qo\u001bb\u0001%\n\u0011\u0001k\r\u0005\u0006/.\u0004\r!\u001f\t\u0004ue\u000b\b\"B5l\u0001\u0004Y\bc\u0001\u001eZg\")Qp\u001ba\u0001}\u0006\u0011\u0001o\r\t\u0004ue+\bB\u0002'\u0001\t\u0003\t\t!\u0006\u0006\u0002\u0004\u00055\u0011\u0011CA\u000b\u00033!\"\"!\u0002\u0002\u001e\u0005\u0005\u0012QEA\u0015!-q\u0011qAA\u0006\u0003\u001f\t\u0019\"a\u0006\n\u0007\u0005%qB\u0001\u0004UkBdW\r\u000e\t\u0004;\u00055A!B)\u0000\u0005\u0004\u0011\u0006cA\u000f\u0002\u0012\u0011)Qm b\u0001%B\u0019Q$!\u0006\u0005\u000b]|(\u0019\u0001*\u0011\u0007u\tI\u0002\u0002\u0004\u0002\u001c}\u0014\rA\u0015\u0002\u0003!RBaaV@A\u0002\u0005}\u0001\u0003\u0002\u001eZ\u0003\u0017Aa![@A\u0002\u0005\r\u0002\u0003\u0002\u001eZ\u0003\u001fAa!`@A\u0002\u0005\u001d\u0002\u0003\u0002\u001eZ\u0003'Aq!a\u000b\u0000\u0001\u0004\ti#\u0001\u0002qiA!!(WA\f\u0011\u0019a\u0005\u0001\"\u0001\u00022Ua\u00111GA\u001f\u0003\u0003\n)%!\u0013\u0002NQa\u0011QGA)\u0003+\nI&!\u0018\u0002bAia\"a\u000e\u0002<\u0005}\u00121IA$\u0003\u0017J1!!\u000f\u0010\u0005\u0019!V\u000f\u001d7fkA\u0019Q$!\u0010\u0005\rE\u000byC1\u0001S!\ri\u0012\u0011\t\u0003\u0007K\u0006=\"\u0019\u0001*\u0011\u0007u\t)\u0005\u0002\u0004x\u0003_\u0011\rA\u0015\t\u0004;\u0005%CaBA\u000e\u0003_\u0011\rA\u0015\t\u0004;\u00055CaBA(\u0003_\u0011\rA\u0015\u0002\u0003!VBqaVA\u0018\u0001\u0004\t\u0019\u0006\u0005\u0003;3\u0006m\u0002bB5\u00020\u0001\u0007\u0011q\u000b\t\u0005ue\u000by\u0004C\u0004~\u0003_\u0001\r!a\u0017\u0011\tiJ\u00161\t\u0005\t\u0003W\ty\u00031\u0001\u0002`A!!(WA$\u0011!\t\u0019'a\fA\u0002\u0005\u0015\u0014A\u000196!\u0011Q\u0014,a\u0013\t\r1\u0003A\u0011AA5+9\tY'!\u001e\u0002z\u0005u\u0014\u0011QAC\u0003\u0013#b\"!\u001c\u0002\u000e\u0006E\u0015QSAM\u0003;\u000b\t\u000bE\b\u000f\u0003_\n\u0019(a\u001e\u0002|\u0005}\u00141QAD\u0013\r\t\th\u0004\u0002\u0007)V\u0004H.\u001a\u001c\u0011\u0007u\t)\b\u0002\u0004R\u0003O\u0012\rA\u0015\t\u0004;\u0005eDAB3\u0002h\t\u0007!\u000bE\u0002\u001e\u0003{\"aa^A4\u0005\u0004\u0011\u0006cA\u000f\u0002\u0002\u00129\u00111DA4\u0005\u0004\u0011\u0006cA\u000f\u0002\u0006\u00129\u0011qJA4\u0005\u0004\u0011\u0006cA\u000f\u0002\n\u00129\u00111RA4\u0005\u0004\u0011&A\u0001)7\u0011\u001d9\u0016q\ra\u0001\u0003\u001f\u0003BAO-\u0002t!9\u0011.a\u001aA\u0002\u0005M\u0005\u0003\u0002\u001eZ\u0003oBq!`A4\u0001\u0004\t9\n\u0005\u0003;3\u0006m\u0004\u0002CA\u0016\u0003O\u0002\r!a'\u0011\tiJ\u0016q\u0010\u0005\t\u0003G\n9\u00071\u0001\u0002 B!!(WAB\u0011!\t\u0019+a\u001aA\u0002\u0005\u0015\u0016A\u000197!\u0011Q\u0014,a\"\t\r1\u0003A\u0011AAU+A\tY+!.\u0002:\u0006u\u0016\u0011YAc\u0003\u0013\fi\r\u0006\t\u0002.\u0006E\u0017Q[Am\u0003;\f\t/!:\u0002jB\tb\"a,\u00024\u0006]\u00161XA`\u0003\u0007\f9-a3\n\u0007\u0005EvB\u0001\u0004UkBdWm\u000e\t\u0004;\u0005UFAB)\u0002(\n\u0007!\u000bE\u0002\u001e\u0003s#a!ZAT\u0005\u0004\u0011\u0006cA\u000f\u0002>\u00121q/a*C\u0002I\u00032!HAa\t\u001d\tY\"a*C\u0002I\u00032!HAc\t\u001d\ty%a*C\u0002I\u00032!HAe\t\u001d\tY)a*C\u0002I\u00032!HAg\t\u001d\ty-a*C\u0002I\u0013!\u0001U\u001c\t\u000f]\u000b9\u000b1\u0001\u0002TB!!(WAZ\u0011\u001dI\u0017q\u0015a\u0001\u0003/\u0004BAO-\u00028\"9Q0a*A\u0002\u0005m\u0007\u0003\u0002\u001eZ\u0003wC\u0001\"a\u000b\u0002(\u0002\u0007\u0011q\u001c\t\u0005ue\u000by\f\u0003\u0005\u0002d\u0005\u001d\u0006\u0019AAr!\u0011Q\u0014,a1\t\u0011\u0005\r\u0016q\u0015a\u0001\u0003O\u0004BAO-\u0002H\"A\u00111^AT\u0001\u0004\ti/\u0001\u0002qoA!!(WAf\u0011\u0019a\u0005\u0001\"\u0001\u0002rV\u0011\u00121_A\u007f\u0005\u0003\u0011)A!\u0003\u0003\u000e\tE!Q\u0003B\r)I\t)P!\b\u0003\"\t\u0015\"\u0011\u0006B\u0017\u0005c\u0011)D!\u000f\u0011'9\t90a?\u0002\u0000\n\r!q\u0001B\u0006\u0005\u001f\u0011\u0019Ba\u0006\n\u0007\u0005exB\u0001\u0004UkBdW\r\u000f\t\u0004;\u0005uHAB)\u0002p\n\u0007!\u000bE\u0002\u001e\u0005\u0003!a!ZAx\u0005\u0004\u0011\u0006cA\u000f\u0003\u0006\u00111q/a<C\u0002I\u00032!\bB\u0005\t\u001d\tY\"a<C\u0002I\u00032!\bB\u0007\t\u001d\ty%a<C\u0002I\u00032!\bB\t\t\u001d\tY)a<C\u0002I\u00032!\bB\u000b\t\u001d\ty-a<C\u0002I\u00032!\bB\r\t\u001d\u0011Y\"a<C\u0002I\u0013!\u0001\u0015\u001d\t\u000f]\u000by\u000f1\u0001\u0003 A!!(WA~\u0011\u001dI\u0017q\u001ea\u0001\u0005G\u0001BAO-\u0002\u0000\"9Q0a<A\u0002\t\u001d\u0002\u0003\u0002\u001eZ\u0005\u0007A\u0001\"a\u000b\u0002p\u0002\u0007!1\u0006\t\u0005ue\u00139\u0001\u0003\u0005\u0002d\u0005=\b\u0019\u0001B\u0018!\u0011Q\u0014La\u0003\t\u0011\u0005\r\u0016q\u001ea\u0001\u0005g\u0001BAO-\u0003\u0010!A\u00111^Ax\u0001\u0004\u00119\u0004\u0005\u0003;3\nM\u0001\u0002\u0003B\u001e\u0003_\u0004\rA!\u0010\u0002\u0005AD\u0004\u0003\u0002\u001eZ\u0005/Aa\u0001\u0014\u0001\u0005\u0002\t\u0005S\u0003\u0006B\"\u0005\u001b\u0012\tF!\u0016\u0003Z\tu#\u0011\rB3\u0005S\u0012i\u0007\u0006\u000b\u0003F\tE$Q\u000fB=\u0005{\u0012\tI!\"\u0003\n\n5%\u0011\u0013\t\u0016\u001d\t\u001d#1\nB(\u0005'\u00129Fa\u0017\u0003`\t\r$q\rB6\u0013\r\u0011Ie\u0004\u0002\u0007)V\u0004H.Z\u001d\u0011\u0007u\u0011i\u0005\u0002\u0004R\u0005\u007f\u0011\rA\u0015\t\u0004;\tECAB3\u0003@\t\u0007!\u000bE\u0002\u001e\u0005+\"aa\u001eB \u0005\u0004\u0011\u0006cA\u000f\u0003Z\u00119\u00111\u0004B \u0005\u0004\u0011\u0006cA\u000f\u0003^\u00119\u0011q\nB \u0005\u0004\u0011\u0006cA\u000f\u0003b\u00119\u00111\u0012B \u0005\u0004\u0011\u0006cA\u000f\u0003f\u00119\u0011q\u001aB \u0005\u0004\u0011\u0006cA\u000f\u0003j\u00119!1\u0004B \u0005\u0004\u0011\u0006cA\u000f\u0003n\u00119!q\u000eB \u0005\u0004\u0011&A\u0001):\u0011\u001d9&q\ba\u0001\u0005g\u0002BAO-\u0003L!9\u0011Na\u0010A\u0002\t]\u0004\u0003\u0002\u001eZ\u0005\u001fBq! B \u0001\u0004\u0011Y\b\u0005\u0003;3\nM\u0003\u0002CA\u0016\u0005\u007f\u0001\rAa \u0011\tiJ&q\u000b\u0005\t\u0003G\u0012y\u00041\u0001\u0003\u0004B!!(\u0017B.\u0011!\t\u0019Ka\u0010A\u0002\t\u001d\u0005\u0003\u0002\u001eZ\u0005?B\u0001\"a;\u0003@\u0001\u0007!1\u0012\t\u0005ue\u0013\u0019\u0007\u0003\u0005\u0003<\t}\u0002\u0019\u0001BH!\u0011Q\u0014La\u001a\t\u0011\tM%q\ba\u0001\u0005+\u000b!\u0001]\u001d\u0011\tiJ&1\u000e\u0005\u0007\u0019\u0002!\tA!'\u0016-\tm%Q\u0015BU\u0005[\u0013\tL!.\u0003:\nu&\u0011\u0019Bc\u0005\u0013$bC!(\u0003N\nE'Q\u001bBm\u0005;\u0014\tO!:\u0003j\n5(\u0011\u001f\t\u0018\u001d\t}%1\u0015BT\u0005W\u0013yKa-\u00038\nm&q\u0018Bb\u0005\u000fL1A!)\u0010\u0005\u001d!V\u000f\u001d7fcA\u00022!\bBS\t\u0019\t&q\u0013b\u0001%B\u0019QD!+\u0005\r\u0015\u00149J1\u0001S!\ri\"Q\u0016\u0003\u0007o\n]%\u0019\u0001*\u0011\u0007u\u0011\t\fB\u0004\u0002\u001c\t]%\u0019\u0001*\u0011\u0007u\u0011)\fB\u0004\u0002P\t]%\u0019\u0001*\u0011\u0007u\u0011I\fB\u0004\u0002\f\n]%\u0019\u0001*\u0011\u0007u\u0011i\fB\u0004\u0002P\n]%\u0019\u0001*\u0011\u0007u\u0011\t\rB\u0004\u0003\u001c\t]%\u0019\u0001*\u0011\u0007u\u0011)\rB\u0004\u0003p\t]%\u0019\u0001*\u0011\u0007u\u0011I\rB\u0004\u0003L\n]%\u0019\u0001*\u0003\u0007A\u000b\u0004\u0007C\u0004X\u0005/\u0003\rAa4\u0011\tiJ&1\u0015\u0005\bS\n]\u0005\u0019\u0001Bj!\u0011Q\u0014La*\t\u000fu\u00149\n1\u0001\u0003XB!!(\u0017BV\u0011!\tYCa&A\u0002\tm\u0007\u0003\u0002\u001eZ\u0005_C\u0001\"a\u0019\u0003\u0018\u0002\u0007!q\u001c\t\u0005ue\u0013\u0019\f\u0003\u0005\u0002$\n]\u0005\u0019\u0001Br!\u0011Q\u0014La.\t\u0011\u0005-(q\u0013a\u0001\u0005O\u0004BAO-\u0003<\"A!1\bBL\u0001\u0004\u0011Y\u000f\u0005\u0003;3\n}\u0006\u0002\u0003BJ\u0005/\u0003\rAa<\u0011\tiJ&1\u0019\u0005\t\u0005g\u00149\n1\u0001\u0003v\u0006\u0019\u0001/\r\u0019\u0011\tiJ&q\u0019\u0005\u0007\u0019\u0002!\tA!?\u00161\tm8QAB\u0005\u0007\u001b\u0019\tb!\u0006\u0004\u001a\ru1\u0011EB\u0013\u0007S\u0019i\u0003\u0006\r\u0003~\u000eE2QGB\u001d\u0007{\u0019\te!\u0012\u0004J\r53\u0011KB+\u00073\u0002\u0012D\u0004B\u0000\u0007\u0007\u00199aa\u0003\u0004\u0010\rM1qCB\u000e\u0007?\u0019\u0019ca\n\u0004,%\u00191\u0011A\b\u0003\u000fQ+\b\u000f\\32cA\u0019Qd!\u0002\u0005\rE\u00139P1\u0001S!\ri2\u0011\u0002\u0003\u0007K\n](\u0019\u0001*\u0011\u0007u\u0019i\u0001\u0002\u0004x\u0005o\u0014\rA\u0015\t\u0004;\rEAaBA\u000e\u0005o\u0014\rA\u0015\t\u0004;\rUAaBA(\u0005o\u0014\rA\u0015\t\u0004;\reAaBAF\u0005o\u0014\rA\u0015\t\u0004;\ruAaBAh\u0005o\u0014\rA\u0015\t\u0004;\r\u0005Ba\u0002B\u000e\u0005o\u0014\rA\u0015\t\u0004;\r\u0015Ba\u0002B8\u0005o\u0014\rA\u0015\t\u0004;\r%Ba\u0002Bf\u0005o\u0014\rA\u0015\t\u0004;\r5BaBB\u0018\u0005o\u0014\rA\u0015\u0002\u0004!F\n\u0004bB,\u0003x\u0002\u000711\u0007\t\u0005ue\u001b\u0019\u0001C\u0004j\u0005o\u0004\raa\u000e\u0011\tiJ6q\u0001\u0005\b{\n]\b\u0019AB\u001e!\u0011Q\u0014la\u0003\t\u0011\u0005-\"q\u001fa\u0001\u0007\u007f\u0001BAO-\u0004\u0010!A\u00111\rB|\u0001\u0004\u0019\u0019\u0005\u0005\u0003;3\u000eM\u0001\u0002CAR\u0005o\u0004\raa\u0012\u0011\tiJ6q\u0003\u0005\t\u0003W\u00149\u00101\u0001\u0004LA!!(WB\u000e\u0011!\u0011YDa>A\u0002\r=\u0003\u0003\u0002\u001eZ\u0007?A\u0001Ba%\u0003x\u0002\u000711\u000b\t\u0005ue\u001b\u0019\u0003\u0003\u0005\u0003t\n]\b\u0019AB,!\u0011Q\u0014la\n\t\u0011\rm#q\u001fa\u0001\u0007;\n1\u0001]\u00192!\u0011Q\u0014la\u000b\t\r1\u0003A\u0011AB1+i\u0019\u0019g!\u001c\u0004r\rU4\u0011PB?\u0007\u0003\u001b)i!#\u0004\u000e\u000eE5QSBM)i\u0019)g!(\u0004\"\u000e\u00156\u0011VBW\u0007c\u001b)l!/\u0004>\u000e\u00057QYBe!mq1qMB6\u0007_\u001a\u0019ha\u001e\u0004|\r}41QBD\u0007\u0017\u001byia%\u0004\u0018&\u00191\u0011N\b\u0003\u000fQ+\b\u000f\\32eA\u0019Qd!\u001c\u0005\rE\u001byF1\u0001S!\ri2\u0011\u000f\u0003\u0007K\u000e}#\u0019\u0001*\u0011\u0007u\u0019)\b\u0002\u0004x\u0007?\u0012\rA\u0015\t\u0004;\reDaBA\u000e\u0007?\u0012\rA\u0015\t\u0004;\ruDaBA(\u0007?\u0012\rA\u0015\t\u0004;\r\u0005EaBAF\u0007?\u0012\rA\u0015\t\u0004;\r\u0015EaBAh\u0007?\u0012\rA\u0015\t\u0004;\r%Ea\u0002B\u000e\u0007?\u0012\rA\u0015\t\u0004;\r5Ea\u0002B8\u0007?\u0012\rA\u0015\t\u0004;\rEEa\u0002Bf\u0007?\u0012\rA\u0015\t\u0004;\rUEaBB\u0018\u0007?\u0012\rA\u0015\t\u0004;\reEaBBN\u0007?\u0012\rA\u0015\u0002\u0004!F\u0012\u0004bB,\u0004`\u0001\u00071q\u0014\t\u0005ue\u001bY\u0007C\u0004j\u0007?\u0002\raa)\u0011\tiJ6q\u000e\u0005\b{\u000e}\u0003\u0019ABT!\u0011Q\u0014la\u001d\t\u0011\u0005-2q\fa\u0001\u0007W\u0003BAO-\u0004x!A\u00111MB0\u0001\u0004\u0019y\u000b\u0005\u0003;3\u000em\u0004\u0002CAR\u0007?\u0002\raa-\u0011\tiJ6q\u0010\u0005\t\u0003W\u001cy\u00061\u0001\u00048B!!(WBB\u0011!\u0011Yda\u0018A\u0002\rm\u0006\u0003\u0002\u001eZ\u0007\u000fC\u0001Ba%\u0004`\u0001\u00071q\u0018\t\u0005ue\u001bY\t\u0003\u0005\u0003t\u000e}\u0003\u0019ABb!\u0011Q\u0014la$\t\u0011\rm3q\fa\u0001\u0007\u000f\u0004BAO-\u0004\u0014\"A11ZB0\u0001\u0004\u0019i-A\u0002qcI\u0002BAO-\u0004\u0018\"1A\n\u0001C\u0001\u0007#,Bda5\u0004^\u000e\u00058Q]Bu\u0007[\u001c\tp!>\u0004z\u000euH\u0011\u0001C\u0003\t\u0013!i\u0001\u0006\u000f\u0004V\u0012EAQ\u0003C\r\t;!\t\u0003\"\n\u0005*\u00115B\u0011\u0007C\u001b\ts!i\u0004\"\u0011\u0011;9\u00199na7\u0004`\u000e\r8q]Bv\u0007_\u001c\u0019pa>\u0004|\u000e}H1\u0001C\u0004\t\u0017I1a!7\u0010\u0005\u001d!V\u000f\u001d7fcM\u00022!HBo\t\u0019\t6q\u001ab\u0001%B\u0019Qd!9\u0005\r\u0015\u001cyM1\u0001S!\ri2Q\u001d\u0003\u0007o\u000e='\u0019\u0001*\u0011\u0007u\u0019I\u000fB\u0004\u0002\u001c\r='\u0019\u0001*\u0011\u0007u\u0019i\u000fB\u0004\u0002P\r='\u0019\u0001*\u0011\u0007u\u0019\t\u0010B\u0004\u0002\f\u000e='\u0019\u0001*\u0011\u0007u\u0019)\u0010B\u0004\u0002P\u000e='\u0019\u0001*\u0011\u0007u\u0019I\u0010B\u0004\u0003\u001c\r='\u0019\u0001*\u0011\u0007u\u0019i\u0010B\u0004\u0003p\r='\u0019\u0001*\u0011\u0007u!\t\u0001B\u0004\u0003L\u000e='\u0019\u0001*\u0011\u0007u!)\u0001B\u0004\u00040\r='\u0019\u0001*\u0011\u0007u!I\u0001B\u0004\u0004\u001c\u000e='\u0019\u0001*\u0011\u0007u!i\u0001B\u0004\u0005\u0010\r='\u0019\u0001*\u0003\u0007A\u000b4\u0007C\u0004X\u0007\u001f\u0004\r\u0001b\u0005\u0011\tiJ61\u001c\u0005\bS\u000e=\u0007\u0019\u0001C\f!\u0011Q\u0014la8\t\u000fu\u001cy\r1\u0001\u0005\u001cA!!(WBr\u0011!\tYca4A\u0002\u0011}\u0001\u0003\u0002\u001eZ\u0007OD\u0001\"a\u0019\u0004P\u0002\u0007A1\u0005\t\u0005ue\u001bY\u000f\u0003\u0005\u0002$\u000e=\u0007\u0019\u0001C\u0014!\u0011Q\u0014la<\t\u0011\u0005-8q\u001aa\u0001\tW\u0001BAO-\u0004t\"A!1HBh\u0001\u0004!y\u0003\u0005\u0003;3\u000e]\b\u0002\u0003BJ\u0007\u001f\u0004\r\u0001b\r\u0011\tiJ61 \u0005\t\u0005g\u001cy\r1\u0001\u00058A!!(WB\u0000\u0011!\u0019Yfa4A\u0002\u0011m\u0002\u0003\u0002\u001eZ\t\u0007A\u0001ba3\u0004P\u0002\u0007Aq\b\t\u0005ue#9\u0001\u0003\u0005\u0005D\r=\u0007\u0019\u0001C#\u0003\r\u0001\u0018g\r\t\u0005ue#Y\u0001\u0003\u0004M\u0001\u0011\u0005A\u0011J\u000b\u001f\t\u0017\")\u0006\"\u0017\u0005^\u0011\u0005DQ\rC5\t[\"\t\b\"\u001e\u0005z\u0011uD\u0011\u0011CC\t\u0013#b\u0004\"\u0014\u0005\u000e\u0012EEQ\u0013CM\t;#\t\u000b\"*\u0005*\u00125F\u0011\u0017C[\ts#i\f\"1\u0011?9!y\u0005b\u0015\u0005X\u0011mCq\fC2\tO\"Y\u0007b\u001c\u0005t\u0011]D1\u0010C@\t\u0007#9)C\u0002\u0005R=\u0011q\u0001V;qY\u0016\fD\u0007E\u0002\u001e\t+\"a!\u0015C$\u0005\u0004\u0011\u0006cA\u000f\u0005Z\u00111Q\rb\u0012C\u0002I\u00032!\bC/\t\u00199Hq\tb\u0001%B\u0019Q\u0004\"\u0019\u0005\u000f\u0005mAq\tb\u0001%B\u0019Q\u0004\"\u001a\u0005\u000f\u0005=Cq\tb\u0001%B\u0019Q\u0004\"\u001b\u0005\u000f\u0005-Eq\tb\u0001%B\u0019Q\u0004\"\u001c\u0005\u000f\u0005=Gq\tb\u0001%B\u0019Q\u0004\"\u001d\u0005\u000f\tmAq\tb\u0001%B\u0019Q\u0004\"\u001e\u0005\u000f\t=Dq\tb\u0001%B\u0019Q\u0004\"\u001f\u0005\u000f\t-Gq\tb\u0001%B\u0019Q\u0004\" \u0005\u000f\r=Bq\tb\u0001%B\u0019Q\u0004\"!\u0005\u000f\rmEq\tb\u0001%B\u0019Q\u0004\"\"\u0005\u000f\u0011=Aq\tb\u0001%B\u0019Q\u0004\"#\u0005\u000f\u0011-Eq\tb\u0001%\n\u0019\u0001+\r\u001b\t\u000f]#9\u00051\u0001\u0005\u0010B!!(\u0017C*\u0011\u001dIGq\ta\u0001\t'\u0003BAO-\u0005X!9Q\u0010b\u0012A\u0002\u0011]\u0005\u0003\u0002\u001eZ\t7B\u0001\"a\u000b\u0005H\u0001\u0007A1\u0014\t\u0005ue#y\u0006\u0003\u0005\u0002d\u0011\u001d\u0003\u0019\u0001CP!\u0011Q\u0014\fb\u0019\t\u0011\u0005\rFq\ta\u0001\tG\u0003BAO-\u0005h!A\u00111\u001eC$\u0001\u0004!9\u000b\u0005\u0003;3\u0012-\u0004\u0002\u0003B\u001e\t\u000f\u0002\r\u0001b+\u0011\tiJFq\u000e\u0005\t\u0005'#9\u00051\u0001\u00050B!!(\u0017C:\u0011!\u0011\u0019\u0010b\u0012A\u0002\u0011M\u0006\u0003\u0002\u001eZ\toB\u0001ba\u0017\u0005H\u0001\u0007Aq\u0017\t\u0005ue#Y\b\u0003\u0005\u0004L\u0012\u001d\u0003\u0019\u0001C^!\u0011Q\u0014\fb \t\u0011\u0011\rCq\ta\u0001\t\u007f\u0003BAO-\u0005\u0004\"AA1\u0019C$\u0001\u0004!)-A\u0002qcQ\u0002BAO-\u0005\b\"1A\n\u0001C\u0001\t\u0013,\u0002\u0005b3\u0005V\u0012eGQ\u001cCq\tK$I\u000f\"<\u0005r\u0012UH\u0011 C\u007f\u000b\u0003))!\"\u0003\u0006\u000eQ\u0001CQZC\t\u000b+)I\"\"\b\u0006\"\u0015\u0015R\u0011FC\u0017\u000bc))$\"\u000f\u0006>\u0015\u0005SQIC%!\u0005rAq\u001aCj\t/$Y\u000eb8\u0005d\u0012\u001dH1\u001eCx\tg$9\u0010b?\u0005\u0000\u0016\rQqAC\u0006\u0013\r!\tn\u0004\u0002\b)V\u0004H.Z\u00196!\riBQ\u001b\u0003\u0007#\u0012\u001d'\u0019\u0001*\u0011\u0007u!I\u000e\u0002\u0004f\t\u000f\u0014\rA\u0015\t\u0004;\u0011uGAB<\u0005H\n\u0007!\u000bE\u0002\u001e\tC$q!a\u0007\u0005H\n\u0007!\u000bE\u0002\u001e\tK$q!a\u0014\u0005H\n\u0007!\u000bE\u0002\u001e\tS$q!a#\u0005H\n\u0007!\u000bE\u0002\u001e\t[$q!a4\u0005H\n\u0007!\u000bE\u0002\u001e\tc$qAa\u0007\u0005H\n\u0007!\u000bE\u0002\u001e\tk$qAa\u001c\u0005H\n\u0007!\u000bE\u0002\u001e\ts$qAa3\u0005H\n\u0007!\u000bE\u0002\u001e\t{$qaa\f\u0005H\n\u0007!\u000bE\u0002\u001e\u000b\u0003!qaa'\u0005H\n\u0007!\u000bE\u0002\u001e\u000b\u000b!q\u0001b\u0004\u0005H\n\u0007!\u000bE\u0002\u001e\u000b\u0013!q\u0001b#\u0005H\n\u0007!\u000bE\u0002\u001e\u000b\u001b!q!b\u0004\u0005H\n\u0007!KA\u0002QcUBqa\u0016Cd\u0001\u0004)\u0019\u0002\u0005\u0003;3\u0012M\u0007bB5\u0005H\u0002\u0007Qq\u0003\t\u0005ue#9\u000eC\u0004~\t\u000f\u0004\r!b\u0007\u0011\tiJF1\u001c\u0005\t\u0003W!9\r1\u0001\u0006 A!!(\u0017Cp\u0011!\t\u0019\u0007b2A\u0002\u0015\r\u0002\u0003\u0002\u001eZ\tGD\u0001\"a)\u0005H\u0002\u0007Qq\u0005\t\u0005ue#9\u000f\u0003\u0005\u0002l\u0012\u001d\u0007\u0019AC\u0016!\u0011Q\u0014\fb;\t\u0011\tmBq\u0019a\u0001\u000b_\u0001BAO-\u0005p\"A!1\u0013Cd\u0001\u0004)\u0019\u0004\u0005\u0003;3\u0012M\b\u0002\u0003Bz\t\u000f\u0004\r!b\u000e\u0011\tiJFq\u001f\u0005\t\u00077\"9\r1\u0001\u0006<A!!(\u0017C~\u0011!\u0019Y\rb2A\u0002\u0015}\u0002\u0003\u0002\u001eZ\t\u007fD\u0001\u0002b\u0011\u0005H\u0002\u0007Q1\t\t\u0005ue+\u0019\u0001\u0003\u0005\u0005D\u0012\u001d\u0007\u0019AC$!\u0011Q\u0014,b\u0002\t\u0011\u0015-Cq\u0019a\u0001\u000b\u001b\n1\u0001]\u00196!\u0011Q\u0014,b\u0003\t\r1\u0003A\u0011AC)+\t*\u0019&\"\u0018\u0006b\u0015\u0015T\u0011NC7\u000bc*)(\"\u001f\u0006~\u0015\u0005UQQCE\u000b\u001b+\t*\"&\u0006\u001aR\u0011SQKCO\u000bC+)+\"+\u0006.\u0016EVQWC]\u000b{+\t-\"2\u0006J\u00165W\u0011[Ck\u000b3\u00042EDC,\u000b7*y&b\u0019\u0006h\u0015-TqNC:\u000bo*Y(b \u0006\u0004\u0016\u001dU1RCH\u000b'+9*C\u0002\u0006Z=\u0011q\u0001V;qY\u0016\fd\u0007E\u0002\u001e\u000b;\"a!UC(\u0005\u0004\u0011\u0006cA\u000f\u0006b\u00111Q-b\u0014C\u0002I\u00032!HC3\t\u00199Xq\nb\u0001%B\u0019Q$\"\u001b\u0005\u000f\u0005mQq\nb\u0001%B\u0019Q$\"\u001c\u0005\u000f\u0005=Sq\nb\u0001%B\u0019Q$\"\u001d\u0005\u000f\u0005-Uq\nb\u0001%B\u0019Q$\"\u001e\u0005\u000f\u0005=Wq\nb\u0001%B\u0019Q$\"\u001f\u0005\u000f\tmQq\nb\u0001%B\u0019Q$\" \u0005\u000f\t=Tq\nb\u0001%B\u0019Q$\"!\u0005\u000f\t-Wq\nb\u0001%B\u0019Q$\"\"\u0005\u000f\r=Rq\nb\u0001%B\u0019Q$\"#\u0005\u000f\rmUq\nb\u0001%B\u0019Q$\"$\u0005\u000f\u0011=Qq\nb\u0001%B\u0019Q$\"%\u0005\u000f\u0011-Uq\nb\u0001%B\u0019Q$\"&\u0005\u000f\u0015=Qq\nb\u0001%B\u0019Q$\"'\u0005\u000f\u0015mUq\nb\u0001%\n\u0019\u0001+\r\u001c\t\u000f]+y\u00051\u0001\u0006 B!!(WC.\u0011\u001dIWq\na\u0001\u000bG\u0003BAO-\u0006`!9Q0b\u0014A\u0002\u0015\u001d\u0006\u0003\u0002\u001eZ\u000bGB\u0001\"a\u000b\u0006P\u0001\u0007Q1\u0016\t\u0005ue+9\u0007\u0003\u0005\u0002d\u0015=\u0003\u0019ACX!\u0011Q\u0014,b\u001b\t\u0011\u0005\rVq\na\u0001\u000bg\u0003BAO-\u0006p!A\u00111^C(\u0001\u0004)9\f\u0005\u0003;3\u0016M\u0004\u0002\u0003B\u001e\u000b\u001f\u0002\r!b/\u0011\tiJVq\u000f\u0005\t\u0005'+y\u00051\u0001\u0006@B!!(WC>\u0011!\u0011\u00190b\u0014A\u0002\u0015\r\u0007\u0003\u0002\u001eZ\u000b\u007fB\u0001ba\u0017\u0006P\u0001\u0007Qq\u0019\t\u0005ue+\u0019\t\u0003\u0005\u0004L\u0016=\u0003\u0019ACf!\u0011Q\u0014,b\"\t\u0011\u0011\rSq\na\u0001\u000b\u001f\u0004BAO-\u0006\f\"AA1YC(\u0001\u0004)\u0019\u000e\u0005\u0003;3\u0016=\u0005\u0002CC&\u000b\u001f\u0002\r!b6\u0011\tiJV1\u0013\u0005\t\u000b7,y\u00051\u0001\u0006^\u0006\u0019\u0001/\r\u001c\u0011\tiJVq\u0013\u0005\u0007\u0019\u0002!\t!\"9\u0016I\u0015\rXQ^Cy\u000bk,I0\"@\u0007\u0002\u0019\u0015a\u0011\u0002D\u0007\r#1)B\"\u0007\u0007\u001e\u0019\u0005bQ\u0005D\u0015\r[!B%\":\u00072\u0019Ub\u0011\bD\u001f\r\u00032)E\"\u0013\u0007N\u0019EcQ\u000bD-\r;2\tG\"\u001a\u0007j\u00195d\u0011\u000f\t&\u001d\u0015\u001dX1^Cx\u000bg,90b?\u0006\u0000\u001a\raq\u0001D\u0006\r\u001f1\u0019Bb\u0006\u0007\u001c\u0019}a1\u0005D\u0014\rWI1!\";\u0010\u0005\u001d!V\u000f\u001d7fc]\u00022!HCw\t\u0019\tVq\u001cb\u0001%B\u0019Q$\"=\u0005\r\u0015,yN1\u0001S!\riRQ\u001f\u0003\u0007o\u0016}'\u0019\u0001*\u0011\u0007u)I\u0010B\u0004\u0002\u001c\u0015}'\u0019\u0001*\u0011\u0007u)i\u0010B\u0004\u0002P\u0015}'\u0019\u0001*\u0011\u0007u1\t\u0001B\u0004\u0002\f\u0016}'\u0019\u0001*\u0011\u0007u1)\u0001B\u0004\u0002P\u0016}'\u0019\u0001*\u0011\u0007u1I\u0001B\u0004\u0003\u001c\u0015}'\u0019\u0001*\u0011\u0007u1i\u0001B\u0004\u0003p\u0015}'\u0019\u0001*\u0011\u0007u1\t\u0002B\u0004\u0003L\u0016}'\u0019\u0001*\u0011\u0007u1)\u0002B\u0004\u00040\u0015}'\u0019\u0001*\u0011\u0007u1I\u0002B\u0004\u0004\u001c\u0016}'\u0019\u0001*\u0011\u0007u1i\u0002B\u0004\u0005\u0010\u0015}'\u0019\u0001*\u0011\u0007u1\t\u0003B\u0004\u0005\f\u0016}'\u0019\u0001*\u0011\u0007u1)\u0003B\u0004\u0006\u0010\u0015}'\u0019\u0001*\u0011\u0007u1I\u0003B\u0004\u0006\u001c\u0016}'\u0019\u0001*\u0011\u0007u1i\u0003B\u0004\u00070\u0015}'\u0019\u0001*\u0003\u0007A\u000bt\u0007C\u0004X\u000b?\u0004\rAb\r\u0011\tiJV1\u001e\u0005\bS\u0016}\u0007\u0019\u0001D\u001c!\u0011Q\u0014,b<\t\u000fu,y\u000e1\u0001\u0007<A!!(WCz\u0011!\tY#b8A\u0002\u0019}\u0002\u0003\u0002\u001eZ\u000boD\u0001\"a\u0019\u0006`\u0002\u0007a1\t\t\u0005ue+Y\u0010\u0003\u0005\u0002$\u0016}\u0007\u0019\u0001D$!\u0011Q\u0014,b@\t\u0011\u0005-Xq\u001ca\u0001\r\u0017\u0002BAO-\u0007\u0004!A!1HCp\u0001\u00041y\u0005\u0005\u0003;3\u001a\u001d\u0001\u0002\u0003BJ\u000b?\u0004\rAb\u0015\u0011\tiJf1\u0002\u0005\t\u0005g,y\u000e1\u0001\u0007XA!!(\u0017D\b\u0011!\u0019Y&b8A\u0002\u0019m\u0003\u0003\u0002\u001eZ\r'A\u0001ba3\u0006`\u0002\u0007aq\f\t\u0005ue39\u0002\u0003\u0005\u0005D\u0015}\u0007\u0019\u0001D2!\u0011Q\u0014Lb\u0007\t\u0011\u0011\rWq\u001ca\u0001\rO\u0002BAO-\u0007 !AQ1JCp\u0001\u00041Y\u0007\u0005\u0003;3\u001a\r\u0002\u0002CCn\u000b?\u0004\rAb\u001c\u0011\tiJfq\u0005\u0005\t\rg*y\u000e1\u0001\u0007v\u0005\u0019\u0001/M\u001c\u0011\tiJf1\u0006\u0005\u0007\u0019\u0002!\tA\"\u001f\u0016M\u0019mdQ\u0011DE\r\u001b3\tJ\"&\u0007\u001a\u001aue\u0011\u0015DS\rS3iK\"-\u00076\u001aefQ\u0018Da\r\u000b4I\r\u0006\u0014\u0007~\u00195g\u0011\u001bDk\r34iN\"9\u0007f\u001a%hQ\u001eDy\rk4IP\"@\b\u0002\u001d\u0015q\u0011BD\u0007\u000f#\u0001rE\u0004D@\r\u000739Ib#\u0007\u0010\u001aMeq\u0013DN\r?3\u0019Kb*\u0007,\u001a=f1\u0017D\\\rw3yLb1\u0007H&\u0019a\u0011Q\b\u0003\u000fQ+\b\u000f\\32qA\u0019QD\"\"\u0005\rE39H1\u0001S!\rib\u0011\u0012\u0003\u0007K\u001a]$\u0019\u0001*\u0011\u0007u1i\t\u0002\u0004x\ro\u0012\rA\u0015\t\u0004;\u0019EEaBA\u000e\ro\u0012\rA\u0015\t\u0004;\u0019UEaBA(\ro\u0012\rA\u0015\t\u0004;\u0019eEaBAF\ro\u0012\rA\u0015\t\u0004;\u0019uEaBAh\ro\u0012\rA\u0015\t\u0004;\u0019\u0005Fa\u0002B\u000e\ro\u0012\rA\u0015\t\u0004;\u0019\u0015Fa\u0002B8\ro\u0012\rA\u0015\t\u0004;\u0019%Fa\u0002Bf\ro\u0012\rA\u0015\t\u0004;\u00195FaBB\u0018\ro\u0012\rA\u0015\t\u0004;\u0019EFaBBN\ro\u0012\rA\u0015\t\u0004;\u0019UFa\u0002C\b\ro\u0012\rA\u0015\t\u0004;\u0019eFa\u0002CF\ro\u0012\rA\u0015\t\u0004;\u0019uFaBC\b\ro\u0012\rA\u0015\t\u0004;\u0019\u0005GaBCN\ro\u0012\rA\u0015\t\u0004;\u0019\u0015Ga\u0002D\u0018\ro\u0012\rA\u0015\t\u0004;\u0019%Ga\u0002Df\ro\u0012\rA\u0015\u0002\u0004!FB\u0004bB,\u0007x\u0001\u0007aq\u001a\t\u0005ue3\u0019\tC\u0004j\ro\u0002\rAb5\u0011\tiJfq\u0011\u0005\b{\u001a]\u0004\u0019\u0001Dl!\u0011Q\u0014Lb#\t\u0011\u0005-bq\u000fa\u0001\r7\u0004BAO-\u0007\u0010\"A\u00111\rD<\u0001\u00041y\u000e\u0005\u0003;3\u001aM\u0005\u0002CAR\ro\u0002\rAb9\u0011\tiJfq\u0013\u0005\t\u0003W49\b1\u0001\u0007hB!!(\u0017DN\u0011!\u0011YDb\u001eA\u0002\u0019-\b\u0003\u0002\u001eZ\r?C\u0001Ba%\u0007x\u0001\u0007aq\u001e\t\u0005ue3\u0019\u000b\u0003\u0005\u0003t\u001a]\u0004\u0019\u0001Dz!\u0011Q\u0014Lb*\t\u0011\rmcq\u000fa\u0001\ro\u0004BAO-\u0007,\"A11\u001aD<\u0001\u00041Y\u0010\u0005\u0003;3\u001a=\u0006\u0002\u0003C\"\ro\u0002\rAb@\u0011\tiJf1\u0017\u0005\t\t\u000749\b1\u0001\b\u0004A!!(\u0017D\\\u0011!)YEb\u001eA\u0002\u001d\u001d\u0001\u0003\u0002\u001eZ\rwC\u0001\"b7\u0007x\u0001\u0007q1\u0002\t\u0005ue3y\f\u0003\u0005\u0007t\u0019]\u0004\u0019AD\b!\u0011Q\u0014Lb1\t\u0011\u001dMaq\u000fa\u0001\u000f+\t1\u0001]\u00199!\u0011Q\u0014Lb2\t\r1\u0003A\u0011AD\r+!:Yb\"\n\b*\u001d5r\u0011GD\u001b\u000fs9id\"\u0011\bF\u001d%sQJD)\u000f+:If\"\u0018\bb\u001d\u0015t\u0011ND7)!:ib\"\u001d\bv\u001detQPDA\u000f\u000b;Ii\"$\b\u0012\u001eUu\u0011TDO\u000fC;)k\"+\b.\u001eEvQWD]!%rqqDD\u0012\u000fO9Ycb\f\b4\u001d]r1HD \u000f\u0007:9eb\u0013\bP\u001dMsqKD.\u000f?:\u0019gb\u001a\bl%\u0019q\u0011E\b\u0003\u000fQ+\b\u000f\\32sA\u0019Qd\"\n\u0005\rE;9B1\u0001S!\rir\u0011\u0006\u0003\u0007K\u001e]!\u0019\u0001*\u0011\u0007u9i\u0003\u0002\u0004x\u000f/\u0011\rA\u0015\t\u0004;\u001dEBaBA\u000e\u000f/\u0011\rA\u0015\t\u0004;\u001dUBaBA(\u000f/\u0011\rA\u0015\t\u0004;\u001deBaBAF\u000f/\u0011\rA\u0015\t\u0004;\u001duBaBAh\u000f/\u0011\rA\u0015\t\u0004;\u001d\u0005Ca\u0002B\u000e\u000f/\u0011\rA\u0015\t\u0004;\u001d\u0015Ca\u0002B8\u000f/\u0011\rA\u0015\t\u0004;\u001d%Ca\u0002Bf\u000f/\u0011\rA\u0015\t\u0004;\u001d5CaBB\u0018\u000f/\u0011\rA\u0015\t\u0004;\u001dECaBBN\u000f/\u0011\rA\u0015\t\u0004;\u001dUCa\u0002C\b\u000f/\u0011\rA\u0015\t\u0004;\u001deCa\u0002CF\u000f/\u0011\rA\u0015\t\u0004;\u001duCaBC\b\u000f/\u0011\rA\u0015\t\u0004;\u001d\u0005DaBCN\u000f/\u0011\rA\u0015\t\u0004;\u001d\u0015Da\u0002D\u0018\u000f/\u0011\rA\u0015\t\u0004;\u001d%Da\u0002Df\u000f/\u0011\rA\u0015\t\u0004;\u001d5DaBD8\u000f/\u0011\rA\u0015\u0002\u0004!FJ\u0004bB,\b\u0018\u0001\u0007q1\u000f\t\u0005ue;\u0019\u0003C\u0004j\u000f/\u0001\rab\u001e\u0011\tiJvq\u0005\u0005\b{\u001e]\u0001\u0019AD>!\u0011Q\u0014lb\u000b\t\u0011\u0005-rq\u0003a\u0001\u000f\u007f\u0002BAO-\b0!A\u00111MD\f\u0001\u00049\u0019\t\u0005\u0003;3\u001eM\u0002\u0002CAR\u000f/\u0001\rab\"\u0011\tiJvq\u0007\u0005\t\u0003W<9\u00021\u0001\b\fB!!(WD\u001e\u0011!\u0011Ydb\u0006A\u0002\u001d=\u0005\u0003\u0002\u001eZ\u000f\u007fA\u0001Ba%\b\u0018\u0001\u0007q1\u0013\t\u0005ue;\u0019\u0005\u0003\u0005\u0003t\u001e]\u0001\u0019ADL!\u0011Q\u0014lb\u0012\t\u0011\rmsq\u0003a\u0001\u000f7\u0003BAO-\bL!A11ZD\f\u0001\u00049y\n\u0005\u0003;3\u001e=\u0003\u0002\u0003C\"\u000f/\u0001\rab)\u0011\tiJv1\u000b\u0005\t\t\u0007<9\u00021\u0001\b(B!!(WD,\u0011!)Yeb\u0006A\u0002\u001d-\u0006\u0003\u0002\u001eZ\u000f7B\u0001\"b7\b\u0018\u0001\u0007qq\u0016\t\u0005ue;y\u0006\u0003\u0005\u0007t\u001d]\u0001\u0019ADZ!\u0011Q\u0014lb\u0019\t\u0011\u001dMqq\u0003a\u0001\u000fo\u0003BAO-\bh!Aq1XD\f\u0001\u00049i,A\u0002qce\u0002BAO-\bl!1A\n\u0001C\u0001\u000f\u0003,\"fb1\bN\u001eEwQ[Dm\u000f;<\to\":\bj\u001e5x\u0011_D{\u000fs<i\u0010#\u0001\t\u0006!%\u0001R\u0002E\t\u0011+AI\u0002\u0006\u0016\bF\"u\u0001\u0012\u0005E\u0013\u0011SAi\u0003#\r\t6!e\u0002R\bE!\u0011\u000bBI\u0005#\u0014\tR!U\u0003\u0012\fE/\u0011CB)\u0007#\u001b\u0011W999mb3\bP\u001eMwq[Dn\u000f?<\u0019ob:\bl\u001e=x1_D|\u000fw<y\u0010c\u0001\t\b!-\u0001r\u0002E\n\u0011/I1a\"3\u0010\u0005\u001d!V\u000f\u001d7feA\u00022!HDg\t\u0019\tvq\u0018b\u0001%B\u0019Qd\"5\u0005\r\u0015<yL1\u0001S!\rirQ\u001b\u0003\u0007o\u001e}&\u0019\u0001*\u0011\u0007u9I\u000eB\u0004\u0002\u001c\u001d}&\u0019\u0001*\u0011\u0007u9i\u000eB\u0004\u0002P\u001d}&\u0019\u0001*\u0011\u0007u9\t\u000fB\u0004\u0002\f\u001e}&\u0019\u0001*\u0011\u0007u9)\u000fB\u0004\u0002P\u001e}&\u0019\u0001*\u0011\u0007u9I\u000fB\u0004\u0003\u001c\u001d}&\u0019\u0001*\u0011\u0007u9i\u000fB\u0004\u0003p\u001d}&\u0019\u0001*\u0011\u0007u9\t\u0010B\u0004\u0003L\u001e}&\u0019\u0001*\u0011\u0007u9)\u0010B\u0004\u00040\u001d}&\u0019\u0001*\u0011\u0007u9I\u0010B\u0004\u0004\u001c\u001e}&\u0019\u0001*\u0011\u0007u9i\u0010B\u0004\u0005\u0010\u001d}&\u0019\u0001*\u0011\u0007uA\t\u0001B\u0004\u0005\f\u001e}&\u0019\u0001*\u0011\u0007uA)\u0001B\u0004\u0006\u0010\u001d}&\u0019\u0001*\u0011\u0007uAI\u0001B\u0004\u0006\u001c\u001e}&\u0019\u0001*\u0011\u0007uAi\u0001B\u0004\u00070\u001d}&\u0019\u0001*\u0011\u0007uA\t\u0002B\u0004\u0007L\u001e}&\u0019\u0001*\u0011\u0007uA)\u0002B\u0004\bp\u001d}&\u0019\u0001*\u0011\u0007uAI\u0002B\u0004\t\u001c\u001d}&\u0019\u0001*\u0003\u0007A\u0013\u0004\u0007C\u0004X\u000f\u007f\u0003\r\u0001c\b\u0011\tiJv1\u001a\u0005\bS\u001e}\u0006\u0019\u0001E\u0012!\u0011Q\u0014lb4\t\u000fu<y\f1\u0001\t(A!!(WDj\u0011!\tYcb0A\u0002!-\u0002\u0003\u0002\u001eZ\u000f/D\u0001\"a\u0019\b@\u0002\u0007\u0001r\u0006\t\u0005ue;Y\u000e\u0003\u0005\u0002$\u001e}\u0006\u0019\u0001E\u001a!\u0011Q\u0014lb8\t\u0011\u0005-xq\u0018a\u0001\u0011o\u0001BAO-\bd\"A!1HD`\u0001\u0004AY\u0004\u0005\u0003;3\u001e\u001d\b\u0002\u0003BJ\u000f\u007f\u0003\r\u0001c\u0010\u0011\tiJv1\u001e\u0005\t\u0005g<y\f1\u0001\tDA!!(WDx\u0011!\u0019Yfb0A\u0002!\u001d\u0003\u0003\u0002\u001eZ\u000fgD\u0001ba3\b@\u0002\u0007\u00012\n\t\u0005ue;9\u0010\u0003\u0005\u0005D\u001d}\u0006\u0019\u0001E(!\u0011Q\u0014lb?\t\u0011\u0011\rwq\u0018a\u0001\u0011'\u0002BAO-\b\u0000\"AQ1JD`\u0001\u0004A9\u0006\u0005\u0003;3\"\r\u0001\u0002CCn\u000f\u007f\u0003\r\u0001c\u0017\u0011\tiJ\u0006r\u0001\u0005\t\rg:y\f1\u0001\t`A!!(\u0017E\u0006\u0011!9\u0019bb0A\u0002!\r\u0004\u0003\u0002\u001eZ\u0011\u001fA\u0001bb/\b@\u0002\u0007\u0001r\r\t\u0005ueC\u0019\u0002\u0003\u0005\tl\u001d}\u0006\u0019\u0001E7\u0003\r\u0001(\u0007\r\t\u0005ueC9\u0002C\u0005\tr\u0001\t\t\u0011\"\u0001\tt\u0005!1m\u001c9z+\u0011A)\bc\u001f\u0015\r!]\u0004R\u0010E@!\u0011Q\u0004\u0001#\u001f\u0011\u0007uAY\b\u0002\u0004 \u0011_\u0012\r\u0001\t\u0005\n5!=\u0004\u0013!a\u0001\u0011sB\u0001b\fE8!\u0003\u0005\r!\r\u0005\n\u0011\u0007\u0003\u0011\u0013!C\u0001\u0011\u000b\u000babY8qs\u0012\"WMZ1vYR$\u0013'\u0006\u0003\t\b\"uUC\u0001EEU\ra\u00022R\u0016\u0003\u0011\u001b\u0003B\u0001c$\t\u001a6\u0011\u0001\u0012\u0013\u0006\u0005\u0011'C)*A\u0005v]\u000eDWmY6fI*\u0019\u0001rS\b\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0003\t\u001c\"E%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\u00121q\u0004#!C\u0002\u0001B\u0011\u0002#)\u0001#\u0003%\t\u0001c)\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%eU!\u0001R\u0015EU+\tA9KK\u00022\u0011\u0017#aa\bEP\u0005\u0004\u0001\u0003\"\u0003EW\u0001\u0005\u0005I\u0011\tEX\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\u0011\u0001\u0012\u0017\t\u0005\u0011gCi,\u0004\u0002\t6*!\u0001r\u0017E]\u0003\u0011a\u0017M\\4\u000b\u0005!m\u0016\u0001\u00026bm\u0006LA\u0001c0\t6\n11\u000b\u001e:j]\u001eD\u0011\u0002c1\u0001\u0003\u0003%\t\u0001#2\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003!C\u0011\u0002#3\u0001\u0003\u0003%\t\u0001c3\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u00191\u000b#4\t\u0013!=\u0007rYA\u0001\u0002\u0004A\u0015a\u0001=%c!I\u00012\u001b\u0001\u0002\u0002\u0013\u0005\u0003R[\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0001r\u001b\t\u0006\u00113DynU\u0007\u0003\u00117T1\u0001#8\u0010\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0005\u0011CDYN\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%A)\u000fAA\u0001\n\u0003A9/\u0001\u0005dC:,\u0015/^1m)\u0011AI\u000fc<\u0011\u00079AY/C\u0002\tn>\u0011qAQ8pY\u0016\fg\u000eC\u0005\tP\"\r\u0018\u0011!a\u0001'\"I\u00012\u001f\u0001\u0002\u0002\u0013\u0005\u0003R_\u0001\tQ\u0006\u001c\bnQ8eKR\t\u0001\nC\u0005\tz\u0002\t\t\u0011\"\u0011\t|\u0006AAo\\*ue&tw\r\u0006\u0002\t2\"I\u0001r \u0001\u0002\u0002\u0013\u0005\u0013\u0012A\u0001\u0007KF,\u0018\r\\:\u0015\t!%\u00182\u0001\u0005\n\u0011\u001fDi0!AA\u0002M;\u0011\"c\u0002\u0003\u0003\u0003E\t!#\u0003\u0002\u0017\r\u000bG\u000e\\\"p]R,\u0007\u0010\u001e\t\u0004u%-a\u0001C\u0001\u0003\u0003\u0003E\t!#\u0004\u0014\t%-QB\u0006\u0005\bo%-A\u0011AE\t)\tII\u0001\u0003\u0006\tz&-\u0011\u0011!C#\u0011wD!\"c\u0006\n\f\u0005\u0005I\u0011QE\r\u0003\u0015\t\u0007\u000f\u001d7z+\u0011IY\"#\t\u0015\r%u\u00112EE\u0013!\u0011Q\u0004!c\b\u0011\u0007uI\t\u0003\u0002\u0004 \u0013+\u0011\r\u0001\t\u0005\b5%U\u0001\u0019AE\u0010\u0011\u0019y\u0013R\u0003a\u0001c!Q\u0011\u0012FE\u0006\u0003\u0003%\t)c\u000b\u0002\u000fUt\u0017\r\u001d9msV!\u0011RFE\u001b)\u0011Iy#c\u000e\u0011\t9\u0011\u0015\u0012\u0007\t\u0006\u001d}K\u0019$\r\t\u0004;%UBAB\u0010\n(\t\u0007\u0001\u0005\u0003\u0006\n:%\u001d\u0012\u0011!a\u0001\u0013w\t1\u0001\u001f\u00131!\u0011Q\u0004!c\r\t\u0015%}\u00122BA\u0001\n\u0013I\t%A\u0006sK\u0006$'+Z:pYZ,GCAE\"!\u0011A\u0019,#\u0012\n\t%\u001d\u0003R\u0017\u0002\u0007\u001f\nTWm\u0019;")
public class CallContext<T extends TileEntity> implements Product, Serializable
{
    private final T tile;
    private final Object[] rawParams;
    
    public static <T extends TileEntity> Option<Tuple2<T, Object[]>> unapply(final CallContext<T> x$0) {
        return CallContext$.MODULE$.unapply(x$0);
    }
    
    public static <T extends TileEntity> CallContext<T> apply(final T tile, final Object[] rawParams) {
        return CallContext$.MODULE$.apply(tile, rawParams);
    }
    
    public T tile() {
        return this.tile;
    }
    
    public Object[] rawParams() {
        return this.rawParams;
    }
    
    private Option<Object>[] optionalize(final Object[] a, final int n) {
        return (Option<Object>[])((TraversableOnce)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), Math.max(a.length, n)).map((Function1)new CallContext$$anonfun$optionalize.CallContext$$anonfun$optionalize$1(this, a), IndexedSeq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.apply((Class)Option.class));
    }
    
    public <P1> P1 params(final CallParam<P1> p1) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 1));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(1) == 0) {
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)((SeqLike)unapplySeq.get()).apply(0));
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                return (P1)r1;
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1 }));
    }
    
    public <P1, P2> Tuple2<P1, P2> params(final CallParam<P1> p1, final CallParam<P2> p2) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 2));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(2) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    return (Tuple2<P1, P2>)new Tuple2(r1, r2);
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2 }));
    }
    
    public <P1, P2, P3> Tuple3<P1, P2, P3> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 3));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(3) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        return (Tuple3<P1, P2, P3>)new Tuple3(r1, r2, r3);
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3 }));
    }
    
    public <P1, P2, P3, P4> Tuple4<P1, P2, P3, P4> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 4));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(4) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            return (Tuple4<P1, P2, P3, P4>)new Tuple4(r1, r2, r3, r4);
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4 }));
    }
    
    public <P1, P2, P3, P4, P5> Tuple5<P1, P2, P3, P4, P5> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 5));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(5) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                return (Tuple5<P1, P2, P3, P4, P5>)new Tuple5(r1, r2, r3, r4, r5);
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5 }));
    }
    
    public <P1, P2, P3, P4, P5, P6> Tuple6<P1, P2, P3, P4, P5, P6> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 6));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(6) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    return (Tuple6<P1, P2, P3, P4, P5, P6>)new Tuple6(r1, r2, r3, r4, r5, r6);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7> Tuple7<P1, P2, P3, P4, P5, P6, P7> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 7));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(7) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        return (Tuple7<P1, P2, P3, P4, P5, P6, P7>)new Tuple7(r1, r2, r3, r4, r5, r6, r7);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8> Tuple8<P1, P2, P3, P4, P5, P6, P7, P8> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 8));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(8) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            return (Tuple8<P1, P2, P3, P4, P5, P6, P7, P8>)new Tuple8(r1, r2, r3, r4, r5, r6, r7, r8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9> Tuple9<P1, P2, P3, P4, P5, P6, P7, P8, P9> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 9));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(9) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                return (Tuple9<P1, P2, P3, P4, P5, P6, P7, P8, P9>)new Tuple9(r1, r2, r3, r4, r5, r6, r7, r8, r9);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10> Tuple10<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 10));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(10) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    return (Tuple10<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10>)new Tuple10(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11> Tuple11<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 11));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(11) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        return (Tuple11<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11>)new Tuple11(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12> Tuple12<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 12));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(12) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            return (Tuple12<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12>)new Tuple12(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13> Tuple13<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 13));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(13) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                return (Tuple13<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13>)new Tuple13(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14> Tuple14<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 14));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(14) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    return (Tuple14<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14>)new Tuple14(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15> Tuple15<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14, final CallParam<P15> p15) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 15));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(15) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final Option option15 = (Option)((SeqLike)unapplySeq.get()).apply(14);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    final scala.Option<P15> unapply15 = p15.unapply((Option<Object>)option15);
                                                                    if (!unapply15.isEmpty()) {
                                                                        final Object r15 = unapply15.get();
                                                                        return (Tuple15<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15>)new Tuple15(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16> Tuple16<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14, final CallParam<P15> p15, final CallParam<P16> p16) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 16));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(16) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final Option option15 = (Option)((SeqLike)unapplySeq.get()).apply(14);
            final Option option16 = (Option)((SeqLike)unapplySeq.get()).apply(15);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    final scala.Option<P15> unapply15 = p15.unapply((Option<Object>)option15);
                                                                    if (!unapply15.isEmpty()) {
                                                                        final Object r15 = unapply15.get();
                                                                        final scala.Option<P16> unapply16 = p16.unapply((Option<Object>)option16);
                                                                        if (!unapply16.isEmpty()) {
                                                                            final Object r16 = unapply16.get();
                                                                            return (Tuple16<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16>)new Tuple16(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17> Tuple17<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14, final CallParam<P15> p15, final CallParam<P16> p16, final CallParam<P17> p17) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 17));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(17) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final Option option15 = (Option)((SeqLike)unapplySeq.get()).apply(14);
            final Option option16 = (Option)((SeqLike)unapplySeq.get()).apply(15);
            final Option option17 = (Option)((SeqLike)unapplySeq.get()).apply(16);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    final scala.Option<P15> unapply15 = p15.unapply((Option<Object>)option15);
                                                                    if (!unapply15.isEmpty()) {
                                                                        final Object r15 = unapply15.get();
                                                                        final scala.Option<P16> unapply16 = p16.unapply((Option<Object>)option16);
                                                                        if (!unapply16.isEmpty()) {
                                                                            final Object r16 = unapply16.get();
                                                                            final scala.Option<P17> unapply17 = p17.unapply((Option<Object>)option17);
                                                                            if (!unapply17.isEmpty()) {
                                                                                final Object r17 = unapply17.get();
                                                                                return (Tuple17<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17>)new Tuple17(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18> Tuple18<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14, final CallParam<P15> p15, final CallParam<P16> p16, final CallParam<P17> p17, final CallParam<P18> p18) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 18));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(18) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final Option option15 = (Option)((SeqLike)unapplySeq.get()).apply(14);
            final Option option16 = (Option)((SeqLike)unapplySeq.get()).apply(15);
            final Option option17 = (Option)((SeqLike)unapplySeq.get()).apply(16);
            final Option option18 = (Option)((SeqLike)unapplySeq.get()).apply(17);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    final scala.Option<P15> unapply15 = p15.unapply((Option<Object>)option15);
                                                                    if (!unapply15.isEmpty()) {
                                                                        final Object r15 = unapply15.get();
                                                                        final scala.Option<P16> unapply16 = p16.unapply((Option<Object>)option16);
                                                                        if (!unapply16.isEmpty()) {
                                                                            final Object r16 = unapply16.get();
                                                                            final scala.Option<P17> unapply17 = p17.unapply((Option<Object>)option17);
                                                                            if (!unapply17.isEmpty()) {
                                                                                final Object r17 = unapply17.get();
                                                                                final scala.Option<P18> unapply18 = p18.unapply((Option<Object>)option18);
                                                                                if (!unapply18.isEmpty()) {
                                                                                    final Object r18 = unapply18.get();
                                                                                    return (Tuple18<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18>)new Tuple18(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18, P19> Tuple19<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18, P19> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14, final CallParam<P15> p15, final CallParam<P16> p16, final CallParam<P17> p17, final CallParam<P18> p18, final CallParam<P19> p19) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 19));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(19) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final Option option15 = (Option)((SeqLike)unapplySeq.get()).apply(14);
            final Option option16 = (Option)((SeqLike)unapplySeq.get()).apply(15);
            final Option option17 = (Option)((SeqLike)unapplySeq.get()).apply(16);
            final Option option18 = (Option)((SeqLike)unapplySeq.get()).apply(17);
            final Option option19 = (Option)((SeqLike)unapplySeq.get()).apply(18);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    final scala.Option<P15> unapply15 = p15.unapply((Option<Object>)option15);
                                                                    if (!unapply15.isEmpty()) {
                                                                        final Object r15 = unapply15.get();
                                                                        final scala.Option<P16> unapply16 = p16.unapply((Option<Object>)option16);
                                                                        if (!unapply16.isEmpty()) {
                                                                            final Object r16 = unapply16.get();
                                                                            final scala.Option<P17> unapply17 = p17.unapply((Option<Object>)option17);
                                                                            if (!unapply17.isEmpty()) {
                                                                                final Object r17 = unapply17.get();
                                                                                final scala.Option<P18> unapply18 = p18.unapply((Option<Object>)option18);
                                                                                if (!unapply18.isEmpty()) {
                                                                                    final Object r18 = unapply18.get();
                                                                                    final scala.Option<P19> unapply19 = p19.unapply((Option<Object>)option19);
                                                                                    if (!unapply19.isEmpty()) {
                                                                                        final Object r19 = unapply19.get();
                                                                                        return (Tuple19<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18, P19>)new Tuple19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19 }));
    }
    
    public <P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18, P19, P20> Tuple20<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18, P19, P20> params(final CallParam<P1> p1, final CallParam<P2> p2, final CallParam<P3> p3, final CallParam<P4> p4, final CallParam<P5> p5, final CallParam<P6> p6, final CallParam<P7> p7, final CallParam<P8> p8, final CallParam<P9> p9, final CallParam<P10> p10, final CallParam<P11> p11, final CallParam<P12> p12, final CallParam<P13> p13, final CallParam<P14> p14, final CallParam<P15> p15, final CallParam<P16> p16, final CallParam<P17> p17, final CallParam<P18> p18, final CallParam<P19> p19, final CallParam<P20> p20) {
        final Option unapplySeq = Array$.MODULE$.unapplySeq((Object)this.optionalize(this.rawParams(), 20));
        if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(20) == 0) {
            final Option option = (Option)((SeqLike)unapplySeq.get()).apply(0);
            final Option option2 = (Option)((SeqLike)unapplySeq.get()).apply(1);
            final Option option3 = (Option)((SeqLike)unapplySeq.get()).apply(2);
            final Option option4 = (Option)((SeqLike)unapplySeq.get()).apply(3);
            final Option option5 = (Option)((SeqLike)unapplySeq.get()).apply(4);
            final Option option6 = (Option)((SeqLike)unapplySeq.get()).apply(5);
            final Option option7 = (Option)((SeqLike)unapplySeq.get()).apply(6);
            final Option option8 = (Option)((SeqLike)unapplySeq.get()).apply(7);
            final Option option9 = (Option)((SeqLike)unapplySeq.get()).apply(8);
            final Option option10 = (Option)((SeqLike)unapplySeq.get()).apply(9);
            final Option option11 = (Option)((SeqLike)unapplySeq.get()).apply(10);
            final Option option12 = (Option)((SeqLike)unapplySeq.get()).apply(11);
            final Option option13 = (Option)((SeqLike)unapplySeq.get()).apply(12);
            final Option option14 = (Option)((SeqLike)unapplySeq.get()).apply(13);
            final Option option15 = (Option)((SeqLike)unapplySeq.get()).apply(14);
            final Option option16 = (Option)((SeqLike)unapplySeq.get()).apply(15);
            final Option option17 = (Option)((SeqLike)unapplySeq.get()).apply(16);
            final Option option18 = (Option)((SeqLike)unapplySeq.get()).apply(17);
            final Option option19 = (Option)((SeqLike)unapplySeq.get()).apply(18);
            final Option option20 = (Option)((SeqLike)unapplySeq.get()).apply(19);
            final scala.Option<P1> unapply = p1.unapply((Option<Object>)option);
            if (!unapply.isEmpty()) {
                final Object r1 = unapply.get();
                final scala.Option<P2> unapply2 = p2.unapply((Option<Object>)option2);
                if (!unapply2.isEmpty()) {
                    final Object r2 = unapply2.get();
                    final scala.Option<P3> unapply3 = p3.unapply((Option<Object>)option3);
                    if (!unapply3.isEmpty()) {
                        final Object r3 = unapply3.get();
                        final scala.Option<P4> unapply4 = p4.unapply((Option<Object>)option4);
                        if (!unapply4.isEmpty()) {
                            final Object r4 = unapply4.get();
                            final scala.Option<P5> unapply5 = p5.unapply((Option<Object>)option5);
                            if (!unapply5.isEmpty()) {
                                final Object r5 = unapply5.get();
                                final scala.Option<P6> unapply6 = p6.unapply((Option<Object>)option6);
                                if (!unapply6.isEmpty()) {
                                    final Object r6 = unapply6.get();
                                    final scala.Option<P7> unapply7 = p7.unapply((Option<Object>)option7);
                                    if (!unapply7.isEmpty()) {
                                        final Object r7 = unapply7.get();
                                        final scala.Option<P8> unapply8 = p8.unapply((Option<Object>)option8);
                                        if (!unapply8.isEmpty()) {
                                            final Object r8 = unapply8.get();
                                            final scala.Option<P9> unapply9 = p9.unapply((Option<Object>)option9);
                                            if (!unapply9.isEmpty()) {
                                                final Object r9 = unapply9.get();
                                                final scala.Option<P10> unapply10 = p10.unapply((Option<Object>)option10);
                                                if (!unapply10.isEmpty()) {
                                                    final Object r10 = unapply10.get();
                                                    final scala.Option<P11> unapply11 = p11.unapply((Option<Object>)option11);
                                                    if (!unapply11.isEmpty()) {
                                                        final Object r11 = unapply11.get();
                                                        final scala.Option<P12> unapply12 = p12.unapply((Option<Object>)option12);
                                                        if (!unapply12.isEmpty()) {
                                                            final Object r12 = unapply12.get();
                                                            final scala.Option<P13> unapply13 = p13.unapply((Option<Object>)option13);
                                                            if (!unapply13.isEmpty()) {
                                                                final Object r13 = unapply13.get();
                                                                final scala.Option<P14> unapply14 = p14.unapply((Option<Object>)option14);
                                                                if (!unapply14.isEmpty()) {
                                                                    final Object r14 = unapply14.get();
                                                                    final scala.Option<P15> unapply15 = p15.unapply((Option<Object>)option15);
                                                                    if (!unapply15.isEmpty()) {
                                                                        final Object r15 = unapply15.get();
                                                                        final scala.Option<P16> unapply16 = p16.unapply((Option<Object>)option16);
                                                                        if (!unapply16.isEmpty()) {
                                                                            final Object r16 = unapply16.get();
                                                                            final scala.Option<P17> unapply17 = p17.unapply((Option<Object>)option17);
                                                                            if (!unapply17.isEmpty()) {
                                                                                final Object r17 = unapply17.get();
                                                                                final scala.Option<P18> unapply18 = p18.unapply((Option<Object>)option18);
                                                                                if (!unapply18.isEmpty()) {
                                                                                    final Object r18 = unapply18.get();
                                                                                    final scala.Option<P19> unapply19 = p19.unapply((Option<Object>)option19);
                                                                                    if (!unapply19.isEmpty()) {
                                                                                        final Object r19 = unapply19.get();
                                                                                        final scala.Option<P20> unapply20 = p20.unapply((Option<Object>)option20);
                                                                                        if (!unapply20.isEmpty()) {
                                                                                            final Object r20 = unapply20.get();
                                                                                            return (Tuple20<P1, P2, P3, P4, P5, P6, P7, P8, P9, P10, P11, P12, P13, P14, P15, P16, P17, P18, P19, P20>)new Tuple20(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new ParameterErrorException((Seq<CallParam<?>>)Predef$.MODULE$.wrapRefArray((Object[])new CallParam[] { p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20 }));
    }
    
    public <T extends TileEntity> CallContext<T> copy(final T tile, final Object[] rawParams) {
        return new CallContext<T>(tile, rawParams);
    }
    
    public <T extends TileEntity> T copy$default$1() {
        return this.tile();
    }
    
    public <T extends TileEntity> Object[] copy$default$2() {
        return this.rawParams();
    }
    
    public String productPrefix() {
        return "CallContext";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.rawParams();
            case 0 -> this.tile();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CallContext;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CallContext) {
                final CallContext callContext = (CallContext)x$1;
                final TileEntity tile = this.tile();
                final TileEntity tile2 = callContext.tile();
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (tile == null) {
                            if (tile2 != null) {
                                break Label_0088;
                            }
                        }
                        else if (!tile.equals(tile2)) {
                            break Label_0088;
                        }
                        if (this.rawParams() == callContext.rawParams() && callContext.canEqual(this)) {
                            b = true;
                            break Label_0089;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public CallContext(final T tile, final Object[] rawParams) {
        this.tile = tile;
        this.rawParams = rawParams;
        Product$class.$init$((Product)this);
    }
}
