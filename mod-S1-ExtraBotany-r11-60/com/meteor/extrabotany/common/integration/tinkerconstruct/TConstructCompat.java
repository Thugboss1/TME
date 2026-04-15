// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.tinkerconstruct;

import java.util.LinkedHashMap;
import slimeknights.tconstruct.library.materials.ArrowShaftMaterialStats;
import slimeknights.tconstruct.library.materials.BowMaterialStats;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import com.meteor.extrabotany.ExtraBotany;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.init.Items;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import slimeknights.tconstruct.library.MaterialIntegration;
import slimeknights.tconstruct.library.materials.Material;
import java.util.Map;

public class TConstructCompat
{
    private static final Map<String, Material> materials;
    private static final Map<String, MaterialIntegration> materialIntegrations;
    private static final Map<String, CompletionStage<?>> materialIntegrationStages;
    public static Material material;
    public static Material orichalcos;
    
    public static void preInit() {
        register();
        preIntegrate(TConstructCompat.materials, TConstructCompat.materialIntegrations, TConstructCompat.materialIntegrationStages);
    }
    
    private static void preIntegrate(final Map<String, Material> materials, final Map<String, MaterialIntegration> materialIntegrations, final Map<String, CompletionStage<?>> materialIntegrationStages) {
        materials.forEach((k, v) -> {
            if (!materialIntegrations.containsKey(k)) {
                materialIntegrationStages.getOrDefault(k, CompletableFuture.completedFuture((Object)null)).thenRun(() -> {
                    MaterialIntegration mi;
                    if (v.getRepresentativeItem().func_77973_b() == Items.field_151166_bC) {
                        mi = new MaterialIntegration(v, v.getFluid());
                    }
                    else if (v.getFluid() != null) {
                        mi = new MaterialIntegration(v, v.getFluid(), k).toolforge();
                    }
                    else {
                        mi = new MaterialIntegration(v);
                    }
                    TinkerRegistry.integrate(mi).preInit();
                    materialIntegrations.put(k, mi);
                });
            }
        });
    }
    
    private static void register() {
        TConstructCompat.material.addTrait((ITrait)Shadow.shadow);
        TConstructCompat.material.addTrait((ITrait)Shadow.shadow, "head");
        TConstructCompat.material.addItem("ingotShadowium", 1, 144);
        TConstructCompat.material.setCraftable(true);
        ExtraBotany.proxy.setTinkersRenderColor(TConstructCompat.material, 6908265);
        final int durability = 600;
        final float miningSpeed = 1.0f;
        final float meleeDamage = 7.0f;
        final float meleeSpeed = 1.0f;
        final int harvestLevel = 3;
        TinkerRegistry.addMaterialStats(TConstructCompat.material, (IMaterialStats)new HeadMaterialStats(600, 7.0f, 6.0f, 3), new IMaterialStats[] { (IMaterialStats)new HandleMaterialStats(1.3f, 180), (IMaterialStats)new ExtraMaterialStats(70), (IMaterialStats)new BowMaterialStats(0.8f, 1.5f, 7.5f), (IMaterialStats)new ArrowShaftMaterialStats(1.2f, 6) });
        TConstructCompat.materials.put(TConstructCompat.material.identifier, TConstructCompat.material);
        TConstructCompat.orichalcos.addTrait((ITrait)Body.body);
        TConstructCompat.orichalcos.addTrait((ITrait)Mind.mind);
        TConstructCompat.orichalcos.addTrait((ITrait)Body.body, "head");
        TConstructCompat.orichalcos.addTrait((ITrait)Mind.mind, "head");
        TConstructCompat.orichalcos.addTrait((ITrait)Soul.soul, "head");
        TConstructCompat.orichalcos.addItem("ingotOrichalcos", 1, 144);
        TConstructCompat.orichalcos.setCraftable(true);
        ExtraBotany.proxy.setTinkersRenderColor(TConstructCompat.orichalcos, 13047173);
        TinkerRegistry.addMaterialStats(TConstructCompat.orichalcos, (IMaterialStats)new HeadMaterialStats(3000, 10.5f, 10.0f, 5), new IMaterialStats[] { (IMaterialStats)new HandleMaterialStats(2.5f, 500), (IMaterialStats)new ExtraMaterialStats(150), (IMaterialStats)new BowMaterialStats(1.3f, 3.5f, 9.8f), (IMaterialStats)new ArrowShaftMaterialStats(1.5f, 12) });
        TConstructCompat.materials.put(TConstructCompat.orichalcos.identifier, TConstructCompat.orichalcos);
    }
    
    static {
        materials = new LinkedHashMap<String, Material>();
        materialIntegrations = new LinkedHashMap<String, MaterialIntegration>();
        materialIntegrationStages = new LinkedHashMap<String, CompletionStage<?>>();
        TConstructCompat.material = new Material("extrabotany:ingotShadowium", 8388736);
        TConstructCompat.orichalcos = new Material("extrabotany:ingotOrichalcos", 13047173);
    }
}
