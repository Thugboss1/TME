// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import forestry.api.core.IErrorStateRegistry;
import forestry.api.core.IErrorState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001i:Q!\u0001\u0002\t\u00025\t1CR8sKN$(/_#se>\u00148\u000b^1uKNT!a\u0001\u0003\u0002\r\u0005\u0004\u0018.\u0019:z\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001!\tqq\"D\u0001\u0003\r\u0015\u0001\"\u0001#\u0001\u0012\u0005M1uN]3tiJLXI\u001d:peN#\u0018\r^3t'\ty!\u0003\u0005\u0002\u0014-5\tACC\u0001\u0016\u0003\u0015\u00198-\u00197b\u0013\t9BC\u0001\u0004B]f\u0014VM\u001a\u0005\u00063=!\tAG\u0001\u0007y%t\u0017\u000e\u001e \u0015\u00035Aq\u0001H\bC\u0002\u0013\u0005Q$A\u0006feJ|'o\u0015;bi\u0016\u001cX#\u0001\u0010\u0011\u0005}1S\"\u0001\u0011\u000b\u0005\u0005\u0012\u0013\u0001B2pe\u0016T!a\t\u0013\u0002\u0007\u0005\u0004\u0018NC\u0001&\u0003!1wN]3tiJL\u0018BA\u0014!\u0005MIUI\u001d:peN#\u0018\r^3SK\u001eL7\u000f\u001e:z\u0011\u0019Is\u0002)A\u0005=\u0005aQM\u001d:peN#\u0018\r^3tA!91f\u0004b\u0001\n\u0003a\u0013a\u00028p!><XM]\u000b\u0002[A\u0011qDL\u0005\u0003_\u0001\u00121\"S#se>\u00148\u000b^1uK\"1\u0011g\u0004Q\u0001\n5\n\u0001B\\8Q_^,'\u000f\t\u0005\bg=\u0011\r\u0011\"\u0001-\u0003)qwNU3egR|g.\u001a\u0005\u0007k=\u0001\u000b\u0011B\u0017\u0002\u00179|'+\u001a3ti>tW\r\t\u0005\bo=\u0011\r\u0011\"\u0001-\u0003A!\u0017n]1cY\u0016$'+\u001a3ti>tW\r\u0003\u0004:\u001f\u0001\u0006I!L\u0001\u0012I&\u001c\u0018M\u00197fIJ+Gm\u001d;p]\u0016\u0004\u0003")
public final class ForestryErrorStates
{
    public static IErrorState disabledRedstone() {
        return ForestryErrorStates$.MODULE$.disabledRedstone();
    }
    
    public static IErrorState noRedstone() {
        return ForestryErrorStates$.MODULE$.noRedstone();
    }
    
    public static IErrorState noPower() {
        return ForestryErrorStates$.MODULE$.noPower();
    }
    
    public static IErrorStateRegistry errorStates() {
        return ForestryErrorStates$.MODULE$.errorStates();
    }
}
