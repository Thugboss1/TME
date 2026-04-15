// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.key;

import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.settings.KeyBinding;

@SideOnly(Side.CLIENT)
public class KeyBindingBloodMagic extends KeyBinding
{
    public KeyBindingBloodMagic(final KeyBindings key) {
        super(key.getDescription(), key.getKeyConflictContext(), key.getKeyModifier(), key.getKeyCode(), "Blood Magic: Alchemical Wizardry");
        ClientRegistry.registerKeyBinding((KeyBinding)this);
    }
}
