// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api;

import net.minecraft.util.ResourceLocation;

public final class TALootTables
{
    public static final ResourceLocation ELDRITCH_GUARDIAN;
    public static final ResourceLocation TAINT_MOB;
    public static final ResourceLocation AUTOCASTER;
    public static final ResourceLocation AUTOCASTER_ELDRITCH;
    public static final ResourceLocation PRIMAL_WISP;
    public static final ResourceLocation ELDRITCH_WARDEN;
    public static final ResourceLocation ELDRITCH_GOLEM;
    public static final ResourceLocation LOOT_COMMON;
    public static final ResourceLocation LOOT_UNCOMMON;
    public static final ResourceLocation LOOT_RARE;
    public static final ResourceLocation PEDESTAL_COMMON;
    public static final ResourceLocation PEDESTAL_UNCOMMON;
    public static final ResourceLocation PEDESTAL_RARE;
    
    private TALootTables() {
    }
    
    public static ResourceLocation[] getAllLootTables() {
        return new ResourceLocation[] { TALootTables.ELDRITCH_GUARDIAN, TALootTables.TAINT_MOB, TALootTables.AUTOCASTER, TALootTables.AUTOCASTER_ELDRITCH, TALootTables.PRIMAL_WISP, TALootTables.ELDRITCH_WARDEN, TALootTables.ELDRITCH_GOLEM, TALootTables.LOOT_COMMON, TALootTables.LOOT_UNCOMMON, TALootTables.LOOT_RARE };
    }
    
    static {
        ELDRITCH_GUARDIAN = new ResourceLocation("thaumicaugmentation", "entity/eldritch_guardian");
        TAINT_MOB = new ResourceLocation("thaumicaugmentation", "entity/taint");
        AUTOCASTER = new ResourceLocation("thaumicaugmentation", "entity/autocaster");
        AUTOCASTER_ELDRITCH = new ResourceLocation("thaumicaugmentation", "entity/autocaster_eldritch");
        PRIMAL_WISP = new ResourceLocation("thaumicaugmentation", "entity/primal_wisp");
        ELDRITCH_WARDEN = new ResourceLocation("thaumicaugmentation", "entity/eldritch_warden");
        ELDRITCH_GOLEM = new ResourceLocation("thaumicaugmentation", "entity/eldritch_golem");
        LOOT_COMMON = new ResourceLocation("thaumicaugmentation", "block/loot_common");
        LOOT_UNCOMMON = new ResourceLocation("thaumicaugmentation", "block/loot_uncommon");
        LOOT_RARE = new ResourceLocation("thaumicaugmentation", "block/loot_rare");
        PEDESTAL_COMMON = new ResourceLocation("thaumicaugmentation", "generic/pedestal_common");
        PEDESTAL_UNCOMMON = new ResourceLocation("thaumicaugmentation", "generic/pedestal_uncommon");
        PEDESTAL_RARE = new ResourceLocation("thaumicaugmentation", "generic/pedestal_rare");
    }
}
