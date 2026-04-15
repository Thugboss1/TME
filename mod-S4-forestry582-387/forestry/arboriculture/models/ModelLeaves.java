// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import forestry.api.core.IModelBaker;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.arboriculture.genetics.TreeDefinition;
import forestry.core.tiles.TileUtil;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import forestry.core.proxy.Proxies;
import forestry.arboriculture.genetics.TreeRoot;
import forestry.api.arboriculture.ITree;
import forestry.arboriculture.tiles.TileLeaves;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.arboriculture.blocks.BlockForestryLeaves;
import forestry.core.models.ModelBlockCached;

@SideOnly(Side.CLIENT)
public class ModelLeaves extends ModelBlockCached<BlockForestryLeaves, Key>
{
    @Override
    protected Key getInventoryKey(final ItemStack itemStack) {
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        final TileLeaves leaves = new TileLeaves();
        if (itemStack.func_77978_p() != null) {
            leaves.func_145839_a(itemStack.func_77978_p());
        }
        else {
            leaves.setTree(TreeRoot.treeTemplates.get(0));
        }
        final boolean fancy = Proxies.render.fancyGraphicsEnabled();
        final ResourceLocation leafLocation = leaves.getLeaveSprite(fancy);
        final ResourceLocation fruitLocation = leaves.getFruitSprite();
        return new Key(map.func_110572_b(leafLocation.toString()), (fruitLocation != null) ? map.func_110572_b(fruitLocation.toString()) : null, fancy);
    }
    
    @Override
    protected Key getWorldKey(final IBlockState state) {
        final IExtendedBlockState stateExtended = (IExtendedBlockState)state;
        final IBlockAccess world = (IBlockAccess)stateExtended.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
        final BlockPos pos = (BlockPos)stateExtended.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
        final boolean fancy = Proxies.render.fancyGraphicsEnabled();
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        if (world == null || pos == null) {
            return this.createEmptyKey(map, fancy);
        }
        final TileLeaves tile = TileUtil.getTile(world, pos, TileLeaves.class);
        if (tile == null) {
            return this.createEmptyKey(map, fancy);
        }
        final ResourceLocation leafLocation = tile.getLeaveSprite(fancy);
        final ResourceLocation fruitLocation = tile.getFruitSprite();
        return new Key(map.func_110572_b(leafLocation.toString()), (fruitLocation != null) ? map.func_110572_b(fruitLocation.toString()) : null, fancy);
    }
    
    private Key createEmptyKey(final TextureMap map, final boolean fancy) {
        final IAlleleTreeSpecies oakSpecies = TreeDefinition.Oak.getIndividual().getGenome().getPrimary();
        final ResourceLocation spriteLocation = oakSpecies.getLeafSpriteProvider().getSprite(false, fancy);
        final TextureAtlasSprite sprite = map.func_110572_b(spriteLocation.toString());
        return new Key(sprite, null, fancy);
    }
    
    @Override
    protected void bakeBlock(final BlockForestryLeaves block, final Key key, final IModelBaker baker, final boolean inventory) {
        baker.addBlockModel(null, key.leafSprite, 0);
        if (key.fruitSprite != null) {
            baker.addBlockModel(null, key.fruitSprite, 2);
        }
        baker.setParticleSprite(key.leafSprite);
    }
    
    public ModelLeaves() {
        super(BlockForestryLeaves.class);
    }
    
    public static class Key
    {
        public final TextureAtlasSprite leafSprite;
        @Nullable
        public final TextureAtlasSprite fruitSprite;
        public final boolean fancy;
        private final int hashCode;
        
        public Key(final TextureAtlasSprite leafSprite, @Nullable final TextureAtlasSprite fruitSprite, final boolean fancy) {
            this.leafSprite = leafSprite;
            this.fruitSprite = fruitSprite;
            this.fancy = fancy;
            this.hashCode = Objects.hash(leafSprite, fruitSprite, fancy);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (other == null || !(other instanceof Key)) {
                return false;
            }
            final Key otherKey = (Key)other;
            return otherKey.leafSprite == this.leafSprite && otherKey.fruitSprite == this.fruitSprite && otherKey.fancy == this.fancy;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
