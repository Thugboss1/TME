// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import vazkii.botania.api.state.enums.PoolVariant;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;

public class ItemBlockPool extends ItemBlockWithMetadataAndName
{
    public ItemBlockPool(final Block par2Block) {
        super(par2Block);
        this.func_185043_a(new ResourceLocation("botania", "full"), (stack, worldIn, entityIn) -> {
            final boolean renderFull = stack.func_77952_i() == PoolVariant.CREATIVE.ordinal() || (stack.func_77942_o() && stack.func_77978_p().func_74767_n("RenderFull"));
            return renderFull ? 1.0f : 0.0f;
        });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack par1ItemStack, final World world, @Nonnull final List<String> stacks, @Nonnull final ITooltipFlag flag) {
        if (par1ItemStack.func_77952_i() == 1) {
            for (int i = 0; i < 2; ++i) {
                stacks.add(I18n.func_135052_a("botaniamisc.creativePool" + i, new Object[0]));
            }
        }
    }
}
