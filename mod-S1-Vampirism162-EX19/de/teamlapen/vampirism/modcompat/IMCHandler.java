// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.UnmodifiableIterator;
import de.teamlapen.vampirism.api.entity.ISundamageRegistry;
import de.teamlapen.vampirism.api.entity.IVampirismEntityRegistry;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import com.google.common.collect.ImmutableList;

public class IMCHandler
{
    public static void handleInterModMessage(final ImmutableList<FMLInterModComms.IMCMessage> messages) {
        final IVampirismEntityRegistry entityRegistry = VampirismAPI.entityRegistry();
        final ISundamageRegistry sundamageRegistry = VampirismAPI.sundamageRegistry();
        for (final FMLInterModComms.IMCMessage m : messages) {
            try {
                if ("blood-value".equals(m.key)) {
                    if (m.isNBTMessage()) {
                        final NBTTagCompound nbt = m.getNBTValue();
                        if (nbt.func_74764_b("id") && nbt.func_74764_b("value")) {
                            final ResourceLocation id = new ResourceLocation(nbt.func_74779_i("id"));
                            final int value = nbt.func_74762_e("value");
                            VampirismMod.log.i("InterModComm", "Received blood value of %s for %s from %s", value, id, m.getSender());
                            entityRegistry.addBloodValue(id, value);
                        }
                        else {
                            VampirismMod.log.w("InterModComm", "Received invalid blood value nbt from %s", m.getSender());
                        }
                    }
                    else {
                        VampirismMod.log.w("InterModComm", "Received invalid blood value message type from %s", m.getSender());
                    }
                }
                else if ("nosundamage-biome".equals(m.key)) {
                    if (m.isResourceLocationMessage()) {
                        VampirismMod.log.i("InterModComm", "Received no sun damage biome %s from %s", m.getResourceLocationValue(), m.getSender());
                        sundamageRegistry.addNoSundamageBiome(m.getResourceLocationValue());
                    }
                    else {
                        VampirismMod.log.w("InterModComm", "Received invalid no sun damage biome message from %s", m.getSender());
                    }
                }
                else {
                    VampirismMod.log.w("InterModComm", "Received unknown message (%s) from %s", m.key, m.getSender());
                }
            }
            catch (final Exception e) {
                VampirismMod.log.e("InterModComm", e, "Failed to parse message from %s", m.getSender());
            }
        }
    }
}
