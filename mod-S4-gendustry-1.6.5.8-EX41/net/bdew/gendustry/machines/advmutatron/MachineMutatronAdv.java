// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.advmutatron;

import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.config.BlockManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001m<Q!\u0001\u0002\t\u00025\t!#T1dQ&tW-T;uCR\u0014xN\\!em*\u00111\u0001B\u0001\fC\u00124X.\u001e;biJ|gN\u0003\u0002\u0006\r\u0005AQ.Y2iS:,7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000f\u001f5\t!AB\u0003\u0011\u0005!\u0005\u0011C\u0001\nNC\u000eD\u0017N\\3NkR\fGO]8o\u0003\u001248\u0003B\b\u0013;\r\u00022a\u0005\r\u001b\u001b\u0005!\"BA\u000b\u0017\u0003\u001di\u0017m\u00195j]\u0016T!a\u0006\u0005\u0002\u00071L'-\u0003\u0002\u001a)\t9Q*Y2iS:,gB\u0001\b\u001c\u0013\ta\"!\u0001\tCY>\u001c7.T;uCR\u0014xN\\!emB\u0011a$I\u0007\u0002?)\u0011\u0001EF\u0001\u0004OVL\u0017B\u0001\u0012 \u0005-9U/\u001b)s_ZLG-\u001a:\u0011\u0005M!\u0013BA\u0013\u0015\u0005A\u0001&o\\2fgN|'/T1dQ&tW\rC\u0003(\u001f\u0011\u0005\u0001&\u0001\u0004=S:LGO\u0010\u000b\u0002\u001b!)!f\u0004C\u0001W\u0005)q-^5JIV\tA\u0006\u0005\u0002.a5\taFC\u00010\u0003\u0015\u00198-\u00197b\u0013\t\tdFA\u0002J]R,AaM\b\u0001i\t9A+R\"mCN\u001c\bC\u0001\b6\u0013\t1$AA\bUS2,W*\u001e;biJ|g.\u00113w\u0011!At\u0002#b\u0001\n\u0003Y\u0013\u0001\u0003;b].\u001c\u0016N_3\t\u0011iz\u0001\u0012!Q!\n1\n\u0011\u0002^1oWNK'0\u001a\u0011\t\u0011qz\u0001R1A\u0005\u0002-\na\"\\;uC\u001e,g\u000eU3s\u0013R,W\u000e\u0003\u0005?\u001f!\u0005\t\u0015)\u0003-\u0003=iW\u000f^1hK:\u0004VM]%uK6\u0004\u0003\u0002\u0003!\u0010\u0011\u000b\u0007I\u0011A!\u0002)1\f'm^1sK\u000e{gn];nK\u000eC\u0017M\\2f+\u0005\u0011\u0005CA\u0017D\u0013\t!eFA\u0003GY>\fG\u000f\u0003\u0005G\u001f!\u0005\t\u0015)\u0003C\u0003Ua\u0017MY<be\u0016\u001cuN\\:v[\u0016\u001c\u0005.\u00198dK\u0002B\u0001\u0002S\b\t\u0006\u0004%\t!Q\u0001\u0015I\u0016<'/\u00193f\u0007\"\fgnY3OCR,(/\u00197\t\u0011){\u0001\u0012!Q!\n\t\u000bQ\u0003Z3he\u0006$Wm\u00115b]\u000e,g*\u0019;ve\u0006d\u0007\u0005\u0003\u0005M\u001f!\u0015\r\u0011\"\u0001B\u0003U!W-\u0019;i\u0007\"\fgnY3BeRLg-[2jC2D\u0001BT\b\t\u0002\u0003\u0006KAQ\u0001\u0017I\u0016\fG\u000f[\"iC:\u001cW-\u0011:uS\u001aL7-[1mA!)\u0001k\u0004C\u0001#\u00061q-\u001a;Hk&$2AU+X!\tq1+\u0003\u0002U\u0005\tqq)^5NkR\fGO]8o\u0003\u00124\b\"\u0002,P\u0001\u0004!\u0014A\u0001;f\u0011\u0015Av\n1\u0001Z\u0003\u0019\u0001H.Y=feB\u0011!\fY\u0007\u00027*\u0011\u0001\f\u0018\u0006\u0003;z\u000ba!\u001a8uSRL(BA0\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002b7\naQI\u001c;jif\u0004F.Y=fe\"\"qjY7o!\t!7.D\u0001f\u0015\t1w-\u0001\u0006sK2\fWO\\2iKJT!\u0001[5\u0002\u0007\u0019lGN\u0003\u0002k\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017B\u00017f\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,G%A8\n\u0005A\f\u0018AB\"M\u0013\u0016sEK\u0003\u0002sK\u0006!1+\u001b3f\u0011\u0015!x\u0002\"\u0001v\u000319W\r^\"p]R\f\u0017N\\3s)\r1\u0018P\u001f\t\u0003\u001d]L!\u0001\u001f\u0002\u0003)\r{g\u000e^1j]\u0016\u0014X*\u001e;biJ|g.\u00113w\u0011\u001516\u000f1\u00015\u0011\u0015A6\u000f1\u0001Z\u0001")
public final class MachineMutatronAdv
{
    public static Object getContainer(final TileEntity te, final EntityPlayer player) {
        return MachineMutatronAdv$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final TileEntity te, final EntityPlayer player) {
        return MachineMutatronAdv$.MODULE$.getGui(te, player);
    }
    
    public static float maxStoredEnergy() {
        return MachineMutatronAdv$.MODULE$.maxStoredEnergy();
    }
    
    public static float activationEnergy() {
        return MachineMutatronAdv$.MODULE$.activationEnergy();
    }
    
    public static float maxReceivedEnergy() {
        return MachineMutatronAdv$.MODULE$.maxReceivedEnergy();
    }
    
    public static float powerUseRate() {
        return MachineMutatronAdv$.MODULE$.powerUseRate();
    }
    
    public static float mjPerItem() {
        return MachineMutatronAdv$.MODULE$.mjPerItem();
    }
    
    public static ContainerMutatronAdv getContainer(final TileMutatronAdv te, final EntityPlayer player) {
        return MachineMutatronAdv$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static GuiMutatronAdv getGui(final TileMutatronAdv te, final EntityPlayer player) {
        return MachineMutatronAdv$.MODULE$.getGui(te, player);
    }
    
    public static float deathChanceArtificial() {
        return MachineMutatronAdv$.MODULE$.deathChanceArtificial();
    }
    
    public static float degradeChanceNatural() {
        return MachineMutatronAdv$.MODULE$.degradeChanceNatural();
    }
    
    public static float labwareConsumeChance() {
        return MachineMutatronAdv$.MODULE$.labwareConsumeChance();
    }
    
    public static int mutagenPerItem() {
        return MachineMutatronAdv$.MODULE$.mutagenPerItem();
    }
    
    public static int tankSize() {
        return MachineMutatronAdv$.MODULE$.tankSize();
    }
    
    public static int guiId() {
        return MachineMutatronAdv$.MODULE$.guiId();
    }
    
    public static void regBlock(final BlockManager blockManager) {
        MachineMutatronAdv$.MODULE$.regBlock(blockManager);
    }
    
    public static String modId() {
        return MachineMutatronAdv$.MODULE$.modId();
    }
    
    public static void enabled_$eq(final boolean b) {
        MachineMutatronAdv$.MODULE$.enabled_$eq(b);
    }
    
    public static boolean enabled() {
        return MachineMutatronAdv$.MODULE$.enabled();
    }
    
    public static void tuning_$eq(final ConfigSection configSection) {
        MachineMutatronAdv$.MODULE$.tuning_$eq(configSection);
    }
    
    public static ConfigSection tuning() {
        return MachineMutatronAdv$.MODULE$.tuning();
    }
    
    public static void block_$eq(final BaseBlock baseBlock) {
        MachineMutatronAdv$.MODULE$.block_$eq(baseBlock);
    }
    
    public static BaseBlock block() {
        return MachineMutatronAdv$.MODULE$.block();
    }
    
    public static String name() {
        return MachineMutatronAdv$.MODULE$.name();
    }
}
