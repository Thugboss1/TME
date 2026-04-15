// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.common.block.BlockMod;

public class BlockPavement extends BlockMod
{
    public static final int TYPES = 6;
    
    public BlockPavement() {
        super(Material.field_151576_e, "pavement");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.PAVEMENT_COLOR, (Comparable)EnumDyeColor.WHITE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.PAVEMENT_COLOR });
    }
    
    public int func_176201_c(final IBlockState state) {
        switch ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.PAVEMENT_COLOR)) {
            case GREEN: {
                return 5;
            }
            case YELLOW: {
                return 4;
            }
            case RED: {
                return 3;
            }
            case BLUE: {
                return 2;
            }
            case BLACK: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= 6) {
            meta = 0;
        }
        EnumDyeColor color = null;
        switch (meta) {
            case 5: {
                color = EnumDyeColor.GREEN;
                break;
            }
            case 4: {
                color = EnumDyeColor.YELLOW;
                break;
            }
            case 3: {
                color = EnumDyeColor.RED;
                break;
            }
            case 2: {
                color = EnumDyeColor.BLUE;
                break;
            }
            case 1: {
                color = EnumDyeColor.BLACK;
                break;
            }
            default: {
                color = EnumDyeColor.WHITE;
                break;
            }
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PAVEMENT_COLOR, (Comparable)color);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < 6; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(world.func_180495_p(pos)));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, BotaniaStateProps.PAVEMENT_COLOR.func_177700_c().size());
    }
}
