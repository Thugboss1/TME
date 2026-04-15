// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap;

import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.scoreboard.ScorePlayerTeam;
import java.util.Iterator;
import xaero.common.settings.ModSettings;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.client.gui.ScaledResolution;
import xaero.common.effect.Effects;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class MinimapRadar
{
    public static final int radarPlayers = -1;
    public static final int radarShadow = -16777216;
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    private ArrayList<Entity> players;
    private ArrayList<Entity> living;
    private ArrayList<Entity> livingTamed;
    private ArrayList<Entity> hostile;
    private ArrayList<Entity> items;
    private ArrayList<Entity> entities;
    private ArrayList<Entity> playersOtherTeams;
    private Entity lastRenderViewEntity;
    
    public MinimapRadar(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.players = new ArrayList<Entity>();
        this.living = new ArrayList<Entity>();
        this.livingTamed = new ArrayList<Entity>();
        this.hostile = new ArrayList<Entity>();
        this.items = new ArrayList<Entity>();
        this.entities = new ArrayList<Entity>();
        this.playersOtherTeams = new ArrayList<Entity>();
    }
    
    public int getType(final Entity e, final EntityPlayer p, final boolean ignoreTamed) {
        if (e instanceof EntityPlayer) {
            if (p.func_96124_cp() != ((EntityLivingBase)e).func_96124_cp()) {
                return 6;
            }
            return 1;
        }
        else {
            if (!ignoreTamed && this.isTamed(e, p)) {
                return 7;
            }
            Label_0118: {
                if (e.getEntityData().func_74764_b("hostileMinimap")) {
                    if (!e.getEntityData().func_74767_n("hostileMinimap")) {
                        break Label_0118;
                    }
                }
                else if (Minecraft.func_71410_x().field_71441_e.func_175659_aa() == EnumDifficulty.PEACEFUL || this.hostileException(e) || (!(e instanceof EntityMob) && !(e instanceof IMob) && e.func_184176_by() != SoundCategory.HOSTILE)) {
                    break Label_0118;
                }
                return 2;
            }
            if (e instanceof EntityLiving) {
                return 3;
            }
            if (e instanceof EntityItem) {
                return 4;
            }
            return 0;
        }
    }
    
    public void updateRadar(final WorldClient world, final EntityPlayer p, Entity renderEntity, final MinimapProcessor minimap) {
        if (renderEntity == null) {
            renderEntity = this.lastRenderViewEntity;
        }
        this.players.clear();
        this.hostile.clear();
        this.living.clear();
        this.items.clear();
        this.entities.clear();
        this.playersOtherTeams.clear();
        this.livingTamed.clear();
        if (world == null || p == null || renderEntity == null || p.func_70644_a(Effects.NO_RADAR) || p.func_70644_a(Effects.NO_RADAR_BENEFICIAL) || p.func_70644_a(Effects.NO_RADAR_HARMFUL)) {
            return;
        }
        final Iterable<Entity> worldEntities = world.field_72996_f;
        final ModSettings settings = this.modMain.getSettings();
        final int cullingSize = minimap.getMinimapSize(new ScaledResolution(Minecraft.func_71410_x()).func_78325_e()) / 2 + 48;
        final double maxDistance = cullingSize * cullingSize / (minimap.getMinimapZoom() * minimap.getMinimapZoom());
        for (final Entity e : worldEntities) {
            try {
                final int type = this.getType(e, p, false);
                if (type == 1) {
                    if (e != p && !settings.getShowPlayers()) {
                        continue;
                    }
                }
                else if (type == 2) {
                    if (!settings.getShowHostile()) {
                        continue;
                    }
                }
                else if (type == 3) {
                    if (!settings.getShowMobs()) {
                        continue;
                    }
                }
                else if (type == 4) {
                    if (!settings.getShowItems()) {
                        continue;
                    }
                }
                else if (type == 6) {
                    if (!settings.getShowOtherTeam()) {
                        continue;
                    }
                }
                else if (type == 7) {
                    if (!settings.getShowTamedMobs()) {
                        continue;
                    }
                }
                else if (!settings.getShowOther() || (e instanceof EntityItemFrame && !settings.itemFramesOnRadar)) {
                    continue;
                }
                final double offx = e.field_70165_t - renderEntity.field_70165_t;
                final double offy = e.field_70161_v - renderEntity.field_70161_v;
                final double offh = renderEntity.field_70163_u - e.field_70163_u;
                final double offheight2 = offh * offh;
                final double offx2 = offx * offx;
                final double offy2 = offy * offy;
                if (offx2 > maxDistance || offy2 > maxDistance || offheight2 > settings.heightLimit * settings.heightLimit) {
                    continue;
                }
                ArrayList<Entity> typeList = this.entities;
                switch (type) {
                    case 1: {
                        typeList = this.players;
                        break;
                    }
                    case 2: {
                        typeList = this.hostile;
                        break;
                    }
                    case 3: {
                        typeList = this.living;
                        break;
                    }
                    case 4: {
                        typeList = this.items;
                        break;
                    }
                    case 6: {
                        typeList = this.playersOtherTeams;
                        break;
                    }
                    case 7: {
                        typeList = this.livingTamed;
                        break;
                    }
                }
                if (settings.entityAmount != 0 && typeList.size() >= 100 * settings.entityAmount) {
                    continue;
                }
                typeList.add(e);
            }
            catch (final Exception ex) {}
        }
    }
    
    private boolean hostileException(final Entity e) {
        return false;
    }
    
    public double getEntityX(final Entity e, final float partial) {
        return e.field_70142_S + (e.field_70165_t - e.field_70142_S) * partial;
    }
    
    public double getEntityY(final Entity e, final float partial) {
        return e.field_70137_T + (e.field_70163_u - e.field_70137_T) * partial;
    }
    
    public double getEntityZ(final Entity e, final float partial) {
        return e.field_70136_U + (e.field_70161_v - e.field_70136_U) * partial;
    }
    
    public boolean shouldRenderEntity(final Entity e, final Entity renderEntity) {
        return e == renderEntity || (!e.func_70093_af() && !e.func_82150_aj());
    }
    
    public int getPlayerTeamColour(final EntityPlayer p) {
        int teamColour = -1;
        if (p.func_96124_cp() != null && ((ScorePlayerTeam)p.func_96124_cp()).func_96668_e() != null && ((ScorePlayerTeam)p.func_96124_cp()).func_96668_e().length() >= 2) {
            final String prefix = ((ScorePlayerTeam)p.func_96124_cp()).func_96668_e();
            try {
                teamColour = Minecraft.func_71410_x().field_71466_p.func_175064_b(prefix.charAt(prefix.length() - 1));
            }
            catch (final ArrayIndexOutOfBoundsException ex) {}
        }
        return teamColour;
    }
    
    public int getEntityColour(final EntityPlayer p, final Entity e, final float offh, final boolean cave, final ModSettings settings) {
        int type = this.getType(e, p, settings.tamedMobsColor == -1);
        if (type == 6 && settings.otherTeamColor == -1) {
            type = 1;
        }
        int color;
        if (type == 1) {
            if (settings.playersColor != -1) {
                color = ModSettings.COLORS[settings.playersColor];
            }
            else {
                final int entityTeamColour = this.getPlayerTeamColour((EntityPlayer)e);
                if (entityTeamColour != -1) {
                    color = entityTeamColour;
                }
                else {
                    color = -1;
                }
            }
        }
        else if (type == 2) {
            color = ModSettings.COLORS[settings.hostileColor];
        }
        else if (type == 3) {
            color = ModSettings.COLORS[settings.mobsColor];
        }
        else if (type == 4) {
            color = ModSettings.COLORS[settings.itemsColor];
        }
        else if (type == 6) {
            color = ModSettings.COLORS[settings.otherTeamColor];
        }
        else if (type == 7) {
            color = ModSettings.COLORS[settings.tamedMobsColor];
        }
        else {
            color = ModSettings.COLORS[settings.otherColor];
        }
        final float brightness = this.getEntityBrightness(offh, settings);
        if (brightness < 1.0f) {
            int r = color >> 16 & 0xFF;
            int g = color >> 8 & 0xFF;
            int b = color & 0xFF;
            int a = 255;
            if (cave) {
                a *= (int)brightness;
            }
            else {
                r *= (int)brightness;
                g *= (int)brightness;
                b *= (int)brightness;
            }
            color = (a << 24 | r << 16 | g << 8 | b);
        }
        return color;
    }
    
    public float getEntityBrightness(final float offh, final ModSettings settings) {
        float level = settings.heightLimit - offh;
        if (level < 0.0f) {
            level = 0.0f;
        }
        float brightness = 1.0f;
        if (level <= settings.heightLimit / 2 && settings.showEntityHeight) {
            brightness = 0.25f + 0.5f * level / settings.heightLimit;
        }
        return brightness;
    }
    
    public Iterator<Entity> getEntitiesIterator() {
        return this.entities.iterator();
    }
    
    public Iterator<Entity> getItemsIterator() {
        return this.items.iterator();
    }
    
    public Iterator<Entity> getLivingIterator() {
        return this.living.iterator();
    }
    
    public Iterator<Entity> getLivingTamedIterator() {
        return this.livingTamed.iterator();
    }
    
    public Iterator<Entity> getHostileIterator() {
        return this.hostile.iterator();
    }
    
    public Iterator<Entity> getPlayersIterator() {
        return this.players.iterator();
    }
    
    public Iterator<Entity> getPlayersOtherTeamsIterator() {
        return this.playersOtherTeams.iterator();
    }
    
    private boolean isTamed(final Entity e, final EntityPlayer p) {
        if (e instanceof EntityTameable) {
            final EntityTameable tameable = (EntityTameable)e;
            if (tameable.func_70909_n() && p.func_110124_au().equals(tameable.func_184753_b())) {
                return true;
            }
        }
        else if (e instanceof AbstractHorse) {
            final AbstractHorse horse = (AbstractHorse)e;
            if (horse.func_110248_bS() && p.func_110124_au().equals(horse.func_184780_dh())) {
                return true;
            }
        }
        return false;
    }
    
    public void setLastRenderViewEntity(final Entity lastRenderViewEntity) {
        this.lastRenderViewEntity = lastRenderViewEntity;
    }
}
