// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.material.MapColor;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;

public class BlockBOPCrystal extends Block implements IBOPBlock
{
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
    
    public BlockBOPCrystal() {
        super(Material.field_151592_s);
        this.func_149711_c(0.15f);
        this.func_149752_b(5.0f);
        this.func_149715_a(1.0f);
        this.func_149672_a(SoundType.field_185853_f);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return !(entity instanceof EntityDragon);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return BOPItems.crystal_shard;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_151678_z;
    }
    
    public int func_149745_a(final Random random) {
        return 4;
    }
}
