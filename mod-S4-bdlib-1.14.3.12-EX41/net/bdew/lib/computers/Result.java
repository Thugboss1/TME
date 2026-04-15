// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.concurrent.Future;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Serializable;
import scala.Product;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0015EaaB\u0001\u0003!\u0003\r\nc\u0003\u0002\u0007%\u0016\u001cX\u000f\u001c;\u000b\u0005\r!\u0011!C2p[B,H/\u001a:t\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001\u0001\u0004\t\u0003\u001bAi\u0011A\u0004\u0006\u0002\u001f\u0005)1oY1mC&\u0011\u0011C\u0004\u0002\u0007\u0003:L(+\u001a4*'\u0001\u0019\"qWAx\u0003\u0017\u000b9c!>\u001d\u0007\u007f\u001aYB!\u0014\u0007\rQ)\u0002\u0012AC\u0004\u0005\u0011qU\u000f\u001c7\u0007\u000b\u0005\u0011\u0001\u0012\u0001\f\u0014\u0005Ua\u0001\"\u0002\r\u0016\t\u0003I\u0012A\u0002\u001fj]&$h\bF\u0001\u001b!\tYR#D\u0001\u0003\r\u0011iR\u0003\u0011\u0010\u0003\rI+7/\u00138u'\u0015aBb\b\u0011$!\tY\u0002\u0001\u0005\u0002\u000eC%\u0011!E\u0004\u0002\b!J|G-^2u!\tiA%\u0003\u0002&\u001d\ta1+\u001a:jC2L'0\u00192mK\"Aq\u0005\bBK\u0002\u0013\u0005\u0001&A\u0001w+\u0005I\u0003CA\u0007+\u0013\tYcBA\u0002J]RD\u0001\"\f\u000f\u0003\u0012\u0003\u0006I!K\u0001\u0003m\u0002BQ\u0001\u0007\u000f\u0005\u0002=\"\"\u0001\r\u001a\u0011\u0005EbR\"A\u000b\t\u000b\u001dr\u0003\u0019A\u0015\t\u000fQb\u0012\u0011!C\u0001k\u0005!1m\u001c9z)\t\u0001d\u0007C\u0004(gA\u0005\t\u0019A\u0015\t\u000fab\u0012\u0013!C\u0001s\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001\u001e+\u0005%Z4&\u0001\u001f\u0011\u0005u\u0012U\"\u0001 \u000b\u0005}\u0002\u0015!C;oG\",7m[3e\u0015\t\te\"\u0001\u0006b]:|G/\u0019;j_:L!a\u0011 \u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004F9\u0005\u0005I\u0011\t$\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u00059\u0005C\u0001%N\u001b\u0005I%B\u0001&L\u0003\u0011a\u0017M\\4\u000b\u00031\u000bAA[1wC&\u0011a*\u0013\u0002\u0007'R\u0014\u0018N\\4\t\u000fAc\u0012\u0011!C\u0001Q\u0005a\u0001O]8ek\u000e$\u0018I]5us\"9!\u000bHA\u0001\n\u0003\u0019\u0016A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003)^\u0003\"!D+\n\u0005Ys!aA!os\"9\u0001,UA\u0001\u0002\u0004I\u0013a\u0001=%c!9!\fHA\u0001\n\u0003Z\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003q\u00032!\u00181U\u001b\u0005q&BA0\u000f\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003Cz\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bGr\t\t\u0011\"\u0001e\u0003!\u0019\u0017M\\#rk\u0006dGCA3i!\tia-\u0003\u0002h\u001d\t9!i\\8mK\u0006t\u0007b\u0002-c\u0003\u0003\u0005\r\u0001\u0016\u0005\bUr\t\t\u0011\"\u0011l\u0003!A\u0017m\u001d5D_\u0012,G#A\u0015\t\u000f5d\u0012\u0011!C!]\u0006AAo\\*ue&tw\rF\u0001H\u0011\u001d\u0001H$!A\u0005BE\fa!Z9vC2\u001cHCA3s\u0011\u001dAv.!AA\u0002Q;q\u0001^\u000b\u0002\u0002#\u0005Q/\u0001\u0004SKNLe\u000e\u001e\t\u0003cY4q!H\u000b\u0002\u0002#\u0005qoE\u0002wq\u000e\u0002B!\u001f?*a5\t!P\u0003\u0002|\u001d\u00059!/\u001e8uS6,\u0017BA?{\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|g.\r\u0005\u00061Y$\ta \u000b\u0002k\"9QN^A\u0001\n\u000br\u0007\"CA\u0003m\u0006\u0005I\u0011QA\u0004\u0003\u0015\t\u0007\u000f\u001d7z)\r\u0001\u0014\u0011\u0002\u0005\u0007O\u0005\r\u0001\u0019A\u0015\t\u0013\u00055a/!A\u0005\u0002\u0006=\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003#\t9\u0002\u0005\u0003\u000e\u0003'I\u0013bAA\u000b\u001d\t1q\n\u001d;j_:D\u0011\"!\u0007\u0002\f\u0005\u0005\t\u0019\u0001\u0019\u0002\u0007a$\u0003\u0007C\u0005\u0002\u001eY\f\t\u0011\"\u0003\u0002 \u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t\t\u0003E\u0002I\u0003GI1!!\nJ\u0005\u0019y%M[3di\u001a1\u0011\u0011F\u000bA\u0003W\u0011\u0001BU3t\r2|\u0017\r^\n\u0007\u0003Oaq\u0004I\u0012\t\u0015\u001d\n9C!f\u0001\n\u0003\ty#\u0006\u0002\u00022A\u0019Q\"a\r\n\u0007\u0005UbBA\u0003GY>\fG\u000f\u0003\u0006.\u0003O\u0011\t\u0012)A\u0005\u0003cAq\u0001GA\u0014\t\u0003\tY\u0004\u0006\u0003\u0002>\u0005}\u0002cA\u0019\u0002(!9q%!\u000fA\u0002\u0005E\u0002\"\u0003\u001b\u0002(\u0005\u0005I\u0011AA\")\u0011\ti$!\u0012\t\u0013\u001d\n\t\u0005%AA\u0002\u0005E\u0002\"\u0003\u001d\u0002(E\u0005I\u0011AA%+\t\tYEK\u0002\u00022mB\u0001\"RA\u0014\u0003\u0003%\tE\u0012\u0005\t!\u0006\u001d\u0012\u0011!C\u0001Q!I!+a\n\u0002\u0002\u0013\u0005\u00111\u000b\u000b\u0004)\u0006U\u0003\u0002\u0003-\u0002R\u0005\u0005\t\u0019A\u0015\t\u0011i\u000b9#!A\u0005BmC\u0011bYA\u0014\u0003\u0003%\t!a\u0017\u0015\u0007\u0015\fi\u0006\u0003\u0005Y\u00033\n\t\u00111\u0001U\u0011!Q\u0017qEA\u0001\n\u0003Z\u0007\u0002C7\u0002(\u0005\u0005I\u0011\t8\t\u0013A\f9#!A\u0005B\u0005\u0015DcA3\u0002h!A\u0001,a\u0019\u0002\u0002\u0003\u0007AkB\u0005\u0002lU\t\t\u0011#\u0001\u0002n\u0005A!+Z:GY>\fG\u000fE\u00022\u0003_2\u0011\"!\u000b\u0016\u0003\u0003E\t!!\u001d\u0014\u000b\u0005=\u00141O\u0012\u0011\red\u0018\u0011GA\u001f\u0011\u001dA\u0012q\u000eC\u0001\u0003o\"\"!!\u001c\t\u00115\fy'!A\u0005F9D!\"!\u0002\u0002p\u0005\u0005I\u0011QA?)\u0011\ti$a \t\u000f\u001d\nY\b1\u0001\u00022!Q\u0011QBA8\u0003\u0003%\t)a!\u0015\t\u0005\u0015\u0015q\u0011\t\u0006\u001b\u0005M\u0011\u0011\u0007\u0005\u000b\u00033\t\t)!AA\u0002\u0005u\u0002BCA\u000f\u0003_\n\t\u0011\"\u0003\u0002 \u00191\u0011QR\u000bA\u0003\u001f\u0013\u0011BU3t\t>,(\r\\3\u0014\r\u0005-Eb\b\u0011$\u0011)9\u00131\u0012BK\u0002\u0013\u0005\u00111S\u000b\u0003\u0003+\u00032!DAL\u0013\r\tIJ\u0004\u0002\u0007\t>,(\r\\3\t\u00155\nYI!E!\u0002\u0013\t)\nC\u0004\u0019\u0003\u0017#\t!a(\u0015\t\u0005\u0005\u00161\u0015\t\u0004c\u0005-\u0005bB\u0014\u0002\u001e\u0002\u0007\u0011Q\u0013\u0005\ni\u0005-\u0015\u0011!C\u0001\u0003O#B!!)\u0002*\"Iq%!*\u0011\u0002\u0003\u0007\u0011Q\u0013\u0005\nq\u0005-\u0015\u0013!C\u0001\u0003[+\"!a,+\u0007\u0005U5\b\u0003\u0005F\u0003\u0017\u000b\t\u0011\"\u0011G\u0011!\u0001\u00161RA\u0001\n\u0003A\u0003\"\u0003*\u0002\f\u0006\u0005I\u0011AA\\)\r!\u0016\u0011\u0018\u0005\t1\u0006U\u0016\u0011!a\u0001S!A!,a#\u0002\u0002\u0013\u00053\fC\u0005d\u0003\u0017\u000b\t\u0011\"\u0001\u0002@R\u0019Q-!1\t\u0011a\u000bi,!AA\u0002QC\u0001B[AF\u0003\u0003%\te\u001b\u0005\t[\u0006-\u0015\u0011!C!]\"I\u0001/a#\u0002\u0002\u0013\u0005\u0013\u0011\u001a\u000b\u0004K\u0006-\u0007\u0002\u0003-\u0002H\u0006\u0005\t\u0019\u0001+\b\u0013\u0005=W#!A\t\u0002\u0005E\u0017!\u0003*fg\u0012{WO\u00197f!\r\t\u00141\u001b\u0004\n\u0003\u001b+\u0012\u0011!E\u0001\u0003+\u001cR!a5\u0002X\u000e\u0002b!\u001f?\u0002\u0016\u0006\u0005\u0006b\u0002\r\u0002T\u0012\u0005\u00111\u001c\u000b\u0003\u0003#D\u0001\"\\Aj\u0003\u0003%)E\u001c\u0005\u000b\u0003\u000b\t\u0019.!A\u0005\u0002\u0006\u0005H\u0003BAQ\u0003GDqaJAp\u0001\u0004\t)\n\u0003\u0006\u0002\u000e\u0005M\u0017\u0011!CA\u0003O$B!!;\u0002lB)Q\"a\u0005\u0002\u0016\"Q\u0011\u0011DAs\u0003\u0003\u0005\r!!)\t\u0015\u0005u\u00111[A\u0001\n\u0013\tyB\u0002\u0004\u0002rV\u0001\u00151\u001f\u0002\u000b%\u0016\u001c(i\\8mK\u0006t7CBAx\u0019}\u00013\u0005\u0003\u0006(\u0003_\u0014)\u001a!C\u0001\u0003o,\u0012!\u001a\u0005\n[\u0005=(\u0011#Q\u0001\n\u0015Dq\u0001GAx\t\u0003\ti\u0010\u0006\u0003\u0002\u0000\n\u0005\u0001cA\u0019\u0002p\"1q%a?A\u0002\u0015D\u0011\u0002NAx\u0003\u0003%\tA!\u0002\u0015\t\u0005}(q\u0001\u0005\tO\t\r\u0001\u0013!a\u0001K\"I\u0001(a<\u0012\u0002\u0013\u0005!1B\u000b\u0003\u0005\u001bQ#!Z\u001e\t\u0011\u0015\u000by/!A\u0005B\u0019C\u0001\u0002UAx\u0003\u0003%\t\u0001\u000b\u0005\n%\u0006=\u0018\u0011!C\u0001\u0005+!2\u0001\u0016B\f\u0011!A&1CA\u0001\u0002\u0004I\u0003\u0002\u0003.\u0002p\u0006\u0005I\u0011I.\t\u0013\r\fy/!A\u0005\u0002\tuAcA3\u0003 !A\u0001La\u0007\u0002\u0002\u0003\u0007A\u000b\u0003\u0005k\u0003_\f\t\u0011\"\u0011l\u0011!i\u0017q^A\u0001\n\u0003r\u0007\"\u00039\u0002p\u0006\u0005I\u0011\tB\u0014)\r)'\u0011\u0006\u0005\t1\n\u0015\u0012\u0011!a\u0001)\u001eI!QF\u000b\u0002\u0002#\u0005!qF\u0001\u000b%\u0016\u001c(i\\8mK\u0006t\u0007cA\u0019\u00032\u0019I\u0011\u0011_\u000b\u0002\u0002#\u0005!1G\n\u0006\u0005c\u0011)d\t\t\u0006sr,\u0017q \u0005\b1\tEB\u0011\u0001B\u001d)\t\u0011y\u0003\u0003\u0005n\u0005c\t\t\u0011\"\u0012o\u0011)\t)A!\r\u0002\u0002\u0013\u0005%q\b\u000b\u0005\u0003\u007f\u0014\t\u0005\u0003\u0004(\u0005{\u0001\r!\u001a\u0005\u000b\u0003\u001b\u0011\t$!A\u0005\u0002\n\u0015C\u0003\u0002B$\u0005\u0013\u0002B!DA\nK\"Q\u0011\u0011\u0004B\"\u0003\u0003\u0005\r!a@\t\u0015\u0005u!\u0011GA\u0001\n\u0013\tyB\u0002\u0004\u0003PU\u0001%\u0011\u000b\u0002\n%\u0016\u001c8\u000b\u001e:j]\u001e\u001cbA!\u0014\r?\u0001\u001a\u0003BC\u0014\u0003N\tU\r\u0011\"\u0001\u0003VU\u0011!q\u000b\t\u0005\u00053\u0012yFD\u0002\u000e\u00057J1A!\u0018\u000f\u0003\u0019\u0001&/\u001a3fM&\u0019aJ!\u0019\u000b\u0007\tuc\u0002\u0003\u0006.\u0005\u001b\u0012\t\u0012)A\u0005\u0005/Bq\u0001\u0007B'\t\u0003\u00119\u0007\u0006\u0003\u0003j\t-\u0004cA\u0019\u0003N!9qE!\u001aA\u0002\t]\u0003\"\u0003\u001b\u0003N\u0005\u0005I\u0011\u0001B8)\u0011\u0011IG!\u001d\t\u0013\u001d\u0012i\u0007%AA\u0002\t]\u0003\"\u0003\u001d\u0003NE\u0005I\u0011\u0001B;+\t\u00119HK\u0002\u0003XmB\u0001\"\u0012B'\u0003\u0003%\tE\u0012\u0005\t!\n5\u0013\u0011!C\u0001Q!I!K!\u0014\u0002\u0002\u0013\u0005!q\u0010\u000b\u0004)\n\u0005\u0005\u0002\u0003-\u0003~\u0005\u0005\t\u0019A\u0015\t\u0011i\u0013i%!A\u0005BmC\u0011b\u0019B'\u0003\u0003%\tAa\"\u0015\u0007\u0015\u0014I\t\u0003\u0005Y\u0005\u000b\u000b\t\u00111\u0001U\u0011!Q'QJA\u0001\n\u0003Z\u0007\u0002C7\u0003N\u0005\u0005I\u0011\t8\t\u0013A\u0014i%!A\u0005B\tEEcA3\u0003\u0014\"A\u0001La$\u0002\u0002\u0003\u0007AkB\u0005\u0003\u0018V\t\t\u0011#\u0001\u0003\u001a\u0006I!+Z:TiJLgn\u001a\t\u0004c\tme!\u0003B(+\u0005\u0005\t\u0012\u0001BO'\u0015\u0011YJa($!\u0019IHPa\u0016\u0003j!9\u0001Da'\u0005\u0002\t\rFC\u0001BM\u0011!i'1TA\u0001\n\u000br\u0007BCA\u0003\u00057\u000b\t\u0011\"!\u0003*R!!\u0011\u000eBV\u0011\u001d9#q\u0015a\u0001\u0005/B!\"!\u0004\u0003\u001c\u0006\u0005I\u0011\u0011BX)\u0011\u0011\tLa-\u0011\u000b5\t\u0019Ba\u0016\t\u0015\u0005e!QVA\u0001\u0002\u0004\u0011I\u0007\u0003\u0006\u0002\u001e\tm\u0015\u0011!C\u0005\u0003?1aA!/\u0016\u0001\nm&\u0001\u0003*fg\u0006\u0013(/Y=\u0014\r\t]Fb\b\u0011$\u0011)9#q\u0017BK\u0002\u0013\u0005!qX\u000b\u0003\u0005\u0003\u0004B!\u0004Bb?%\u0019!Q\u0019\b\u0003\u000b\u0005\u0013(/Y=\t\u00155\u00129L!E!\u0002\u0013\u0011\t\rC\u0004\u0019\u0005o#\tAa3\u0015\t\t5'q\u001a\t\u0004c\t]\u0006bB\u0014\u0003J\u0002\u0007!\u0011\u0019\u0005\ni\t]\u0016\u0011!C\u0001\u0005'$BA!4\u0003V\"IqE!5\u0011\u0002\u0003\u0007!\u0011\u0019\u0005\nq\t]\u0016\u0013!C\u0001\u00053,\"Aa7+\u0007\t\u00057\b\u0003\u0005F\u0005o\u000b\t\u0011\"\u0011G\u0011!\u0001&qWA\u0001\n\u0003A\u0003\"\u0003*\u00038\u0006\u0005I\u0011\u0001Br)\r!&Q\u001d\u0005\t1\n\u0005\u0018\u0011!a\u0001S!A!La.\u0002\u0002\u0013\u00053\fC\u0005d\u0005o\u000b\t\u0011\"\u0001\u0003lR\u0019QM!<\t\u0011a\u0013I/!AA\u0002QC\u0001B\u001bB\\\u0003\u0003%\te\u001b\u0005\t[\n]\u0016\u0011!C!]\"I\u0001Oa.\u0002\u0002\u0013\u0005#Q\u001f\u000b\u0004K\n]\b\u0002\u0003-\u0003t\u0006\u0005\t\u0019\u0001+\b\u0013\tmX#!A\t\u0002\tu\u0018\u0001\u0003*fg\u0006\u0013(/Y=\u0011\u0007E\u0012yPB\u0005\u0003:V\t\t\u0011#\u0001\u0004\u0002M)!q`B\u0002GA1\u0011\u0010 Ba\u0005\u001bDq\u0001\u0007B\u0000\t\u0003\u00199\u0001\u0006\u0002\u0003~\"AQNa@\u0002\u0002\u0013\u0015c\u000e\u0003\u0006\u0002\u0006\t}\u0018\u0011!CA\u0007\u001b!BA!4\u0004\u0010!9qea\u0003A\u0002\t\u0005\u0007BCA\u0007\u0005\u007f\f\t\u0011\"!\u0004\u0014Q!1QCB\f!\u0015i\u00111\u0003Ba\u0011)\tIb!\u0005\u0002\u0002\u0003\u0007!Q\u001a\u0005\u000b\u0003;\u0011y0!A\u0005\n\u0005}aABB\u000f+\u0001\u001byB\u0001\u0004SKNl\u0015\r]\n\u0007\u00077aq\u0004I\u0012\t\u0015\u001d\u001aYB!f\u0001\n\u0003\u0019\u0019#\u0006\u0002\u0004&A9!\u0011LB\u0014\u0005/z\u0012\u0002BB\u0015\u0005C\u00121!T1q\u0011)i31\u0004B\tB\u0003%1Q\u0005\u0005\b1\rmA\u0011AB\u0018)\u0011\u0019\tda\r\u0011\u0007E\u001aY\u0002C\u0004(\u0007[\u0001\ra!\n\t\u0013Q\u001aY\"!A\u0005\u0002\r]B\u0003BB\u0019\u0007sA\u0011bJB\u001b!\u0003\u0005\ra!\n\t\u0013a\u001aY\"%A\u0005\u0002\ruRCAB U\r\u0019)c\u000f\u0005\t\u000b\u000em\u0011\u0011!C!\r\"A\u0001ka\u0007\u0002\u0002\u0013\u0005\u0001\u0006C\u0005S\u00077\t\t\u0011\"\u0001\u0004HQ\u0019Ak!\u0013\t\u0011a\u001b)%!AA\u0002%B\u0001BWB\u000e\u0003\u0003%\te\u0017\u0005\nG\u000em\u0011\u0011!C\u0001\u0007\u001f\"2!ZB)\u0011!A6QJA\u0001\u0002\u0004!\u0006\u0002\u00036\u0004\u001c\u0005\u0005I\u0011I6\t\u00115\u001cY\"!A\u0005B9D\u0011\u0002]B\u000e\u0003\u0003%\te!\u0017\u0015\u0007\u0015\u001cY\u0006\u0003\u0005Y\u0007/\n\t\u00111\u0001U\u000f%\u0019y&FA\u0001\u0012\u0003\u0019\t'\u0001\u0004SKNl\u0015\r\u001d\t\u0004c\r\rd!CB\u000f+\u0005\u0005\t\u0012AB3'\u0015\u0019\u0019ga\u001a$!\u0019IHp!\n\u00042!9\u0001da\u0019\u0005\u0002\r-DCAB1\u0011!i71MA\u0001\n\u000br\u0007BCA\u0003\u0007G\n\t\u0011\"!\u0004rQ!1\u0011GB:\u0011\u001d93q\u000ea\u0001\u0007KA!\"!\u0004\u0004d\u0005\u0005I\u0011QB<)\u0011\u0019Iha\u001f\u0011\u000b5\t\u0019b!\n\t\u0015\u0005e1QOA\u0001\u0002\u0004\u0019\t\u0004\u0003\u0006\u0002\u001e\r\r\u0014\u0011!C\u0005\u0003?1aa!!\u0016\u0001\u000e\r%a\u0002*fg2K7\u000f^\n\u0007\u0007\u007fbq\u0004I\u0012\t\u0015\u001d\u001ayH!f\u0001\n\u0003\u00199)\u0006\u0002\u0004\nB)11RBN?9!1QRBL\u001d\u0011\u0019yi!&\u000e\u0005\rE%bABJ\u0015\u00051AH]8pizJ\u0011aD\u0005\u0004\u00073s\u0011a\u00029bG.\fw-Z\u0005\u0005\u0007;\u001byJ\u0001\u0003MSN$(bABM\u001d!QQfa \u0003\u0012\u0003\u0006Ia!#\t\u000fa\u0019y\b\"\u0001\u0004&R!1qUBU!\r\t4q\u0010\u0005\bO\r\r\u0006\u0019ABE\u0011%!4qPA\u0001\n\u0003\u0019i\u000b\u0006\u0003\u0004(\u000e=\u0006\"C\u0014\u0004,B\u0005\t\u0019ABE\u0011%A4qPI\u0001\n\u0003\u0019\u0019,\u0006\u0002\u00046*\u001a1\u0011R\u001e\t\u0011\u0015\u001by(!A\u0005B\u0019C\u0001\u0002UB@\u0003\u0003%\t\u0001\u000b\u0005\n%\u000e}\u0014\u0011!C\u0001\u0007{#2\u0001VB`\u0011!A61XA\u0001\u0002\u0004I\u0003\u0002\u0003.\u0004\u0000\u0005\u0005I\u0011I.\t\u0013\r\u001cy(!A\u0005\u0002\r\u0015GcA3\u0004H\"A\u0001la1\u0002\u0002\u0003\u0007A\u000b\u0003\u0005k\u0007\u007f\n\t\u0011\"\u0011l\u0011!i7qPA\u0001\n\u0003r\u0007\"\u00039\u0004\u0000\u0005\u0005I\u0011IBh)\r)7\u0011\u001b\u0005\t1\u000e5\u0017\u0011!a\u0001)\u001eI1Q[\u000b\u0002\u0002#\u00051q[\u0001\b%\u0016\u001cH*[:u!\r\t4\u0011\u001c\u0004\n\u0007\u0003+\u0012\u0011!E\u0001\u00077\u001cRa!7\u0004^\u000e\u0002b!\u001f?\u0004\n\u000e\u001d\u0006b\u0002\r\u0004Z\u0012\u00051\u0011\u001d\u000b\u0003\u0007/D\u0001\"\\Bm\u0003\u0003%)E\u001c\u0005\u000b\u0003\u000b\u0019I.!A\u0005\u0002\u000e\u001dH\u0003BBT\u0007SDqaJBs\u0001\u0004\u0019I\t\u0003\u0006\u0002\u000e\re\u0017\u0011!CA\u0007[$Baa<\u0004rB)Q\"a\u0005\u0004\n\"Q\u0011\u0011DBv\u0003\u0003\u0005\raa*\t\u0015\u0005u1\u0011\\A\u0001\n\u0013\tyB\u0002\u0004\u0004xV\u00015\u0011 \u0002\n%\u0016\u001ch)\u001e;ve\u0016\u001cba!>\r?\u0001\u001a\u0003bCB\u007f\u0007k\u0014)\u001a!C\u0001\u0007\u007f\f\u0011AZ\u000b\u0003\t\u0003\u0001R\u0001b\u0001\u0005\n}i!\u0001\"\u0002\u000b\u0007\u0011\u001da\"\u0001\u0006d_:\u001cWO\u001d:f]RLA\u0001b\u0003\u0005\u0006\t1a)\u001e;ve\u0016D1\u0002b\u0004\u0004v\nE\t\u0015!\u0003\u0005\u0002\u0005\u0011a\r\t\u0005\b1\rUH\u0011\u0001C\n)\u0011!)\u0002b\u0006\u0011\u0007E\u001a)\u0010\u0003\u0005\u0004~\u0012E\u0001\u0019\u0001C\u0001\u0011%!4Q_A\u0001\n\u0003!Y\u0002\u0006\u0003\u0005\u0016\u0011u\u0001BCB\u007f\t3\u0001\n\u00111\u0001\u0005\u0002!I\u0001h!>\u0012\u0002\u0013\u0005A\u0011E\u000b\u0003\tGQ3\u0001\"\u0001<\u0011!)5Q_A\u0001\n\u00032\u0005\u0002\u0003)\u0004v\u0006\u0005I\u0011\u0001\u0015\t\u0013I\u001b)0!A\u0005\u0002\u0011-Bc\u0001+\u0005.!A\u0001\f\"\u000b\u0002\u0002\u0003\u0007\u0011\u0006\u0003\u0005[\u0007k\f\t\u0011\"\u0011\\\u0011%\u00197Q_A\u0001\n\u0003!\u0019\u0004F\u0002f\tkA\u0001\u0002\u0017C\u0019\u0003\u0003\u0005\r\u0001\u0016\u0005\tU\u000eU\u0018\u0011!C!W\"AQn!>\u0002\u0002\u0013\u0005c\u000eC\u0005q\u0007k\f\t\u0011\"\u0011\u0005>Q\u0019Q\rb\u0010\t\u0011a#Y$!AA\u0002Q;\u0011\u0002b\u0011\u0016\u0003\u0003E\t\u0001\"\u0012\u0002\u0013I+7OR;ukJ,\u0007cA\u0019\u0005H\u0019I1q_\u000b\u0002\u0002#\u0005A\u0011J\n\u0006\t\u000f\"Ye\t\t\u0007sr$\t\u0001\"\u0006\t\u000fa!9\u0005\"\u0001\u0005PQ\u0011AQ\t\u0005\t[\u0012\u001d\u0013\u0011!C#]\"Q\u0011Q\u0001C$\u0003\u0003%\t\t\"\u0016\u0015\t\u0011UAq\u000b\u0005\t\u0007{$\u0019\u00061\u0001\u0005\u0002!Q\u0011Q\u0002C$\u0003\u0003%\t\tb\u0017\u0015\t\u0011uCq\f\t\u0006\u001b\u0005MA\u0011\u0001\u0005\u000b\u00033!I&!AA\u0002\u0011U\u0001BCA\u000f\t\u000f\n\t\u0011\"\u0003\u0002 \u001d9AQM\u000b\t\u0002\u0011\u001d\u0014\u0001\u0002(vY2\u0004\"!M\n\t\u000f\u0005\u0015Q\u0003\"\u0001\u0005lQ\u0019q\u0004\"\u001c\t\r\u001d\"I\u00071\u0001 \u0011\u001d\t)!\u0006C\u0001\tc*B\u0001b\u001d\u0005\u0004R!AQ\u000fCH)\u0011\u00199\u000bb\u001e\t\u0011\ruHq\u000ea\u0002\ts\u0002b!\u0004C>\t\u007fz\u0012b\u0001C?\u001d\tIa)\u001e8di&|g.\r\t\u0005\t\u0003#\u0019\t\u0004\u0001\u0005\u0011\u0011\u0015Eq\u000eb\u0001\t\u000f\u0013\u0011\u0001V\t\u0004\t\u0013#\u0006cA\u0007\u0005\f&\u0019AQ\u0012\b\u0003\u000f9{G\u000f[5oO\"9q\u0005b\u001cA\u0002\u0011E\u0005CBBF\u00077#y\bC\u0004\u0002\u0006U!\t\u0001\"&\u0016\t\u0011]E\u0011\u0015\u000b\u0005\t3#\u0019\u000b\u0006\u0003\u00042\u0011m\u0005\u0002CB\u007f\t'\u0003\u001d\u0001\"(\u0011\r5!Y\bb( !\u0011!\t\t\")\u0005\u0011\u0011\u0015E1\u0013b\u0001\t\u000fCqa\nCJ\u0001\u0004!)\u000b\u0005\u0005\u0003Z\r\u001d\"q\u000bCP\u0011\u001d!I+\u0006C\u0001\tW\u000bA\u0001T5tiR\u0019q\u0004\",\t\u0011\u0011=Fq\u0015a\u0001\tc\u000bAA^1mgB!Q\u0002b- \u0013\r!)L\u0004\u0002\u000byI,\u0007/Z1uK\u0012t\u0004b\u0002C]+\u0011\u0005A1X\u0001\u0004\u001b\u0006\u0004HcA\u0010\u0005>\"AAq\u0016C\\\u0001\u0004!y\fE\u0003\u000e\tg#\t\r\u0005\u0004\u000e\t\u0007\u00149fH\u0005\u0004\t\u000bt!A\u0002+va2,'\u0007C\u0004\u0005JV!\u0019\u0001b3\u0002\rI,7/\u00138u)\ryBQ\u001a\u0005\u0007O\u0011\u001d\u0007\u0019A\u0015\t\u000f\u0011EW\u0003b\u0001\u0005T\u0006A!/Z:GY>\fG\u000fF\u0002 \t+Dqa\nCh\u0001\u0004\t\t\u0004C\u0004\u0005ZV!\u0019\u0001b7\u0002\u0013I,7\u000fR8vE2,GcA\u0010\u0005^\"9q\u0005b6A\u0002\u0005U\u0005b\u0002Cq+\u0011\rA1]\u0001\u000be\u0016\u001c(i\\8mK\u0006tGcA\u0010\u0005f\"1q\u0005b8A\u0002\u0015Dq\u0001\";\u0016\t\u0007!Y/A\u0005sKN\u001cFO]5oOR\u0019q\u0004\"<\t\u000f\u001d\"9\u000f1\u0001\u0003X!9A\u0011_\u000b\u0005\u0004\u0011M\u0018A\u0002:fg6\u000b\u0007\u000fF\u0002 \tkDqa\nCx\u0001\u0004\u0019)\u0003C\u0004\u0005zV!\u0019\u0001b?\u0002\u000fI,7\u000fT5tiR\u0019q\u0004\"@\t\u000f\u001d\"9\u00101\u0001\u0004\n\"9Q\u0011A\u000b\u0005\u0004\u0015\r\u0011!\u0003:fg\u001a+H/\u001e:f)\ryRQ\u0001\u0005\bO\u0011}\b\u0019\u0001C\u0001'\r\u0019Bb\b\u0005\u00071M!\t!b\u0003\u0015\u0005\u0011\u001dtABC\b\u0005!\u0005!$\u0001\u0004SKN,H\u000e\u001e")
public interface Result
{
    public static class ResInt implements Result, Product, Serializable
    {
        private final int v;
        
        public int v() {
            return this.v;
        }
        
        public ResInt copy(final int v) {
            return new ResInt(v);
        }
        
        public int copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResInt";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return BoxesRunTime.boxToInteger(this.v());
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResInt;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(-889275714, this.v()), 1);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof ResInt) {
                    final ResInt resInt = (ResInt)x$1;
                    if (this.v() == resInt.v() && resInt.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public ResInt(final int v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResFloat implements Result, Product, Serializable
    {
        private final float v;
        
        public float v() {
            return this.v;
        }
        
        public ResFloat copy(final float v) {
            return new ResFloat(v);
        }
        
        public float copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResFloat";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return BoxesRunTime.boxToFloat(this.v());
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResFloat;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(-889275714, Statics.floatHash(this.v())), 1);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof ResFloat) {
                    final ResFloat resFloat = (ResFloat)x$1;
                    if (this.v() == resFloat.v() && resFloat.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public ResFloat(final float v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResDouble implements Result, Product, Serializable
    {
        private final double v;
        
        public double v() {
            return this.v;
        }
        
        public ResDouble copy(final double v) {
            return new ResDouble(v);
        }
        
        public double copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResDouble";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return BoxesRunTime.boxToDouble(this.v());
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResDouble;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(-889275714, Statics.doubleHash(this.v())), 1);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof ResDouble) {
                    final ResDouble resDouble = (ResDouble)x$1;
                    if (this.v() == resDouble.v() && resDouble.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public ResDouble(final double v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResBoolean implements Result, Product, Serializable
    {
        private final boolean v;
        
        public boolean v() {
            return this.v;
        }
        
        public ResBoolean copy(final boolean v) {
            return new ResBoolean(v);
        }
        
        public boolean copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResBoolean";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return BoxesRunTime.boxToBoolean(this.v());
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResBoolean;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(-889275714, this.v() ? 1231 : 1237), 1);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof ResBoolean) {
                    final ResBoolean resBoolean = (ResBoolean)x$1;
                    if (this.v() == resBoolean.v() && resBoolean.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public ResBoolean(final boolean v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResString implements Result, Product, Serializable
    {
        private final String v;
        
        public String v() {
            return this.v;
        }
        
        public ResString copy(final String v) {
            return new ResString(v);
        }
        
        public String copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResString";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.v();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResString;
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
                if (x$1 instanceof ResString) {
                    final ResString resString = (ResString)x$1;
                    final String v = this.v();
                    final String v2 = resString.v();
                    boolean b = false;
                    Label_0077: {
                        Label_0076: {
                            if (v == null) {
                                if (v2 != null) {
                                    break Label_0076;
                                }
                            }
                            else if (!v.equals(v2)) {
                                break Label_0076;
                            }
                            if (resString.canEqual(this)) {
                                b = true;
                                break Label_0077;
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
        
        public ResString(final String v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResArray implements Result, Product, Serializable
    {
        private final Result[] v;
        
        public Result[] v() {
            return this.v;
        }
        
        public ResArray copy(final Result[] v) {
            return new ResArray(v);
        }
        
        public Result[] copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResArray";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.v();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResArray;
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
                if (x$1 instanceof ResArray) {
                    final ResArray resArray = (ResArray)x$1;
                    if (this.v() == resArray.v() && resArray.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public ResArray(final Result[] v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResMap implements Result, Product, Serializable
    {
        private final Map<String, Result> v;
        
        public Map<String, Result> v() {
            return this.v;
        }
        
        public ResMap copy(final Map<String, Result> v) {
            return new ResMap(v);
        }
        
        public Map<String, Result> copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResMap";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.v();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResMap;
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
                if (x$1 instanceof ResMap) {
                    final ResMap resMap = (ResMap)x$1;
                    final Map<String, Result> v = this.v();
                    final Map<String, Result> v2 = resMap.v();
                    boolean b = false;
                    Label_0077: {
                        Label_0076: {
                            if (v == null) {
                                if (v2 != null) {
                                    break Label_0076;
                                }
                            }
                            else if (!v.equals(v2)) {
                                break Label_0076;
                            }
                            if (resMap.canEqual(this)) {
                                b = true;
                                break Label_0077;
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
        
        public ResMap(final Map<String, Result> v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResList implements Result, Product, Serializable
    {
        private final List<Result> v;
        
        public List<Result> v() {
            return this.v;
        }
        
        public ResList copy(final List<Result> v) {
            return new ResList(v);
        }
        
        public List<Result> copy$default$1() {
            return this.v();
        }
        
        public String productPrefix() {
            return "ResList";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.v();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResList;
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
                if (x$1 instanceof ResList) {
                    final ResList list = (ResList)x$1;
                    final List<Result> v = this.v();
                    final List<Result> v2 = list.v();
                    boolean b = false;
                    Label_0077: {
                        Label_0076: {
                            if (v == null) {
                                if (v2 != null) {
                                    break Label_0076;
                                }
                            }
                            else if (!v.equals(v2)) {
                                break Label_0076;
                            }
                            if (list.canEqual(this)) {
                                b = true;
                                break Label_0077;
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
        
        public ResList(final List<Result> v) {
            this.v = v;
            Product$class.$init$((Product)this);
        }
    }
    
    public static class ResFuture implements Result, Product, Serializable
    {
        private final Future<Result> f;
        
        public Future<Result> f() {
            return this.f;
        }
        
        public ResFuture copy(final Future<Result> f) {
            return new ResFuture(f);
        }
        
        public Future<Result> copy$default$1() {
            return this.f();
        }
        
        public String productPrefix() {
            return "ResFuture";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.f();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof ResFuture;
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
                if (x$1 instanceof ResFuture) {
                    final ResFuture resFuture = (ResFuture)x$1;
                    final Future<Result> f = this.f();
                    final Future<Result> f2 = resFuture.f();
                    boolean b = false;
                    Label_0077: {
                        Label_0076: {
                            if (f == null) {
                                if (f2 != null) {
                                    break Label_0076;
                                }
                            }
                            else if (!f.equals(f2)) {
                                break Label_0076;
                            }
                            if (resFuture.canEqual(this)) {
                                b = true;
                                break Label_0077;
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
        
        public ResFuture(final Future<Result> f) {
            this.f = f;
            Product$class.$init$((Product)this);
        }
    }
}
