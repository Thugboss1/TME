// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import net.minecraft.util.BlockRenderLayer;
import java.util.Collection;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import cofh.thermalexpansion.block.storage.BlockTank;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.init.TEProps;
import net.minecraftforge.common.property.IUnlistedProperty;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import cofh.thermalexpansion.block.storage.TileTank;
import cofh.core.util.helpers.RenderHelper;
import net.minecraftforge.fluids.FluidStack;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermalexpansion.init.TETextures;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.render.CCModel;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;

public class BakeryTank implements ILayeredBlockBakery
{
    public static final BakeryTank INSTANCE;
    public static final int RENDER_LEVELS = 100;
    private static CCModel[] modelFluid;
    private static CCModel modelFrame;
    
    private static void generateModels() {
        final Cuboid6 box = new Cuboid6(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
        final double inset = 0.0625;
        CCModel.generateBackface(BakeryTank.modelFrame = CCModel.quadModel(48).generateBlock(0, box), 0, BakeryTank.modelFrame, 24, 24);
        BakeryTank.modelFrame.computeNormals();
        for (int i = 24; i < 48; ++i) {
            BakeryTank.modelFrame.verts[i].vec.add(BakeryTank.modelFrame.normals()[i].copy().multiply(inset));
        }
        BakeryTank.modelFrame.shrinkUVs(0.001953125);
    }
    
    private static void generateFluidModels() {
        final double minXZ = 0.185546875;
        final double maxXZ = 0.814453125;
        final double minY = 0.060546875;
        final double maxY = 1.0 - minY;
        final double increment = (maxY - minY) / 100.0;
        for (int i = 1; i < 101; ++i) {
            final double yLevel = minY + increment * i;
            BakeryTank.modelFluid[i - 1] = CCModel.quadModel(24).generateBlock(0, minXZ, minY, minXZ, maxXZ, yLevel, maxXZ).computeNormals();
        }
    }
    
    protected void renderFrame(final CCRenderState ccrs, final boolean creative, int level, final int mode) {
        if (creative) {
            level = 5;
        }
        BakeryTank.modelFrame.render(ccrs, 0, 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_BOTTOM[mode][level]) });
        BakeryTank.modelFrame.render(ccrs, 24, 28, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_BOTTOM[mode][level]) });
        BakeryTank.modelFrame.render(ccrs, 4, 8, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_TOP[level]) });
        BakeryTank.modelFrame.render(ccrs, 28, 32, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_TOP[level]) });
        for (int i = 8; i < 24; i += 4) {
            BakeryTank.modelFrame.render(ccrs, i, i + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_SIDE[mode][level]) });
        }
        for (int i = 32; i < 48; i += 4) {
            BakeryTank.modelFrame.render(ccrs, i, i + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_SIDE[mode][level]) });
        }
    }
    
    protected void renderLock(final CCRenderState ccrs) {
        for (int i = 8; i < 24; i += 4) {
            BakeryTank.modelFrame.render(ccrs, i, i + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.TANK_SIDE_LOCK) });
        }
    }
    
    protected void renderFluid(final CCRenderState ccrs, final boolean creative, final int level, final int holding, final FluidStack stack) {
        if (stack == null || stack.amount <= 0) {
            return;
        }
        final Fluid fluid = stack.getFluid();
        ccrs.setFluidColour(stack);
        final TextureAtlasSprite fluidTex = RenderHelper.getFluidTexture(stack);
        int fluidLevel = 99;
        if (fluid.isGaseous(stack)) {
            ccrs.alphaOverride = (creative ? 224 : (32 + Math.max(192 * stack.amount / TileTank.getMaxCapacity(level, holding), 192)));
        }
        else if (!creative) {
            fluidLevel = (int)Math.min(99L, stack.amount * 100L / TileTank.getMaxCapacity(level, holding));
        }
        BakeryTank.modelFluid[fluidLevel].render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(fluidTex) });
    }
    
    public IExtendedBlockState handleState(IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Null tile. Position: %s", new Object[] { pos }));
        }
        if (!(tile instanceof TileTank)) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Tile is not an instance of TileTank, was %s. Pos: %s", new Object[] { tile.getClass().getName(), pos }));
        }
        state = state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.OK);
        state = state.withProperty((IUnlistedProperty)TEProps.TILE_TANK, (Object)tile);
        return state;
    }
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null && !stack.func_190926_b()) {
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            final boolean creative = BlockTank.itemBlock.isCreative(stack);
            final int level = BlockTank.itemBlock.getLevel(stack);
            final int holding = EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack);
            FluidStack fluid = null;
            if (stack.func_77978_p() != null) {
                fluid = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("Fluid"));
            }
            this.renderFrame(ccrs, creative, level, 0);
            this.renderFluid(ccrs, creative, level, holding, fluid);
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public List<BakedQuad> bakeLayerFace(final EnumFacing face, final BlockRenderLayer layer, final IExtendedBlockState state) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null && state != null) {
            final TileTank tank = (TileTank)state.getValue((IUnlistedProperty)TEProps.TILE_TANK);
            final boolean creative = tank.isCreative;
            final int level = tank.getLevel();
            final int holding = tank.enchantHolding;
            final int mode = tank.getTransferOut() ? 1 : 0;
            final boolean lock = tank.isLocked();
            final FluidStack fluidStack = tank.getTankFluid();
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            if (layer == BlockRenderLayer.CUTOUT) {
                this.renderFrame(ccrs, creative, level, mode);
                if (lock) {
                    this.renderLock(ccrs);
                }
            }
            else {
                this.renderFluid(ccrs, creative, level, holding, fluidStack);
            }
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    static {
        INSTANCE = new BakeryTank();
        BakeryTank.modelFluid = new CCModel[100];
        BakeryTank.modelFrame = CCModel.quadModel(48);
        generateModels();
        generateFluidModels();
    }
}
