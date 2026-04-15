// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.models;

import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.core.IModelBaker;
import forestry.core.tiles.TileUtil;
import forestry.farming.tiles.TileFarm;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import forestry.farming.blocks.EnumFarmBlockType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.farming.blocks.BlockFarm;
import forestry.core.models.ModelBlockCached;

@SideOnly(Side.CLIENT)
public class ModelFarmBlock extends ModelBlockCached<BlockFarm, Key>
{
    public ModelFarmBlock() {
        super(BlockFarm.class);
    }
    
    @Override
    protected Key getInventoryKey(final ItemStack stack) {
        final EnumFarmBlockTexture texture = EnumFarmBlockTexture.getFromCompound(stack.func_77978_p());
        final EnumFarmBlockType type = EnumFarmBlockType.VALUES[stack.func_77952_i()];
        return new Key(texture, type);
    }
    
    @Override
    protected Key getWorldKey(final IBlockState state) {
        final IExtendedBlockState stateExtended = (IExtendedBlockState)state;
        final IBlockAccess world = (IBlockAccess)stateExtended.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
        final BlockPos pos = (BlockPos)stateExtended.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
        final TileFarm farm = TileUtil.getTile(world, pos, TileFarm.class);
        EnumFarmBlockTexture texture = EnumFarmBlockTexture.BRICK;
        EnumFarmBlockType type = EnumFarmBlockType.PLAIN;
        if (farm != null) {
            texture = farm.getFarmBlockTexture();
            type = farm.getFarmBlockType();
        }
        return new Key(texture, type);
    }
    
    @Override
    protected void bakeBlock(final BlockFarm blockFarm, final Key key, final IModelBaker baker, final boolean inventory) {
        final TextureAtlasSprite[] textures = getSprites(key.texture);
        baker.addBlockModel(null, textures, 0);
        baker.addBlockModel(null, getOverlaySprites(key.type), 0);
        baker.setParticleSprite(textures[0]);
    }
    
    private static TextureAtlasSprite[] getSprites(final EnumFarmBlockTexture texture) {
        final TextureAtlasSprite[] textures = { EnumFarmBlockTexture.getSprite(texture, 0), EnumFarmBlockTexture.getSprite(texture, 1), EnumFarmBlockTexture.getSprite(texture, 2), EnumFarmBlockTexture.getSprite(texture, 3), EnumFarmBlockTexture.getSprite(texture, 4), EnumFarmBlockTexture.getSprite(texture, 5) };
        return textures;
    }
    
    private static TextureAtlasSprite[] getOverlaySprites(final EnumFarmBlockType farmType) {
        final TextureAtlasSprite[] textures = { EnumFarmBlockType.getSprite(farmType, 0), EnumFarmBlockType.getSprite(farmType, 1), EnumFarmBlockType.getSprite(farmType, 2), EnumFarmBlockType.getSprite(farmType, 3), EnumFarmBlockType.getSprite(farmType, 4), EnumFarmBlockType.getSprite(farmType, 5) };
        return textures;
    }
    
    public static class Key
    {
        public final EnumFarmBlockTexture texture;
        public final EnumFarmBlockType type;
        private final int hashCode;
        
        public Key(final EnumFarmBlockTexture texture, final EnumFarmBlockType type) {
            this.texture = texture;
            this.type = type;
            this.hashCode = Objects.hash(texture, type);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (other == null || !(other instanceof Key)) {
                return false;
            }
            final Key otherKey = (Key)other;
            return otherKey.texture == this.texture && otherKey.type == this.type;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
