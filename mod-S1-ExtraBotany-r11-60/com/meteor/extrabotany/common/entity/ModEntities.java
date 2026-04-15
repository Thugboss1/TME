// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.common.entity.judah.EntityJudahSword;
import com.meteor.extrabotany.common.entity.gaia.EntitySubspaceLance;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import com.meteor.extrabotany.common.entity.gaia.EntityVoid;
import com.meteor.extrabotany.common.entity.judah.EntityJudahOath;
import com.meteor.extrabotany.common.entity.judah.EntityJudahSpear;
import com.meteor.extrabotany.common.entity.gaia.EntityDomain;
import com.meteor.extrabotany.common.entity.gaia.EntitySwordDomain;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullMinion;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullLandmine;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullMissile;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import com.meteor.extrabotany.ExtraBotany;

public class ModEntities
{
    public static void init() {
        int id = 0;
        EntityRegistry.registerModEntity(makeName("flower_weapon"), (Class)EntityFlowerWeapon.class, "extrabotany:flowerWeapon", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("gaiaIII"), (Class)EntityGaiaIII.class, "extrabotany:gaiaIII", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("skullmissile"), (Class)EntitySkullMissile.class, "extrabotany:skullmissile", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("skulllandmine"), (Class)EntitySkullLandmine.class, "extrabotany:skulllandmine", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("skullminion"), (Class)EntitySkullMinion.class, "extrabotany:skullminion", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("magicarrow"), (Class)EntityMagicArrow.class, "extrabotany:magicarrow", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("splashgrenade"), (Class)EntitySplashGrenade.class, "extrabotany:splashgrenade", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("fb"), (Class)EntityFlyingBoat.class, "extrabotany:fb", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("darkpixie"), (Class)EntityDarkPixie.class, "extrabotany:darkpixie", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("sworddomain"), (Class)EntitySwordDomain.class, "extrabotany:sworddomain", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("domain"), (Class)EntityDomain.class, "extrabotany:domain", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("subspace"), (Class)EntitySubspace.class, "extrabotany:subspace", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("subspacespear"), (Class)EntitySubspaceSpear.class, "extrabotany:subspacespear", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("judahspear"), (Class)EntityJudahSpear.class, "extrabotany:judahspear", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("judahoath"), (Class)EntityJudahOath.class, "extrabotany:judahoath", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("petpixie"), (Class)EntityPetPixie.class, "extrabotany:petpixie", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("bottledstar"), (Class)EntityBottledStar.class, "extrabotany:bottledstar", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("void"), (Class)EntityVoid.class, "extrabotany:void", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("voidherrscher"), (Class)EntityVoidHerrscher.class, "extrabotany:voidherrscher", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("subspacelance"), (Class)EntitySubspaceLance.class, "extrabotany:subspacelance", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("aurafire"), (Class)EntityAuraFire.class, "extrabotany:aurafire", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("judahsword"), (Class)EntityJudahSword.class, "extrabotany:judahsword", id++, (Object)ExtraBotany.instance, 64, 10, true);
        EntityRegistry.registerModEntity(makeName("phantomsword"), (Class)EntityPhantomSword.class, "extrabotany:phantomsword", id++, (Object)ExtraBotany.instance, 64, 10, true);
    }
    
    private static ResourceLocation makeName(final String s) {
        return new ResourceLocation("extrabotany", s);
    }
}
