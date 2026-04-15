// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.client;

import c4.conarm.lib.tinkering.TinkersArmor;
import com.google.common.collect.Lists;
import org.lwjgl.util.Point;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ArmorBuildGuiInfo
{
    @Nonnull
    public final ItemStack armor;
    public final List<Point> positions;
    
    public ArmorBuildGuiInfo() {
        this.positions = Lists.newArrayList();
        this.armor = ItemStack.field_190927_a;
    }
    
    public ArmorBuildGuiInfo(@Nonnull final TinkersArmor armor) {
        this.positions = Lists.newArrayList();
        this.armor = armor.buildItemForRenderingInGui();
    }
    
    public static ArmorBuildGuiInfo default3Part(@Nonnull final TinkersArmor armor) {
        final ArmorBuildGuiInfo info = new ArmorBuildGuiInfo(armor);
        info.addSlotPosition(29, 52);
        info.addSlotPosition(9, 32);
        info.addSlotPosition(49, 32);
        return info;
    }
    
    public void addSlotPosition(final int x, final int y) {
        this.positions.add(new Point(x, y));
    }
}
