// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockCrusher implements MultiblockHandler.IMultiblock
{
    public static MultiblockCrusher instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockCrusher.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockCrusher.renderStack.func_190926_b()) {
            MultiblockCrusher.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.CRUSHER.getMeta());
        }
        GlStateManager.func_179137_b(1.5, 1.5, 2.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(5.5, 5.5, 5.5);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockCrusher.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:Crusher";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockMetalDecoration1 && state.func_177230_c().func_176201_c(state) == BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta();
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            return false;
        }
        BlockPos startPos = pos;
        side = side.func_176734_d();
        if (Utils.isOreBlockAt(world, startPos.func_177982_a(0, -1, 0), "scaffoldingSteel") && Utils.isBlockAt(world, startPos.func_177967_a(side, 2).func_177982_a(0, -1, 0), IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
            startPos = startPos.func_177967_a(side, 2);
            side = side.func_176734_d();
        }
        boolean mirrored = false;
        boolean b = this.structureCheck(world, startPos, side, mirrored);
        if (!b) {
            mirrored = true;
            b = this.structureCheck(world, startPos, side, mirrored);
        }
        if (!b) {
            return false;
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.CRUSHER.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int l = 0; l < 3; ++l) {
            for (int w = -2; w <= 2; ++w) {
                for (int h = -1; h <= 1; ++h) {
                    if ((w != -2 || h != 1) && (w != 2 || h != 1)) {
                        if (w != 2 || l != 2 || h <= -1) {
                            final int ww = mirrored ? (-w) : w;
                            final BlockPos pos2 = startPos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                            world.func_175656_a(pos2, state);
                            final TileEntity curr = world.func_175625_s(pos2);
                            if (curr instanceof TileEntityCrusher) {
                                final TileEntityCrusher tile = (TileEntityCrusher)curr;
                                tile.formed = true;
                                tile.field_174879_c = (h + 1) * 15 + l * 5 + (w + 2);
                                tile.offset = new int[] { (side == EnumFacing.WEST) ? (-l + 1) : ((side == EnumFacing.EAST) ? (l - 1) : ((side == EnumFacing.NORTH) ? ww : (-ww))), h, (side == EnumFacing.NORTH) ? (-l + 1) : ((side == EnumFacing.SOUTH) ? (l - 1) : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                                tile.mirrored = mirrored;
                                tile.func_70296_d();
                                world.func_175641_c(pos2, (Block)IEContent.blockMetalMultiblock, 255, 0);
                            }
                        }
                    }
                }
            }
        }
        return b;
    }
    
    boolean structureCheck(final World world, final BlockPos startPos, final EnumFacing dir, final boolean mirror) {
        for (int l = 0; l < 3; ++l) {
            for (int w = -2; w <= 2; ++w) {
                for (int h = -1; h <= 1; ++h) {
                    if ((w != -2 || h != 1) && (w != 2 || h != 1)) {
                        if (w != 2 || l != 2 || h <= -1) {
                            final int ww = mirror ? (-w) : w;
                            final BlockPos pos = startPos.func_177967_a(dir, l).func_177967_a(dir.func_176746_e(), ww).func_177982_a(0, h, 0);
                            if (w == -2) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (w == 2 && h == 0) {
                                if (l == 0) {
                                    if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                        return false;
                                    }
                                }
                                else if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (h == -1) {
                                if (w == 0 && l < 2) {
                                    if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                        return false;
                                    }
                                }
                                else if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                                    return false;
                                }
                            }
                            else if (h == 0) {
                                if (w == 0 && l == 1) {
                                    if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                        return false;
                                    }
                                }
                                else if (!Utils.isOreBlockAt(world, pos, "fenceSteel")) {
                                    return false;
                                }
                            }
                            else if (h == 1 && !Utils.isBlockAt(world, pos, (Block)Blocks.field_150438_bZ, -1)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockCrusher.materials;
    }
    
    static {
        MultiblockCrusher.instance = new MultiblockCrusher();
        MultiblockCrusher.structure = new ItemStack[3][3][5];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 5; ++w) {
                    if ((w != 0 || h != 2) && (w != 4 || h != 2)) {
                        if (w != 4 || l != 2 || h <= 0) {
                            if (w == 0) {
                                MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                            }
                            else if (w == 4) {
                                if (h < 1) {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                                }
                                else if (h < 2 && l == 0) {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                                }
                                else if (h < 2 && l == 1) {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                                }
                            }
                            else if (h == 0) {
                                if (w == 2 && (l == 0 || l == 1)) {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                                }
                                else {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                                }
                            }
                            else if (h == 1) {
                                if (l == 1 && w == 2) {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                                }
                                else {
                                    MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta());
                                }
                            }
                            else if (h == 2) {
                                MultiblockCrusher.structure[h][l][w] = new ItemStack((Block)Blocks.field_150438_bZ);
                            }
                        }
                    }
                }
            }
        }
        MultiblockCrusher.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 10), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 10, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack("fenceSteel", 8), new IngredientStack(new ItemStack((Block)Blocks.field_150438_bZ, 9)) };
    }
}
