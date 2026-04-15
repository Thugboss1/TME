// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.Translator;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.api.core.Tabs;
import net.minecraft.item.ItemStack;
import forestry.api.arboriculture.IToolGrafter;
import forestry.core.items.ItemForestryTool;

public class ItemGrafter extends ItemForestryTool implements IToolGrafter
{
    public ItemGrafter(final int maxDamage) {
        super(ItemStack.field_190927_a);
        this.func_77656_e(maxDamage);
        this.func_77625_d(1);
        this.func_77637_a(Tabs.tabArboriculture);
        this.setHarvestLevel("grafter", 3);
        this.setEfficiencyOnProperMaterial(4.0f);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_77624_a(stack, world, tooltip, advanced);
        if (!stack.func_77951_h()) {
            tooltip.add(Translator.translateToLocalFormatted("item.for.uses", stack.func_77958_k() + 1));
        }
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack stack) {
        final Block block = state.func_177230_c();
        return block instanceof BlockLeaves || state.func_185904_a() == Material.field_151584_j || super.canHarvestBlock(state, stack);
    }
    
    @Override
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        return true;
    }
    
    @Override
    public float getSaplingModifier(final ItemStack stack, final World world, final EntityPlayer player, final BlockPos pos) {
        return 100.0f;
    }
}
