// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsIE;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBucketWheel;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.Utils;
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

public class MultiblockBucketWheel implements MultiblockHandler.IMultiblock
{
    public static MultiblockBucketWheel instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockBucketWheel.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockBucketWheel.renderStack.func_190926_b()) {
            MultiblockBucketWheel.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.BUCKET_WHEEL.getMeta());
        }
        GlStateManager.func_179137_b(3.5, 3.5, 0.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(6.875, 6.875, 6.875);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockBucketWheel.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public String getUniqueName() {
        return "IE:BucketWheel";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return Utils.compareToOreName(new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state)), "blockSteel");
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side == EnumFacing.UP || side == EnumFacing.DOWN) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z);
        }
        for (int h = -3; h <= 3; ++h) {
            for (int w = -3; w <= 3; ++w) {
                final BlockPos pos2 = pos.func_177982_a((side == EnumFacing.NORTH) ? w : ((side == EnumFacing.SOUTH) ? (-w) : 0), h, (side == EnumFacing.WEST) ? w : ((side == EnumFacing.EAST) ? (-w) : 0));
                if ((h != -3 && h != 3) || w == 0) {
                    if ((w != -3 && w != 3) || h == 0) {
                        if (w == -3 || h == -3 || w == 3 || h == 3 || ((w == -2 || w == 2) && (h == -2 || h == 2)) || (h == 0 && w == 0)) {
                            if (!Utils.isOreBlockAt(world, pos2, "blockSteel")) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.BUCKET_WHEEL.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int h2 = -3; h2 <= 3; ++h2) {
            for (int w2 = -3; w2 <= 3; ++w2) {
                final BlockPos pos3 = pos.func_177982_a((side == EnumFacing.NORTH) ? w2 : ((side == EnumFacing.SOUTH) ? (-w2) : 0), h2, (side == EnumFacing.WEST) ? w2 : ((side == EnumFacing.EAST) ? (-w2) : 0));
                if ((h2 != -3 && h2 != 3) || w2 == 0) {
                    if ((w2 != -3 && w2 != 3) || h2 == 0) {
                        world.func_175656_a(pos3, state);
                        final TileEntity curr = world.func_175625_s(pos3);
                        if (curr instanceof TileEntityBucketWheel) {
                            final TileEntityBucketWheel tile = (TileEntityBucketWheel)curr;
                            tile.formed = true;
                            tile.field_174879_c = w2 + 3 + (h2 + 3) * 7;
                            tile.offset = new int[] { (side == EnumFacing.NORTH) ? w2 : ((side == EnumFacing.SOUTH) ? (-w2) : 0), h2, (side == EnumFacing.WEST) ? w2 : ((side == EnumFacing.EAST) ? (-w2) : 0) };
                            tile.func_70296_d();
                            world.func_175641_c(pos3, (Block)IEContent.blockMetalMultiblock, 255, 0);
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockBucketWheel.materials;
    }
    
    static {
        MultiblockBucketWheel.instance = new MultiblockBucketWheel();
        MultiblockBucketWheel.structure = new ItemStack[7][7][1];
        for (int h = 0; h < 7; ++h) {
            for (int l = 0; l < 7; ++l) {
                if ((h != 0 && h != 6) || l == 3) {
                    if ((l != 0 && l != 6) || h == 3) {
                        if (l == 0 || h == 0 || l == 6 || h == 6 || ((l == 1 || l == 5) && (h == 1 || h == 5)) || (h == 3 && l == 3)) {
                            MultiblockBucketWheel.structure[h][l][0] = new ItemStack((Block)IEContent.blockStorage, 1, BlockTypes_MetalsIE.STEEL.getMeta());
                        }
                        else {
                            MultiblockBucketWheel.structure[h][l][0] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                }
            }
        }
        MultiblockBucketWheel.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("blockSteel", 9), new IngredientStack("scaffoldingSteel", 20) };
    }
}
