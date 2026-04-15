// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.HashMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import biomesoplenty.api.enums.BOPWoods;
import java.util.Map;
import net.minecraft.block.BlockStairs;

public class BlockBOPWoodStairs extends BlockStairs implements IBOPBlock
{
    private static Map<BOPWoods, BlockBOPWoodStairs> variantToBlock;
    protected BOPWoods wood;
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[0];
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return "";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public static BlockBOPWoodStairs getBlock(final BOPWoods wood) {
        return BlockBOPWoodStairs.variantToBlock.get(wood);
    }
    
    public BOPWoods getWood() {
        return this.wood;
    }
    
    public BlockBOPWoodStairs(final BOPWoods wood) {
        super(BlockBOPPlanks.paging.getVariantState(wood));
        this.setHarvestLevel("axe", 0);
        this.field_149783_u = true;
        this.wood = wood;
        BlockBOPWoodStairs.variantToBlock.put(wood, this);
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return Blocks.field_150344_f.getFlammability(world, pos, face);
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return Blocks.field_150344_f.getFireSpreadSpeed(world, pos, face);
    }
    
    static {
        BlockBOPWoodStairs.variantToBlock = new HashMap<BOPWoods, BlockBOPWoodStairs>();
    }
}
