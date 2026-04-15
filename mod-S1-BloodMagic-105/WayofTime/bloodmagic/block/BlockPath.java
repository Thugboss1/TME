// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.incense.IIncensePath;
import WayofTime.bloodmagic.block.enums.EnumPath;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockPath extends BlockEnum<EnumPath> implements IIncensePath
{
    public BlockPath() {
        super(Material.field_151576_e, EnumPath.class);
        this.func_149663_c("bloodmagic.path.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("axe", 0, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.WOOD));
        this.setHarvestLevel("axe", 0, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.WOODTILE));
        this.setHarvestLevel("pickaxe", 0, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.STONE));
        this.setHarvestLevel("pickaxe", 0, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.STONETILE));
        this.setHarvestLevel("pickaxe", 0, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.WORNSTONE));
        this.setHarvestLevel("pickaxe", 0, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.WORNSTONETILE));
        this.setHarvestLevel("pickaxe", 3, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.OBSIDIAN));
        this.setHarvestLevel("pickaxe", 3, this.func_176223_P().func_177226_a((IProperty)this.getProperty(), (Comparable)EnumPath.OBSIDIANTILE));
    }
    
    public void func_190948_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.decoration.safe", new Object[0]));
        super.func_190948_a(stack, world, (List)tooltip, tooltipFlag);
    }
    
    public Material func_149688_o(final IBlockState state) {
        final EnumPath path = (EnumPath)state.func_177229_b((IProperty)this.getProperty());
        if (path.equals(EnumPath.WOOD) || path.equals(EnumPath.WOODTILE)) {
            return Material.field_151575_d;
        }
        return Material.field_151576_e;
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        final EnumPath path = (EnumPath)state.func_177229_b((IProperty)this.getProperty());
        if (path.equals(EnumPath.WOOD) || path.equals(EnumPath.WOODTILE)) {
            return SoundType.field_185848_a;
        }
        return super.func_185467_w();
    }
    
    @Override
    public int getLevelOfPath(final World world, final BlockPos pos, final IBlockState state) {
        switch (this.func_176201_c(state)) {
            case 0:
            case 1: {
                return 2;
            }
            case 2:
            case 3: {
                return 4;
            }
            case 4:
            case 5: {
                return 6;
            }
            case 6:
            case 7: {
                return 8;
            }
            default: {
                return 0;
            }
        }
    }
}
