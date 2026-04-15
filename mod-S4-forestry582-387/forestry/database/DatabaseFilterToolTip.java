// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import java.util.regex.Pattern;

public class DatabaseFilterToolTip extends DatabaseFilter
{
    public DatabaseFilterToolTip(final Pattern pattern) {
        super(pattern);
    }
    
    @Override
    public boolean test(final ItemStack itemStack) {
        final List<String> lines = itemStack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
        if (lines.size() <= 1) {
            return false;
        }
        lines.remove(0);
        return lines.stream().anyMatch(s -> this.pattern.matcher(s).find());
    }
}
