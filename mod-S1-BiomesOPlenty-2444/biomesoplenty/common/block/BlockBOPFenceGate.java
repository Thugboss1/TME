// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.HashMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockPlanks;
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
import net.minecraft.block.BlockFenceGate;

public class BlockBOPFenceGate extends BlockFenceGate implements IBOPBlock
{
    private static Map<BOPWoods, BlockBOPFenceGate> variantToBlock;
    protected BOPWoods wood;
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[0];
    }
    
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockBOPFenceGate.field_176465_b };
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
    
    public static BlockBOPFenceGate getBlock(final BOPWoods wood) {
        return BlockBOPFenceGate.variantToBlock.get(wood);
    }
    
    public BOPWoods getWood() {
        return this.wood;
    }
    
    public BlockBOPFenceGate(final BOPWoods wood) {
        super(BlockPlanks.EnumType.OAK);
        this.setHarvestLevel("axe", 0);
        this.wood = wood;
        BlockBOPFenceGate.variantToBlock.put(wood, this);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return Blocks.field_150344_f.getFlammability(world, pos, face);
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return Blocks.field_150344_f.getFireSpreadSpeed(world, pos, face);
    }
    
    static {
        BlockBOPFenceGate.variantToBlock = new HashMap<BOPWoods, BlockBOPFenceGate>();
    }
}
