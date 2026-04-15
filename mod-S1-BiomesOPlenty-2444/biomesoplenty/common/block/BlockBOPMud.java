// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.EnumPlantType;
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
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public class BlockBOPMud extends Block implements IBOPBlock, ISustainsPlantType
{
    protected static final AxisAlignedBB MUD_AABB;
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPMud.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPMud.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((MudType)state.func_177229_b((IProperty)BlockBOPMud.VARIANT)).func_176610_l();
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPMud() {
        super(Material.field_151578_c);
        this.setHarvestLevel("shovel", 0);
        this.func_149711_c(0.6f);
        this.func_149672_a(new SoundType(1.0f, 0.5f, SoundEvents.field_187872_fl, SoundEvents.field_187888_ft, SoundEvents.field_187884_fr, SoundEvents.field_187878_fo, SoundEvents.field_187876_fn));
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPMud.VARIANT, (Comparable)MudType.MUD));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPMud.VARIANT, (Comparable)MudType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((MudType)state.func_177229_b((IProperty)BlockBOPMud.VARIANT)).ordinal();
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockBOPMud.MUD_AABB;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        entity.field_70159_w *= 0.4;
        entity.field_70179_y *= 0.4;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return BOPItems.mudball;
    }
    
    public int func_149745_a(final Random random) {
        return 4;
    }
    
    public boolean canSustainPlantType(final IBlockAccess world, final BlockPos pos, final EnumPlantType plantType) {
        return false;
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        return this.canSustainPlantType(world, pos, plantable.getPlantType(world, pos.func_177972_a(direction)));
    }
    
    static {
        MUD_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)MudType.class);
    }
    
    public enum MudType implements IStringSerializable
    {
        MUD;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
