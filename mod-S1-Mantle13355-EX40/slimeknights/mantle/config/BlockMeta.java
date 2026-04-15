// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.config;

import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import net.minecraft.util.ResourceLocation;
import slimeknights.mantle.configurate.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import slimeknights.mantle.configurate.objectmapping.serialize.TypeSerializer;

public class BlockMeta
{
    private static final BlockMeta MISSING;
    public static final transient TypeSerializer<BlockMeta> SERIALIZER;
    public Block block;
    public int metadata;
    
    public BlockMeta() {
    }
    
    public BlockMeta(final Block block, final int metadata) {
        this.block = block;
        this.metadata = metadata;
    }
    
    public static BlockMeta of(final IBlockState state) {
        return new BlockMeta(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BlockMeta blockMeta = (BlockMeta)o;
        return this.metadata == blockMeta.metadata && ((this.block != null) ? this.block.equals(blockMeta.block) : (blockMeta.block == null));
    }
    
    @Override
    public int hashCode() {
        int result = (this.block != null) ? this.block.hashCode() : 0;
        result = 31 * result + this.metadata;
        return result;
    }
    
    @Override
    public String toString() {
        String val = this.block.getRegistryName().toString();
        if (this.metadata > -1) {
            val = val + ":" + this.metadata;
        }
        return val;
    }
    
    static {
        MISSING = new BlockMeta(Blocks.field_150350_a, 0);
        SERIALIZER = new TypeSerializer<BlockMeta>() {
            @Override
            public BlockMeta deserialize(final TypeToken<?> typeToken, final ConfigurationNode configurationNode) throws ObjectMappingException {
                final String val = configurationNode.getString();
                final String[] parts = val.split(":");
                final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(parts[0], parts[1]));
                if (block == Blocks.field_150350_a) {
                    return BlockMeta.MISSING;
                }
                int meta = -1;
                if (parts.length > 2) {
                    meta = Integer.valueOf(parts[2]);
                }
                return new BlockMeta(block, meta);
            }
            
            @Override
            public void serialize(final TypeToken<?> typeToken, final BlockMeta blockMeta, final ConfigurationNode configurationNode) throws ObjectMappingException {
                configurationNode.setValue(blockMeta.toString());
            }
        };
    }
}
