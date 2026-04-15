// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mutatron;

import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.config.BlockManager;
import net.bdew.gendustry.api.EnumMutationSetting;
import scala.collection.immutable.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005Mr!B\u0001\u0003\u0011\u0003i\u0011aD'bG\"Lg.Z'vi\u0006$(o\u001c8\u000b\u0005\r!\u0011\u0001C7vi\u0006$(o\u001c8\u000b\u0005\u00151\u0011\u0001C7bG\"Lg.Z:\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0011\u00059yQ\"\u0001\u0002\u0007\u000bA\u0011\u0001\u0012A\t\u0003\u001f5\u000b7\r[5oK6+H/\u0019;s_:\u001cBa\u0004\n\u001eGA\u00191\u0003\u0007\u000e\u000e\u0003QQ!!\u0006\f\u0002\u000f5\f7\r[5oK*\u0011q\u0003C\u0001\u0004Y&\u0014\u0017BA\r\u0015\u0005\u001di\u0015m\u00195j]\u0016t!AD\u000e\n\u0005q\u0011\u0011!\u0004\"m_\u000e\\W*\u001e;biJ|g\u000e\u0005\u0002\u001fC5\tqD\u0003\u0002!-\u0005\u0019q-^5\n\u0005\tz\"aC$vSB\u0013xN^5eKJ\u0004\"a\u0005\u0013\n\u0005\u0015\"\"\u0001\u0005)s_\u000e,7o]8s\u001b\u0006\u001c\u0007.\u001b8f\u0011\u00159s\u0002\"\u0001)\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u0003+\u001f\u0011\u00051&A\u0003hk&LE-F\u0001-!\ti\u0003'D\u0001/\u0015\u0005y\u0013!B:dC2\f\u0017BA\u0019/\u0005\rIe\u000e^\u0003\u0005g=\u0001AGA\u0004U\u000b\u000ec\u0017m]:\u0011\u00059)\u0014B\u0001\u001c\u0003\u00051!\u0016\u000e\\3NkR\fGO]8o\u0011!At\u0002#b\u0001\n\u0003Y\u0013\u0001\u0003;b].\u001c\u0016N_3\t\u0011iz\u0001\u0012!Q!\n1\n\u0011\u0002^1oWNK'0\u001a\u0011\t\u0011qz\u0001R1A\u0005\u0002-\na\"\\;uC\u001e,g\u000eU3s\u0013R,W\u000e\u0003\u0005?\u001f!\u0005\t\u0015)\u0003-\u0003=iW\u000f^1hK:\u0004VM]%uK6\u0004\u0003\u0002\u0003!\u0010\u0011\u000b\u0007I\u0011A!\u0002)1\f'm^1sK\u000e{gn];nK\u000eC\u0017M\\2f+\u0005\u0011\u0005CA\u0017D\u0013\t!eFA\u0003GY>\fG\u000f\u0003\u0005G\u001f!\u0005\t\u0015)\u0003C\u0003Ua\u0017MY<be\u0016\u001cuN\\:v[\u0016\u001c\u0005.\u00198dK\u0002B\u0001\u0002S\b\t\u0006\u0004%\t!Q\u0001\u0015I\u0016<'/\u00193f\u0007\"\fgnY3OCR,(/\u00197\t\u0011){\u0001\u0012!Q!\n\t\u000bQ\u0003Z3he\u0006$Wm\u00115b]\u000e,g*\u0019;ve\u0006d\u0007\u0005\u0003\u0005M\u001f!\u0015\r\u0011\"\u0001B\u0003U!W-\u0019;i\u0007\"\fgnY3BeRLg-[2jC2D\u0001BT\b\t\u0002\u0003\u0006KAQ\u0001\u0017I\u0016\fG\u000f[\"iC:\u001cW-\u0011:uS\u001aL7-[1mA!A\u0001k\u0004EC\u0002\u0013\u0005\u0011)\u0001\u0007tK\u000e\u0014X\r^\"iC:\u001cW\r\u0003\u0005S\u001f!\u0005\t\u0015)\u0003C\u00035\u0019Xm\u0019:fi\u000eC\u0017M\\2fA!AAk\u0004EC\u0002\u0013\u0005Q+A\tnkR\fGO]8o\u001fZ,'O]5eKN,\u0012A\u0016\t\u0005/rsV-D\u0001Y\u0015\tI&,A\u0005j[6,H/\u00192mK*\u00111LL\u0001\u000bG>dG.Z2uS>t\u0017BA/Y\u0005\ri\u0015\r\u001d\t\u0003?\nt!!\f1\n\u0005\u0005t\u0013A\u0002)sK\u0012,g-\u0003\u0002dI\n11\u000b\u001e:j]\u001eT!!\u0019\u0018\u0011\u0005\u0019LW\"A4\u000b\u0005!4\u0011aA1qS&\u0011!n\u001a\u0002\u0014\u000b:,X.T;uCRLwN\\*fiRLgn\u001a\u0005\tY>A\t\u0011)Q\u0005-\u0006\u0011R.\u001e;biJ|gn\u0014<feJLG-Z:!\u0011\u0015qw\u0002\"\u0001p\u0003\u00199W\r^$vSR\u0019\u0001o];\u0011\u00059\t\u0018B\u0001:\u0003\u0005-9U/['vi\u0006$(o\u001c8\t\u000bQl\u0007\u0019\u0001\u001b\u0002\u0005Q,\u0007\"\u0002<n\u0001\u00049\u0018A\u00029mCf,'\u000f\u0005\u0002y}6\t\u0011P\u0003\u0002wu*\u00111\u0010`\u0001\u0007K:$\u0018\u000e^=\u000b\u0005uT\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ty\u0018P\u0001\u0007F]RLG/\u001f)mCf,'\u000fK\u0004n\u0003\u0007\t9\"!\u0007\u0011\t\u0005\u0015\u00111C\u0007\u0003\u0003\u000fQA!!\u0003\u0002\f\u0005Q!/\u001a7bk:\u001c\u0007.\u001a:\u000b\t\u00055\u0011qB\u0001\u0004M6d'bAA\t\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017\u0002BA\u000b\u0003\u000f\u0011\u0001bU5eK>sG._\u0001\u0006m\u0006dW/\u001a\u0013\u0003\u00037IA!!\b\u0002 \u000511\tT%F\u001dRSA!!\t\u0002\b\u0005!1+\u001b3f\u0011\u001d\t)c\u0004C\u0001\u0003O\tAbZ3u\u0007>tG/Y5oKJ$b!!\u000b\u00020\u0005E\u0002c\u0001\b\u0002,%\u0019\u0011Q\u0006\u0002\u0003#\r{g\u000e^1j]\u0016\u0014X*\u001e;biJ|g\u000e\u0003\u0004u\u0003G\u0001\r\u0001\u000e\u0005\u0007m\u0006\r\u0002\u0019A<")
public final class MachineMutatron
{
    public static Object getContainer(final TileEntity te, final EntityPlayer player) {
        return MachineMutatron$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final TileEntity te, final EntityPlayer player) {
        return MachineMutatron$.MODULE$.getGui(te, player);
    }
    
    public static float maxStoredEnergy() {
        return MachineMutatron$.MODULE$.maxStoredEnergy();
    }
    
    public static float activationEnergy() {
        return MachineMutatron$.MODULE$.activationEnergy();
    }
    
    public static float maxReceivedEnergy() {
        return MachineMutatron$.MODULE$.maxReceivedEnergy();
    }
    
    public static float powerUseRate() {
        return MachineMutatron$.MODULE$.powerUseRate();
    }
    
    public static float mjPerItem() {
        return MachineMutatron$.MODULE$.mjPerItem();
    }
    
    public static ContainerMutatron getContainer(final TileMutatron te, final EntityPlayer player) {
        return MachineMutatron$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static GuiMutatron getGui(final TileMutatron te, final EntityPlayer player) {
        return MachineMutatron$.MODULE$.getGui(te, player);
    }
    
    public static Map<String, EnumMutationSetting> mutatronOverrides() {
        return MachineMutatron$.MODULE$.mutatronOverrides();
    }
    
    public static float secretChance() {
        return MachineMutatron$.MODULE$.secretChance();
    }
    
    public static float deathChanceArtificial() {
        return MachineMutatron$.MODULE$.deathChanceArtificial();
    }
    
    public static float degradeChanceNatural() {
        return MachineMutatron$.MODULE$.degradeChanceNatural();
    }
    
    public static float labwareConsumeChance() {
        return MachineMutatron$.MODULE$.labwareConsumeChance();
    }
    
    public static int mutagenPerItem() {
        return MachineMutatron$.MODULE$.mutagenPerItem();
    }
    
    public static int tankSize() {
        return MachineMutatron$.MODULE$.tankSize();
    }
    
    public static int guiId() {
        return MachineMutatron$.MODULE$.guiId();
    }
    
    public static void regBlock(final BlockManager blockManager) {
        MachineMutatron$.MODULE$.regBlock(blockManager);
    }
    
    public static String modId() {
        return MachineMutatron$.MODULE$.modId();
    }
    
    public static void enabled_$eq(final boolean b) {
        MachineMutatron$.MODULE$.enabled_$eq(b);
    }
    
    public static boolean enabled() {
        return MachineMutatron$.MODULE$.enabled();
    }
    
    public static void tuning_$eq(final ConfigSection configSection) {
        MachineMutatron$.MODULE$.tuning_$eq(configSection);
    }
    
    public static ConfigSection tuning() {
        return MachineMutatron$.MODULE$.tuning();
    }
    
    public static void block_$eq(final BaseBlock baseBlock) {
        MachineMutatron$.MODULE$.block_$eq(baseBlock);
    }
    
    public static BaseBlock block() {
        return MachineMutatron$.MODULE$.block();
    }
    
    public static String name() {
        return MachineMutatron$.MODULE$.name();
    }
}
