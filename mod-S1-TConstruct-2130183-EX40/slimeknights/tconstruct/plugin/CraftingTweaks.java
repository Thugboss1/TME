// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin;

import com.google.common.eventbus.Subscribe;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import slimeknights.tconstruct.tools.common.inventory.ContainerCraftingStation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "craftingtweaksIntegration", modsRequired = "craftingtweaks", defaultEnable = true)
public class CraftingTweaks
{
    public static final String modid = "craftingtweaks";
    public static final String PulseId = "craftingtweaksIntegration";
    
    @Subscribe
    public void init(final FMLInitializationEvent event) {
        final NBTTagCompound tagCompound = new NBTTagCompound();
        tagCompound.func_74778_a("ContainerClass", ContainerCraftingStation.class.getName());
        tagCompound.func_74778_a("AlignToGrid", "left");
        FMLInterModComms.sendMessage("craftingtweaks", "RegisterProvider", tagCompound);
    }
}
