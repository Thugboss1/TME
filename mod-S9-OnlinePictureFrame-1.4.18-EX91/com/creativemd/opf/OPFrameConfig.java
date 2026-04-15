// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf;

import net.minecraft.world.GameType;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import net.minecraft.world.World;
import java.net.URISyntaxException;
import java.net.URI;
import java.util.Locale;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Arrays;
import java.util.List;
import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;
import com.creativemd.creativecore.common.config.api.CreativeConfig;

public class OPFrameConfig
{
    @CreativeConfig
    public double sizeLimitation;
    @CreativeConfig(type = ConfigSynchronization.CLIENT)
    public int maxRenderDistance;
    @CreativeConfig
    public boolean onlyOps;
    @CreativeConfig
    public boolean disableAdventure;
    @CreativeConfig
    public boolean onlyCreative;
    @CreativeConfig
    public boolean whitelistEnabled;
    @CreativeConfig
    public List<String> whitelist;
    
    public OPFrameConfig() {
        this.sizeLimitation = 1000.0;
        this.maxRenderDistance = 10000;
        this.onlyOps = false;
        this.disableAdventure = true;
        this.onlyCreative = false;
        this.whitelistEnabled = false;
        this.whitelist = Arrays.asList("imgur.com", "gyazo.com", "prntscr.com", "tinypic.com", "puu.sh", "pinimg.com", "photobucket.com", "staticflickr.com", "flic.kr", "tenor.co", "gfycat.com", "giphy.com", "gph.is", "gifbin.com", "i.redd.it", "media.tumblr.com", "twimg.com", "discordapp.com", "images.discordapp.net", "githubusercontent.com", "googleusercontent.com", "googleapis.com", "wikimedia.org", "ytimg.com");
    }
    
    public boolean canUse(final EntityPlayer player, final String url) {
        return this.canUse(player, url, false);
    }
    
    public boolean canUse(final EntityPlayer player, final String url, final boolean ignoreToggle) {
        final World world = player.field_70170_p;
        if (!world.field_72995_K && (world.func_73046_m().func_71264_H() || player.func_70003_b(world.func_73046_m().func_110455_j(), ""))) {
            return true;
        }
        if (!this.whitelistEnabled) {
            if (!ignoreToggle) {
                return true;
            }
        }
        try {
            return this.isDomainWhitelisted(new URI(url.toLowerCase(Locale.ROOT)).getHost());
        }
        catch (final URISyntaxException e) {
            return false;
        }
        return true;
    }
    
    public boolean isDomainWhitelisted(final String domain) {
        if (domain != null) {
            for (final String url : this.whitelist) {
                final String formattedUrl = url.trim().toLowerCase(Locale.ROOT);
                if (domain.endsWith("." + formattedUrl) || domain.equals(formattedUrl)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean canInteract(final EntityPlayer player, final World world) {
        if (this.disableAdventure && ((EntityPlayerMP)player).field_71134_c.func_73081_b() == GameType.ADVENTURE) {
            return false;
        }
        if (this.onlyCreative && !player.func_184812_l_()) {
            return false;
        }
        final boolean isOperator = world.func_73046_m().func_71264_H() || player.func_70003_b(world.func_73046_m().func_110455_j(), "");
        if (this.onlyOps) {
            return isOperator;
        }
        return isOperator || !this.disableAdventure || player.field_71075_bZ.field_75099_e;
    }
}
