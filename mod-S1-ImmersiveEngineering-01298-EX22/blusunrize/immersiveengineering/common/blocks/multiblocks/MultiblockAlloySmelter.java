// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityAlloySmelter;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockAlloySmelter implements MultiblockHandler.IMultiblock
{
    public static MultiblockAlloySmelter instance;
    static ItemStack[][][] structure;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockAlloySmelter.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @Override
    public float getManualScale() {
        return 20.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
    }
    
    @Override
    public String getUniqueName() {
        return "IE:AlloySmelter";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockStoneDecoration && state.func_177230_c().func_176201_c(state) == BlockTypes_StoneDecoration.ALLOYBRICK.getMeta();
    }
    
    @Override
    public boolean createStructure(final World world, BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final EnumFacing f = EnumFacing.func_176733_a((double)player.field_70177_z);
        if (Utils.isBlockAt(world, pos.func_177977_b(), IEContent.blockStoneDecoration, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta())) {
            pos = pos.func_177977_b();
        }
        if (!Utils.isBlockAt(world, pos.func_177972_a(f.func_176746_e()), IEContent.blockStoneDecoration, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta())) {
            pos = pos.func_177972_a(f.func_176735_f());
        }
        for (int h = 0; h <= 1; ++h) {
            for (int l = 0; l <= 1; ++l) {
                for (int w = 0; w <= 1; ++w) {
                    final BlockPos pos2 = pos.func_177981_b(h).func_177967_a(f, l).func_177967_a(f.func_176746_e(), w);
                    if (!Utils.isBlockAt(world, pos2, IEContent.blockStoneDecoration, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta())) {
                        return false;
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockStoneDevice.func_176203_a(BlockTypes_StoneDevices.ALLOY_SMELTER.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)f.func_176734_d());
        for (int h2 = 0; h2 <= 1; ++h2) {
            for (int i = 0; i <= 1; ++i) {
                for (int w2 = 0; w2 <= 1; ++w2) {
                    final BlockPos pos3 = pos.func_177981_b(h2).func_177967_a(f, i).func_177967_a(f.func_176746_e(), w2);
                    world.func_175656_a(pos3, state);
                    final TileEntity curr = world.func_175625_s(pos3);
                    if (curr instanceof TileEntityAlloySmelter) {
                        final TileEntityAlloySmelter currBlast = (TileEntityAlloySmelter)curr;
                        currBlast.offset = new int[] { pos3.func_177958_n() - pos.func_177958_n(), pos3.func_177956_o() - pos.func_177956_o(), pos3.func_177952_p() - pos.func_177952_p() };
                        currBlast.field_174879_c = (h2 + 1) * 9 + (i + 1) * 3 + (w2 + 1);
                        currBlast.formed = true;
                        currBlast.func_70296_d();
                        world.func_175641_c(pos3, (Block)IEContent.blockStoneDevice, 255, 0);
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockAlloySmelter.materials;
    }
    
    static {
        MultiblockAlloySmelter.instance = new MultiblockAlloySmelter();
        MultiblockAlloySmelter.structure = new ItemStack[3][3][3];
        for (int h = 0; h < 2; ++h) {
            for (int l = 0; l < 2; ++l) {
                for (int w = 0; w < 2; ++w) {
                    MultiblockAlloySmelter.structure[h][l][w] = new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta());
                }
            }
        }
        materials = new IngredientStack[] { new IngredientStack(new ItemStack((Block)IEContent.blockStoneDecoration, 8, BlockTypes_StoneDecoration.ALLOYBRICK.getMeta())) };
    }
}
