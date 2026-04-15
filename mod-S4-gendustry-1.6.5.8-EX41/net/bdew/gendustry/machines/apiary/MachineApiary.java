// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.config.BlockManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u001d<Q!\u0001\u0002\t\u00025\tQ\"T1dQ&tW-\u00119jCJL(BA\u0002\u0005\u0003\u0019\t\u0007/[1ss*\u0011QAB\u0001\t[\u0006\u001c\u0007.\u001b8fg*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001A\u0011abD\u0007\u0002\u0005\u0019)\u0001C\u0001E\u0001#\tiQ*Y2iS:,\u0017\t]5bef\u001cBa\u0004\n\u001eGA\u00191\u0003\u0007\u000e\u000e\u0003QQ!!\u0006\f\u0002\u000f5\f7\r[5oK*\u0011q\u0003C\u0001\u0004Y&\u0014\u0017BA\r\u0015\u0005\u001di\u0015m\u00195j]\u0016t!AD\u000e\n\u0005q\u0011\u0011a\u0003\"m_\u000e\\\u0017\t]5bef\u0004\"AH\u0011\u000e\u0003}Q!\u0001\t\f\u0002\u0007\u001d,\u0018.\u0003\u0002#?\tYq)^5Qe>4\u0018\u000eZ3s!\t\u0019B%\u0003\u0002&)\tq\u0001k\\<fe\u0016$W*Y2iS:,\u0007\"B\u0014\u0010\t\u0003A\u0013A\u0002\u001fj]&$h\bF\u0001\u000e\u0011\u0015Qs\u0002\"\u0001,\u0003\u00159W/[%e+\u0005a\u0003CA\u00171\u001b\u0005q#\"A\u0018\u0002\u000bM\u001c\u0017\r\\1\n\u0005Er#aA%oi\u0016!1g\u0004\u00015\u0005\u001d!Vi\u00117bgN\u0004\"AD\u001b\n\u0005Y\u0012!A\u0003+jY\u0016\f\u0005/[1ss\"A\u0001h\u0004EC\u0002\u0013\u00051&A\u0007cCN,WJ\u001b)feRK7m\u001b\u0005\tu=A\t\u0011)Q\u0005Y\u0005q!-Y:f\u001b*\u0004VM\u001d+jG.\u0004\u0003\"\u0002\u001f\u0010\t\u0003i\u0014AB4fi\u001e+\u0018\u000eF\u0002?\u0003\u000e\u0003\"AD \n\u0005\u0001\u0013!!C$vS\u0006\u0003\u0018.\u0019:z\u0011\u0015\u00115\b1\u00015\u0003\t!X\rC\u0003Ew\u0001\u0007Q)\u0001\u0004qY\u0006LXM\u001d\t\u0003\r2k\u0011a\u0012\u0006\u0003\t\"S!!\u0013&\u0002\r\u0015tG/\u001b;z\u0015\tY%\"A\u0005nS:,7M]1gi&\u0011Qj\u0012\u0002\r\u000b:$\u0018\u000e^=QY\u0006LXM\u001d\u0015\u0005w=K&\f\u0005\u0002Q/6\t\u0011K\u0003\u0002S'\u0006Q!/\u001a7bk:\u001c\u0007.\u001a:\u000b\u0005Q+\u0016a\u00014nY*\u0011aKC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\tA\u0016K\u0001\u0005TS\u0012,wJ\u001c7z\u0003\u00151\u0018\r\\;fI\u0005Y\u0016B\u0001/^\u0003\u0019\u0019E*S#O)*\u0011a,U\u0001\u0005'&$W\rC\u0003a\u001f\u0011\u0005\u0011-\u0001\u0007hKR\u001cuN\u001c;bS:,'\u000fF\u0002cK\u001a\u0004\"AD2\n\u0005\u0011\u0014!aD\"p]R\f\u0017N\\3s\u0003BL\u0017M]=\t\u000b\t{\u0006\u0019\u0001\u001b\t\u000b\u0011{\u0006\u0019A#")
public final class MachineApiary
{
    public static Object getContainer(final TileEntity te, final EntityPlayer player) {
        return MachineApiary$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final TileEntity te, final EntityPlayer player) {
        return MachineApiary$.MODULE$.getGui(te, player);
    }
    
    public static float maxStoredEnergy() {
        return MachineApiary$.MODULE$.maxStoredEnergy();
    }
    
    public static float activationEnergy() {
        return MachineApiary$.MODULE$.activationEnergy();
    }
    
    public static float maxReceivedEnergy() {
        return MachineApiary$.MODULE$.maxReceivedEnergy();
    }
    
    public static ContainerApiary getContainer(final TileApiary te, final EntityPlayer player) {
        return MachineApiary$.MODULE$.getContainer(te, player);
    }
    
    @SideOnly(Side.CLIENT)
    public static GuiApiary getGui(final TileApiary te, final EntityPlayer player) {
        return MachineApiary$.MODULE$.getGui(te, player);
    }
    
    public static int baseMjPerTick() {
        return MachineApiary$.MODULE$.baseMjPerTick();
    }
    
    public static int guiId() {
        return MachineApiary$.MODULE$.guiId();
    }
    
    public static void regBlock(final BlockManager blockManager) {
        MachineApiary$.MODULE$.regBlock(blockManager);
    }
    
    public static String modId() {
        return MachineApiary$.MODULE$.modId();
    }
    
    public static void enabled_$eq(final boolean b) {
        MachineApiary$.MODULE$.enabled_$eq(b);
    }
    
    public static boolean enabled() {
        return MachineApiary$.MODULE$.enabled();
    }
    
    public static void tuning_$eq(final ConfigSection configSection) {
        MachineApiary$.MODULE$.tuning_$eq(configSection);
    }
    
    public static ConfigSection tuning() {
        return MachineApiary$.MODULE$.tuning();
    }
    
    public static void block_$eq(final BaseBlock baseBlock) {
        MachineApiary$.MODULE$.block_$eq(baseBlock);
    }
    
    public static BaseBlock block() {
        return MachineApiary$.MODULE$.block();
    }
    
    public static String name() {
        return MachineApiary$.MODULE$.name();
    }
}
