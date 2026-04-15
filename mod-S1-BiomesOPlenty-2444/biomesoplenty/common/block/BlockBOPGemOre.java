// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import java.util.Random;
import com.google.common.collect.UnmodifiableIterator;
import biomesoplenty.common.util.block.BlockStateUtils;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import biomesoplenty.api.enums.BOPGems;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;

public class BlockBOPGemOre extends Block implements IBOPBlock
{
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPGem.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPGem.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((BOPGems)state.func_177229_b((IProperty)BlockBOPGem.VARIANT)).func_176610_l() + "_ore";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPGemOre() {
        super(Material.field_151576_e);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPGem.VARIANT, (Comparable)BOPGems.AMETHYST));
        for (final IBlockState state : BlockStateUtils.getBlockPresets(this)) {
            this.setHarvestLevel("pickaxe", 2, state);
        }
        this.setHarvestLevel("pickaxe", 3, this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPGem.VARIANT, (Comparable)BOPGems.AMETHYST));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPGem.VARIANT, (Comparable)BOPGems.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BOPGems)state.func_177229_b((IProperty)BlockBOPGem.VARIANT)).ordinal();
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return BOPItems.gem;
    }
    
    public int func_149679_a(final int fortune, final Random random) {
        return Math.max(0, random.nextInt(fortune + 2) - 1) + 1;
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
        return MathHelper.func_76136_a(rand, 3, 7);
    }
}
