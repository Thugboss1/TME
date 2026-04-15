// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.waila;

import scala.collection.Iterable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import scala.collection.immutable.List;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.item.ItemStack;
import net.bdew.gendustry.machines.apiary.TileApiary;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001E;Q!\u0001\u0002\t\u0002-\tqcV1jY\u0006\f\u0005/[1ss\u0012\u000bG/\u0019)s_ZLG-\u001a:\u000b\u0005\r!\u0011!B<bS2\f'BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!aF,bS2\f\u0017\t]5bef$\u0015\r^1Qe>4\u0018\u000eZ3s'\ti\u0001\u0003E\u0002\r#MI!A\u0005\u0002\u0003!\t\u000b7/\u001a#bi\u0006\u0004&o\u001c<jI\u0016\u0014\bC\u0001\u000b\u001a\u001b\u0005)\"B\u0001\f\u0018\u0003\u0019\t\u0007/[1ss*\u0011\u0001\u0004B\u0001\t[\u0006\u001c\u0007.\u001b8fg&\u0011!$\u0006\u0002\u000b)&dW-\u00119jCJL\b\"\u0002\u000f\u000e\t\u0003i\u0012A\u0002\u001fj]&$h\bF\u0001\f\u0011\u0015yR\u0002\"\u0011!\u000399W\r\u001e\"pIf\u001cFO]5oON$R!I\u001a6\u007f1\u00032AI\u0015,\u001b\u0005\u0019#B\u0001\u0013&\u0003%IW.\\;uC\ndWM\u0003\u0002'O\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\u000b\u0003!\nQa]2bY\u0006L!AK\u0012\u0003\t1K7\u000f\u001e\t\u0003YAr!!\f\u0018\u000e\u0003\u001dJ!aL\u0014\u0002\rA\u0013X\rZ3g\u0013\t\t$G\u0001\u0004TiJLgn\u001a\u0006\u0003_\u001dBQ\u0001\u000e\u0010A\u0002M\ta\u0001^1sO\u0016$\b\"\u0002\u001c\u001f\u0001\u00049\u0014!B:uC\u000e\\\u0007C\u0001\u001d>\u001b\u0005I$B\u0001\u001e<\u0003\u0011IG/Z7\u000b\u0005qB\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tq\u0014HA\u0005Ji\u0016l7\u000b^1dW\")\u0001I\ba\u0001\u0003\u0006\u0019\u0011mY2\u0011\u0005\tSU\"A\"\u000b\u0005\u0011+\u0015aA1qS*\u00111A\u0012\u0006\u0003\u000f\"\u000ba!\\8cSV\u001c(\"A%\u0002\u00075\u001c\u0007/\u0003\u0002L\u0007\n\u0011\u0012jV1jY\u0006$\u0015\r^1BG\u000e,7o]8s\u0011\u0015ie\u00041\u0001O\u0003\r\u0019gm\u001a\t\u0003\u0005>K!\u0001U\"\u0003'%;\u0016-\u001b7b\u0007>tg-[4IC:$G.\u001a:")
public final class WailaApiaryDataProvider
{
    public static List<String> getBodyStrings(final TileApiary target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return WailaApiaryDataProvider$.MODULE$.getBodyStrings(target, stack, acc, cfg);
    }
    
    public static ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return WailaApiaryDataProvider$.MODULE$.getWailaStack(accessor, config);
    }
    
    public static java.util.List<String> getWailaBody(final ItemStack itemStack, final java.util.List<String> tip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return WailaApiaryDataProvider$.MODULE$.getWailaBody(itemStack, tip, accessor, config);
    }
    
    public static java.util.List<String> getWailaHead(final ItemStack itemStack, final java.util.List<String> tip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return WailaApiaryDataProvider$.MODULE$.getWailaHead(itemStack, tip, accessor, config);
    }
    
    public static java.util.List<String> getWailaTail(final ItemStack itemStack, final java.util.List<String> tip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return WailaApiaryDataProvider$.MODULE$.getWailaTail(itemStack, tip, accessor, config);
    }
    
    public static NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return WailaApiaryDataProvider$.MODULE$.getNBTData(player, te, tag, world, pos);
    }
    
    public static NBTTagCompound getNBTTag(final EntityPlayerMP player, final Object te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return WailaApiaryDataProvider$.MODULE$.getNBTTag(player, (TileApiary)te, tag, world, pos);
    }
    
    public static Iterable getBodyStrings(final Object target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return WailaApiaryDataProvider$.MODULE$.getBodyStrings(target, stack, acc, cfg);
    }
    
    public static Iterable getHeadStrings(final Object target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return WailaApiaryDataProvider$.MODULE$.getHeadStrings((TileApiary)target, stack, acc, cfg);
    }
    
    public static Iterable getTailStrings(final Object target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        return WailaApiaryDataProvider$.MODULE$.getTailStrings((TileApiary)target, stack, acc, cfg);
    }
}
