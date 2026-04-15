// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.entity.Entity;
import biomesoplenty.common.entities.EntityWasp;
import net.minecraft.block.material.MapColor;
import net.minecraft.world.IBlockAccess;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;

public class BlockBOPHive extends Block implements IBOPBlock
{
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPHive.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPHive.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((HiveType)state.func_177229_b((IProperty)BlockBOPHive.VARIANT)).func_176610_l() + "_block";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPHive() {
        super(Material.field_151575_d);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185850_c);
        this.setHarvestLevel("axe", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPHive.VARIANT, (Comparable)HiveType.HIVE));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPHive.VARIANT, (Comparable)HiveType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((HiveType)state.func_177229_b((IProperty)BlockBOPHive.VARIANT)).ordinal();
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        switch ((HiveType)state.func_177229_b((IProperty)BlockBOPHive.VARIANT)) {
            case HONEYCOMB: {
                return BOPItems.honeycomb;
            }
            case FILLED_HONEYCOMB: {
                return BOPItems.filled_honeycomb;
            }
            default: {
                return super.func_180660_a(state, rand, fortune);
            }
        }
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, final Random random) {
        switch ((HiveType)state.func_177229_b((IProperty)BlockBOPHive.VARIANT)) {
            case HONEYCOMB: {
                return 1 + random.nextInt(3);
            }
            case FILLED_HONEYCOMB: {
                return random.nextInt(2);
            }
            case EMPTY_HONEYCOMB: {
                return 0;
            }
            default: {
                return 1;
            }
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        switch ((HiveType)state.func_177229_b((IProperty)BlockBOPHive.VARIANT)) {
            case HONEYCOMB:
            case FILLED_HONEYCOMB: {
                return 0;
            }
            default: {
                return this.func_176201_c(state);
            }
        }
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_193565_Q;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        switch ((HiveType)state.func_177229_b((IProperty)BlockBOPHive.VARIANT)) {
            case EMPTY_HONEYCOMB: {
                final EntityWasp wasp = new EntityWasp(worldIn);
                wasp.func_70012_b(pos.func_177958_n() + 0.6, (double)pos.func_177956_o(), pos.func_177952_p() + 0.3, 0.0f, 0.0f);
                worldIn.func_72838_d((Entity)wasp);
                break;
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)HiveType.class);
    }
    
    public enum HiveType implements IStringSerializable
    {
        HIVE, 
        HONEYCOMB, 
        EMPTY_HONEYCOMB, 
        FILLED_HONEYCOMB;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
