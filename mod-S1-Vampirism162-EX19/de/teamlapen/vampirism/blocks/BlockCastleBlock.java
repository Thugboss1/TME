// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockCastleBlock extends VampirismBlock
{
    public static final PropertyEnum<EnumType> VARIANT;
    private static final String name = "castle_block";
    
    public BlockCastleBlock() {
        super("castle_block", Material.field_151576_e);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)EnumType.DARK_BRICK));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_190948_a(stack, player, (List)tooltip, advanced);
        final int meta = stack.func_77960_j();
        if (meta < EnumType.META_LOOKUP.length) {
            tooltip.add(UtilLib.translate(this.func_149739_a() + "." + EnumType.META_LOOKUP[meta].getUnlocalizedName()));
        }
        tooltip.add("§o" + UtilLib.translate(this.func_149739_a() + ((meta == EnumType.DARK_STONE.getMetadata()) ? ".no_spawn" : ".vampire_spawn")) + "§r");
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((EnumType)state.func_177229_b((IProperty)BlockCastleBlock.VARIANT)).getMetadata();
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumType)state.func_177229_b((IProperty)BlockCastleBlock.VARIANT)).getMetadata();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)EnumType.byMetadata(meta));
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (final EnumType type : EnumType.values()) {
            items.add((Object)new ItemStack((Block)this, 1, type.getMetadata()));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (!BlockCastleStairs.func_185709_i(state) && state.func_177229_b((IProperty)BlockCastleBlock.VARIANT) == EnumType.DARK_BRICK_BLOODY && rand.nextInt(180) == 0) {
            world.func_184134_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), ModSounds.ambient_castle, SoundCategory.AMBIENT, 0.8f, 1.0f, false);
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCastleBlock.VARIANT });
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)EnumType.class);
    }
    
    public enum EnumType implements IStringSerializable
    {
        DARK_BRICK(0, "dark_brick"), 
        PURPLE_BRICK(1, "purple_brick"), 
        DARK_BRICK_BLOODY(2, "dark_brick_bloody"), 
        NORMAL_BRICK(3, "normal_brick"), 
        DARK_STONE(4, "dark_stone");
        
        private static final EnumType[] META_LOOKUP;
        private final int meta;
        private final String name;
        private final String unlocalizedName;
        
        public static EnumType byMetadata(int meta) {
            if (meta < 0 || meta >= EnumType.META_LOOKUP.length) {
                meta = 0;
            }
            return EnumType.META_LOOKUP[meta];
        }
        
        private EnumType(final int metaIn, final String nameIn) {
            this.meta = metaIn;
            this.name = nameIn;
            this.unlocalizedName = nameIn;
        }
        
        public int getMetadata() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }
        
        static {
            META_LOOKUP = new EnumType[values().length];
            for (final EnumType blockstone$enumtype : values()) {
                EnumType.META_LOOKUP[blockstone$enumtype.getMetadata()] = blockstone$enumtype;
            }
        }
    }
}
