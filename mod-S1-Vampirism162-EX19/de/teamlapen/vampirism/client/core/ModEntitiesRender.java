// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import de.teamlapen.vampirism.client.render.entities.RenderThrowableItem;
import de.teamlapen.vampirism.client.render.entities.RenderSoulOrb;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import de.teamlapen.vampirism.client.render.entities.RenderConvertedHorse;
import de.teamlapen.vampirism.entity.converted.EntityConvertedHorse;
import de.teamlapen.vampirism.client.render.entities.RenderHunterTrainerDummy;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainerDummy;
import de.teamlapen.vampirism.entity.EntitySoulOrb;
import de.teamlapen.vampirism.client.render.entities.RenderDarkBloodProjectile;
import de.teamlapen.vampirism.entity.EntityDarkBloodProjectile;
import de.teamlapen.vampirism.client.render.entities.RenderSpecialDraculaHalloween;
import de.teamlapen.vampirism.entity.special.EntityDraculaHalloween;
import de.teamlapen.vampirism.entity.EntityThrowableItem;
import de.teamlapen.lib.lib.client.render.RenderAreaParticleCloud;
import de.teamlapen.vampirism.entity.EntityAreaParticleCloud;
import de.teamlapen.vampirism.client.render.entities.RenderCrossbowArrow;
import de.teamlapen.vampirism.entity.EntityCrossbowArrow;
import de.teamlapen.vampirism.client.render.entities.RenderHunterVillager;
import de.teamlapen.vampirism.entity.hunter.EntityAggressiveVillager;
import de.teamlapen.vampirism.client.render.entities.RenderConvertedVillager;
import de.teamlapen.vampirism.entity.converted.EntityConvertedVillager;
import de.teamlapen.vampirism.client.render.entities.RenderAdvancedVampire;
import de.teamlapen.vampirism.entity.vampire.EntityAdvancedVampire;
import de.teamlapen.vampirism.client.render.entities.RenderAdvancedHunter;
import de.teamlapen.vampirism.entity.hunter.EntityAdvancedHunter;
import de.teamlapen.vampirism.client.render.entities.RenderVampireMinion;
import de.teamlapen.vampirism.entity.minions.vampire.EntityVampireMinionBase;
import de.teamlapen.vampirism.client.render.entities.RenderVampireBaron;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBaron;
import de.teamlapen.vampirism.client.render.entities.RenderHunterTrainer;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainer;
import de.teamlapen.vampirism.client.render.entities.RenderBasicVampire;
import de.teamlapen.vampirism.entity.vampire.EntityBasicVampire;
import de.teamlapen.vampirism.client.render.entities.RenderBasicHunter;
import de.teamlapen.vampirism.entity.hunter.EntityBasicHunter;
import de.teamlapen.vampirism.client.render.entities.RenderConvertedCreature;
import de.teamlapen.vampirism.entity.converted.EntityConvertedCreature;
import de.teamlapen.vampirism.client.render.entities.RenderGhost;
import de.teamlapen.vampirism.entity.EntityGhost;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraft.client.renderer.entity.RenderBat;
import de.teamlapen.vampirism.entity.EntityBlindingBat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModEntitiesRender
{
    public static void registerEntityRenderer() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBlindingBat.class, RenderBat::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityGhost.class, RenderGhost::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityConvertedCreature.class, RenderConvertedCreature::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBasicHunter.class, RenderBasicHunter::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBasicVampire.class, RenderBasicVampire::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityHunterTrainer.class, RenderHunterTrainer::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityVampireBaron.class, RenderVampireBaron::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityVampireMinionBase.class, RenderVampireMinion::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAdvancedHunter.class, RenderAdvancedHunter::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAdvancedVampire.class, RenderAdvancedVampire::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityConvertedVillager.class, RenderConvertedVillager::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAggressiveVillager.class, RenderHunterVillager::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCrossbowArrow.class, RenderCrossbowArrow::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityAreaParticleCloud.class, RenderAreaParticleCloud::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityThrowableItem.class, manager -> new RenderThrowableItem(manager, Minecraft.func_71410_x().func_175599_af()));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDraculaHalloween.class, RenderSpecialDraculaHalloween::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDarkBloodProjectile.class, RenderDarkBloodProjectile::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySoulOrb.class, manager -> new RenderSoulOrb(manager, Minecraft.func_71410_x().func_175599_af()));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityHunterTrainerDummy.class, RenderHunterTrainerDummy::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityConvertedHorse.class, RenderConvertedHorse::new);
    }
}
