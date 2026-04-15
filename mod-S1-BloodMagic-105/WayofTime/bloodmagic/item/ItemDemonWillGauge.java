// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.iface.IDemonWillViewer;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemDemonWillGauge extends Item implements IVariantProvider, IDemonWillViewer
{
    public ItemDemonWillGauge() {
        this.func_77655_b("bloodmagic.willGauge");
        this.func_77625_d(1);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.willGauge", new Object[0]))));
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=willgauge");
    }
    
    public boolean canSeeDemonWillAura(final World world, final ItemStack stack, final EntityPlayer player) {
        return true;
    }
    
    public int getDemonWillAuraResolution(final World world, final ItemStack stack, final EntityPlayer player) {
        return 100;
    }
}
