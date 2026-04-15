// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.imprinter;

import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.config.BlockManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001=<Q!\u0001\u0002\t\u00025\t\u0001#T1dQ&tW-S7qe&tG/\u001a:\u000b\u0005\r!\u0011!C5naJLg\u000e^3s\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001!\tqq\"D\u0001\u0003\r\u0015\u0001\"\u0001#\u0001\u0012\u0005Ai\u0015m\u00195j]\u0016LU\u000e\u001d:j]R,'o\u0005\u0003\u0010%u\u0019\u0003cA\n\u001955\tAC\u0003\u0002\u0016-\u00059Q.Y2iS:,'BA\f\t\u0003\ra\u0017NY\u0005\u00033Q\u0011q!T1dQ&tWM\u0004\u0002\u000f7%\u0011ADA\u0001\u000f\u00052|7m[%naJLg\u000e^3s!\tq\u0012%D\u0001 \u0015\t\u0001c#A\u0002hk&L!AI\u0010\u0003\u0017\u001d+\u0018\u000e\u0015:pm&$WM\u001d\t\u0003'\u0011J!!\n\u000b\u0003!A\u0013xnY3tg>\u0014X*Y2iS:,\u0007\"B\u0014\u0010\t\u0003A\u0013A\u0002\u001fj]&$h\bF\u0001\u000e\u0011\u0015Qs\u0002\"\u0001,\u0003\u00159W/[%e+\u0005a\u0003CA\u00171\u001b\u0005q#\"A\u0018\u0002\u000bM\u001c\u0017\r\\1\n\u0005Er#aA%oi\u0016!1g\u0004\u00015\u0005\u001d!Vi\u00117bgN\u0004\"AD\u001b\n\u0005Y\u0012!!\u0004+jY\u0016LU\u000e\u001d:j]R,'\u000f\u0003\u00059\u001f!\u0015\r\u0011\"\u0001,\u0003Qa\u0017MY<be\u0016\u001cuN\\:v[\u0016\u001c\u0005.\u00198dK\"A!h\u0004E\u0001B\u0003&A&A\u000bmC\n<\u0018M]3D_:\u001cX/\\3DQ\u0006t7-\u001a\u0011\t\u0011qz\u0001R1A\u0005\u0002-\n!\u0003Z3bi\"\u001c\u0005.\u00198dK:\u000bG/\u001e:bY\"Aah\u0004E\u0001B\u0003&A&A\neK\u0006$\bn\u00115b]\u000e,g*\u0019;ve\u0006d\u0007\u0005\u0003\u0005A\u001f!\u0015\r\u0011\"\u0001,\u0003U!W-\u0019;i\u0007\"\fgnY3BeRLg-[2jC2D\u0001BQ\b\t\u0002\u0003\u0006K\u0001L\u0001\u0017I\u0016\fG\u000f[\"iC:\u001cW-\u0011:uS\u001aL7-[1mA!)Ai\u0004C\u0001\u000b\u00061q-\u001a;Hk&$2AR%L!\tqq)\u0003\u0002I\u0005\taq)^5J[B\u0014\u0018N\u001c;fe\")!j\u0011a\u0001i\u0005\u0011A/\u001a\u0005\u0006\u0019\u000e\u0003\r!T\u0001\u0007a2\f\u00170\u001a:\u0011\u00059#V\"A(\u000b\u00051\u0003&BA)S\u0003\u0019)g\u000e^5us*\u00111KC\u0001\n[&tWm\u0019:bMRL!!V(\u0003\u0019\u0015sG/\u001b;z!2\f\u00170\u001a:)\t\r;\u0016M\u0019\t\u00031~k\u0011!\u0017\u0006\u00035n\u000b!B]3mCVt7\r[3s\u0015\taV,A\u0002g[2T!A\u0018\u0006\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011\u0001-\u0017\u0002\t'&$Wm\u00148ms\u0006)a/\u00197vK\u0012\n1-\u0003\u0002eK\u000611\tT%F\u001dRS!AZ-\u0002\tMKG-\u001a\u0005\u0006Q>!\t![\u0001\rO\u0016$8i\u001c8uC&tWM\u001d\u000b\u0004U6t\u0007C\u0001\bl\u0013\ta'A\u0001\nD_:$\u0018-\u001b8fe&k\u0007O]5oi\u0016\u0014\b\"\u0002&h\u0001\u0004!\u0004\"\u0002'h\u0001\u0004i\u0005")
public final class MachineImprinter
{
    public static Object getContainer(final TileEntity te, final EntityPlayer player) {
        return MachineImprinter$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final TileEntity te, final EntityPlayer player) {
        return MachineImprinter$.MODULE$.getGui(te, player);
    }
    
    public static float maxStoredEnergy() {
        return MachineImprinter$.MODULE$.maxStoredEnergy();
    }
    
    public static float activationEnergy() {
        return MachineImprinter$.MODULE$.activationEnergy();
    }
    
    public static float maxReceivedEnergy() {
        return MachineImprinter$.MODULE$.maxReceivedEnergy();
    }
    
    public static float powerUseRate() {
        return MachineImprinter$.MODULE$.powerUseRate();
    }
    
    public static float mjPerItem() {
        return MachineImprinter$.MODULE$.mjPerItem();
    }
    
    public static ContainerImprinter getContainer(final TileImprinter te, final EntityPlayer player) {
        return MachineImprinter$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static GuiImprinter getGui(final TileImprinter te, final EntityPlayer player) {
        return MachineImprinter$.MODULE$.getGui(te, player);
    }
    
    public static int deathChanceArtificial() {
        return MachineImprinter$.MODULE$.deathChanceArtificial();
    }
    
    public static int deathChanceNatural() {
        return MachineImprinter$.MODULE$.deathChanceNatural();
    }
    
    public static int labwareConsumeChance() {
        return MachineImprinter$.MODULE$.labwareConsumeChance();
    }
    
    public static int guiId() {
        return MachineImprinter$.MODULE$.guiId();
    }
    
    public static void regBlock(final BlockManager blockManager) {
        MachineImprinter$.MODULE$.regBlock(blockManager);
    }
    
    public static String modId() {
        return MachineImprinter$.MODULE$.modId();
    }
    
    public static void enabled_$eq(final boolean b) {
        MachineImprinter$.MODULE$.enabled_$eq(b);
    }
    
    public static boolean enabled() {
        return MachineImprinter$.MODULE$.enabled();
    }
    
    public static void tuning_$eq(final ConfigSection configSection) {
        MachineImprinter$.MODULE$.tuning_$eq(configSection);
    }
    
    public static ConfigSection tuning() {
        return MachineImprinter$.MODULE$.tuning();
    }
    
    public static void block_$eq(final BaseBlock baseBlock) {
        MachineImprinter$.MODULE$.block_$eq(baseBlock);
    }
    
    public static BaseBlock block() {
        return MachineImprinter$.MODULE$.block();
    }
    
    public static String name() {
        return MachineImprinter$.MODULE$.name();
    }
}
