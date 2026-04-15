// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.item.block.ItemBlockBloodInfusedWoodenSlab;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockSlab;

public abstract class BlockBloodInfusedWoodenSlab extends BlockSlab implements IVariantProvider, IBABlock
{
    public static final PropertyEnum<Variant> VARIANT;
    
    public BlockBloodInfusedWoodenSlab(final String name) {
        super(Material.field_151575_d, BlockBloodInfusedWoodenLog.EnumType.BLOOD_INFUSED.getMapColor());
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149711_c(3.0f);
        this.func_149752_b(6.0f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
        this.field_149783_u = true;
        IBlockState iblockstate = this.field_176227_L.func_177621_b();
        if (!this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockBloodInfusedWoodenSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM);
        }
        this.func_180632_j(iblockstate.func_177226_a((IProperty)BlockBloodInfusedWoodenSlab.VARIANT, (Comparable)Variant.DEFAULT));
    }
    
    public ItemBlock getItemBlock(final Block block) {
        return (ItemBlock)new ItemBlockBloodInfusedWoodenSlab();
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB);
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB);
    }
    
    public String func_150002_b(final int meta) {
        return super.func_149739_a();
    }
    
    public IProperty<?> func_176551_l() {
        return (IProperty<?>)BlockBloodInfusedWoodenSlab.VARIANT;
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return Variant.DEFAULT;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final IBlockState blockState = this.func_176223_P().func_177226_a((IProperty)BlockBloodInfusedWoodenSlab.VARIANT, (Comparable)Variant.DEFAULT);
        return this.func_176552_j() ? blockState : blockState.func_177226_a((IProperty)BlockBloodInfusedWoodenSlab.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        if (!this.func_176552_j() && state.func_177229_b((IProperty)BlockBloodInfusedWoodenSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) {
            i |= 0x8;
        }
        return i;
    }
    
    protected BlockStateContainer func_180661_e() {
        return this.func_176552_j() ? new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBloodInfusedWoodenSlab.VARIANT }) : new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBloodInfusedWoodenSlab.field_176554_a, (IProperty)BlockBloodInfusedWoodenSlab.VARIANT });
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        if (this.func_176552_j()) {
            return super.func_176225_a(blockState, blockAccess, pos, side);
        }
        return (side == EnumFacing.UP || side == EnumFacing.DOWN || super.func_176225_a(blockState, blockAccess, pos, side)) && super.func_176225_a(blockState, blockAccess, pos, side);
    }
    
    @SideOnly(Side.CLIENT)
    protected static boolean isHalfSlab(final IBlockState state) {
        final Block block = state.func_177230_c();
        return block == RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)Variant.class);
    }
    
    public static class Double extends BlockBloodInfusedWoodenSlab
    {
        public Double(final String name) {
            super(name);
        }
        
        public boolean func_176552_j() {
            return true;
        }
    }
    
    public static class Half extends BlockBloodInfusedWoodenSlab
    {
        public Half(final String name) {
            super(name);
        }
        
        public boolean func_176552_j() {
            return false;
        }
    }
    
    public enum Variant implements IStringSerializable
    {
        DEFAULT;
        
        public String func_176610_l() {
            return "default";
        }
    }
}
