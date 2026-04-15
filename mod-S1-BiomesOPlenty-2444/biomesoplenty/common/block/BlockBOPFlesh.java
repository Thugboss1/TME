// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.material.MapColor;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public class BlockBOPFlesh extends Block implements IBOPBlock
{
    protected static final AxisAlignedBB FLESH_AABB;
    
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
    
    public BlockBOPFlesh() {
        super(Material.field_151583_m);
        this.func_149711_c(0.4f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(new SoundType(1.0f, 0.5f, SoundEvents.field_187872_fl, SoundEvents.field_187888_ft, SoundEvents.field_187884_fr, SoundEvents.field_187878_fo, SoundEvents.field_187876_fn));
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockBOPFlesh.FLESH_AABB;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        entity.field_70159_w *= 0.95;
        entity.field_70179_y *= 0.95;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return BOPItems.fleshchunk;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_151645_D;
    }
    
    public int func_149745_a(final Random random) {
        return random.nextInt(3);
    }
    
    static {
        FLESH_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);
    }
}
