// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.texture.IWorldBlockTextureProvider;
import net.minecraft.util.BlockRenderLayer;
import codechicken.lib.texture.IItemBlockTextureProvider;
import java.util.Collection;
import cofh.thermalexpansion.init.TEBlocks;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.init.TEProps;
import cofh.thermalexpansion.block.device.TileDeviceBase;
import net.minecraftforge.common.property.IUnlistedProperty;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;

public class BakeryDevice extends CubeBakeryBase
{
    public static final BakeryDevice INSTANCE;
    
    public IExtendedBlockState handleState(IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Null tile. Position: %s", new Object[] { pos }));
        }
        if (!(tile instanceof TileDeviceBase)) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Tile is not an instance of TileDeviceBase, was %s. Pos: %s", new Object[] { tile.getClass().getName(), pos }));
        }
        state = state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.OK);
        state = state.withProperty((IUnlistedProperty)TEProps.TILE_DEVICE, (Object)tile);
        state = state.withProperty((IUnlistedProperty)TEProps.BAKERY_WORLD, (Object)world);
        return state;
    }
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face != null && !stack.func_190926_b()) {
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            final CCRenderState ccrs = CCRenderState.instance();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            final IItemBlockTextureProvider provider = (IItemBlockTextureProvider)TEBlocks.blockDevice;
            this.renderFace(ccrs, face, provider.getTexture(face, stack), -1);
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public List<BakedQuad> bakeLayerFace(final EnumFacing face, final BlockRenderLayer layer, final IExtendedBlockState state) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face != null && state != null) {
            final Block block = state.func_177230_c();
            final IWorldBlockTextureProvider provider = (IWorldBlockTextureProvider)block;
            final TileDeviceBase tile = (TileDeviceBase)state.getValue((IUnlistedProperty)TEProps.TILE_DEVICE);
            final IBlockAccess world = (IBlockAccess)state.getValue((IUnlistedProperty)TEProps.BAKERY_WORLD);
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            this.renderFace(ccrs, face, provider.getTexture(face, (IBlockState)state, layer, world, tile.func_174877_v()), tile.getColorMask(layer, face));
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    static {
        INSTANCE = new BakeryDevice();
    }
}
