// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.models;

import forestry.core.models.baker.ModelBaker;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.math.BlockPos;
import forestry.core.proxy.Proxies;
import net.minecraft.client.Minecraft;
import forestry.api.core.IModelBaker;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Preconditions;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import binnie.extratrees.genetics.ETTreeDefinition;
import binnie.extratrees.blocks.BlockETDefaultLeaves;
import forestry.core.models.ModelBlockCached;

public class ModelDefaultETLeaves extends ModelBlockCached<BlockETDefaultLeaves, ETTreeDefinition>
{
    public ModelDefaultETLeaves() {
        super((Class)BlockETDefaultLeaves.class);
    }
    
    protected ETTreeDefinition getInventoryKey(final ItemStack stack) {
        final Block block = Block.func_149634_a(stack.func_77973_b());
        Preconditions.checkArgument(block instanceof BlockETDefaultLeaves, (Object)"ItemStack must be for default leaves.");
        final BlockETDefaultLeaves bBlock = (BlockETDefaultLeaves)block;
        return bBlock.getTreeType(stack.func_77960_j());
    }
    
    protected ETTreeDefinition getWorldKey(final IBlockState state) {
        final Block block = state.func_177230_c();
        Preconditions.checkArgument(block instanceof BlockETDefaultLeaves, (Object)"state must be for default leaves.");
        final BlockETDefaultLeaves bBlock = (BlockETDefaultLeaves)block;
        final ETTreeDefinition treeDefinition = bBlock.getTreeDefinition(state);
        Preconditions.checkNotNull((Object)treeDefinition);
        return treeDefinition;
    }
    
    protected void bakeBlock(final BlockETDefaultLeaves block, final ETTreeDefinition treeDefinition, final IModelBaker baker, final boolean inventory) {
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        final ITreeGenome genome = treeDefinition.getGenome();
        final IAlleleTreeSpecies species = genome.getPrimary();
        final ILeafSpriteProvider leafSpriteProvider = species.getLeafSpriteProvider();
        final ResourceLocation leafSpriteLocation = leafSpriteProvider.getSprite(false, Proxies.render.fancyGraphicsEnabled());
        final TextureAtlasSprite leafSprite = map.func_110572_b(leafSpriteLocation.toString());
        baker.addBlockModel((BlockPos)null, leafSprite, 0);
        baker.setParticleSprite(leafSprite);
    }
    
    protected IBakedModel bakeModel(final IBlockState state, final ETTreeDefinition key, final BlockETDefaultLeaves block) {
        if (key == null) {
            return null;
        }
        final IModelBaker baker = (IModelBaker)new ModelBaker();
        if (!this.blockClass.isInstance(block)) {
            return null;
        }
        final BlockETDefaultLeaves bBlock = this.blockClass.cast(block);
        this.bakeBlock(bBlock, key, baker, false);
        this.onCreateModel(this.blockModel = baker.bakeModel(false));
        return (IBakedModel)this.blockModel;
    }
}
