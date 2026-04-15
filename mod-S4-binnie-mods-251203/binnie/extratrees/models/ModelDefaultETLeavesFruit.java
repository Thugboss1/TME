// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.models;

import java.util.Objects;
import forestry.core.models.baker.ModelBaker;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.client.renderer.texture.TextureMap;
import binnie.extratrees.genetics.ETTreeDefinition;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import forestry.api.core.IModelBaker;
import binnie.extratrees.blocks.property.PropertyETTypeFruit;
import net.minecraft.block.state.IBlockState;
import forestry.core.proxy.Proxies;
import com.google.common.base.Preconditions;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.extratrees.blocks.BlockETDefaultLeavesFruit;
import forestry.core.models.ModelBlockCached;

@SideOnly(Side.CLIENT)
public class ModelDefaultETLeavesFruit extends ModelBlockCached<BlockETDefaultLeavesFruit, Key>
{
    public ModelDefaultETLeavesFruit() {
        super((Class)BlockETDefaultLeavesFruit.class);
    }
    
    protected Key getInventoryKey(final ItemStack stack) {
        final Block block = Block.func_149634_a(stack.func_77973_b());
        Preconditions.checkArgument(block instanceof BlockETDefaultLeavesFruit, (Object)"ItemStack must be for default fruit leaves.");
        final BlockETDefaultLeavesFruit bBlock = (BlockETDefaultLeavesFruit)block;
        return new Key(bBlock.getTreeType(stack.func_77960_j()).definition, Proxies.render.fancyGraphicsEnabled());
    }
    
    protected Key getWorldKey(final IBlockState state) {
        final Block block = state.func_177230_c();
        Preconditions.checkArgument(block instanceof BlockETDefaultLeavesFruit, (Object)"state must be for default fruit leaves.");
        final BlockETDefaultLeavesFruit bBlock = (BlockETDefaultLeavesFruit)block;
        final PropertyETTypeFruit.LeafVariant leafVariant = bBlock.getLeafVariant(state);
        Preconditions.checkNotNull((Object)leafVariant);
        return new Key(leafVariant.definition, Proxies.render.fancyGraphicsEnabled());
    }
    
    protected void bakeBlock(final BlockETDefaultLeavesFruit block, final Key key, final IModelBaker baker, final boolean inventory) {
        final ETTreeDefinition treeDefinition = key.definition;
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        final ITreeGenome genome = treeDefinition.getGenome();
        final IAlleleTreeSpecies species = genome.getPrimary();
        final ILeafSpriteProvider leafSpriteProvider = species.getLeafSpriteProvider();
        final ResourceLocation leafSpriteLocation = leafSpriteProvider.getSprite(false, key.fancy);
        final TextureAtlasSprite leafSprite = map.func_110572_b(leafSpriteLocation.toString());
        baker.addBlockModel((BlockPos)null, leafSprite, 0);
        final ResourceLocation fruitSpriteLocation = genome.getFruitProvider().getDecorativeSprite();
        if (fruitSpriteLocation != null) {
            final TextureAtlasSprite fruitSprite = map.func_110572_b(fruitSpriteLocation.toString());
            baker.addBlockModel((BlockPos)null, fruitSprite, 2);
        }
        baker.setParticleSprite(leafSprite);
    }
    
    protected IBakedModel bakeModel(final IBlockState state, final Key key, final BlockETDefaultLeavesFruit block) {
        final IModelBaker baker = (IModelBaker)new ModelBaker();
        this.bakeBlock(block, key, baker, false);
        this.onCreateModel(this.blockModel = baker.bakeModel(false));
        return (IBakedModel)this.blockModel;
    }
    
    public static class Key
    {
        public final ETTreeDefinition definition;
        public final boolean fancy;
        private final int hashCode;
        
        public Key(final ETTreeDefinition definition, final boolean fancy) {
            this.definition = definition;
            this.fancy = fancy;
            this.hashCode = Objects.hash(definition, fancy);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (!(other instanceof Key)) {
                return false;
            }
            final Key otherKey = (Key)other;
            return otherKey.definition == this.definition && otherKey.fancy == this.fancy;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
