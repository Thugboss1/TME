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
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.extratrees.genetics.ETTreeDefinition;
import binnie.extratrees.blocks.BlockETDecorativeLeaves;
import forestry.core.models.ModelBlockCached;

@SideOnly(Side.CLIENT)
public class ModelETDecorativeLeaves extends ModelBlockCached<BlockETDecorativeLeaves, ETTreeDefinition>
{
    public ModelETDecorativeLeaves() {
        super((Class)BlockETDecorativeLeaves.class);
    }
    
    protected ETTreeDefinition getInventoryKey(final ItemStack stack) {
        final Block block = Block.func_149634_a(stack.func_77973_b());
        if (!(block instanceof BlockETDecorativeLeaves)) {
            return null;
        }
        final BlockETDecorativeLeaves bBlock = (BlockETDecorativeLeaves)block;
        return bBlock.getTreeType(stack.func_77960_j());
    }
    
    protected ETTreeDefinition getWorldKey(final IBlockState state) {
        final Block block = state.func_177230_c();
        if (!(block instanceof BlockETDecorativeLeaves)) {
            return null;
        }
        final BlockETDecorativeLeaves bBlock = (BlockETDecorativeLeaves)block;
        return (ETTreeDefinition)state.func_177229_b((IProperty)bBlock.getVariant());
    }
    
    protected void bakeBlock(final BlockETDecorativeLeaves block, final ETTreeDefinition treeDefinition, final IModelBaker baker, final boolean inventory) {
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        final ITreeGenome genome = treeDefinition.getGenome();
        final IAlleleTreeSpecies species = genome.getPrimary();
        final ILeafSpriteProvider leafSpriteProvider = species.getLeafSpriteProvider();
        final ResourceLocation leafSpriteLocation = leafSpriteProvider.getSprite(false, Proxies.render.fancyGraphicsEnabled());
        final TextureAtlasSprite leafSprite = map.func_110572_b(leafSpriteLocation.toString());
        baker.addBlockModel((BlockPos)null, leafSprite, 0);
        baker.setParticleSprite(leafSprite);
    }
    
    protected IBakedModel bakeModel(final IBlockState state, final ETTreeDefinition key, final BlockETDecorativeLeaves block) {
        if (key == null) {
            return null;
        }
        final IModelBaker baker = (IModelBaker)new ModelBaker();
        if (!this.blockClass.isInstance(block)) {
            return null;
        }
        final BlockETDecorativeLeaves bBlock = this.blockClass.cast(block);
        this.bakeBlock(bBlock, key, baker, false);
        this.onCreateModel(this.blockModel = baker.bakeModel(false));
        return (IBakedModel)this.blockModel;
    }
}
