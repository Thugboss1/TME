// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.ritual.IRitualStone;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockRitualStone extends BlockEnum<EnumRuneType> implements IRitualStone
{
    public BlockRitualStone() {
        super(Material.field_151576_e, EnumRuneType.class);
        this.func_149663_c("bloodmagic.ritualStone.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.decoration.safe", new Object[0]));
        super.func_190948_a(stack, world, (List)tooltip, tooltipFlag);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    @Override
    public boolean isRuneType(final World world, final BlockPos pos, final EnumRuneType runeType) {
        return runeType == this.getTypes()[this.func_176201_c(world.func_180495_p(pos))];
    }
    
    @Override
    public void setRuneType(final World world, final BlockPos pos, final EnumRuneType runeType) {
        final int meta = runeType.ordinal();
        final IBlockState newState = RegistrarBloodMagicBlocks.RITUAL_STONE.func_176203_a(meta);
        world.func_175656_a(pos, newState);
    }
}
