// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import binnie.botany.blocks.BlockSoil;
import binnie.botany.api.gardening.EnumSoilType;
import net.minecraft.item.ItemBlock;

public class ItemSoil extends ItemBlock
{
    private final EnumSoilType type;
    private final boolean noWeed;
    
    public ItemSoil(final BlockSoil block) {
        super((Block)block);
        this.type = block.getType();
        this.noWeed = block.isWeedKilled();
        this.field_77787_bX = true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flagIn) {
        final StringBuilder builder = new StringBuilder();
        builder.append(BlockSoil.getMoisture(stack, true, true));
        final String phInfo = BlockSoil.getPH(stack, true, true);
        if (phInfo.length() > 0) {
            if (builder.length() > 0) {
                builder.append(", ");
            }
            builder.append(phInfo);
        }
        if (builder.length() > 0) {
            tooltip.add(builder.toString());
        }
        if (this.noWeed) {
            tooltip.add(TextFormatting.GREEN + I18N.localise("botany.soil.weedkiller"));
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        return this.func_77657_g(stack).trim();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
}
