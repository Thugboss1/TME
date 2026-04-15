// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import net.bdew.lib.gui.GuiHandler;
import java.io.File;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015t!B\u0001\u0003\u0011\u0003Y\u0011AB\"p]\u001aLwM\u0003\u0002\u0004\t\u000511m\u001c8gS\u001eT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011aaQ8oM&<7CA\u0007\u0011!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u0019\te.\u001f*fM\")q#\u0004C\u00011\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\b55\u0011\r\u0011\"\u0001\u001c\u0003)9W/\u001b%b]\u0012dWM]\u000b\u00029A\u0011QDI\u0007\u0002=)\u0011q\u0004I\u0001\u0004OVL'BA\u0011\u0007\u0003\ra\u0017NY\u0005\u0003Gy\u0011!bR;j\u0011\u0006tG\r\\3s\u0011\u0019)S\u0002)A\u00059\u0005Yq-^5IC:$G.\u001a:!\u0011\u001d9S\u00021A\u0005\u0002!\nQB\\3j\u0003\u0012$7+Y7qY\u0016\u001cX#A\u0015\u0011\u0005EQ\u0013BA\u0016\u0013\u0005\u001d\u0011un\u001c7fC:Dq!L\u0007A\u0002\u0013\u0005a&A\toK&\fE\rZ*b[BdWm]0%KF$\"a\f\u001a\u0011\u0005E\u0001\u0014BA\u0019\u0013\u0005\u0011)f.\u001b;\t\u000fMb\u0013\u0011!a\u0001S\u0005\u0019\u0001\u0010J\u0019\t\rUj\u0001\u0015)\u0003*\u00039qW-[!eIN\u000bW\u000e\u001d7fg\u0002BqaN\u0007A\u0002\u0013\u0005\u0001&\u0001\u000foK&\fE\rZ'vi\u0006<WM\u001c)s_\u0012,8-\u001a:SK\u000eL\u0007/Z:\t\u000fej\u0001\u0019!C\u0001u\u0005\u0001c.Z5BI\u0012lU\u000f^1hK:\u0004&o\u001c3vG\u0016\u0014(+Z2ja\u0016\u001cx\fJ3r)\ty3\bC\u00044q\u0005\u0005\t\u0019A\u0015\t\ruj\u0001\u0015)\u0003*\u0003uqW-[!eI6+H/Y4f]B\u0013x\u000eZ;dKJ\u0014VmY5qKN\u0004\u0003bB \u000e\u0001\u0004%\t\u0001K\u0001\u0016]\u0016L\u0017\t\u001a3NkR\fGO]8o%\u0016\u001c\u0017\u000e]3t\u0011\u001d\tU\u00021A\u0005\u0002\t\u000b\u0011D\\3j\u0003\u0012$W*\u001e;biJ|gNU3dSB,7o\u0018\u0013fcR\u0011qf\u0011\u0005\bg\u0001\u000b\t\u00111\u0001*\u0011\u0019)U\u0002)Q\u0005S\u00051b.Z5BI\u0012lU\u000f^1ue>t'+Z2ja\u0016\u001c\b\u0005C\u0004H\u001b\u0001\u0007I\u0011\u0001\u0015\u0002)9,\u0017.\u00113e'\u0006l\u0007\u000f\\3s%\u0016\u001c\u0017\u000e]3t\u0011\u001dIU\u00021A\u0005\u0002)\u000b\u0001D\\3j\u0003\u0012$7+Y7qY\u0016\u0014(+Z2ja\u0016\u001cx\fJ3r)\ty3\nC\u00044\u0011\u0006\u0005\t\u0019A\u0015\t\r5k\u0001\u0015)\u0003*\u0003UqW-[!eIN\u000bW\u000e\u001d7feJ+7-\u001b9fg\u0002BqaT\u0007A\u0002\u0013\u0005\u0001&\u0001\foK&\fE\rZ%naJLg\u000e^3s%\u0016\u001c\u0017\u000e]3t\u0011\u001d\tV\u00021A\u0005\u0002I\u000b!D\\3j\u0003\u0012$\u0017*\u001c9sS:$XM\u001d*fG&\u0004Xm]0%KF$\"aL*\t\u000fM\u0002\u0016\u0011!a\u0001S!1Q+\u0004Q!\n%\nqC\\3j\u0003\u0012$\u0017*\u001c9sS:$XM\u001d*fG&\u0004Xm\u001d\u0011\t\u000f]k\u0001\u0019!C\u0001Q\u00051b.Z5BI\u0012,\u0005\u0010\u001e:bGR|'OU3dSB,7\u000fC\u0004Z\u001b\u0001\u0007I\u0011\u0001.\u000259,\u0017.\u00113e\u000bb$(/Y2u_J\u0014VmY5qKN|F%Z9\u0015\u0005=Z\u0006bB\u001aY\u0003\u0003\u0005\r!\u000b\u0005\u0007;6\u0001\u000b\u0015B\u0015\u0002/9,\u0017.\u00113e\u000bb$(/Y2u_J\u0014VmY5qKN\u0004\u0003bB0\u000e\u0001\u0004%\t\u0001K\u0001\u0017]\u0016L\u0017\t\u001a3MSF,\u0018NZ5feJ+7-\u001b9fg\"9\u0011-\u0004a\u0001\n\u0003\u0011\u0017A\u00078fS\u0006#G\rT5rk&4\u0017.\u001a:SK\u000eL\u0007/Z:`I\u0015\fHCA\u0018d\u0011\u001d\u0019\u0004-!AA\u0002%Ba!Z\u0007!B\u0013I\u0013a\u00068fS\u0006#G\rT5rk&4\u0017.\u001a:SK\u000eL\u0007/Z:!\u0011\u001d9W\u00021A\u0005\u0002!\nqC\\3j\u0003\u0012$'+\u001a9mS\u000e\fGo\u001c:SK\u000eL\u0007/Z:\t\u000f%l\u0001\u0019!C\u0001U\u0006Yb.Z5BI\u0012\u0014V\r\u001d7jG\u0006$xN\u001d*fG&\u0004Xm]0%KF$\"aL6\t\u000fMB\u0017\u0011!a\u0001S!1Q.\u0004Q!\n%\n\u0001D\\3j\u0003\u0012$'+\u001a9mS\u000e\fGo\u001c:SK\u000eL\u0007/Z:!\u0011\u001dyW\u00021A\u0005\u0002!\nqC\\3j\u0003\u0012$GK]1ogB|7/\u001a:SK\u000eL\u0007/Z:\t\u000fEl\u0001\u0019!C\u0001e\u0006Yb.Z5BI\u0012$&/\u00198ta>\u001cXM\u001d*fG&\u0004Xm]0%KF$\"aL:\t\u000fM\u0002\u0018\u0011!a\u0001S!1Q/\u0004Q!\n%\n\u0001D\\3j\u0003\u0012$GK]1ogB|7/\u001a:SK\u000eL\u0007/Z:!\u0011\u001d9X\u00021A\u0005\u0002a\fa\u0002]8xKJ\u001c\u0006n\\<V]&$8/F\u0001z!\tQx0D\u0001|\u0015\taX0\u0001\u0003mC:<'\"\u0001@\u0002\t)\fg/Y\u0005\u0004\u0003\u0003Y(AB*ue&tw\rC\u0005\u0002\u00065\u0001\r\u0011\"\u0001\u0002\b\u0005\u0011\u0002o\\<feNCwn^+oSR\u001cx\fJ3r)\ry\u0013\u0011\u0002\u0005\tg\u0005\r\u0011\u0011!a\u0001s\"9\u0011QB\u0007!B\u0013I\u0018a\u00049po\u0016\u00148\u000b[8x+:LGo\u001d\u0011\t\u0013\u0005EQ\u00021A\u0005\u0002\u0005M\u0011a\u00059po\u0016\u00148\u000b[8x\u001bVdG/\u001b9mS\u0016\u0014XCAA\u000b!\r\t\u0012qC\u0005\u0004\u00033\u0011\"!\u0002$m_\u0006$\b\"CA\u000f\u001b\u0001\u0007I\u0011AA\u0010\u0003]\u0001xn^3s'\"|w/T;mi&\u0004H.[3s?\u0012*\u0017\u000fF\u00020\u0003CA\u0011bMA\u000e\u0003\u0003\u0005\r!!\u0006\t\u0011\u0005\u0015R\u0002)Q\u0005\u0003+\tA\u0003]8xKJ\u001c\u0006n\\<Nk2$\u0018\u000e\u001d7jKJ\u0004\u0003\u0002CA\u0015\u001b\u0001\u0007I\u0011\u0001\u0015\u0002!I,g\u000eZ3s\u0005\u0016,WI\u001a4fGR\u001c\b\"CA\u0017\u001b\u0001\u0007I\u0011AA\u0018\u0003Q\u0011XM\u001c3fe\n+W-\u00124gK\u000e$8o\u0018\u0013fcR\u0019q&!\r\t\u0011M\nY#!AA\u0002%Bq!!\u000e\u000eA\u0003&\u0011&A\tsK:$WM\u001d\"fK\u00163g-Z2ug\u0002B\u0011\"!\u000f\u000e\u0001\u0004%\t!a\u000f\u0002%\t,W-\u00124gK\u000e$hI]3rk\u0016t7-_\u000b\u0003\u0003{\u00012!EA \u0013\r\t\tE\u0005\u0002\u0004\u0013:$\b\"CA#\u001b\u0001\u0007I\u0011AA$\u0003Y\u0011W-Z#gM\u0016\u001cGO\u0012:fcV,gnY=`I\u0015\fHcA\u0018\u0002J!I1'a\u0011\u0002\u0002\u0003\u0007\u0011Q\b\u0005\t\u0003\u001bj\u0001\u0015)\u0003\u0002>\u0005\u0019\"-Z3FM\u001a,7\r\u001e$sKF,XM\\2zA!9\u0011\u0011K\u0007\u0005\u0002\u0005M\u0013\u0001\u00027pC\u0012$2aLA+\u0011!\t9&a\u0014A\u0002\u0005e\u0013aA2gOB!\u00111LA1\u001b\t\tiFC\u0002\u0002`u\f!![8\n\t\u0005\r\u0014Q\f\u0002\u0005\r&dW\r")
public final class Config
{
    public static void load(final File cfg) {
        Config$.MODULE$.load(cfg);
    }
    
    public static void beeEffectFrequency_$eq(final int x$1) {
        Config$.MODULE$.beeEffectFrequency_$eq(x$1);
    }
    
    public static int beeEffectFrequency() {
        return Config$.MODULE$.beeEffectFrequency();
    }
    
    public static void renderBeeEffects_$eq(final boolean x$1) {
        Config$.MODULE$.renderBeeEffects_$eq(x$1);
    }
    
    public static boolean renderBeeEffects() {
        return Config$.MODULE$.renderBeeEffects();
    }
    
    public static void powerShowMultiplier_$eq(final float x$1) {
        Config$.MODULE$.powerShowMultiplier_$eq(x$1);
    }
    
    public static float powerShowMultiplier() {
        return Config$.MODULE$.powerShowMultiplier();
    }
    
    public static void powerShowUnits_$eq(final String x$1) {
        Config$.MODULE$.powerShowUnits_$eq(x$1);
    }
    
    public static String powerShowUnits() {
        return Config$.MODULE$.powerShowUnits();
    }
    
    public static void neiAddTransposerRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddTransposerRecipes_$eq(x$1);
    }
    
    public static boolean neiAddTransposerRecipes() {
        return Config$.MODULE$.neiAddTransposerRecipes();
    }
    
    public static void neiAddReplicatorRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddReplicatorRecipes_$eq(x$1);
    }
    
    public static boolean neiAddReplicatorRecipes() {
        return Config$.MODULE$.neiAddReplicatorRecipes();
    }
    
    public static void neiAddLiquifierRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddLiquifierRecipes_$eq(x$1);
    }
    
    public static boolean neiAddLiquifierRecipes() {
        return Config$.MODULE$.neiAddLiquifierRecipes();
    }
    
    public static void neiAddExtractorRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddExtractorRecipes_$eq(x$1);
    }
    
    public static boolean neiAddExtractorRecipes() {
        return Config$.MODULE$.neiAddExtractorRecipes();
    }
    
    public static void neiAddImprinterRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddImprinterRecipes_$eq(x$1);
    }
    
    public static boolean neiAddImprinterRecipes() {
        return Config$.MODULE$.neiAddImprinterRecipes();
    }
    
    public static void neiAddSamplerRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddSamplerRecipes_$eq(x$1);
    }
    
    public static boolean neiAddSamplerRecipes() {
        return Config$.MODULE$.neiAddSamplerRecipes();
    }
    
    public static void neiAddMutatronRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddMutatronRecipes_$eq(x$1);
    }
    
    public static boolean neiAddMutatronRecipes() {
        return Config$.MODULE$.neiAddMutatronRecipes();
    }
    
    public static void neiAddMutagenProducerRecipes_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddMutagenProducerRecipes_$eq(x$1);
    }
    
    public static boolean neiAddMutagenProducerRecipes() {
        return Config$.MODULE$.neiAddMutagenProducerRecipes();
    }
    
    public static void neiAddSamples_$eq(final boolean x$1) {
        Config$.MODULE$.neiAddSamples_$eq(x$1);
    }
    
    public static boolean neiAddSamples() {
        return Config$.MODULE$.neiAddSamples();
    }
    
    public static GuiHandler guiHandler() {
        return Config$.MODULE$.guiHandler();
    }
}
