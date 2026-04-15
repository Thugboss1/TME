// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.IStringSerializable;

public interface IBlockEnum<T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta>
{
    PropertyEnum<T> getMappingProperty();
}
