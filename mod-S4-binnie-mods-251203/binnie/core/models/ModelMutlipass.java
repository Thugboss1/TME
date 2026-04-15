// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.models;

import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.core.IModelBaker;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.models.ModelBlockCached;
import binnie.core.block.IMultipassBlock;
import net.minecraft.block.Block;

@SideOnly(Side.CLIENT)
public class ModelMutlipass<B extends Block & IMultipassBlock<K>, K> extends ModelBlockCached<B, K>
{
    public ModelMutlipass(final Class<B> blockClass) {
        super((Class)blockClass);
    }
    
    protected K getInventoryKey(final ItemStack stack) {
        return ((IMultipassBlock)Block.func_149634_a(stack.func_77973_b())).getInventoryKey(stack);
    }
    
    protected K getWorldKey(final IBlockState state) {
        return ((IMultipassBlock)state.func_177230_c()).getWorldKey(state);
    }
    
    protected IBakedModel bakeModel(final IBlockState state, final K key, final B block) {
        if (key == null) {
            return null;
        }
        final AABBModelBaker baker = new AABBModelBaker();
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState stateExtended = (IExtendedBlockState)state;
            final IBlockAccess world = (IBlockAccess)stateExtended.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
            final BlockPos pos = (BlockPos)stateExtended.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
            baker.setModelBounds(state.func_185900_c(world, pos));
        }
        else {
            baker.setModelBounds(block.getItemBoundingBox());
        }
        this.bakeBlock(block, key, (IModelBaker)baker, false);
        this.onCreateModel(this.blockModel = baker.bakeModel(false));
        return (IBakedModel)this.blockModel;
    }
    
    protected void bakeBlock(final B block, final K key, final IModelBaker baker, final boolean inventory) {
        for (int pass = 0; pass < block.getRenderPasses(); ++pass) {
            final TextureAtlasSprite[] sprites = new TextureAtlasSprite[6];
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                sprites[facing.ordinal()] = block.getSprite(key, facing, pass);
            }
            baker.addBlockModel((BlockPos)null, sprites, pass);
        }
        baker.setParticleSprite(block.getSprite(key, (EnumFacing)null, 1));
    }
    
    protected IBakedModel bakeModel(final ItemStack stack, final World world, final K key) {
        if (key == null) {
            return null;
        }
        final Block block = Block.func_149634_a(stack.func_77973_b());
        if (!this.blockClass.isInstance(block)) {
            return null;
        }
        final B bBlock = this.blockClass.cast(block);
        final IModelBaker baker = (IModelBaker)new AABBModelBaker(bBlock.getItemBoundingBox());
        this.bakeBlock(bBlock, key, baker, true);
        return (IBakedModel)(this.itemModel = baker.bakeModel(true));
    }
}
