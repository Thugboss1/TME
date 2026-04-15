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
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSlate extends Variant<SlateType>
{
    public ItemSlate() {
        super(SlateType.class, "slate");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
        list.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.slate.desc", new Object[0]))));
    }
    
    public enum SlateType implements ISubItem
    {
        BLANK, 
        REINFORCED, 
        IMBUED, 
        DEMONIC, 
        ETHEREAL;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.SLATE, count, this.ordinal());
        }
    }
}
