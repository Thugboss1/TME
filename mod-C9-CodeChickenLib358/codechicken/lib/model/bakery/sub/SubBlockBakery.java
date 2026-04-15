// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery.sub;

import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.collect.ImmutableList;
import codechicken.lib.model.bakery.generation.ISimpleBlockBakery;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import codechicken.lib.model.bakery.key.IItemStackKeyGenerator;
import codechicken.lib.model.bakery.key.IBlockStateKeyGenerator;
import java.util.HashMap;
import codechicken.lib.model.bakery.generation.IBlockBakery;
import java.util.Map;
import codechicken.lib.texture.TextureUtils;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;

public class SubBlockBakery implements ILayeredBlockBakery, TextureUtils.IIconRegister
{
    private final Map<Integer, IBlockBakery> subBakeries;
    private final SubBlockStateKeyGenerator blockKeyGenerator;
    private final SubItemStackKeyGenerator itemKeyGenerator;
    
    public SubBlockBakery() {
        this.subBakeries = new HashMap<Integer, IBlockBakery>();
        this.blockKeyGenerator = new SubBlockStateKeyGenerator();
        this.itemKeyGenerator = new SubItemStackKeyGenerator();
    }
    
    public void registerSubBakery(final int meta, final IBlockBakery bakery) {
        this.subBakeries.put(meta, bakery);
    }
    
    public void registerSubBakery(final int meta, final IBlockBakery bakery, final IBlockStateKeyGenerator blockKeyGen) {
        this.registerSubBakery(meta, bakery, blockKeyGen, null);
    }
    
    public void registerSubBakery(final int meta, final IBlockBakery bakery, final IItemStackKeyGenerator itemKeyGen) {
        this.registerSubBakery(meta, bakery, null, itemKeyGen);
    }
    
    public void registerSubBakery(final int meta, final IBlockBakery bakery, final IBlockStateKeyGenerator blockKeyGen, final IItemStackKeyGenerator itemKeyGen) {
        this.subBakeries.put(meta, bakery);
        if (blockKeyGen != null) {
            this.blockKeyGenerator.register(meta, blockKeyGen);
        }
        if (itemKeyGen != null) {
            this.itemKeyGenerator.register(meta, itemKeyGen);
        }
    }
    
    public SubBlockBakery registerKeyGens(final Block block) {
        this.registerBlockKeyGen(block);
        this.registerItemKeyGen(Item.func_150898_a(block));
        return this;
    }
    
    public SubBlockBakery registerBlockKeyGen(final Block block) {
        ModelBakery.registerBlockKeyGenerator(block, this.blockKeyGenerator);
        return this;
    }
    
    public SubBlockBakery registerItemKeyGen(final Item block) {
        ModelBakery.registerItemKeyGenerator(block, this.itemKeyGenerator);
        return this;
    }
    
    public SubBlockStateKeyGenerator getBlockKeyGen() {
        return this.blockKeyGenerator;
    }
    
    public SubItemStackKeyGenerator getItemKeyGen() {
        return this.itemKeyGenerator;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> bakeLayerFace(final EnumFacing face, final BlockRenderLayer layer, final IExtendedBlockState state) {
        final IBlockBakery bakery = this.subBakeries.get(state.func_177230_c().func_176201_c((IBlockState)state));
        if (bakery instanceof ISimpleBlockBakery) {
            if (state.func_177230_c().canRenderInLayer((IBlockState)state, layer)) {
                return ((ISimpleBlockBakery)bakery).bakeQuads(face, state);
            }
        }
        else if (bakery instanceof ILayeredBlockBakery) {
            return ((ILayeredBlockBakery)bakery).bakeLayerFace(face, layer, state);
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IExtendedBlockState handleState(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IBlockBakery bakery = this.subBakeries.get(state.func_177230_c().func_176201_c((IBlockState)state));
        if (bakery == null) {
            return state;
        }
        return bakery.handleState(state, world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final IBlockBakery bakery = this.subBakeries.get(stack.func_77960_j());
        if (bakery == null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        return bakery.bakeItemQuads(face, stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerIcons(final TextureMap textureMap) {
        for (final IBlockBakery bakery : this.subBakeries.values()) {
            if (bakery instanceof TextureUtils.IIconRegister) {
                ((TextureUtils.IIconRegister)bakery).registerIcons(textureMap);
            }
        }
    }
}
