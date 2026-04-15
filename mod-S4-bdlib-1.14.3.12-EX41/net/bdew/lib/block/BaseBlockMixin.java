// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import scala.collection.immutable.List;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005]aaB\u0001\u0003!\u0003\r\ta\u0003\u0002\u000f\u0005\u0006\u001cXM\u00117pG.l\u0015\u000e_5o\u0015\t\u0019A!A\u0003cY>\u001c7N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!D\t\u000e\u00039Q!aA\b\u000b\u0005AA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0011bBA\u0003CY>\u001c7\u000eC\u0003\u0015\u0001\u0011\u0005Q#\u0001\u0004%S:LG\u000f\n\u000b\u0002-A\u0011qCG\u0007\u00021)\t\u0011$A\u0003tG\u0006d\u0017-\u0003\u0002\u001c1\t!QK\\5u\u0011\u001di\u0002A1A\u0007\u0002y\tAA\\1nKV\tq\u0004\u0005\u0002!G9\u0011q#I\u0005\u0003Ea\ta\u0001\u0015:fI\u00164\u0017B\u0001\u0013&\u0005\u0019\u0019FO]5oO*\u0011!\u0005\u0007\u0005\bO\u0001\u0011\r\u0011\"\u0001\u001f\u0003\u0015iw\u000eZ%e\u0011\u0019I\u0003\u0001)A\u0005?\u00051Qn\u001c3JI\u0002BQa\u000b\u0001\u0005\u00021\nQbZ3u!J|\u0007/\u001a:uS\u0016\u001cX#A\u0017\u0011\u00079\u001aT'D\u00010\u0015\t\u0001\u0014'A\u0005j[6,H/\u00192mK*\u0011!\u0007G\u0001\u000bG>dG.Z2uS>t\u0017B\u0001\u001b0\u0005\u0011a\u0015n\u001d;1\u0005Yr\u0004cA\u001c;y5\t\u0001H\u0003\u0002:\u001d\u0005Q\u0001O]8qKJ$\u0018.Z:\n\u0005mB$!C%Qe>\u0004XM\u001d;z!\tid\b\u0004\u0001\u0005\u0013}R\u0013\u0011!A\u0001\u0006\u0003\u0001%!\u0001+\u0012\u0005\u0005#\u0005CA\fC\u0013\t\u0019\u0005DA\u0004O_RD\u0017N\\4\u0011\u0007\u0015SE(D\u0001G\u0015\t9\u0005*\u0001\u0003mC:<'\"A%\u0002\t)\fg/Y\u0005\u0003\u0017\u001a\u0013!bQ8na\u0006\u0014\u0018M\u00197f\u0011\u0015i\u0005\u0001\"\u0001O\u0003U9W\r^+oY&\u001cH/\u001a3Qe>\u0004XM\u001d;jKN,\u0012a\u0014\t\u0004]M\u0002\u0006GA)]!\r\u0011\u0016lW\u0007\u0002'*\u0011A+V\u0001\taJ|\u0007/\u001a:us*\u0011akV\u0001\u0007G>lWn\u001c8\u000b\u0005aC\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u00035N\u0013\u0011#S+oY&\u001cH/\u001a3Qe>\u0004XM\u001d;z!\tiD\fB\u0005^\u0019\u0006\u0005\t\u0011!B\u0001=\n\u0019q\fJ\u0019\u0012\u0005\u0005{\u0006CA\fa\u0013\t\t\u0007DA\u0002B]fDQa\u0019\u0001\u0005F\u0011\f\u0001c\u0019:fCR,'\t\\8dWN#\u0018\r^3\u0015\u0003\u0015\u0004\"AZ5\u000e\u0003\u001dT!\u0001\u001b\b\u0002\u000bM$\u0018\r^3\n\u0005)<'a\u0005\"m_\u000e\\7\u000b^1uK\u000e{g\u000e^1j]\u0016\u0014\b\"\u00027\u0001\t\u0003i\u0017\u0001F:fi\u0012+g-Y;mi\ncwnY6Ti\u0006$X\r\u0006\u0002\u0017]\")qn\u001ba\u0001a\u0006\u0011!m\u001d\t\u0003MFL!A]4\u0003\u0017%\u0013En\\2l'R\fG/\u001a\u0005\u0006i\u0002!\t!F\u0001\u0013e\u0016<\u0017n\u001d;fe&#X-\\'pI\u0016d7\u000f\u000b\u0003tmz|\bCA<}\u001b\u0005A(BA={\u0003)\u0011X\r\\1v]\u000eDWM\u001d\u0006\u0003w^\u000b1AZ7m\u0013\ti\bP\u0001\u0005TS\u0012,wJ\u001c7z\u0003\u00151\u0018\r\\;fI\t\t\t!\u0003\u0003\u0002\u0004\u0005\u0015\u0011AB\"M\u0013\u0016sEKC\u0002\u0002\ba\fAaU5eK\"q\u00111\u0002\u0001\u0011\u0002\u0007\u0005\t\u0011\"\u0003\u0002\u000e\u0005M\u0011!F:va\u0016\u0014He]3u\t\u00164\u0017-\u001e7u'R\fG/\u001a\u000b\u0004-\u0005=\u0001\"CA\t\u0003\u0013\t\t\u00111\u0001q\u0003\rAH%M\u0005\u0004\u0003+\t\u0012aD:fi\u0012+g-Y;miN#\u0018\r^3")
public interface BaseBlockMixin
{
    void net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(final String p0);
    
    String name();
    
    String modId();
    
    List<IProperty<? extends Comparable<Comparable>>> getProperties();
    
    List<IUnlistedProperty<?>> getUnlistedProperties();
    
    BlockStateContainer createBlockState();
    
    void setDefaultBlockState(final IBlockState p0);
    
    @SideOnly(Side.CLIENT)
    void registerItemModels();
}
