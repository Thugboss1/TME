// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import java.util.EnumMap;
import org.apache.commons.lang3.text.WordUtils;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.client.model.GunModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import vazkii.botania.client.model.LexiconModel;
import vazkii.botania.client.model.PlatformModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.client.model.FloatingFlowerModel;
import net.minecraftforge.client.event.ModelBakeEvent;
import vazkii.botania.common.integration.buildcraft.TriggerManaLevel;
import java.util.Map;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class MiscellaneousIcons
{
    public static final MiscellaneousIcons INSTANCE;
    public TextureAtlasSprite alfPortalTex;
    public TextureAtlasSprite lightRelayWorldIcon;
    public TextureAtlasSprite lightRelayWorldIconRed;
    public TextureAtlasSprite lightRelayWorldIconGreen;
    public TextureAtlasSprite lightRelayWorldIconPurple;
    public TextureAtlasSprite alchemyCatalystOverlay;
    public TextureAtlasSprite conjurationCatalystOverlay;
    public TextureAtlasSprite enchanterOverlay;
    public TextureAtlasSprite manaVoidOverlay;
    public TextureAtlasSprite manaWater;
    public TextureAtlasSprite terraPlateOverlay;
    public TextureAtlasSprite corporeaWorldIcon;
    public TextureAtlasSprite corporeaWorldIconMaster;
    public TextureAtlasSprite corporeaIconStar;
    public TextureAtlasSprite sparkWorldIcon;
    public TextureAtlasSprite manaDetectorIcon;
    public TextureAtlasSprite runeAltarTriggerIcon;
    public TextureAtlasSprite terrasteelHelmWillIcon;
    public TextureAtlasSprite[] sparkUpgradeIcons;
    public TextureAtlasSprite[] kingKeyWeaponIcons;
    public final Map<TriggerManaLevel.State, TextureAtlasSprite> manaLevelTriggerIcons;
    public TextureAtlasSprite[] tiaraWingIcons;
    public TextureAtlasSprite[] thirdEyeLayers;
    public TextureAtlasSprite tailIcon;
    public TextureAtlasSprite phiFlowerIcon;
    public TextureAtlasSprite goldfishIcon;
    public TextureAtlasSprite nerfBatIcon;
    public TextureAtlasSprite bloodPendantChain;
    public TextureAtlasSprite bloodPendantGem;
    public TextureAtlasSprite snowflakePendantGem;
    public TextureAtlasSprite itemFinderGem;
    public TextureAtlasSprite pyroclastGem;
    public TextureAtlasSprite crimsonGem;
    public TextureAtlasSprite cirrusGem;
    public TextureAtlasSprite nimbusGem;
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent evt) {
        final FloatingFlowerModel model = new FloatingFlowerModel();
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:miniIsland", "normal"), (Object)model);
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:miniIsland", "inventory"), (Object)model);
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:floatingSpecialFlower", "normal"), (Object)model);
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:floatingSpecialFlower", "inventory"), (Object)model);
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:platform", "normal"), (Object)new PlatformModel());
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:lexicon_3d_default", "inventory"), (Object)new LexiconModel(new ModelResourceLocation("botania:lexicon_default", "inventory")));
        evt.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("botania:lexicon_3d_elven", "inventory"), (Object)new LexiconModel(new ModelResourceLocation("botania:lexicon_elven", "inventory")));
        ModelResourceLocation key = new ModelResourceLocation("botania:managun", "inventory");
        IBakedModel originalModel = (IBakedModel)evt.getModelRegistry().func_82594_a((Object)key);
        evt.getModelRegistry().func_82595_a((Object)key, (Object)new GunModel(originalModel));
        key = new ModelResourceLocation("botania:managunclip", "inventory");
        originalModel = (IBakedModel)evt.getModelRegistry().func_82594_a((Object)key);
        evt.getModelRegistry().func_82595_a((Object)key, (Object)new GunModel(originalModel));
    }
    
    @SubscribeEvent
    public void onTextureStitch(final TextureStitchEvent.Pre evt) {
        this.alfPortalTex = IconHelper.forName(evt.getMap(), "alfheim_portal_swirl", "blocks");
        this.lightRelayWorldIcon = IconHelper.forName(evt.getMap(), "luminizer", "blocks");
        this.lightRelayWorldIconRed = IconHelper.forName(evt.getMap(), "luminizer_detector", "blocks");
        this.lightRelayWorldIconGreen = IconHelper.forName(evt.getMap(), "luminizer_fork", "blocks");
        this.lightRelayWorldIconPurple = IconHelper.forName(evt.getMap(), "luminizer_toggle", "blocks");
        this.alchemyCatalystOverlay = IconHelper.forName(evt.getMap(), "catalyst_alchemy_overlay", "blocks");
        this.conjurationCatalystOverlay = IconHelper.forName(evt.getMap(), "catalyst_conjuration_overlay", "blocks");
        this.enchanterOverlay = IconHelper.forName(evt.getMap(), "enchanter_overlay", "blocks");
        this.manaVoidOverlay = IconHelper.forName(evt.getMap(), "mana_void_overlay", "blocks");
        this.manaWater = IconHelper.forName(evt.getMap(), "mana_water", "blocks");
        this.terraPlateOverlay = IconHelper.forName(evt.getMap(), "terra_plate_overlay", "blocks");
        this.corporeaWorldIcon = IconHelper.forName(evt.getMap(), "spark_corporea", "items");
        this.corporeaWorldIconMaster = IconHelper.forName(evt.getMap(), "spark_corporea_master", "items");
        this.corporeaIconStar = IconHelper.forName(evt.getMap(), "spark_corporea_star", "items");
        this.sparkWorldIcon = IconHelper.forName(evt.getMap(), "spark", "items");
        this.sparkUpgradeIcons = new TextureAtlasSprite[4];
        for (int i = 0; i < 4; ++i) {
            this.sparkUpgradeIcons[i] = IconHelper.forName(evt.getMap(), "spark_upgrade_rune_" + i, "items");
        }
        this.tailIcon = IconHelper.forName(evt.getMap(), "special_tail", "items");
        this.phiFlowerIcon = IconHelper.forName(evt.getMap(), "special_phiflower", "items");
        this.goldfishIcon = IconHelper.forName(evt.getMap(), "special_goldfish", "items");
        this.nerfBatIcon = IconHelper.forName(evt.getMap(), "special_nerfbat", "items");
        this.kingKeyWeaponIcons = new TextureAtlasSprite[12];
        for (int i = 0; i < 12; ++i) {
            this.kingKeyWeaponIcons[i] = IconHelper.forName(evt.getMap(), "gate_weapon_" + i, "items");
        }
        this.thirdEyeLayers = new TextureAtlasSprite[3];
        for (int i = 0; i < 3; ++i) {
            this.thirdEyeLayers[i] = IconHelper.forName(evt.getMap(), "third_eye_" + i, "items");
        }
        this.manaDetectorIcon = IconHelper.forName(evt.getMap(), "triggers/manaDetector", "items");
        this.runeAltarTriggerIcon = IconHelper.forName(evt.getMap(), "triggers/runeAltarCanCraft", "items");
        for (final TriggerManaLevel.State s : TriggerManaLevel.State.values()) {
            this.manaLevelTriggerIcons.put(s, IconHelper.forName(evt.getMap(), "triggers/mana" + WordUtils.capitalizeFully(s.name()), "items"));
        }
        this.tiaraWingIcons = new TextureAtlasSprite[9];
        for (int i = 0; i < this.tiaraWingIcons.length; ++i) {
            this.tiaraWingIcons[i] = IconHelper.forName(evt.getMap(), "headpiece_tiara_wing_" + (i + 1), "items");
        }
        this.terrasteelHelmWillIcon = IconHelper.forName(evt.getMap(), "willFlame", "items");
        this.bloodPendantChain = IconHelper.forName(evt.getMap(), "pendant_blood_chain", "items");
        this.bloodPendantGem = IconHelper.forName(evt.getMap(), "pendant_blood_gem", "items");
        this.snowflakePendantGem = IconHelper.forName(evt.getMap(), "pendant_ice_gem", "items");
        this.itemFinderGem = IconHelper.forName(evt.getMap(), "headpiece_item_finder_gem", "items");
        this.pyroclastGem = IconHelper.forName(evt.getMap(), "pendant_lava_gem", "items");
        this.crimsonGem = IconHelper.forName(evt.getMap(), "pendant_lava_super_gem", "items");
        this.cirrusGem = IconHelper.forName(evt.getMap(), "pendant_cloud_gem", "items");
        this.nimbusGem = IconHelper.forName(evt.getMap(), "pendant_cloud_super_gem", "items");
    }
    
    private MiscellaneousIcons() {
        this.manaLevelTriggerIcons = new EnumMap<TriggerManaLevel.State, TextureAtlasSprite>(TriggerManaLevel.State.class);
        this.tailIcon = null;
        this.phiFlowerIcon = null;
        this.goldfishIcon = null;
        this.nerfBatIcon = null;
    }
    
    static {
        INSTANCE = new MiscellaneousIcons();
    }
}
