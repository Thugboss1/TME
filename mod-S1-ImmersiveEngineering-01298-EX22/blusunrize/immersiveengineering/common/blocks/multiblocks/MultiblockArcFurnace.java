// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsIE;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockArcFurnace implements MultiblockHandler.IMultiblock
{
    public static MultiblockArcFurnace instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockArcFurnace.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @Override
    public IBlockState getBlockstateFromStack(final int index, final ItemStack stack) {
        if (!stack.func_190926_b()) {
            if (stack.func_77973_b() == Items.field_151066_bu) {
                return Blocks.field_150383_bp.func_176223_P();
            }
            if (stack.func_77973_b() instanceof ItemBlock) {
                return ((ItemBlock)stack.func_77973_b()).func_179223_d().func_176203_a(stack.func_77952_i());
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockArcFurnace.renderStack.func_190926_b()) {
            MultiblockArcFurnace.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.ARC_FURNACE.getMeta());
        }
        GlStateManager.func_179137_b(2.5, 2.25, 2.25);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(6.5, 6.5, 6.5);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockArcFurnace.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:ArcFurnace";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150383_bp;
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side == EnumFacing.UP || side == EnumFacing.DOWN) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z);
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
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.ARC_FURNACE.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int l = 0; l < 5; ++l) {
            for (int w = -2; w <= 2; ++w) {
                for (int h = 0; h < 5; ++h) {
                    if (!MultiblockArcFurnace.structure[h][l][w + 2].func_190926_b()) {
                        final int ww = mirrored ? (-w) : w;
                        final BlockPos pos2 = startPos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                        world.func_175656_a(pos2, state);
                        final TileEntity curr = world.func_175625_s(pos2);
                        if (curr instanceof TileEntityArcFurnace) {
                            final TileEntityArcFurnace tile = (TileEntityArcFurnace)curr;
                            tile.formed = true;
                            tile.field_174879_c = h * 25 + l * 5 + (w + 2);
                            tile.offset = new int[] { (side == EnumFacing.WEST) ? (-l + 2) : ((side == EnumFacing.EAST) ? (l - 2) : ((side == EnumFacing.NORTH) ? ww : (-ww))), h - 1, (side == EnumFacing.NORTH) ? (-l + 2) : ((side == EnumFacing.SOUTH) ? (l - 2) : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                            tile.mirrored = mirrored;
                            tile.func_70296_d();
                            world.func_175641_c(pos2, (Block)IEContent.blockMetalMultiblock, 255, 0);
                        }
                    }
                }
            }
        }
        return b;
    }
    
    boolean structureCheck(final World world, final BlockPos startPos, final EnumFacing dir, final boolean mirror) {
        for (int l = 0; l < 5; ++l) {
            for (int w = -2; w <= 2; ++w) {
                for (int h = 0; h < 5; ++h) {
                    if (!MultiblockArcFurnace.structure[h][l][w + 2].func_190926_b()) {
                        final int ww = mirror ? (-w) : w;
                        final BlockPos pos = startPos.func_177967_a(dir, l).func_177967_a(dir.func_176746_e(), ww).func_177982_a(0, h, 0);
                        if (world.func_175623_d(pos)) {
                            return false;
                        }
                        if (OreDictionary.itemMatches(MultiblockArcFurnace.structure[h][l][w + 2], new ItemStack(Items.field_151066_bu), true)) {
                            if (!Utils.isBlockAt(world, pos, (Block)Blocks.field_150383_bp, 32767)) {
                                return false;
                            }
                        }
                        else if (OreDictionary.itemMatches(MultiblockArcFurnace.structure[h][l][w + 2], new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta()), true)) {
                            if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                                return false;
                            }
                        }
                        else if (OreDictionary.itemMatches(MultiblockArcFurnace.structure[h][l][w + 2], new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta()), true)) {
                            if (!Utils.isOreBlockAt(world, pos, "blockSheetmetalSteel")) {
                                return false;
                            }
                        }
                        else if (OreDictionary.itemMatches(MultiblockArcFurnace.structure[h][l][w + 2], new ItemStack((Block)IEContent.blockSheetmetalSlabs, 1, BlockTypes_MetalsAll.STEEL.getMeta()), true)) {
                            if (!Utils.isOreBlockAt(world, pos, "slabSheetmetalSteel")) {
                                return false;
                            }
                        }
                        else if (OreDictionary.itemMatches(MultiblockArcFurnace.structure[h][l][w + 2], new ItemStack((Block)IEContent.blockStorage, 1, BlockTypes_MetalsIE.STEEL.getMeta()), true)) {
                            if (!Utils.isOreBlockAt(world, pos, "blockSteel")) {
                                return false;
                            }
                        }
                        else {
                            final Block b = Block.func_149634_a(MultiblockArcFurnace.structure[h][l][w + 2].func_77973_b());
                            if (b != null && !Utils.isBlockAt(world, pos, b, MultiblockArcFurnace.structure[h][l][w + 2].func_77952_i())) {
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
        return MultiblockArcFurnace.materials;
    }
    
    static {
        MultiblockArcFurnace.instance = new MultiblockArcFurnace();
        MultiblockArcFurnace.structure = new ItemStack[5][5][5];
        for (int h = 0; h < 5; ++h) {
            for (int l = 0; l < 5; ++l) {
                for (int w = 0; w < 5; ++w) {
                    if (h == 0) {
                        if (l == 0 && w == 2) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack(Items.field_151066_bu);
                        }
                        else if (l == 2 && (w == 0 || w == 4)) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStorage, 1, BlockTypes_MetalsIE.STEEL.getMeta());
                        }
                        else if (l == 0 && w == 0) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                        else if (l == 4 && w == 2) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                        }
                        else if (l == 4 || (l > 2 && (w == 0 || w == 4))) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                        }
                        else {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetalSlabs, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (l == 2 && (w == 0 || w == 4)) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStorage, 1, BlockTypes_MetalsIE.STEEL.getMeta());
                        }
                        else if (l == 0 && w == 0) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                        }
                        else if (l == 4 && w > 0 && w < 4) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if ((w == 0 || w == 4) && l > 2) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                        }
                        else if (l >= 2 && w > 0 && w < 4) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta());
                        }
                    }
                    else if (h == 2) {
                        if (l == 2 && (w == 0 || w == 4)) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStorage, 1, BlockTypes_MetalsIE.STEEL.getMeta());
                        }
                        else if (l == 4 && w > 0 && w < 4) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if (l == 4) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                        }
                        else if (w > 0 && w < 4) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta());
                        }
                    }
                    else if (h == 3) {
                        if (l == 4 && w == 2) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if (l == 4 && (w == 1 || w == 3)) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                        else if (l > 0 && w > 0 && w < 4) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta());
                        }
                    }
                    else if (h == 4) {
                        if (l > 1 && w == 2) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if (l == 4 && (w == 1 || w == 3)) {
                            MultiblockArcFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    if (MultiblockArcFurnace.structure[h][l][w] == null) {
                        MultiblockArcFurnace.structure[h][l][w] = ItemStack.field_190927_a;
                    }
                }
            }
        }
        MultiblockArcFurnace.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack(new ItemStack(Items.field_151066_bu)), new IngredientStack("slabSheetmetalSteel", 14), new IngredientStack("blockSheetmetalSteel", 8), new IngredientStack("blockSteel", 6), new IngredientStack("scaffoldingSteel", 5), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 10, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 5, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockStoneDecoration, 27, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta())) };
    }
}
