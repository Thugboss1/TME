// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemFood;

public class ItemBloodOrange extends ItemFood implements IVariantProvider
{
    public ItemBloodOrange(final String name) {
        super(4, 2.0f, false);
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_77848_i();
        this.func_185070_a(new PotionEffect(MobEffects.field_76428_l, 80), 0.5f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.blood_orange.desc", new Object[0]));
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
