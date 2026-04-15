// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.opts.PacketCHCOpts;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import java.io.IOException;
import java.io.FileOutputStream;
import java.util.Iterator;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import com.zeitheron.hammercore.lib.zlib.json.serapi.SerializationContext;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import com.zeitheron.hammercore.lib.zlib.utils.MD5;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.lib.zlib.json.serapi.SerializedName;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import com.zeitheron.hammercore.lib.zlib.json.serapi.IgnoreSerialization;
import com.zeitheron.hammercore.lib.zlib.json.serapi.Jsonable;

public class HCClientOptions implements Jsonable
{
    public static HCClientOptions options;
    @IgnoreSerialization
    public boolean def;
    @IgnoreSerialization
    private JSONObject data;
    @SerializedName("Authority")
    public String authority;
    public boolean renderSpecial;
    public boolean overrideCape;
    private String Theme;
    @IgnoreSerialization
    public NBTTagCompound customData;
    
    public HCClientOptions() {
        this.def = true;
        this.renderSpecial = false;
        this.customData = new NBTTagCompound();
    }
    
    public NBTTagCompound getCustomData() {
        if (this.customData == null) {
            this.customData = new NBTTagCompound();
        }
        return this.customData;
    }
    
    public boolean checkAuthority() {
        for (final HammerCore.HCAuthor au : HammerCore.getHCAuthors()) {
            if (Minecraft.func_71410_x().func_110432_I().func_111285_a().equals(au.getUsername())) {
                return au.getStore().matches(this.authority);
            }
        }
        return true;
    }
    
    public static boolean checkAuthority(final String passcode) {
        for (final HammerCore.HCAuthor au : HammerCore.getHCAuthors()) {
            if (au.getStore() != null && Minecraft.func_71410_x().func_110432_I().func_111285_a().equals(au.getUsername())) {
                return au.getStore().matches(MD5.encrypt(passcode));
            }
        }
        return true;
    }
    
    public void setDefaults() {
        this.setTheme("Vanilla");
        this.customData = new NBTTagCompound();
        this.renderSpecial = false;
        this.overrideCape = true;
        this.authority = null;
        this.def = true;
    }
    
    public void load(final JSONObject j) {
        this.def = false;
        if (this == getOptions()) {
            this.setTheme(j.optString("Theme"), false);
        }
        this.authority = j.optString("Authority", "0");
        this.renderSpecial = j.optBoolean("renderSpecial", true);
        this.overrideCape = j.optBoolean("overrideCape", true);
        try {
            this.customData = JsonToNBT.func_180713_a(j.optString("CustomData"));
            HammerCore.renderProxy.cl_loadOpts(this, this.customData);
        }
        catch (final NBTException e) {
            e.printStackTrace();
        }
        this.data = j;
    }
    
    @Override
    public SerializationContext serializationContext() {
        final SerializationContext c = new SerializationContext();
        if (this.customData == null) {
            this.customData = new NBTTagCompound();
        }
        HammerCore.renderProxy.cl_saveOpts(this, this.customData);
        c.set("CustomData", (this.customData != null) ? this.customData.toString() : "{}");
        return c;
    }
    
    public String getTheme() {
        return this.Theme;
    }
    
    public JSONObject getData() {
        return this.data;
    }
    
    public void setTheme(final String theme) {
        this.setTheme(theme, true);
    }
    
    private void setTheme(final String theme, final boolean save) {
        for (final GuiTheme t : GuiTheme.THEMES) {
            if (t.name.equalsIgnoreCase(theme)) {
                GuiTheme.CURRENT_THEME = t;
                this.Theme = theme;
                if (save) {
                    this.save();
                }
                return;
            }
        }
        GuiTheme.CURRENT_THEME = GuiTheme.THEMES.get(0);
        this.Theme = GuiTheme.CURRENT_THEME.name;
    }
    
    public static HCClientOptions getOptions() {
        return HCClientOptions.options;
    }
    
    public void save() {
        try {
            final FileOutputStream fos = new FileOutputStream("hc_options.txt");
            fos.write(this.serialize().getBytes());
            fos.close();
        }
        catch (final IOException ex) {}
    }
    
    public void loadFrom(final HCClientOptions o) {
        try {
            final JSONObject j = (JSONObject)new JSONTokener(o.serialize()).nextValue();
            this.load(j);
        }
        catch (final Throwable t) {}
    }
    
    @SideOnly(Side.CLIENT)
    public void saveAndSendToServer() {
        this.save();
        final EntityPlayer ep = HammerCore.renderProxy.getClientPlayer();
        if (ep != null) {
            HCNet.INSTANCE.sendToServer(new PacketCHCOpts().setPlayer(ep).setOpts(this));
        }
    }
    
    static {
        HCClientOptions.options = new HCClientOptions();
    }
}
