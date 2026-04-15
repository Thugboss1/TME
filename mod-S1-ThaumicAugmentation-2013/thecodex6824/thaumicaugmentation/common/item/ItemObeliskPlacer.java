// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskPart;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thecodex6824.thaumicaugmentation.api.block.property.IObeliskType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemObeliskPlacer extends ItemTABase
{
    public ItemObeliskPlacer() {
        super(new String[] { "eldritch", "ancient" });
        this.func_77627_a(true);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K && player.func_175151_a(pos.func_177972_a(facing), facing, player.func_184586_b(hand))) {
            final BlockPos offset = pos.func_177972_a(facing);
            for (int i = 0; i < 5; ++i) {
                final IBlockState state = world.func_180495_p(offset.func_177967_a(EnumFacing.UP, i));
                if (!state.func_177230_c().func_176200_f((IBlockAccess)world, offset.func_177967_a(EnumFacing.UP, i))) {
                    return EnumActionResult.FAIL;
                }
            }
            final IObeliskType.ObeliskType type = (player.func_184586_b(hand).func_77960_j() == 0) ? IObeliskType.ObeliskType.ELDRITCH : IObeliskType.ObeliskType.ANCIENT;
            for (int j = 0; j < 5; ++j) {
                if (j == 0 || j == 4) {
                    world.func_180501_a(offset.func_177967_a(EnumFacing.UP, j), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.CAP).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)type), 2);
                }
                else if (j != 2) {
                    world.func_180501_a(offset.func_177967_a(EnumFacing.UP, j), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.INNER).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)type), 2);
                }
                else {
                    world.func_180501_a(offset.func_177967_a(EnumFacing.UP, j), TABlocks.OBELISK.func_176223_P().func_177226_a((IProperty)IObeliskPart.OBELISK_PART, (Comparable)IObeliskPart.ObeliskPart.MIDDLE).func_177226_a((IProperty)IObeliskType.OBELISK_TYPE, (Comparable)type), 2);
                }
            }
            if (!player.func_184812_l_()) {
                player.func_184586_b(hand).func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (!TAConfig.disableCreativeOnlyText.getValue()) {
            tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.creative_only", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)).func_150254_d());
        }
    }
}
