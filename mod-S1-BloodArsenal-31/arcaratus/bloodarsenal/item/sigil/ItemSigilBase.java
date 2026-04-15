// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.core.data.Binding;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.item.sigil.ItemSigil;

public class ItemSigilBase extends ItemSigil implements IVariantProvider
{
    protected final String tooltipBase;
    private final String name;
    
    public ItemSigilBase(final String name, final int lpUsed) {
        super(lpUsed);
        this.func_77655_b("bloodarsenal.sigil." + name);
        this.setRegistryName("sigil_" + name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.name = name;
        this.tooltipBase = "tooltip.bloodarsenal.sigil." + name + ".";
    }
    
    public ItemSigilBase(final String name) {
        this(name, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (TextHelper.canTranslate(this.tooltipBase + "desc")) {
            tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect(this.tooltipBase + "desc", new Object[0]))));
        }
        if (!stack.func_77942_o()) {
            return;
        }
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", new Object[] { binding.getOwnerName() }));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
    
    public String getName() {
        return this.name;
    }
}
