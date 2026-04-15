// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.block.material.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import scala.collection.immutable.List;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;
import net.minecraft.block.Block;

@ScalaSignature(bytes = "\u0006\u0001M2A!\u0001\u0002\u0001\u0017\tI!)Y:f\u00052|7m\u001b\u0006\u0003\u0007\u0011\tQA\u00197pG.T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011c\u0001\u0001\r'A\u0011Q\"E\u0007\u0002\u001d)\u00111a\u0004\u0006\u0003!!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005Iq!!\u0002\"m_\u000e\\\u0007C\u0001\u000b\u0016\u001b\u0005\u0011\u0011B\u0001\f\u0003\u00059\u0011\u0015m]3CY>\u001c7.T5yS:D\u0001\u0002\u0007\u0001\u0003\u0006\u0004%\t!G\u0001\u0005]\u0006lW-F\u0001\u001b!\tY\u0012E\u0004\u0002\u001d?5\tQDC\u0001\u001f\u0003\u0015\u00198-\u00197b\u0013\t\u0001S$\u0001\u0004Qe\u0016$WMZ\u0005\u0003E\r\u0012aa\u0015;sS:<'B\u0001\u0011\u001e\u0011!)\u0003A!A!\u0002\u0013Q\u0012!\u00028b[\u0016\u0004\u0003\u0002C\u0014\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0015\u0002\u00115\fG/\u001a:jC2\u0004\"!K\u0016\u000e\u0003)R!a\n\b\n\u00051R#\u0001C'bi\u0016\u0014\u0018.\u00197\t\u000b9\u0002A\u0011A\u0018\u0002\rqJg.\u001b;?)\r\u0001\u0014G\r\t\u0003)\u0001AQ\u0001G\u0017A\u0002iAQaJ\u0017A\u0002!\u0002")
public class BaseBlock extends Block implements BaseBlockMixin
{
    private final String name;
    private final String modId;
    
    public String modId() {
        return this.modId;
    }
    
    public void net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(final String x$1) {
        this.modId = x$1;
    }
    
    public List<IProperty<? extends Comparable<Comparable>>> getProperties() {
        return (List<IProperty<? extends Comparable<Comparable>>>)BaseBlockMixin$class.getProperties(this);
    }
    
    public List<IUnlistedProperty<?>> getUnlistedProperties() {
        return (List<IUnlistedProperty<?>>)BaseBlockMixin$class.getUnlistedProperties(this);
    }
    
    public final BlockStateContainer func_180661_e() {
        return BaseBlockMixin$class.createBlockState(this);
    }
    
    public void setDefaultBlockState(final IBlockState bs) {
        BaseBlockMixin$class.setDefaultBlockState(this, bs);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
        BaseBlockMixin$class.registerItemModels(this);
    }
    
    public String name() {
        return this.name;
    }
    
    public BaseBlock(final String name, final Material material) {
        this.name = name;
        super(material);
        BaseBlockMixin$class.$init$(this);
    }
}
