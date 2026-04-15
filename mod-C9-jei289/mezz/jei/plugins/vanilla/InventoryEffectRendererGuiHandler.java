// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.potion.Potion;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.Collections;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import mezz.jei.api.gui.IAdvancedGuiHandler;

class InventoryEffectRendererGuiHandler implements IAdvancedGuiHandler<InventoryEffectRenderer>
{
    @Override
    public Class<InventoryEffectRenderer> getGuiContainerClass() {
        return InventoryEffectRenderer.class;
    }
    
    @Override
    public List<Rectangle> getGuiExtraAreas(final InventoryEffectRenderer guiContainer) {
        final int x = guiContainer.getGuiLeft() - 124;
        int y = guiContainer.getGuiTop();
        final Minecraft minecraft = guiContainer.field_146297_k;
        if (minecraft == null) {
            return Collections.emptyList();
        }
        final EntityPlayerSP player = minecraft.field_71439_g;
        if (player == null) {
            return Collections.emptyList();
        }
        final Collection<PotionEffect> activePotionEffects = player.func_70651_bq();
        if (activePotionEffects.isEmpty()) {
            return Collections.emptyList();
        }
        final List<Rectangle> areas = new ArrayList<Rectangle>();
        int height = 33;
        if (activePotionEffects.size() > 5) {
            height = 132 / (activePotionEffects.size() - 1);
        }
        for (final PotionEffect potioneffect : Ordering.natural().sortedCopy((Iterable)activePotionEffects)) {
            final Potion potion = potioneffect.func_188419_a();
            if (potion.shouldRender(potioneffect)) {
                areas.add(new Rectangle(x, y, 140, 32));
                y += height;
            }
        }
        return areas;
    }
}
