// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.proxy;

import com.zeitheron.thaumicadditions.TAReconstructed;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import net.minecraft.util.Session;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;

class SProt
{
    public static final String BUILD_COPY = "bc-270518";
    
    @SideOnly(Side.CLIENT)
    public static String playErrClient() {
        try {
            final JSONObject jobj = (JSONObject)IOUtils.downloadjson("https://pastebin.com/raw/uxEkprBU");
            final Session se = Minecraft.func_71410_x().func_110432_I();
            final JSONArray jarr = jobj.optJSONObject("bc-270518").getJSONArray("players");
            if (jarr != null) {
                return jarr.join(",").contains(se.func_111285_a()) ? null : "You are not in ThaumicAdditions BETA whitelist! Please contact Zeitheron on discord for entrusting your minecraft user!";
            }
            return "This build is outdated! You MUST request new verstion of ThaumicAdditions";
        }
        catch (final JSONException e) {
            return "Remote server returned invalid JSON response! Please contact Zeitheron on discord!";
        }
    }
    
    @SideOnly(Side.SERVER)
    public static String playErrServer() {
        try {
            final JSONObject jobj = (JSONObject)IOUtils.downloadjson("https://pastebin.com/raw/uxEkprBU");
            final JSONArray jarr = jobj.optJSONObject("bc-270518").getJSONArray("servers");
            if (jarr != null) {
                return jarr.join(",").contains(new String(IOUtils.downloadData("http://checkip.amazonaws.com"))) ? null : "Your server is not in ThaumicAdditions BETA whitelist! Please contact Zeitheron on discord for entrusting your server!";
            }
            return "This build is outdated! You MUST request new verstion of ThaumicAdditions";
        }
        catch (final JSONException e) {
            return "Remote server returned invalid JSON response! Please contact Zeitheron on discord!";
        }
    }
    
    public static String playErr() {
        return (TAReconstructed.proxy.getClass() == CommonProxy.class) ? playErrServer() : playErrClient();
    }
}
