// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.liquifier;

import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.config.BlockManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u001d<Q!\u0001\u0002\t\u00025\t\u0001#T1dQ&tW\rT5rk&4\u0017.\u001a:\u000b\u0005\r!\u0011!\u00037jcVLg-[3s\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001!\tqq\"D\u0001\u0003\r\u0015\u0001\"\u0001#\u0001\u0012\u0005Ai\u0015m\u00195j]\u0016d\u0015.];jM&,'o\u0005\u0003\u0010%u\u0019\u0003cA\n\u001955\tAC\u0003\u0002\u0016-\u00059Q.Y2iS:,'BA\f\t\u0003\ra\u0017NY\u0005\u00033Q\u0011q!T1dQ&tWM\u0004\u0002\u000f7%\u0011ADA\u0001\u000f\u00052|7m\u001b'jcVLg-[3s!\tq\u0012%D\u0001 \u0015\t\u0001c#A\u0002hk&L!AI\u0010\u0003\u0017\u001d+\u0018\u000e\u0015:pm&$WM\u001d\t\u0003'\u0011J!!\n\u000b\u0003!A\u0013xnY3tg>\u0014X*Y2iS:,\u0007\"B\u0014\u0010\t\u0003A\u0013A\u0002\u001fj]&$h\bF\u0001\u000e\u0011\u0015Qs\u0002\"\u0001,\u0003\u00159W/[%e+\u0005a\u0003CA\u00171\u001b\u0005q#\"A\u0018\u0002\u000bM\u001c\u0017\r\\1\n\u0005Er#aA%oi\u0016!1g\u0004\u00015\u0005\u001d!Vi\u00117bgN\u0004\"AD\u001b\n\u0005Y\u0012!!\u0004+jY\u0016d\u0015.];jM&,'\u000f\u0003\u00059\u001f!\u0015\r\u0011\"\u0001,\u0003!!\u0018M\\6TSj,\u0007\u0002\u0003\u001e\u0010\u0011\u0003\u0005\u000b\u0015\u0002\u0017\u0002\u0013Q\fgn[*ju\u0016\u0004\u0003\"\u0002\u001f\u0010\t\u0003i\u0014AB4fi\u001e+\u0018\u000eF\u0002?\u0003\u000e\u0003\"AD \n\u0005\u0001\u0013!\u0001D$vS2K\u0017/^5gS\u0016\u0014\b\"\u0002\"<\u0001\u0004!\u0014A\u0001;f\u0011\u0015!5\b1\u0001F\u0003\u0019\u0001H.Y=feB\u0011a\tT\u0007\u0002\u000f*\u0011A\t\u0013\u0006\u0003\u0013*\u000ba!\u001a8uSRL(BA&\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002N\u000f\naQI\u001c;jif\u0004F.Y=fe\"\"1hT-[!\t\u0001v+D\u0001R\u0015\t\u00116+\u0001\u0006sK2\fWO\\2iKJT!\u0001V+\u0002\u0007\u0019lGN\u0003\u0002W\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017B\u0001-R\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,G%A.\n\u0005qk\u0016AB\"M\u0013\u0016sEK\u0003\u0002_#\u0006!1+\u001b3f\u0011\u0015\u0001w\u0002\"\u0001b\u000319W\r^\"p]R\f\u0017N\\3s)\r\u0011WM\u001a\t\u0003\u001d\rL!\u0001\u001a\u0002\u0003%\r{g\u000e^1j]\u0016\u0014H*[9vS\u001aLWM\u001d\u0005\u0006\u0005~\u0003\r\u0001\u000e\u0005\u0006\t~\u0003\r!\u0012")
public final class MachineLiquifier
{
    public static Object getContainer(final TileEntity te, final EntityPlayer player) {
        return MachineLiquifier$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final TileEntity te, final EntityPlayer player) {
        return MachineLiquifier$.MODULE$.getGui(te, player);
    }
    
    public static float maxStoredEnergy() {
        return MachineLiquifier$.MODULE$.maxStoredEnergy();
    }
    
    public static float activationEnergy() {
        return MachineLiquifier$.MODULE$.activationEnergy();
    }
    
    public static float maxReceivedEnergy() {
        return MachineLiquifier$.MODULE$.maxReceivedEnergy();
    }
    
    public static float powerUseRate() {
        return MachineLiquifier$.MODULE$.powerUseRate();
    }
    
    public static float mjPerItem() {
        return MachineLiquifier$.MODULE$.mjPerItem();
    }
    
    public static ContainerLiquifier getContainer(final TileLiquifier te, final EntityPlayer player) {
        return MachineLiquifier$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static GuiLiquifier getGui(final TileLiquifier te, final EntityPlayer player) {
        return MachineLiquifier$.MODULE$.getGui(te, player);
    }
    
    public static int tankSize() {
        return MachineLiquifier$.MODULE$.tankSize();
    }
    
    public static int guiId() {
        return MachineLiquifier$.MODULE$.guiId();
    }
    
    public static void regBlock(final BlockManager blockManager) {
        MachineLiquifier$.MODULE$.regBlock(blockManager);
    }
    
    public static String modId() {
        return MachineLiquifier$.MODULE$.modId();
    }
    
    public static void enabled_$eq(final boolean b) {
        MachineLiquifier$.MODULE$.enabled_$eq(b);
    }
    
    public static boolean enabled() {
        return MachineLiquifier$.MODULE$.enabled();
    }
    
    public static void tuning_$eq(final ConfigSection configSection) {
        MachineLiquifier$.MODULE$.tuning_$eq(configSection);
    }
    
    public static ConfigSection tuning() {
        return MachineLiquifier$.MODULE$.tuning();
    }
    
    public static void block_$eq(final BaseBlock baseBlock) {
        MachineLiquifier$.MODULE$.block_$eq(baseBlock);
    }
    
    public static BaseBlock block() {
        return MachineLiquifier$.MODULE$.block();
    }
    
    public static String name() {
        return MachineLiquifier$.MODULE$.name();
    }
}
