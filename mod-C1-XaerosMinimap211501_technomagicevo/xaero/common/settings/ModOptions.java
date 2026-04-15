// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.settings;

import xaero.common.IXaeroMinimap;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.MathHelper;
import xaero.common.graphics.CursorBox;

public enum ModOptions
{
    DEFAULT("Default", false, true, false), 
    MINIMAP("gui.xaero_minimap", false, true, new CursorBox("gui.xaero_box_minimap"), false), 
    CAVE_MAPS("gui.xaero_cave_maps", false, true, new CursorBox("gui.xaero_box_cave_maps"), false), 
    CAVE_ZOOM("gui.xaero_cave_zoom", false, true, new CursorBox("gui.xaero_box_cave_zoom"), false), 
    DISPLAY_OTHER_TEAM("gui.xaero_display_teams", false, true, false), 
    WAYPOINTS("gui.xaero_display_waypoints", false, true, false), 
    INGAME_WAYPOINTS("gui.xaero_ingame_waypoints", false, true, false), 
    PLAYERS("gui.xaero_display_players", false, true, false), 
    HOSTILE("gui.xaero_display_hostile", false, true, false), 
    MOBS("gui.xaero_display_mobs", false, true, false), 
    ITEMS("gui.xaero_display_items", false, true, false), 
    ENTITIES("gui.xaero_display_other", false, true, false), 
    TAMED("gui.xaero_display_tamed", false, true, false), 
    ZOOM("gui.xaero_zoom", false, true, false), 
    SIZE("gui.xaero_minimap_size", true, false, 54.0f, 250.0f, 1.0f, new CursorBox("gui.xaero_box_minimap_size"), false), 
    EAMOUNT("gui.xaero_entity_amount", false, true, new CursorBox("gui.xaero_box_entity_amount"), false), 
    COORDS("gui.xaero_display_coords", false, true, false), 
    NORTH("gui.xaero_lock_north", false, true, false), 
    DEATHPOINTS("gui.xaero_deathpoints", false, true, false), 
    OLD_DEATHPOINTS("gui.xaero_old_deathpoints", false, true, false), 
    CHUNK_GRID("gui.xaero_chunkgrid", true, false, -1.0f, (float)(ModSettings.COLORS.length - 1), 1.0f, false), 
    SLIME_CHUNKS("gui.xaero_slime_chunks", false, true, false), 
    SAFE_MAP("gui.xaero_safe_mode", false, true, new CursorBox("gui.xaero_safe_mode_box"), false), 
    OPACITY("gui.xaero_opacity", true, false, 30.0f, 100.0f, 1.0f, false), 
    WAYPOINTS_SCALE("gui.xaero_waypoints_scale", true, false, 0.125f, 8.0f, 0.025f, new CursorBox("gui.xaero_box_waypoints_scale"), false), 
    WAYPOINTS_DISTANCE_SCALE("gui.xaero_waypoints_distance_scale", true, false, 0.125f, 8.0f, 0.025f, new CursorBox("gui.xaero_box_waypoints_distance_scale"), false), 
    WAYPOINTS_NAME_SCALE("gui.xaero_waypoints_name_scale", true, false, 0.125f, 8.0f, 0.025f, new CursorBox("gui.xaero_box_waypoints_name_scale"), false), 
    WAYPOINTS_CLAMP_DEPTH("gui.xaero_waypoints_clamp_depth", true, false, 0.0f, 60.0f, 0.25f, new CursorBox("gui.xaero_box_waypoints_clamp_depth").withWidth(300), false), 
    AA("gui.xaero_antialiasing", false, true, false), 
    DISTANCE("gui.xaero_show_distance", false, true, new CursorBox("gui.xaero_box_distance"), false), 
    COLOURS("gui.xaero_block_colours", false, true, false), 
    LIGHT("gui.xaero_lighting", false, true, false), 
    REDSTONE("gui.xaero_display_redstone", false, true, false), 
    DOTS_SIZE("gui.xaero_dots_size", true, false, 1.0f, 4.0f, 1.0f, false), 
    DOTS_STYLE("gui.xaero_dots_style", false, true, false), 
    DOT_NAME_SCALE("gui.xaero_dot_name_scale", true, false, 1.0f, 3.0f, 1.0f, false), 
    HEADS_SCALE("gui.xaero_entity_heads_scale", true, false, 0.25f, 2.0f, 0.05f, false), 
    COMPASS("gui.xaero_compass_over_wp", false, true, new CursorBox("gui.xaero_box_compass_over_wp2"), false), 
    BIOME("gui.xaero_current_biome", false, true, false), 
    ENTITY_HEIGHT("gui.xaero_entity_depth", false, true, new CursorBox("gui.xaero_box_entity_depth"), false), 
    FLOWERS("gui.xaero_show_flowers", false, true, false), 
    KEEP_WP_NAMES("gui.xaero_waypoint_names", false, true, false), 
    WAYPOINTS_DISTANCE("gui.xaero_waypoints_distance", true, false, 0.0f, 20.0f, 1.0f, new CursorBox("gui.xaero_box_waypoints_distance"), false), 
    WAYPOINTS_DISTANCE_MIN("gui.xaero_waypoints_distance_min", true, false, 0.0f, 100.0f, 5.0f, false), 
    WAYPOINTS_DEFAULT_TP("gui.xaero_teleport_default_command", false, true, new CursorBox("gui.xaero_box_teleport_default_command"), false), 
    WAYPOINTS_ALL_SETS("gui.xaero_render_all_wp_sets", false, true, false), 
    ARROW_SCALE("gui.xaero_arrow_scale", true, false, 1.0f, 2.0f, 0.1f, new CursorBox("gui.xaero_box_arrow_scale"), false), 
    ARROW_COLOUR("gui.xaero_arrow_colour", false, true, new CursorBox("gui.xaero_box_arrow_color"), false), 
    SMOOTH_DOTS("gui.xaero_smooth_dots", false, true, false), 
    ENTITY_NAMETAGS("gui.xaero_always_entity_nametags", false, true, new CursorBox("gui.xaero_box_always_entity_nametags"), false), 
    HEIGHT_LIMIT("gui.xaero_height_limit", true, false, 10.0f, 260.0f, 5.0f, new CursorBox("gui.xaero_box_height_limit"), false), 
    WORLD_MAP("gui.xaero_use_world_map", false, true, false), 
    CAPES("gui.xaero_patron_capes", false, true, false), 
    TERRAIN_DEPTH("gui.xaero_terrain_depth", false, true, false), 
    TERRAIN_SLOPES("gui.xaero_terrain_slopes", false, true, false), 
    MAIN_ENTITY_AS("gui.xaero_main_entity_as", false, true, false), 
    BLOCK_TRANSPARENCY("gui.xaero_block_transparency", false, true, false), 
    WAYPOINT_OPACITY_INGAME("gui.xaero_waypoint_opacity_ingame", true, false, 10.0f, 100.0f, 1.0f, false), 
    WAYPOINT_OPACITY_MAP("gui.xaero_waypoint_opacity_map", true, false, 10.0f, 100.0f, 1.0f, false), 
    WAYPOINT_LOOKING_ANGLE("gui.xaero_waypoint_distance_visibility_angle", true, false, 1.0f, 180.0f, 1.0f, false), 
    WAYPOINT_VERTICAL_LOOKING_ANGLE("gui.xaero_waypoint_distance_vertical_visibility_angle", true, false, 1.0f, 180.0f, 1.0f, false), 
    HIDE_WORLD_NAMES("gui.xaero_hide_world_names", false, true, false), 
    OPEN_SLIME_SETTINGS("gui.xaero_open_slime", false, true, false), 
    ALWAYS_SHOW_DISTANCE("gui.xaero_always_show_distance", false, true, new CursorBox("gui.xaero_box_always_distance"), false), 
    SHOW_LIGHT_LEVEL("gui.xaero_show_light_level", false, true, false), 
    RENDER_LAYER("gui.xaero_render_layer", false, true, false), 
    SHOW_TIME("gui.xaero_show_time", false, true, false), 
    BIOMES_VANILLA("gui.xaero_biomes_vanilla", false, true, false), 
    CENTERED_ENLARGED("gui.xaero_centered_enlarged", false, true, false), 
    ZOOMED_OUT_ENLARGED("gui.xaero_zoomed_out_enlarged", false, true, false), 
    MINIMAP_TEXT_ALIGN("gui.xaero_minimap_text_align", false, true, false), 
    SHOW_ANGLES("gui.xaero_show_angles", false, true, false), 
    COMPASS_LOCATION("gui.xaero_compass", false, true, false), 
    CAVE_MAPS_DEPTH("gui.xaero_cave_maps_depth", true, false, 0.0f, 64.0f, 1.0f, false), 
    HIDE_WP_COORDS("gui.xaero_hide_wp_coords", false, true, false), 
    PLAYER_ARROW_OPACITY("gui.xaero_player_arrow_opacity", true, false, 1.0f, 100.0f, 1.0f, false), 
    WAYPOINTS_BOTTOM("gui.xaero_waypoints_bottom", false, true, new CursorBox("gui.xaero_box_waypoints_bottom"), false), 
    MINIMAP_SHAPE("gui.xaero_minimap_shape", false, true, false), 
    LIGHT_OVERLAY_TYPE("gui.xaero_light_overlay_type", false, true, new CursorBox("gui.xaero_box_light_overlay_type"), false), 
    LIGHT_OVERLAY_COLOR("gui.xaero_light_overlay_color", true, false, 0.0f, 15.0f, 1.0f, false), 
    LIGHT_OVERLAY_MAX_LIGHT("gui.xaero_light_overlay_max_light", true, false, 0.0f, 15.0f, 1.0f, false), 
    LIGHT_OVERLAY_MIN_LIGHT("gui.xaero_light_overlay_min_light", true, false, 0.0f, 15.0f, 1.0f, false), 
    UI_SCALE("gui.xaero_ui_scale", true, false, 1.0f, 11.0f, 1.0f, new CursorBox("gui.xaero_box_ui_scale"), false), 
    BOSS_HEALTH_PUSHBOX("gui.xaero_pushbox_boss_health", false, true, new CursorBox("gui.xaero_box_pushbox_boss_health"), false), 
    POTION_EFFECTS_PUSHBOX("gui.xaero_pushbox_potion_effects", false, true, new CursorBox("gui.xaero_box_pushbox_potion_effects"), false), 
    MINIMAP_FRAME("gui.xaero_minimap_frame", false, true, false), 
    MINIMAP_FRAME_COLOR("gui.xaero_minimap_frame_color", true, false, 0.0f, (float)(ModSettings.COLORS.length - 1), 1.0f, new CursorBox("gui.xaero_box_minimap_frame_color"), false), 
    COMPASS_SCALE("gui.xaero_compass_scale", true, false, 1.0f, 3.0f, 1.0f, new CursorBox("gui.xaero_box_compass_scale"), false), 
    COMPASS_COLOR("gui.xaero_compass_color", true, false, 0.0f, (float)(ModSettings.COLORS.length - 1), 1.0f, false), 
    RADAR_ITEM_FRAMES("gui.xaero_radar_item_frames", false, true, false), 
    SHOW_DIMENSION_NAME("gui.xaero_show_dimension_name", false, true, false), 
    ICON_NAME_FALLBACK("gui.xaero_entity_icon_name_fallback", false, true, false), 
    SHOW_EFFECTS("gui.xaero_potion_status", false, true, new CursorBox("gui.xaero_box_potion_effects"), false), 
    SHOW_ARMOR("gui.xaero_armour_status", false, true, new CursorBox("gui.xaero_box_armour_status"), false), 
    BETTER_SPRINT("gui.xaero_sprint", false, true, new CursorBox("gui.xaero_box_sprint"), false), 
    KEEP_SNEAK("gui.xaero_sneak", false, true, new CursorBox("gui.xaero_box_sneak"), false), 
    ENCHANT_COLOR("gui.xaero_enchants_color", false, true, false), 
    DURABILITY("gui.xaero_durability", false, true, false), 
    NOTIFICATIONS("gui.xaero_notifications", false, true, new CursorBox("gui.xaero_box_notifications"), false), 
    NOTIFICATIONS_HUNGER("gui.xaero_hunger_setting", false, true, false), 
    NOTIFICATIONS_HUNGER_LOW("gui.xaero_hunger_low", false, true, false), 
    NOTIFICATIONS_HP("gui.xaero_hp_setting", false, true, false), 
    NOTIFICATIONS_HP_LOW("gui.xaero_hp_low", false, true, false), 
    NOTIFICATIONS_TNT("gui.xaero_explosion_setting", false, true, false), 
    NOTIFICATIONS_ARROW("gui.xaero_being_shot_setting", false, true, false), 
    NOTIFICATIONS_AIR("gui.xaero_air_setting", false, true, false), 
    NOTIFICATIONS_AIR_LOW("gui.xaero_air_low", false, true, false), 
    XP("gui.xaero_xp_setting", false, true, new CursorBox("gui.xaero_box_xp"), false), 
    NUMBERS("gui.xaero_quick_use", false, true, new CursorBox("gui.xaero_box_quick_use"), false), 
    SHOW_ENCHANTS("gui.xaero_show_enchants", false, true, false), 
    ARCHERY("gui.xaero_archery_status", false, true, false), 
    POTION_NAMES("gui.xaero_potion_names", false, true, false), 
    POTION_EFFECTS_BLINK("gui.xaero_potion_effects_blink", false, true, false), 
    ENTITY_INFO("gui.xaero_entity_info", false, true, new CursorBox("gui.xaero_box_entity_info"), false), 
    ENTITY_INFO_STAY("gui.xaero_entity_info_stay", false, true, false), 
    ENTITY_INFO_DISTANCE("gui.xaero_entity_info_distance", true, false, 1.0f, 40.0f, 1.0f, false), 
    ENTITY_INFO_MAX_HEARTS("gui.xaero_entity_info_max_hearts", true, false, 10.0f, 1000.0f, 10.0f, false), 
    ENTITY_INFO_NUMBERS("gui.xaero_entity_info_numbers", false, true, false), 
    ENTITY_INFO_EFFECTS("gui.xaero_entity_info_potion_effects", false, true, false), 
    ENTITY_INFO_EFFECTS_SCALE("gui.xaero_entity_info_potion_effects_scale", true, false, 1.0f, 4.0f, 1.0f, false), 
    SHOW_FULL_AMOUNT("gui.xaero_show_full_amount", false, true, false), 
    ENTITY_INFO_ARMOUR_NUMBERS("gui.xaero_entity_info_armour_numbers", false, true, false), 
    ENTITY_INFO_ARMOUR("gui.xaero_entity_info_armour", false, true, false), 
    SHOW_ENTITY_MODEL("gui.xaero_show_entity_model", false, true, false), 
    ITEM_TOOLTIP("gui.xaero_item_tooltip", false, true, false), 
    ITEM_TOOLTIP_MIN_LINES("gui.xaero_item_tooltip_min_lines", true, false, 0.0f, 10.0f, 1.0f, false), 
    ITEM_TOOLTIP_TIME("gui.xaero_item_tooltip_time", true, false, 1.0f, 40.0f, 1.0f, false), 
    IGNORE_HEIGHTMAPS("gui.xaero_ignore_heightmaps", false, true, new CursorBox("gui.xaero_box_ignore_heightmaps"), true), 
    ARMOUR_MAIN_HAND("gui.xaero_armour_main_hand", false, true, false), 
    ARMOUR_OFF_HAND("gui.xaero_armour_off_hand", false, true, false), 
    HELD_ITEMS_CENTERED_POSITION("gui.xaero_held_centered_position", false, true, false);
    
    private static final CursorBox worldmapBox;
    private final boolean enumFloat;
    private final boolean enumBoolean;
    private final String enumString;
    private double valueMin;
    private double valueMax;
    private double valueStep;
    private CursorBox tooltip;
    private boolean ingameOnly;
    
    private ModOptions(final String par3Str, final boolean par4, final boolean par5, final boolean ingameOnly) {
        this(par3Str, par4, par5, null, ingameOnly);
    }
    
    public static ModOptions getModOptions(final int par0) {
        for (final ModOptions enumoptions : values()) {
            if (enumoptions.returnEnumOrdinal() == par0) {
                return enumoptions;
            }
        }
        return null;
    }
    
    private ModOptions(final String par3Str, final boolean par4, final boolean par5, final CursorBox tooltip, final boolean ingameOnly) {
        this.enumString = par3Str;
        this.enumFloat = par4;
        this.enumBoolean = par5;
        this.tooltip = tooltip;
        this.ingameOnly = ingameOnly;
    }
    
    private ModOptions(final String p_i45004_3_, final boolean p_i45004_4_, final boolean p_i45004_5_, final float p_i45004_6_, final float p_i45004_7_, final float p_i45004_8_, final boolean ingameOnly) {
        this(p_i45004_3_, p_i45004_4_, p_i45004_5_, p_i45004_6_, p_i45004_7_, p_i45004_8_, null, ingameOnly);
    }
    
    private ModOptions(final String p_i45004_3_, final boolean p_i45004_4_, final boolean p_i45004_5_, final float p_i45004_6_, final float p_i45004_7_, final float p_i45004_8_, final CursorBox tooltip, final boolean ingameOnly) {
        this.enumString = p_i45004_3_;
        this.enumFloat = p_i45004_4_;
        this.enumBoolean = p_i45004_5_;
        this.valueMin = p_i45004_6_;
        this.valueMax = p_i45004_7_;
        this.valueStep = p_i45004_8_;
        this.tooltip = tooltip;
        this.ingameOnly = ingameOnly;
    }
    
    public boolean getEnumFloat() {
        return this.enumFloat;
    }
    
    public boolean getEnumBoolean() {
        return this.enumBoolean;
    }
    
    public double getValueMin() {
        return this.valueMin;
    }
    
    public int returnEnumOrdinal() {
        return this.ordinal();
    }
    
    public double getValueMax() {
        return this.valueMax;
    }
    
    public double getValueStep() {
        return this.valueStep;
    }
    
    public void setValueMax(final float p_148263_1_) {
        this.valueMax = p_148263_1_;
    }
    
    public double normalizeValue(final double p_148266_1_) {
        return MathHelper.func_151237_a((this.snapToStepClamp(p_148266_1_) - this.valueMin) / (this.valueMax - this.valueMin), 0.0, 1.0);
    }
    
    public double denormalizeValue(final double p_148262_1_) {
        return this.snapToStepClamp(this.valueMin + (this.valueMax - this.valueMin) * MathHelper.func_151237_a(p_148262_1_, 0.0, 1.0));
    }
    
    public double snapToStepClamp(double p_148268_1_) {
        p_148268_1_ = this.snapToStep(p_148268_1_);
        return MathHelper.func_151237_a(p_148268_1_, this.valueMin, this.valueMax);
    }
    
    protected double snapToStep(double p_148264_1_) {
        if (this.valueStep > 0.0) {
            p_148264_1_ = this.valueStep * Math.round(p_148264_1_ / this.valueStep);
        }
        return p_148264_1_;
    }
    
    public String getEnumString() {
        return I18n.func_135052_a(this.enumString, new Object[0]);
    }
    
    public String getEnumStringRaw() {
        return this.enumString;
    }
    
    public CursorBox getTooltip(final IXaeroMinimap modMain) {
        return modMain.getSettings().usesWorldMapValue(this) ? ModOptions.worldmapBox : this.tooltip;
    }
    
    public boolean isIngameOnly() {
        return this.ingameOnly;
    }
    
    static {
        worldmapBox = new CursorBox("gui.xaero_uses_worldmap_value");
    }
}
