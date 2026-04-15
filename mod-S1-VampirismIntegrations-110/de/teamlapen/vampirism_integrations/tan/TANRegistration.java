// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.tan;

import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import toughasnails.block.BlockTANCampfire;
import toughasnails.api.TANBlocks;
import de.teamlapen.vampirism.world.gen.VampirismWorldGen;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Set;
import net.minecraft.potion.Potion;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import de.teamlapen.vampirism_integrations.VampirismIntegrationsMod;
import toughasnails.api.TANPotions;

public class TANRegistration
{
    static void registerPotions() {
        try {
            if (TANCompat.replace_hyperthermia) {
                if (TANPotions.hyperthermia == null) {
                    VampirismIntegrationsMod.log.w("ToughAsNails", "Cannot find hyperthermia potion", new Object[0]);
                }
                else {
                    VampirismIntegrationsMod.log.i("ToughAsNails", "Substituting Hyperthermia potion", new Object[0]);
                    final Potion hyperthermia = (Potion)new PotionHyperthermiaVampirism(25);
                    hyperthermia.func_76390_b(TANPotions.hyperthermia.func_76393_a());
                    hyperthermia.setRegistryName(TANPotions.hyperthermia.getRegistryName());
                    ForgeRegistries.POTIONS.register((IForgeRegistryEntry)hyperthermia);
                    TANPotions.hyperthermia = hyperthermia;
                }
            }
            if (TANCompat.replace_hypothermia) {
                if (TANPotions.hypothermia == null) {
                    VampirismIntegrationsMod.log.w("ToughAsNails", "Cannot find hypothermia potion", new Object[0]);
                }
                else {
                    VampirismIntegrationsMod.log.i("ToughAsNails", "Substituting Hypothermia potion", new Object[0]);
                    final Potion hypothermia = (Potion)new PotionHypothermiaVampirism(25);
                    hypothermia.func_76390_b(TANPotions.hypothermia.func_76393_a());
                    hypothermia.setRegistryName(TANPotions.hypothermia.getRegistryName());
                    ForgeRegistries.POTIONS.register((IForgeRegistryEntry)hypothermia);
                    TANPotions.hypothermia = hypothermia;
                }
            }
        }
        catch (final Exception e) {
            VampirismIntegrationsMod.log.e("TAN", (Throwable)e, "Failed to create/register modified potions", new Object[0]);
        }
    }
    
    static void registerCampfire() {
        try {
            final Set<IWorldGenerator> set = (Set<IWorldGenerator>)ReflectionHelper.getPrivateValue((Class)GameRegistry.class, (Object)null, new String[] { "worldGenerators" });
            for (final IWorldGenerator gen : set) {
                if (gen instanceof VampirismWorldGen) {
                    ((VampirismWorldGen)gen).hunterCamp.setCampfireBlockstate(TANBlocks.campfire.func_176223_P().func_177226_a((IProperty)BlockTANCampfire.BURNING, (Comparable)true));
                    return;
                }
            }
            throw new IllegalStateException("Did not find VampirismWorldGen");
        }
        catch (final Exception e) {
            VampirismIntegrationsMod.log.e("TAN", (Throwable)e, "Failed to find Vampirism access transformer", new Object[0]);
        }
    }
}
