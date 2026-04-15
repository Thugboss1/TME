// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.iface.IBindable;

public class ItemActivationCrystal extends Variant<CrystalType> implements IBindable
{
    public ItemActivationCrystal() {
        super(CrystalType.class, "activation_crystal");
        this.func_77625_d(1);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(TextHelper.localize("tooltip.bloodmagic.activation_crystal." + this.getItemType(stack).getInternalName(), new Object[0]));
        if (!stack.func_77942_o()) {
            return;
        }
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", binding.getOwnerName()));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public int getCrystalLevel(final ItemStack stack) {
        return (stack.func_77952_i() > 1) ? Integer.MAX_VALUE : (stack.func_77952_i() + 1);
    }
    
    public enum CrystalType implements ISubItem
    {
        WEAK, 
        AWAKENED, 
        CREATIVE;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.ACTIVATION_CRYSTAL, count, this.ordinal());
        }
    }
}
