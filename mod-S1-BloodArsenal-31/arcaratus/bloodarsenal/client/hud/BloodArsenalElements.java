// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.hud;

import WayofTime.bloodmagic.client.hud.element.HUDElement;
import WayofTime.bloodmagic.client.hud.ElementRegistry;
import javax.vecmath.Vector2f;
import arcaratus.bloodarsenal.client.hud.element.ElementAugmentedHolding;
import net.minecraft.util.ResourceLocation;

public class BloodArsenalElements
{
    public static void registerElements() {
        ElementRegistry.registerHandler(new ResourceLocation("bloodarsenal", "augmented_holding"), (HUDElement)new ElementAugmentedHolding(), new Vector2f(0.72f, 1.0f));
        ElementRegistry.readConfig();
    }
}
