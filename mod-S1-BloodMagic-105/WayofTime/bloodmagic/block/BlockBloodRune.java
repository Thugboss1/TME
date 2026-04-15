// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.iface.IBloodRune;
import WayofTime.bloodmagic.block.enums.BloodRuneType;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockBloodRune extends BlockEnum<BloodRuneType> implements IBloodRune
{
    public BlockBloodRune() {
        super(Material.field_151576_e, BloodRuneType.class);
        this.func_149663_c("bloodmagic.rune.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    @Nullable
    @Override
    public BloodRuneType getBloodRune(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return (BloodRuneType)state.func_177229_b((IProperty)this.getProperty());
    }
    
    public void func_190948_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.decoration.safe", new Object[0]));
        super.func_190948_a(stack, world, (List)tooltip, tooltipFlag);
    }
}
