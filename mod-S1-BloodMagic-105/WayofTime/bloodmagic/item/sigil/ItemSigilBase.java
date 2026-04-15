// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.Arrays;
import org.apache.commons.lang3.text.WordUtils;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.client.IVariantProvider;

public class ItemSigilBase extends ItemSigil implements IVariantProvider
{
    protected final String tooltipBase;
    private final String name;
    
    public ItemSigilBase(final String name, final int lpUsed) {
        super(lpUsed);
        this.func_77655_b("bloodmagic.sigil." + name);
        this.name = name;
        this.tooltipBase = "tooltip.bloodmagic.sigil." + name + ".";
    }
    
    public ItemSigilBase(final String name) {
        this(name, 0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (TextHelper.canTranslate(this.tooltipBase + "desc")) {
            tooltip.addAll(Arrays.asList(WordUtils.wrap(TextHelper.localizeEffect(this.tooltipBase + "desc", new Object[0]), 30, "/cut", false).split("/cut")));
        }
        super.func_77624_a(stack, world, tooltip, flag);
    }
    
    @Override
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
    
    public String getName() {
        return this.name;
    }
}
