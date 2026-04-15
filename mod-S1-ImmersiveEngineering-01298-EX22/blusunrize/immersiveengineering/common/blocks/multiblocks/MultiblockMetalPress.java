// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalPress;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConveyorBelt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockMetalPress implements MultiblockHandler.IMultiblock
{
    public static MultiblockMetalPress instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockMetalPress.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return (iterator == 3 || iterator == 5) && ImmersiveEngineering.proxy.drawConveyorInGui("immersiveengineering:conveyor", EnumFacing.EAST);
    }
    
    @Override
    public float getManualScale() {
        return 13.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockMetalPress.renderStack.func_190926_b()) {
            MultiblockMetalPress.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.METAL_PRESS.getMeta());
        }
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        GlStateManager.func_179137_b(0.375, 0.375, 0.125);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockMetalPress.renderStack, ItemCameraTransforms.TransformType.GUI);
    }
    
    @Override
    public String getUniqueName() {
        return "IE:MetalPress";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150331_J && state.func_177230_c().func_176201_c(state) == 0;
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side == EnumFacing.UP || side == EnumFacing.DOWN) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z);
        }
        EnumFacing dir = side.func_176746_e();
        if (world.func_175625_s(pos.func_177972_a(dir)) instanceof TileEntityConveyorBelt) {
            dir = ((TileEntityConveyorBelt)world.func_175625_s(pos.func_177972_a(dir))).getFacing();
        }
        for (int l = -1; l <= 1; ++l) {
            for (int h = -1; h <= 1; ++h) {
                if (h != 1 || l == 0) {
                    final BlockPos pos2 = pos.func_177967_a(dir, l).func_177982_a(0, h, 0);
                    if (h == -1) {
                        if (l == 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if (h == 0) {
                        if (l == 0) {
                            if (!Utils.isBlockAt(world, pos2, (Block)Blocks.field_150331_J, 0)) {
                                return false;
                            }
                        }
                        else if (!ConveyorHandler.isConveyor(world, pos2, "immersiveengineering:conveyor", dir)) {
                            return false;
                        }
                    }
                    else if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                        return false;
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.METAL_PRESS.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)dir);
        for (int i = -1; i <= 1; ++i) {
            for (int h2 = -1; h2 <= 1; ++h2) {
                if (h2 != 1 || i == 0) {
                    final BlockPos pos3 = pos.func_177967_a(dir, i).func_177982_a(0, h2, 0);
                    world.func_175656_a(pos3, state);
                    final TileEntity curr = world.func_175625_s(pos3);
                    if (curr instanceof TileEntityMetalPress) {
                        final TileEntityMetalPress tile = (TileEntityMetalPress)curr;
                        tile.formed = true;
                        tile.field_174879_c = (h2 + 1) * 3 + (i + 1);
                        tile.offset = new int[] { (dir == EnumFacing.WEST) ? (-i) : ((dir == EnumFacing.EAST) ? i : 0), h2, (dir == EnumFacing.NORTH) ? (-i) : ((dir == EnumFacing.SOUTH) ? i : 0) };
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
        return MultiblockMetalPress.materials;
    }
    
    static {
        MultiblockMetalPress.instance = new MultiblockMetalPress();
        MultiblockMetalPress.structure = new ItemStack[3][3][1];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 3; ++l) {
                if (h == 0) {
                    if (l == 1) {
                        MultiblockMetalPress.structure[h][l][0] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                    }
                    else {
                        MultiblockMetalPress.structure[h][l][0] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                    }
                }
                else if (h == 1) {
                    if (l == 1) {
                        MultiblockMetalPress.structure[h][l][0] = new ItemStack((Block)Blocks.field_150331_J, 1, 0);
                    }
                    else {
                        MultiblockMetalPress.structure[h][l][0] = ConveyorHandler.getConveyorStack("immersiveengineering:conveyor");
                    }
                }
                else if (h == 2 && l == 1) {
                    MultiblockMetalPress.structure[h][l][0] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                }
            }
        }
        MultiblockMetalPress.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 2), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)Blocks.field_150331_J)), new IngredientStack(Utils.copyStackWithAmount(ConveyorHandler.getConveyorStack("immersiveengineering:conveyor"), 2)), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) };
    }
}
