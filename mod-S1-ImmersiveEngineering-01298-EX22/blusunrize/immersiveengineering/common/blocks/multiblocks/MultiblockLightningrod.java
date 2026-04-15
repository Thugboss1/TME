// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityLightningrod;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice0;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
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

public class MultiblockLightningrod implements MultiblockHandler.IMultiblock
{
    public static MultiblockLightningrod instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockLightningrod.structure;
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
        if (MultiblockLightningrod.renderStack.func_190926_b()) {
            MultiblockLightningrod.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.LIGHTNINGROD.getMeta());
        }
        GlStateManager.func_179137_b(1.5, 1.5, 1.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockLightningrod.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:Lightningrod";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockMetalDecoration0 && state.func_177230_c().func_176201_c(state) == BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta();
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z);
        }
        else {
            side = side.func_176734_d();
        }
        final boolean mirror = false;
        for (int l = 0; l < 3; ++l) {
            for (int h = -1; h <= 1; ++h) {
                for (int w = -1; w <= 1; ++w) {
                    final int ww = mirror ? (-w) : w;
                    final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                    if (l == 1 && w == 0) {
                        if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.COIL_HV.getMeta())) {
                            return false;
                        }
                    }
                    else if (h == -1) {
                        if (l == 1 | w == 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDevice0, BlockTypes_MetalDevice0.CAPACITOR_HV.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if (h == 0) {
                        if (l == 1 | w == 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "fenceTreatedWood")) {
                            return false;
                        }
                    }
                    else if (h == 1 && !Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.COIL_LV.getMeta())) {
                        return false;
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.LIGHTNINGROD.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int i = 0; i < 3; ++i) {
            for (int w2 = -1; w2 <= 1; ++w2) {
                for (int h2 = -1; h2 <= 1; ++h2) {
                    final int ww2 = mirror ? (-w2) : w2;
                    final BlockPos pos3 = pos.func_177967_a(side, i).func_177967_a(side.func_176746_e(), ww2).func_177982_a(0, h2, 0);
                    world.func_175656_a(pos3, state);
                    final TileEntity curr = world.func_175625_s(pos3);
                    if (curr instanceof TileEntityLightningrod) {
                        final TileEntityLightningrod tile = (TileEntityLightningrod)curr;
                        tile.formed = true;
                        tile.field_174879_c = (h2 + 1) * 9 + i * 3 + (w2 + 1);
                        tile.offset = new int[] { (side == EnumFacing.WEST) ? (1 - i) : ((side == EnumFacing.EAST) ? (i - 1) : ((side == EnumFacing.NORTH) ? ww2 : (-ww2))), h2, (side == EnumFacing.NORTH) ? (1 - i) : ((side == EnumFacing.SOUTH) ? (i - 1) : ((side == EnumFacing.EAST) ? ww2 : (-ww2))) };
                        tile.mirrored = mirror;
                        tile.func_70296_d();
                        world.func_175641_c(pos3, (Block)IEContent.blockMetalMultiblock, 255, 0);
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockLightningrod.materials;
    }
    
    static {
        MultiblockLightningrod.instance = new MultiblockLightningrod();
        MultiblockLightningrod.structure = new ItemStack[3][3][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (l == 1 && w == 1) {
                        MultiblockLightningrod.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.COIL_HV.getMeta());
                    }
                    else if (h == 0) {
                        if (l == 1 | w == 1) {
                            MultiblockLightningrod.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.CAPACITOR_HV.getMeta());
                        }
                        else {
                            MultiblockLightningrod.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (l == 1 | w == 1) {
                            MultiblockLightningrod.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockLightningrod.structure[h][l][w] = new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.FENCE.getMeta());
                        }
                    }
                    else if (h == 2) {
                        MultiblockLightningrod.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.COIL_LV.getMeta());
                    }
                }
            }
        }
        MultiblockLightningrod.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 4), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDevice0, 4, BlockTypes_MetalDevice0.CAPACITOR_HV.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 4, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack("fenceTreatedWood", 4), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 3, BlockTypes_MetalDecoration0.COIL_HV.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 8, BlockTypes_MetalDecoration0.COIL_LV.getMeta())) };
    }
}
