// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.replicator;

import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.config.BlockManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001m<Q!\u0001\u0002\t\u00025\t\u0011#T1dQ&tWMU3qY&\u001c\u0017\r^8s\u0015\t\u0019A!\u0001\u0006sKBd\u0017nY1u_JT!!\u0002\u0004\u0002\u00115\f7\r[5oKNT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u0011\u0011#T1dQ&tWMU3qY&\u001c\u0017\r^8s'\u0011y!#H\u0012\u0011\u0007MA\"$D\u0001\u0015\u0015\t)b#A\u0004nC\u000eD\u0017N\\3\u000b\u0005]A\u0011a\u00017jE&\u0011\u0011\u0004\u0006\u0002\b\u001b\u0006\u001c\u0007.\u001b8f\u001d\tq1$\u0003\u0002\u001d\u0005\u0005y!\t\\8dWJ+\u0007\u000f\\5dCR|'\u000f\u0005\u0002\u001fC5\tqD\u0003\u0002!-\u0005\u0019q-^5\n\u0005\tz\"aC$vSB\u0013xN^5eKJ\u0004\"a\u0005\u0013\n\u0005\u0015\"\"\u0001\u0005)s_\u000e,7o]8s\u001b\u0006\u001c\u0007.\u001b8f\u0011\u00159s\u0002\"\u0001)\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u0003+\u001f\u0011\u00051&A\u0003hk&LE-F\u0001-!\ti\u0003'D\u0001/\u0015\u0005y\u0013!B:dC2\f\u0017BA\u0019/\u0005\rIe\u000e^\u0003\u0005g=\u0001AGA\u0004U\u000b\u000ec\u0017m]:\u0011\u00059)\u0014B\u0001\u001c\u0003\u00059!\u0016\u000e\\3SKBd\u0017nY1u_JD\u0001\u0002O\b\t\u0006\u0004%\taK\u0001\fI:\fG+\u00198l'&TX\r\u0003\u0005;\u001f!\u0005\t\u0015)\u0003-\u00031!g.\u0019+b].\u001c\u0016N_3!\u0011!at\u0002#b\u0001\n\u0003Y\u0013a\u00049s_R,\u0017N\u001c+b].\u001c\u0016N_3\t\u0011yz\u0001\u0012!Q!\n1\n\u0001\u0003\u001d:pi\u0016Lg\u000eV1oWNK'0\u001a\u0011\t\u0011\u0001{\u0001R1A\u0005\u0002-\n!\u0002\u001a8b!\u0016\u0014\u0018\n^3n\u0011!\u0011u\u0002#A!B\u0013a\u0013a\u00033oCB+'/\u0013;f[\u0002B\u0001\u0002R\b\t\u0006\u0004%\taK\u0001\u000faJ|G/Z5o!\u0016\u0014\u0018\n^3n\u0011!1u\u0002#A!B\u0013a\u0013a\u00049s_R,\u0017N\u001c)fe&#X-\u001c\u0011\t\u0011!{\u0001R1A\u0005\u0002%\u000b\u0001#\\1lKB\u0013\u0018n\u001d;j]\u0016\u0014U-Z:\u0016\u0003)\u0003\"!L&\n\u00051s#a\u0002\"p_2,\u0017M\u001c\u0005\t\u001d>A\t\u0011)Q\u0005\u0015\u0006\tR.Y6f!JL7\u000f^5oK\n+Wm\u001d\u0011\t\u000bA{A\u0011A)\u0002\r\u001d,GoR;j)\r\u0011Vk\u0016\t\u0003\u001dMK!\u0001\u0016\u0002\u0003\u001b\u001d+\u0018NU3qY&\u001c\u0017\r^8s\u0011\u00151v\n1\u00015\u0003\t!X\rC\u0003Y\u001f\u0002\u0007\u0011,\u0001\u0004qY\u0006LXM\u001d\t\u00035\u0002l\u0011a\u0017\u0006\u00031rS!!\u00180\u0002\r\u0015tG/\u001b;z\u0015\ty&\"A\u0005nS:,7M]1gi&\u0011\u0011m\u0017\u0002\r\u000b:$\u0018\u000e^=QY\u0006LXM\u001d\u0015\u0005\u001f\u000elg\u000e\u0005\u0002eW6\tQM\u0003\u0002gO\u0006Q!/\u001a7bk:\u001c\u0007.\u001a:\u000b\u0005!L\u0017a\u00014nY*\u0011!NC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\taWM\u0001\u0005TS\u0012,wJ\u001c7z\u0003\u00151\u0018\r\\;fI\u0005y\u0017B\u00019r\u0003\u0019\u0019E*S#O)*\u0011!/Z\u0001\u0005'&$W\rC\u0003u\u001f\u0011\u0005Q/\u0001\u0007hKR\u001cuN\u001c;bS:,'\u000fF\u0002wsj\u0004\"AD<\n\u0005a\u0014!aE\"p]R\f\u0017N\\3s%\u0016\u0004H.[2bi>\u0014\b\"\u0002,t\u0001\u0004!\u0004\"\u0002-t\u0001\u0004I\u0006")
public final class MachineReplicator
{
    public static Object getContainer(final TileEntity te, final EntityPlayer player) {
        return MachineReplicator$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final TileEntity te, final EntityPlayer player) {
        return MachineReplicator$.MODULE$.getGui(te, player);
    }
    
    public static float maxStoredEnergy() {
        return MachineReplicator$.MODULE$.maxStoredEnergy();
    }
    
    public static float activationEnergy() {
        return MachineReplicator$.MODULE$.activationEnergy();
    }
    
    public static float maxReceivedEnergy() {
        return MachineReplicator$.MODULE$.maxReceivedEnergy();
    }
    
    public static float powerUseRate() {
        return MachineReplicator$.MODULE$.powerUseRate();
    }
    
    public static float mjPerItem() {
        return MachineReplicator$.MODULE$.mjPerItem();
    }
    
    public static ContainerReplicator getContainer(final TileReplicator te, final EntityPlayer player) {
        return MachineReplicator$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static GuiReplicator getGui(final TileReplicator te, final EntityPlayer player) {
        return MachineReplicator$.MODULE$.getGui(te, player);
    }
    
    public static boolean makePristineBees() {
        return MachineReplicator$.MODULE$.makePristineBees();
    }
    
    public static int proteinPerItem() {
        return MachineReplicator$.MODULE$.proteinPerItem();
    }
    
    public static int dnaPerItem() {
        return MachineReplicator$.MODULE$.dnaPerItem();
    }
    
    public static int proteinTankSize() {
        return MachineReplicator$.MODULE$.proteinTankSize();
    }
    
    public static int dnaTankSize() {
        return MachineReplicator$.MODULE$.dnaTankSize();
    }
    
    public static int guiId() {
        return MachineReplicator$.MODULE$.guiId();
    }
    
    public static void regBlock(final BlockManager blockManager) {
        MachineReplicator$.MODULE$.regBlock(blockManager);
    }
    
    public static String modId() {
        return MachineReplicator$.MODULE$.modId();
    }
    
    public static void enabled_$eq(final boolean b) {
        MachineReplicator$.MODULE$.enabled_$eq(b);
    }
    
    public static boolean enabled() {
        return MachineReplicator$.MODULE$.enabled();
    }
    
    public static void tuning_$eq(final ConfigSection configSection) {
        MachineReplicator$.MODULE$.tuning_$eq(configSection);
    }
    
    public static ConfigSection tuning() {
        return MachineReplicator$.MODULE$.tuning();
    }
    
    public static void block_$eq(final BaseBlock baseBlock) {
        MachineReplicator$.MODULE$.block_$eq(baseBlock);
    }
    
    public static BaseBlock block() {
        return MachineReplicator$.MODULE$.block();
    }
    
    public static String name() {
        return MachineReplicator$.MODULE$.name();
    }
}
